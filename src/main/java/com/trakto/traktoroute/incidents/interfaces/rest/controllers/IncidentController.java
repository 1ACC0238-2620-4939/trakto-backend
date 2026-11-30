package com.trakto.traktoroute.incidents.interfaces.rest.controllers;

import com.trakto.traktoroute.iam.infrastructure.security.RequestAuthContext;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentStatus;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentType;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.entities.IncidentRecordEntity;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.repositories.IncidentJpaRepository;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
@Tag(name = "Incidents", description = "Incident reporting (delay, problem, accident), status workflow and history (US11, US31-US36)")
public class IncidentController {

    private final IncidentJpaRepository incidentRepository;
    private final TripRepository tripRepository;

    public IncidentController(IncidentJpaRepository incidentRepository, TripRepository tripRepository) {
        this.incidentRepository = incidentRepository;
        this.tripRepository = tripRepository;
    }

    @PostMapping
    @Operation(summary = "Report a trip incident (DELAY, PROBLEM, ACCIDENT)")
    @ApiResponse(responseCode = "201", description = "Incident created")
    @ApiResponse(responseCode = "403", description = "Forbidden for client role or foreign carrier")
    @ApiResponse(responseCode = "404", description = "Trip not found")
    public ResponseEntity<?> createIncident(@RequestBody CreateIncidentRequest request) {
        if (request == null || request.tripId() == null || request.type() == null || request.title() == null || request.title().isBlank()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("Incident", "tripId, type and title are required")
            );
        }

        IncidentType parsedType;
        try {
            parsedType = IncidentType.valueOf(request.type().trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("type", "Allowed types: DELAY, PROBLEM, ACCIDENT")
            );
        }

