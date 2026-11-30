package com.trakto.traktoroute.trip.interfaces.rest.controllers;

import com.trakto.traktoroute.iam.infrastructure.security.JwtTokenService;
import com.trakto.traktoroute.iam.infrastructure.security.RequestAuthContext;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentStatus;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.repositories.IncidentJpaRepository;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByTripIdQuery;
import com.trakto.traktoroute.tracking.application.services.TrackingQueryService;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.trip.application.queries.GetAllTripsQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripByIdQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripsByStatusQuery;
import com.trakto.traktoroute.trip.application.services.TripQueryService;
import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.responses.TripResponse;
import com.trakto.traktoroute.trip.interfaces.rest.transform.TripResponseFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trips")
@Tag(name = "Trip - Queries", description = "Trip queries, history filtering, metrics, progress and timeline events")
public class TripQueryController {

    private final TripQueryService tripQueryService;
    private final TrackingQueryService trackingQueryService;
    private final IncidentJpaRepository incidentRepository;

    @Autowired
    public TripQueryController(
            TripQueryService tripQueryService,
            TrackingQueryService trackingQueryService,
            IncidentJpaRepository incidentRepository
    ) {
        this.tripQueryService = tripQueryService;
        this.trackingQueryService = trackingQueryService;
        this.incidentRepository = incidentRepository;
    }

    /** Overload kept for lightweight unit tests (e.g., TripQueryErrorTests). */
    public TripQueryController(TripQueryService tripQueryService) {
        this(tripQueryService, null, null);
    }

