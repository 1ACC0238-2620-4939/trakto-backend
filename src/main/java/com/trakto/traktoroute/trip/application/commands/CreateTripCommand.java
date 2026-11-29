package com.trakto.traktoroute.trip.application.commands;

import com.trakto.traktoroute.trip.domain.model.valueobjects.*;

import java.util.UUID;

public record CreateTripCommand(
        DriverId driverId,
        VehicleId vehicleId,
        UUID carrierOrganizationId,
        UUID clientOrganizationId,
        String clientOrganizationName,
        TripLocation origin,
        TripLocation destination,
        TripSchedule schedule
) {
}
