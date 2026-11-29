package com.trakto.traktoroute.trip.interfaces.rest.resources.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Schema(name = "TripResponse", description = "Trip information response")
public record TripResponse(
        @Schema(description = "Trip unique identifier") UUID tripId,
        @Schema(description = "Driver unique identifier") UUID driverId,
        @Schema(description = "Vehicle unique identifier") UUID vehicleId,
        @Schema(description = "Carrier organization unique identifier") UUID carrierOrganizationId,
        @Schema(description = "Authorized client organization unique identifier") UUID clientOrganizationId,
        @Schema(description = "Authorized client organization display name") String clientOrganizationName,
        @Schema(description = "Trip origin address") String originAddress,
        @Schema(description = "Trip origin latitude") BigDecimal originLatitude,
        @Schema(description = "Trip origin longitude") BigDecimal originLongitude,
        @Schema(description = "Trip destination address") String destinationAddress,
        @Schema(description = "Trip destination latitude") BigDecimal destinationLatitude,
        @Schema(description = "Trip destination longitude") BigDecimal destinationLongitude,
        @Schema(description = "Current trip status", example = "IN_PROGRESS") String status,
        @Schema(description = "Estimated progress percentage (0-100)", example = "50") int progressPercentage,
        @Schema(description = "Scheduled trip start time") Instant scheduledAt,
        @Schema(description = "Actual trip start time") Instant startedAt,
        @Schema(description = "Trip completion time") Instant completedAt,
        @Schema(description = "Trip cancellation time") Instant cancelledAt,
        @Schema(description = "Route distance in kilometers") BigDecimal distanceKm,
        @Schema(description = "Estimated route duration in minutes") int durationMinutes,
        @Schema(description = "Encoded route polyline or route reference") String routeReference,
        @Schema(description = "Date and time when the route was calculated") Instant calculatedAt
) {
}