    @GetMapping
    @Operation(summary = "Get trips authorized for caller", description = "Returns trips scoped to caller organization with optional filters (US05, US13, US16, US38, US39)")
    public ResponseEntity<List<TripResponse>> getAllTrips(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) UUID driverId,
            @RequestParam(required = false) UUID vehicleId,
            @RequestParam(required = false) String query
    ) {
        var principal = RequestAuthContext.get().orElse(null);
        var trips = tripQueryService.handle(new GetAllTripsQuery());

        var responses = trips.stream()
                .filter(t -> isVisibleToCaller(t, principal))
                .filter(t -> status == null || status.isBlank() || t.getStatus().name().equalsIgnoreCase(status.trim()))
                .filter(t -> driverId == null || t.getDriverId().value().equals(driverId))
                .filter(t -> vehicleId == null || t.getVehicleId().value().equals(vehicleId))
                .filter(t -> matchesQuery(t, query))
                .sorted(Comparator.comparing((Trip t) -> t.getSchedule().scheduledAt()).reversed())
                .map(TripResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/metrics")
    @Operation(summary = "Operational performance metrics (US37)", description = "Aggregates trip volume, completion rate, total distance and open incidents for the carrier organization")
    public ResponseEntity<TripMetricsResponse> getMetrics() {
        var principal = RequestAuthContext.get().orElse(null);
        var trips = tripQueryService.handle(new GetAllTripsQuery()).stream()
                .filter(t -> isVisibleToCaller(t, principal))
                .toList();

        long total = trips.size();
        long scheduled = trips.stream().filter(t -> t.getStatus() == TripStatus.SCHEDULED).count();
        long inProgress = trips.stream().filter(t -> t.getStatus() == TripStatus.IN_PROGRESS).count();
        long completed = trips.stream().filter(t -> t.getStatus() == TripStatus.COMPLETED).count();
        long cancelled = trips.stream().filter(t -> t.getStatus() == TripStatus.CANCELLED).count();
        BigDecimal totalDistance = trips.stream()
                .map(t -> t.getRoutePlan().distanceKm())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        double completionRate = total == 0 ? 0.0
                : BigDecimal.valueOf(completed * 100.0 / total).setScale(1, RoundingMode.HALF_UP).doubleValue();

        long openIncidents = 0;
        if (incidentRepository != null && principal != null) {
            openIncidents = incidentRepository.countByCarrierOrganizationIdAndStatusNot(
                    principal.organizationId(), IncidentStatus.RESOLVED
            );
        }

        return ResponseEntity.ok(new TripMetricsResponse(
                total, scheduled, inProgress, completed, cancelled, totalDistance, completionRate, openIncidents
        ));
    }

    @GetMapping("/{tripId}")
    @Operation(summary = "Get trip by ID", description = "Returns a specific trip if authorized for caller organization")
    @ApiResponse(responseCode = "200", description = "Trip found")
    @ApiResponse(responseCode = "403", description = "Trip belongs to another organization")
    @ApiResponse(responseCode = "404", description = "Trip not found")
    public ResponseEntity<?> getTripById(@PathVariable UUID tripId) {
        var result = tripQueryService.handle(new GetTripByIdQuery(new TripId(tripId)));
        if (result.isFailure()) {
            return ResponseEntityAssembler.toResponseEntityFromResult(
                    result, TripResponseFromEntityAssembler::toResponse, HttpStatus.OK
            );
        }
        Trip trip = result.getOrElse(null);
        var principal = RequestAuthContext.get().orElse(null);
        if (!isVisibleToCaller(trip, principal)) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.forbidden("Trip", "Access denied to trip from another organization")
            );
        }
        return ResponseEntity.ok(TripResponseFromEntityAssembler.toResponse(trip));
    }

    @GetMapping("/{tripId}/progress")
    @Operation(summary = "Get shipment/trip progress (US40)", description = "Returns status, route geometry, last GPS position and incident/stop counts for an authorized trip")
    @ApiResponse(responseCode = "200", description = "Progress returned")
    @ApiResponse(responseCode = "403", description = "Unauthorized organization")
    @ApiResponse(responseCode = "404", description = "Trip not found")
    public ResponseEntity<?> getTripProgress(@PathVariable UUID tripId) {
        var result = tripQueryService.handle(new GetTripByIdQuery(new TripId(tripId)));
        if (result.isFailure()) {
            return ResponseEntityAssembler.toResponseEntityFromResult(result, v -> v, HttpStatus.OK);
        }
        Trip trip = result.getOrElse(null);
        var principal = RequestAuthContext.get().orElse(null);
        if (!isVisibleToCaller(trip, principal)) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.forbidden("Trip", "Access denied to shipment progress from another organization")
            );
        }

        UUID trackingId = null;
        BigDecimal lastLat = null;
        BigDecimal lastLon = null;
        Instant lastReportedAt = null;
        int stopsCount = 0;

        if (trackingQueryService != null) {
            try {
                var tracking = trackingQueryService.handle(new GetTrackingByTripIdQuery(new TripReferenceId(tripId)));
                trackingId = tracking.getTrackingId().value();
                stopsCount = tracking.getStops().size();
                if (tracking.getLastPositionReport() != null) {
                    lastLat = BigDecimal.valueOf(tracking.getLastPositionReport().location().latitude());
                    lastLon = BigDecimal.valueOf(tracking.getLastPositionReport().location().longitude());
                    lastReportedAt = tracking.getLastPositionReport().recordedAt();
                }
            } catch (IllegalArgumentException ignored) {
                // No tracking yet (e.g. SCHEDULED trip)
            }
        }

        int incidentsCount = incidentRepository != null
                ? incidentRepository.findByTripIdOrderByReportedAtDesc(tripId).size()
                : 0;

        return ResponseEntity.ok(new TripProgressResponse(
                trip.getId().value(),
                trackingId,
                trip.getStatus().name(),
                trip.estimatedProgressPercentage(),
                trip.getClientOrganizationName(),
                trip.getOrigin().address(),
                trip.getOrigin().latitude(),
                trip.getOrigin().longitude(),
                trip.getDestination().address(),
                trip.getDestination().latitude(),
                trip.getDestination().longitude(),
                trip.getRoutePlan().distanceKm(),
                trip.getRoutePlan().durationMinutes(),
                trip.getRoutePlan().routeReference(),
                lastLat,
                lastLon,
                lastReportedAt,
                stopsCount,
                incidentsCount
        ));
    }

    @GetMapping("/{tripId}/events")
    @Operation(summary = "Get relevant trip/shipment events (US12, US41)", description = "Returns real chronological lifecycle events, stops and incidents; returns empty list if none exist")
    public ResponseEntity<?> getTripEvents(@PathVariable UUID tripId) {
        var result = tripQueryService.handle(new GetTripByIdQuery(new TripId(tripId)));
        if (result.isFailure()) {
            return ResponseEntityAssembler.toResponseEntityFromResult(result, v -> v, HttpStatus.OK);
        }
        Trip trip = result.getOrElse(null);
        var principal = RequestAuthContext.get().orElse(null);
        if (!isVisibleToCaller(trip, principal)) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.forbidden("Trip", "Access denied to events from another organization")
            );
        }

        List<TripEventItem> events = new ArrayList<>();
        if (trip.getSchedule().scheduledAt() != null) {
            events.add(new TripEventItem("LIFECYCLE", "SCHEDULED", "Viaje programado",
                    trip.getOrigin().address() + " -> " + trip.getDestination().address(),
                    trip.getSchedule().scheduledAt()));
        }
        if (trip.getSchedule().startedAt() != null) {
            events.add(new TripEventItem("LIFECYCLE", "IN_PROGRESS", "Viaje iniciado",
                    "Unidad en ruta hacia " + trip.getDestination().address(),
                    trip.getSchedule().startedAt()));
        }
        if (trip.getSchedule().completedAt() != null) {
            events.add(new TripEventItem("LIFECYCLE", "COMPLETED", "Viaje finalizado",
                    "Entrega completada en " + trip.getDestination().address(),
                    trip.getSchedule().completedAt()));
        }
        if (trip.getSchedule().cancelledAt() != null) {
            events.add(new TripEventItem("LIFECYCLE", "CANCELLED", "Viaje cancelado",
                    "Operación cancelada",
                    trip.getSchedule().cancelledAt()));
        }

        if (trackingQueryService != null) {
            try {
                var tracking = trackingQueryService.handle(new GetTrackingByTripIdQuery(new TripReferenceId(tripId)));
                for (var stop : tracking.getStops()) {
                    events.add(new TripEventItem(
                            "STOP",
                            stop.getReason().name(),
                            "Parada registrada (" + stop.getReason().name() + ")",
                            stop.getEndedAt() == null ? "Parada en curso" : "Parada finalizada",
                            stop.getStartedAt()
                    ));
                }
            } catch (IllegalArgumentException ignored) {
                // No tracking yet
            }
        }

        if (incidentRepository != null) {
            for (var incident : incidentRepository.findByTripIdOrderByReportedAtDesc(tripId)) {
                events.add(new TripEventItem(
                        "INCIDENT",
                        incident.getType().name() + ":" + incident.getStatus().name(),
                        incident.getTitle(),
                        incident.getDescription(),
                        incident.getReportedAt()
                ));
            }
        }

        events.sort(Comparator.comparing(TripEventItem::occurredAt).reversed());
        return ResponseEntity.ok(events);
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get trips by status")
    public ResponseEntity<List<TripResponse>> getTripsByStatus(@PathVariable String status) {
        var principal = RequestAuthContext.get().orElse(null);
        var query = new GetTripsByStatusQuery(TripStatus.valueOf(status.toUpperCase(Locale.ROOT)));
        var trips = tripQueryService.handle(query).stream()
                .filter(t -> isVisibleToCaller(t, principal))
                .map(TripResponseFromEntityAssembler::toResponse)
                .toList();
        return ResponseEntity.ok(trips);
    }

    public static boolean isVisibleToCaller(Trip trip, JwtTokenService.AuthenticatedPrincipal principal) {
        if (principal == null || "ADMIN".equalsIgnoreCase(principal.role())) {
            return true;
        }
        if (principal.isClient()) {
            return principal.organizationId().equals(trip.getClientOrganizationId());
        }
        return trip.getCarrierOrganizationId() == null
                || principal.organizationId().equals(trip.getCarrierOrganizationId());
    }

    private static boolean matchesQuery(Trip trip, String query) {
        if (query == null || query.isBlank()) {
            return true;
        }
        String q = query.trim().toLowerCase(Locale.ROOT);
        return trip.getOrigin().address().toLowerCase(Locale.ROOT).contains(q)
                || trip.getDestination().address().toLowerCase(Locale.ROOT).contains(q)
                || (trip.getClientOrganizationName() != null && trip.getClientOrganizationName().toLowerCase(Locale.ROOT).contains(q));
    }

    public record TripMetricsResponse(
            long totalTrips,
            long scheduled,
            long inProgress,
            long completed,
            long cancelled,
            BigDecimal totalDistanceKm,
            double completionRatePercent,
            long openIncidents
    ) {
    }

    public record TripProgressResponse(
            UUID tripId,
            UUID trackingId,
            String status,
            int progressPercentage,
            String clientOrganizationName,
            String originAddress,
            BigDecimal originLatitude,
            BigDecimal originLongitude,
            String destinationAddress,
            BigDecimal destinationLatitude,
            BigDecimal destinationLongitude,
            BigDecimal distanceKm,
            int durationMinutes,
            String encodedPolyline,
            BigDecimal lastLatitude,
            BigDecimal lastLongitude,
            Instant lastReportedAt,
            int stopsCount,
            int incidentsCount
    ) {
    }

    public record TripEventItem(
            String category,
            String code,
            String title,
            String description,
            Instant occurredAt
    ) {
    }
}
