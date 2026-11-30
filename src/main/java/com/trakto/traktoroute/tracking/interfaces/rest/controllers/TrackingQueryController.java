package com.trakto.traktoroute.tracking.interfaces.rest.controllers;

import com.trakto.traktoroute.iam.infrastructure.security.RequestAuthContext;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.trakto.traktoroute.tracking.application.queries.GetLastPositionByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopByTripIdAndStopIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopsByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByTripIdQuery;
import com.trakto.traktoroute.tracking.application.services.TrackingQueryService;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.TrackingResponseFromEntityAssembler;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.TrackingStopResponseFromEntityAssembler;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import com.trakto.traktoroute.trip.interfaces.rest.controllers.TripQueryController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trackings")
@Tag(name = "Tracking - Query", description = "Tracking information queries with organization-scoped authorization")
public class TrackingQueryController {

    private final TrackingQueryService trackingQueryService;
    private final TripRepository tripRepository;

    public TrackingQueryController(TrackingQueryService trackingQueryService, TripRepository tripRepository) {
        this.trackingQueryService = trackingQueryService;
        this.tripRepository = tripRepository;
    }

    @GetMapping("/{trackingId}")
    @Operation(summary = "Get tracking by ID")
    public ResponseEntity<?> getTrackingById(@PathVariable("trackingId") UUID trackingId) {
        var tracking = trackingQueryService.handle(new GetTrackingByIdQuery(new TrackingId(trackingId)));
        var denied = checkTripAuthorization(tracking.getTripReferenceId().value());
        if (denied != null) return denied;
        return ResponseEntity.ok(TrackingResponseFromEntityAssembler.toResourceFromEntity(tracking));
    }

    @GetMapping("/trips/{tripId}")
    @Operation(summary = "Get tracking by trip ID")
    public ResponseEntity<?> getTrackingByTripId(@PathVariable("tripId") UUID tripId) {
        var denied = checkTripAuthorization(tripId);
        if (denied != null) return denied;
        var tracking = trackingQueryService.handle(new GetTrackingByTripIdQuery(new TripReferenceId(tripId)));
        return ResponseEntity.ok(TrackingResponseFromEntityAssembler.toResourceFromEntity(tracking));
    }

    @GetMapping("/trips/{tripId}/last-position")
    @Operation(summary = "Get the last GPS position of a trip")
    public ResponseEntity<?> getLastPositionByTripId(@PathVariable("tripId") UUID tripId) {
        var denied = checkTripAuthorization(tripId);
        if (denied != null) return denied;
        var positionOptional = trackingQueryService.handle(new GetLastPositionByTripIdQuery(new TripReferenceId(tripId)));
        if (positionOptional.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(positionOptional.get());
    }

    @GetMapping("/trips/{tripId}/stops")
    @Operation(summary = "Get stops by trip ID")
    public ResponseEntity<?> getStopsByTripId(@PathVariable("tripId") UUID tripId) {
        var denied = checkTripAuthorization(tripId);
        if (denied != null) return denied;
        var stops = trackingQueryService.handle(new GetStopsByTripIdQuery(new TripReferenceId(tripId)));
        return ResponseEntity.ok(stops.stream().map(TrackingStopResponseFromEntityAssembler::toResourceFromEntity).toList());
    }

    @GetMapping("/trips/{tripId}/stops/{stopId}")
    @Operation(summary = "Get a stop by trip ID and stop ID")
    public ResponseEntity<?> getStopByTripIdAndStopId(@PathVariable("tripId") UUID tripId, @PathVariable("stopId") UUID stopId) {
        var denied = checkTripAuthorization(tripId);
        if (denied != null) return denied;
        var stop = trackingQueryService.handle(new GetStopByTripIdAndStopIdQuery(new TripReferenceId(tripId), new StopId(stopId)));
        return ResponseEntity.ok(TrackingStopResponseFromEntityAssembler.toResourceFromEntity(stop));
    }

    private ResponseEntity<?> checkTripAuthorization(UUID tripId) {
        var principal = RequestAuthContext.get().orElse(null);
        if (principal == null) return null;
        var tripOpt = tripRepository.findById(new TripId(tripId));
        if (tripOpt.isPresent() && !TripQueryController.isVisibleToCaller(tripOpt.get(), principal)) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.forbidden("Tracking", "Access denied to tracking from another organization")
            );
        }
        return null;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(IllegalArgumentException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", exception.getMessage()));
    }
}
