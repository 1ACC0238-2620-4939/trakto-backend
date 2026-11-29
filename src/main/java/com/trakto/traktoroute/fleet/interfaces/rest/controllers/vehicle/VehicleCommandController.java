package com.trakto.traktoroute.fleet.interfaces.rest.controllers.vehicle;

import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehicleCapacityCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehiclePlateNumberCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.CreateVehicleCommand;
import com.trakto.traktoroute.fleet.application.services.vehicle.VehicleCommandService;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.ChangeVehicleCapacityRequest;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.ChangeVehiclePlateNumberRequest;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.CreateVehicleRequest;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.path.ActivateVehicleCommandFromPathAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request.ChangeVehicleCapacityCommandFromRequestAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request.ChangeVehiclePlateNumberCommandFromRequestAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request.CreateVehicleCommandFromRequestAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.path.DeactivateVehicleCommandFromPathAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.entities.VehicleResponseFromEntityAssembler;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/vehicles")
@Tag(name = "Vehicle - Command",
        description = "Fleet management")
public class VehicleCommandController {

    private final VehicleCommandService vehicleCommandService;
    private final com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.vehicle.VehiclePersistenceRepository vehiclePersistenceRepository;
    private final com.trakto.traktoroute.trip.infrastructure.persistence.jpa.repositories.TripPersistenceRepository tripPersistenceRepository;

    public VehicleCommandController(
            VehicleCommandService vehicleCommandService,
            com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.vehicle.VehiclePersistenceRepository vehiclePersistenceRepository,
            com.trakto.traktoroute.trip.infrastructure.persistence.jpa.repositories.TripPersistenceRepository tripPersistenceRepository) {
        this.vehicleCommandService = vehicleCommandService;
        this.vehiclePersistenceRepository = vehiclePersistenceRepository;
        this.tripPersistenceRepository = tripPersistenceRepository;
    }

    @PostMapping
    @Operation(summary = "Create a vehicle")
    public ResponseEntity<?> createVehicle(
            @RequestBody CreateVehicleRequest request) {

        CreateVehicleCommand command;

        try {
            command = CreateVehicleCommandFromRequestAssembler.toCommand(request);
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError(
                            "Vehicle",
                            e.getMessage()
                    )
            );
        }

        var result = vehicleCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleResponseFromEntityAssembler::toResponse,
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/{vehicleId}/plate-number")
    @Operation(summary = "Change a vehicle plate number")
    public ResponseEntity<?> changePlateNumber(
            @PathVariable("vehicleId") UUID vehicleId,
            @RequestBody ChangeVehiclePlateNumberRequest request) {

        ChangeVehiclePlateNumberCommand command;

        try {
            command =
                    ChangeVehiclePlateNumberCommandFromRequestAssembler.toCommand(
                            vehicleId,
                            request
                    );
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError(
                            "PlateNumber",
                            e.getMessage()
                    )
            );
        }

        var result = vehicleCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @PatchMapping("/{vehicleId}/capacity")
    @Operation(summary = "Change a vehicle capacity")
    public ResponseEntity<?> changeCapacity(
            @PathVariable("vehicleId") UUID vehicleId,
            @RequestBody ChangeVehicleCapacityRequest request) {

        ChangeVehicleCapacityCommand command;

        try {
            command =
                    ChangeVehicleCapacityCommandFromRequestAssembler.toCommand(
                            vehicleId,
                            request
                    );
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError(
                            "VehicleCapacity",
                            e.getMessage()
                    )
            );
        }

        var result = vehicleCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @PatchMapping("/{vehicleId}/activate")
    @Operation(summary = "Activate a vehicle")
    public ResponseEntity<?> activateVehicle(
            @PathVariable("vehicleId") UUID vehicleId) {

        var command =
                ActivateVehicleCommandFromPathAssembler.toCommand(vehicleId);

        var result = vehicleCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @PatchMapping("/{vehicleId}/deactivate")
    @Operation(summary = "Deactivate a vehicle")
    public ResponseEntity<?> deactivateVehicle(
            @PathVariable("vehicleId") UUID vehicleId) {

        var command =
                DeactivateVehicleCommandFromPathAssembler.toCommand(vehicleId);

        var result = vehicleCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                VehicleResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @DeleteMapping("/{vehicleId}")
    @Operation(
            summary = "Delete an unreferenced vehicle",
            description = "Safely deletes a test/unreferenced vehicle. Rejects deletion with 409 Conflict if referenced by any trip."
    )
    public ResponseEntity<?> deleteVehicle(@PathVariable("vehicleId") UUID vehicleId) {
        var fleetVehicleId = new com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId(vehicleId);
        var entityOpt = vehiclePersistenceRepository.findByVehicleId(fleetVehicleId);
        if (entityOpt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound("Vehicle", vehicleId.toString())
            );
        }
        boolean referencedByTrip = tripPersistenceRepository.existsByVehicleId(
                new com.trakto.traktoroute.trip.domain.model.valueobjects.VehicleId(vehicleId)
        );
        if (referencedByTrip) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.conflict("Vehicle", "Cannot delete vehicle referenced by existing trips; deactivate it instead")
            );
        }
        vehiclePersistenceRepository.delete(entityOpt.get());
        return ResponseEntity.noContent().build();
    }
}