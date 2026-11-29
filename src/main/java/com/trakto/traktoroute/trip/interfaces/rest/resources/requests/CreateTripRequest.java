package com.trakto.traktoroute.trip.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Schema(name = "CreateTripRequest", description = "Request to create a new trip")
public record CreateTripRequest(

        @Schema(description = "Driver unique identifier", example = "550e8400-e29b-41d4-a716-446655440001")
        UUID driverId,

        @Schema(description = "Vehicle unique identifier", example = "550e8400-e29b-41d4-a716-446655440002")
        UUID vehicleId,

        @Schema(description = "Authorized client organization ID (optional, enables client visibility in Flutter app)")
        UUID clientOrganizationId,

        @Schema(description = "Authorized client organization display name")
        String clientOrganizationName,

        @Schema(description = "Trip origin address", example = "Puerto del Callao, Lima")
        String originAddress,

        @Schema(description = "Trip origin latitude", example = "-12.0566")
        BigDecimal originLatitude,

        @Schema(description = "Trip origin longitude", example = "-77.1181")
        BigDecimal originLongitude,

        @Schema(description = "Trip destination address", example = "Parque Industrial, Arequipa")
        String destinationAddress,

        @Schema(description = "Trip destination latitude", example = "-16.4090")
        BigDecimal destinationLatitude,

        @Schema(description = "Trip destination longitude", example = "-71.5375")
        BigDecimal destinationLongitude,

        @Schema(description = "Scheduled trip start time", example = "2026-12-01T14:00:00Z")
        Instant scheduledAt,

        @Schema(description = "Date and time when the route was calculated", example = "2026-11-29T18:00:00Z")
        Instant calculatedAt
) {
}
