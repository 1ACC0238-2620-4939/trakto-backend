package com.trakto.traktoroute.trip.application.services;

import com.trakto.traktoroute.iam.infrastructure.security.RequestAuthContext;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.trip.application.acl.fleet.FleetAvailabilityPort;
import com.trakto.traktoroute.trip.application.acl.routes.RoutePlanningPort;
import com.trakto.traktoroute.trip.application.acl.tracking.TrackingManagementPort;
import com.trakto.traktoroute.trip.application.commands.CancelTripCommand;
import com.trakto.traktoroute.trip.application.commands.CompleteTripCommand;
import com.trakto.traktoroute.trip.application.commands.CreateTripCommand;
import com.trakto.traktoroute.trip.application.commands.StartTripCommand;
import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripRoutePlan;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TripCommandService {

    private final TripRepository tripRepository;
    private final FleetAvailabilityPort fleetAvailabilityPort;
    private final TrackingManagementPort trackingManagementPort;
    private final RoutePlanningPort routePlanningPort;

    public TripCommandService(
            TripRepository tripRepository,
            FleetAvailabilityPort fleetAvailabilityPort,
            TrackingManagementPort trackingManagementPort,
            RoutePlanningPort routePlanningPort
    ) {
        this.tripRepository = tripRepository;
        this.fleetAvailabilityPort = fleetAvailabilityPort;
        this.trackingManagementPort = trackingManagementPort;
        this.routePlanningPort = routePlanningPort;
    }

    @Transactional
    public Result<TripId, ApplicationError> handle(CreateTripCommand command) {
        if (!fleetAvailabilityPort.canAssignDriver(command.driverId().value())) {
            return Result.failure(ApplicationError.businessRuleViolation("Trip", "Driver does not exist or is inactive"));
        }

        if (!fleetAvailabilityPort.canAssignVehicle(command.vehicleId().value())) {
            return Result.failure(ApplicationError.businessRuleViolation("Trip", "Vehicle does not exist or is inactive"));
        }

        // Prevent conflicting assignments on active IN_PROGRESS trips
        var inProgressTrips = tripRepository.findByStatus(TripStatus.IN_PROGRESS);
        boolean driverBusy = inProgressTrips.stream().anyMatch(t -> t.getDriverId().equals(command.driverId()));
        if (driverBusy) {
            return Result.failure(ApplicationError.conflict("Driver", "Driver is already assigned to an in-progress trip"));
        }
        boolean vehicleBusy = inProgressTrips.stream().anyMatch(t -> t.getVehicleId().equals(command.vehicleId()));
        if (vehicleBusy) {
            return Result.failure(ApplicationError.conflict("Vehicle", "Vehicle is already assigned to an in-progress trip"));
        }

        var routePlanResult = routePlanningPort.planRoute(command.origin(), command.destination());
        if (routePlanResult.isFailure()) {
            return routePlanResult.map(plan -> null);
        }

        TripRoutePlan routePlan = routePlanResult.getOrElse(null);

        Trip trip;
        try {
            trip = Trip.create(
                    command.driverId(),
                    command.vehicleId(),
                    command.carrierOrganizationId(),
                    command.clientOrganizationId(),
                    command.clientOrganizationName(),
                    command.origin(),
                    command.destination(),
                    command.schedule(),
                    routePlan
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(ApplicationError.validationError("Trip", e.getMessage()));
        }

        Trip savedTrip = tripRepository.save(trip);
        return Result.success(savedTrip.getId());
    }

    @Transactional
    public Result<Void, ApplicationError> handle(StartTripCommand command) {
        var tripOptional = tripRepository.findById(command.tripId());
        if (tripOptional.isEmpty()) {
            return Result.failure(ApplicationError.notFound("Trip", "Trip not found"));
        }
        Trip trip = tripOptional.get();
        var authError = checkCarrierOwnership(trip);
        if (authError != null) {
            return Result.failure(authError);
        }

        try {
            trip.start(command.startedAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(ApplicationError.validationError("Trip", e.getMessage()));
        }

        var trackingResult = trackingManagementPort.startTracking(trip.getId().value());
        if (trackingResult.isFailure()) {
            return trackingResult;
        }

        tripRepository.save(trip);
        return Result.success(null);
    }

    @Transactional
    public Result<Void, ApplicationError> handle(CompleteTripCommand command) {
        var tripOptional = tripRepository.findById(command.tripId());
        if (tripOptional.isEmpty()) {
            return Result.failure(ApplicationError.notFound("Trip", "Trip not found"));
        }
        Trip trip = tripOptional.get();
        var authError = checkCarrierOwnership(trip);
        if (authError != null) {
            return Result.failure(authError);
        }

        try {
            trip.complete(command.completedAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(ApplicationError.validationError("Trip", e.getMessage()));
        }

        var trackingResult = trackingManagementPort.finishTracking(trip.getId().value());
        if (trackingResult.isFailure()) {
            return trackingResult;
        }

        tripRepository.save(trip);
        return Result.success(null);
    }

    @Transactional
    public Result<Void, ApplicationError> handle(CancelTripCommand command) {
        var tripOptional = tripRepository.findById(command.tripId());
        if (tripOptional.isEmpty()) {
            return Result.failure(ApplicationError.notFound("Trip", "Trip not found"));
        }
        Trip trip = tripOptional.get();
        var authError = checkCarrierOwnership(trip);
        if (authError != null) {
            return Result.failure(authError);
        }

        boolean wasInProgress = trip.getStatus() == TripStatus.IN_PROGRESS;
        try {
            trip.cancel(command.cancelledAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(ApplicationError.validationError("Trip", e.getMessage()));
        }

        if (wasInProgress) {
            var trackingResult = trackingManagementPort.finishTracking(trip.getId().value());
            if (trackingResult.isFailure()) {
                return trackingResult;
            }
        }

        tripRepository.save(trip);
        return Result.success(null);
    }

    private static ApplicationError checkCarrierOwnership(Trip trip) {
        var principalOpt = RequestAuthContext.get();
        if (principalOpt.isEmpty()) {
            return null;
        }
        var principal = principalOpt.get();
        if (principal.isClient()) {
            return ApplicationError.forbidden("Trip", "Clients cannot modify trips");
        }
        if (trip.getCarrierOrganizationId() != null
                && !trip.getCarrierOrganizationId().equals(principal.organizationId())
                && !"ADMIN".equalsIgnoreCase(principal.role())) {
            return ApplicationError.forbidden("Trip", "Trip belongs to another carrier organization");
        }
        return null;
    }
}