        var tripOpt = tripRepository.findById(new TripId(request.tripId()));
        if (tripOpt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Trip", request.tripId().toString())
            );
        }
        var trip = tripOpt.get();

        var principalOpt = RequestAuthContext.get();
        if (principalOpt.isPresent()) {
            var principal = principalOpt.get();
            if (principal.isClient()) {
                return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                        ApplicationError.forbidden("Incident", "Clients cannot report carrier incidents")
                );
            }
            if (trip.getCarrierOrganizationId() != null
                    && !trip.getCarrierOrganizationId().equals(principal.organizationId())) {
                return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                        ApplicationError.forbidden("Incident", "Cannot report incident on another carrier's trip")
                );
            }
        }

        var entity = new IncidentRecordEntity();
        entity.setIncidentId(UUID.randomUUID());
        entity.setTripId(trip.getId().value());
        entity.setCarrierOrganizationId(trip.getCarrierOrganizationId());
        entity.setClientOrganizationId(trip.getClientOrganizationId());
        entity.setType(parsedType);
        entity.setStatus(IncidentStatus.OPEN);
        entity.setTitle(request.title().trim());
        entity.setDescription(request.description() == null || request.description().isBlank()
                ? request.title().trim()
                : request.description().trim());
        entity.setLatitude(request.latitude());
        entity.setLongitude(request.longitude());
        entity.setReportedAt(Instant.now());

        var saved = incidentRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).body(toResponse(saved));
    }

    @GetMapping
    @Operation(summary = "List incidents authorized for the caller organization")
    public ResponseEntity<List<IncidentResponse>> listIncidents(
            @RequestParam(required = false) UUID tripId,
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String status
    ) {
        var principalOpt = RequestAuthContext.get();
        List<IncidentRecordEntity> raw = tripId != null
                ? incidentRepository.findByTripIdOrderByReportedAtDesc(tripId)
                : incidentRepository.findAllByOrderByReportedAtDesc();

        var filtered = raw.stream()
                .filter(i -> isVisibleToCaller(i, principalOpt.orElse(null)))
                .filter(i -> type == null || type.isBlank() || i.getType().name().equalsIgnoreCase(type.trim()))
                .filter(i -> status == null || status.isBlank() || i.getStatus().name().equalsIgnoreCase(status.trim()))
                .map(IncidentController::toResponse)
                .toList();

        return ResponseEntity.ok(filtered);
    }

    @GetMapping("/{incidentId}")
    @Operation(summary = "Get incident detail by ID")
    @ApiResponse(responseCode = "200", description = "Incident found")
    @ApiResponse(responseCode = "403", description = "Forbidden for foreign organization")
    @ApiResponse(responseCode = "404", description = "Incident not found")
    public ResponseEntity<?> getIncidentById(@PathVariable UUID incidentId) {
        var opt = incidentRepository.findByIncidentId(incidentId);
        if (opt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Incident", incidentId.toString())
            );
        }
        var entity = opt.get();
        var principal = RequestAuthContext.get().orElse(null);
        if (!isVisibleToCaller(entity, principal)) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.forbidden("Incident", "Access denied to incident from another organization")
            );
        }
        return ResponseEntity.ok(toResponse(entity));
    }

    @PatchMapping("/{incidentId}/status")
    @Operation(summary = "Update incident status (OPEN -> IN_REVIEW -> RESOLVED)")
    @ApiResponse(responseCode = "200", description = "Incident status updated")
    public ResponseEntity<?> updateStatus(
            @PathVariable UUID incidentId,
            @RequestBody UpdateIncidentStatusRequest request
    ) {
        if (request == null || request.status() == null || request.status().isBlank()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("status", "Status is required (OPEN, IN_REVIEW, RESOLVED)")
            );
        }
        IncidentStatus nextStatus;
        try {
            nextStatus = IncidentStatus.valueOf(request.status().trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("status", "Allowed statuses: OPEN, IN_REVIEW, RESOLVED")
            );
        }

        var opt = incidentRepository.findByIncidentId(incidentId);
        if (opt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Incident", incidentId.toString())
            );
        }
        var entity = opt.get();
        var principal = RequestAuthContext.get().orElse(null);
        if (principal != null) {
            if (principal.isClient()) {
                return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                        ApplicationError.forbidden("Incident", "Clients cannot mutate incident status")
                );
            }
            if (entity.getCarrierOrganizationId() != null
                    && !entity.getCarrierOrganizationId().equals(principal.organizationId())) {
                return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                        ApplicationError.forbidden("Incident", "Cannot modify incident from another carrier")
                );
            }
        }

        entity.setStatus(nextStatus);
        if (nextStatus == IncidentStatus.RESOLVED) {
            entity.setResolvedAt(Instant.now());
        }
        var saved = incidentRepository.save(entity);
        return ResponseEntity.ok(toResponse(saved));
    }

    private static boolean isVisibleToCaller(
            IncidentRecordEntity entity,
            com.trakto.traktoroute.iam.infrastructure.security.JwtTokenService.AuthenticatedPrincipal principal
    ) {
        if (principal == null || "ADMIN".equalsIgnoreCase(principal.role())) {
            return true;
        }
        if (principal.isClient()) {
            return principal.organizationId().equals(entity.getClientOrganizationId());
        }
        return entity.getCarrierOrganizationId() == null
                || principal.organizationId().equals(entity.getCarrierOrganizationId());
    }

    public static IncidentResponse toResponse(IncidentRecordEntity e) {
        return new IncidentResponse(
                e.getIncidentId(),
                e.getTripId(),
                e.getType().name(),
                e.getStatus().name(),
                e.getTitle(),
                e.getDescription(),
                e.getLatitude(),
                e.getLongitude(),
                e.getReportedAt(),
                e.getResolvedAt()
        );
    }

    public record CreateIncidentRequest(
            UUID tripId,
            String type,
            String title,
            String description,
            BigDecimal latitude,
            BigDecimal longitude
    ) {
    }

    public record UpdateIncidentStatusRequest(String status) {
    }

    public record IncidentResponse(
            UUID incidentId,
            UUID tripId,
            String type,
            String status,
            String title,
            String description,
            BigDecimal latitude,
            BigDecimal longitude,
            Instant reportedAt,
            Instant resolvedAt
    ) {
    }
}
