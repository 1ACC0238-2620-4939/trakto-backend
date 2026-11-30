This file is a merged representation of a subset of the codebase, containing specifically included files, combined into a single document by Repomix.

# File Summary

## Purpose
This file contains a packed representation of a subset of the repository's contents that is considered the most important context.
It is designed to be easily consumable by AI systems for analysis, code review,
or other automated processes.

## File Format
The content is organized as follows:
1. This summary section
2. Repository information
3. Directory structure
4. Repository files (if enabled)
5. Multiple file entries, each consisting of:
  a. A header with the file path (## File: path/to/file)
  b. The full contents of the file in a code block

## Usage Guidelines
- This file should be treated as read-only. Any changes should be made to the
  original repository files, not this packed version.
- When processing this file, use the file path to distinguish
  between different files in the repository.
- Be aware that this file may contain sensitive information. Handle it with
  the same level of security as you would the original repository.

## Notes
- Some files may have been excluded based on .gitignore rules and Repomix's configuration
- Binary files are not included in this packed representation. Please refer to the Repository Structure section for a complete list of file paths, including binary files
- Only files matching these patterns are included: src/main/java/com/trakto/traktoroute/**
- Files matching patterns in .gitignore are excluded
- Files matching default ignore patterns are excluded
- Files are sorted by Git change count (files with more changes are at the bottom)

# Directory Structure
```
src/
  main/
    java/
      com/
        trakto/
          traktoroute/
            fleet/
              application/
                acl/
                  profile/
                    ProfileExistencePort.java
                  FleetContextFacadeImpl.java
                commands/
                  driver/
                    ActivateDriverCommand.java
                    ChangeDriverLicenseNumberCommand.java
                    CreateDriverCommand.java
                    DeactivateDriverCommand.java
                  vehicle/
                    ActivateVehicleCommand.java
                    ChangeVehicleCapacityCommand.java
                    ChangeVehiclePlateNumberCommand.java
                    CreateVehicleCommand.java
                    DeactivateVehicleCommand.java
                queries/
                  driver/
                    GetAllDriversQuery.java
                    GetDriverByIdQuery.java
                    GetDriverByProfileIdQuery.java
                    GetDriversByStatusQuery.java
                  vehicle/
                    GetAllVehiclesQuery.java
                    GetVehicleByIdQuery.java
                    GetVehiclesByStatusQuery.java
                services/
                  driver/
                    DriverCommandService.java
                    DriverQueryService.java
                  vehicle/
                    VehicleCommandService.java
                    VehicleQueryService.java
              domain/
                model/
                  aggregates/
                    Driver.java
                    Vehicle.java
                  enums/
                    DriverStatus.java
                    VehicleStatus.java
                  events/
                    driver/
                      DriverActivatedEvent.java
                      DriverCreatedEvent.java
                      DriverDeactivatedEvent.java
                    vehicle/
                      VehicleActivatedEvent.java
                      VehicleCreatedEvent.java
                      VehicleDeactivatedEvent.java
                  valueobjects/
                    driver/
                      DriverId.java
                      LicenseNumber.java
                      PhoneNumber.java
                      ProfileId.java
                    vehicle/
                      PlateNumber.java
                      VehicleCapacity.java
                      VehicleId.java
                repositories/
                  DriverRepository.java
                  VehicleRepository.java
              infrastructure/
                persistence/
                  jpa/
                    adapters/
                      driver/
                        DriverRepositoryIml.java
                      vehicle/
                        VehicleRepositoryIml.java
                    assemblers/
                      driver/
                        DriverPersistenceAssembler.java
                      vehicle/
                        VehiclePersistenceAssembler.java
                    converters/
                      driver/
                        DriverIdConverter.java
                        DriverStatusConverter.java
                        LicenseNumberConverter.java
                        ProfileIdConverter.java
                      vehicle/
                        PlateNumberConverter.java
                        VehicleCapacityConverter.java
                        VehicleIdConverter.java
                        VehicleStatusConverter.java
                    entities/
                      driver/
                        DriverPersistenceEntity.java
                      vehicle/
                        VehiclePersistenceEntity.java
                    repositories/
                      driver/
                        DriverPersistenceRepository.java
                      vehicle/
                        VehiclePersistenceRepository.java
              interfaces/
                acl/
                  profile/
                    ProfilesContextAdapter.java
                  FleetContextFacade.java
                rest/
                  controllers/
                    driver/
                      DriverCommandController.java
                      DriverQueryController.java
                    vehicle/
                      VehicleCommandController.java
                      VehicleQueryController.java
                  resources/
                    requests/
                      driver/
                        ChangeDriverLicenseNumberRequest.java
                        CreateDriverRequest.java
                      vehicle/
                        ChangeVehicleCapacityRequest.java
                        ChangeVehiclePlateNumberRequest.java
                        CreateVehicleRequest.java
                    responses/
                      driver/
                        DriverResponse.java
                      vehicle/
                        VehicleResponse.java
                  transform/
                    driver/
                      entities/
                        DriverResponseFromEntityAssembler.java
                      path/
                        ActivateDriverCommandFromPathAssembler.java
                        DeactivateDriverCommandFromPathAssembler.java
                      request/
                        ChangeDriverLicenseNumberCommandFromRequestAssembler.java
                        CreateDriverCommandFromRequestAssembler.java
                    vehicle/
                      entities/
                        VehicleResponseFromEntityAssembler.java
                      path/
                        ActivateVehicleCommandFromPathAssembler.java
                        DeactivateVehicleCommandFromPathAssembler.java
                      request/
                        ChangeVehicleCapacityCommandFromRequestAssembler.java
                        ChangeVehiclePlateNumberCommandFromRequestAssembler.java
                        CreateVehicleCommandFromRequestAssembler.java
            profiles/
              application/
                acl/
                  ProfilesContextFacadeImpl.java
                commands/
                  ChangeProfileFullNameCommand.java
                  CreateProfileCommand.java
                queries/
                  GetAllProfilesQuery.java
                  GetProfileByIdQuery.java
                  GetProfileByUserReferenceIdQuery.java
                services/
                  ProfileCommandService.java
                  ProfileQueryService.java
              domain/
                model/
                  aggregates/
                    Profile.java
                  events/
                    ProfileCreatedEvent.java
                    ProfileFullNameChangedEvent.java
                  valueobjects/
                    EmailAddress.java
                    PersonName.java
                    ProfileId.java
                    UserReferenceId.java
                repositories/
                  ProfileRepository.java
              infrastructure/
                persistence/
                  jpa/
                    adapters/
                      ProfileRepositoryImpl.java
                    assemblers/
                      ProfilePersistenceAssembler.java
                    converters/
                      ProfileIdConverter.java
                      UserReferenceIdConverter.java
                    embeddables/
                      PersonNamePersistenceEmbeddable.java
                    entities/
                      ProfilePersistenceEntity.java
                    repositories/
                      ProfilePersistenceRepository.java
              interfaces/
                acl/
                  ProfilesContextFacade.java
                rest/
                  controllers/
                    ProfileCommandController.java
                    ProfileQueryController.java
                  resources/
                    requests/
                      ChangeProfileFullNameRequest.java
                      CreateProfileRequest.java
                    responses/
                      ProfileResponse.java
                  transform/
                    ChangeProfileFullNameCommandFromRequestAssembler.java
                    CreateProfileCommandFromRequestAssembler.java
                    ProfileResponseFromEntityAssembler.java
            routes/
              application/
                acl/
                  RoutesContextFacadeImpl.java
                queries/
                  ComputeRouteQuery.java
                services/
                  RouteQueryService.java
              domain/
                exceptions/
                  RoutingUnavailableException.java
                model/
                  valueobjects/
                    GeoPoint.java
                    RouteResult.java
                port/
                  gateway/
                    RoutingGateway.java
              infrastructure/
                google/
                  adapters/
                    GoogleRoutingGatewayAdapter.java
                  assembler/
                    GoogleRouteAssembler.java
                  config/
                    GoogleMapsApiKey.java
                    GoogleMapsConfiguration.java
              interfaces/
                acl/
                  RoutesContextFacade.java
                  RouteSummary.java
                rest/
                  controllers/
                    RouteQueryController.java
                  dto/
                    requests/
                      ComputeRouteRequest.java
                    responses/
                      RouteResponse.java
                  transform/
                    ComputeRouteQueryFromRequestAssembler.java
                    RouteResponseFromResultAssembler.java
            shared/
              application/
                result/
                  ApplicationError.java
                  Result.java
              domain/
                models/
                  aggregates/
                    AbstractDomainAggregateRoot.java
              infrastructure/
                documentation/
                  openapi/
                    configuration/
                      OpenApiConfiguration.java
                i18n/
                  configuration/
                    LocaleConfiguration.java
                persistence/
                  jpa/
                    configuration/
                      strategy/
                        SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java
                    entities/
                      AuditableAbstractPersistenceEntity.java
              interfaces/
                rest/
                  resources/
                    ErrorResource.java
                    MessageResource.java
                  transform/
                    ErrorResponseAssembler.java
                    ResponseEntityAssembler.java
            tracking/
              application/
                acl/
                  TrackingContextFacadeImpl.java
                commands/
                  ChangeStopReasonCommand.java
                  CreateTrackingCommand.java
                  FinishTrackingCommand.java
                  RegisterPositionCommand.java
                queries/
                  GetLastPositionByTripIdQuery.java
                  GetStopByTripIdAndStopIdQuery.java
                  GetStopsByTripIdQuery.java
                  GetTrackingByIdQuery.java
                  GetTrackingByTripIdQuery.java
                services/
                  TrackingCommandService.java
                  TrackingQueryService.java
              domain/
                model/
                  aggregates/
                    Tracking.java
                  entities/
                    TrackingStop.java
                  enums/
                    StopReason.java
                    TrackingStatus.java
                  events/
                    TrackingFinishedEvent.java
                    TrackingStartedEvent.java
                    TrackingStopDetectedEvent.java
                    TrackingStopFinishedEvent.java
                    TrackingStopReasonChangedEvent.java
                  valueobjects/
                    GeoLocation.java
                    PositionReport.java
                    StopId.java
                    TrackingId.java
                    TripReferenceId.java
                repositories/
                  TrackingRepository.java
              infrastructure/
                persistence/
                  jpa/
                    adapters/
                      TrackingRepositoryImpl.java
                    assemblers/
                      TrackingPersistenceAssembler.java
                      TrackingStopPersistenceAssembler.java
                    converters/
                      StopIdConverter.java
                      StopReasonConverter.java
                      TrackingIdConverter.java
                      TrackingStatusConverter.java
                      TripReferenceIdConverter.java
                    embeddables/
                      GeoLocationPersistenceEmbeddable.java
                      PositionReportPersistenceEmbeddable.java
                    entities/
                      TrackingPersistenceEntity.java
                      TrackingStopPersistenceEntity.java
                    repositories/
                      TrackingJpaRepository.java
              interfaces/
                acl/
                  TrackingContextFacade.java
                rest/
                  controllers/
                    TrackingCommandController.java
                    TrackingQueryController.java
                  resources/
                    requests/
                      ChangeStopReasonRequest.java
                      CreateTrackingRequest.java
                      RegisterPositionRequest.java
                    responses/
                      TrackingResponse.java
                      TrackingStopResponse.java
                  transform/
                    ChangeStopReasonCommandFromRequestAssembler.java
                    CreateTrackingCommandFromRequestAssembler.java
                    RegisterPositionCommandFromRequestAssembler.java
                    TrackingResponseFromEntityAssembler.java
                    TrackingStopResponseFromEntityAssembler.java
            trip/
              application/
                acl/
                  fleet/
                    FleetAvailabilityPort.java
                    FleetContextAdapter.java
                  routes/
                    RoutePlanningPort.java
                    RoutesContextAdapter.java
                  tracking/
                    TrackingContextAdapter.java
                    TrackingManagementPort.java
                commands/
                  CancelTripCommand.java
                  CompleteTripCommand.java
                  CreateTripCommand.java
                  StartTripCommand.java
                queries/
                  GetAllTripsQuery.java
                  GetTripByIdQuery.java
                  GetTripsByStatusQuery.java
                services/
                  TripCommandService.java
                  TripQueryService.java
              domain/
                model/
                  aggregates/
                    Trip.java
                  enums/
                    TripStatus.java
                  events/
                    TripCancelledEvent.java
                    TripCompletedEvent.java
                    TripCreatedEvent.java
                    TripStartedEvent.java
                  valueobjects/
                    DriverId.java
                    TripId.java
                    TripLocation.java
                    TripRoutePlan.java
                    TripSchedule.java
                    VehicleId.java
                repositories/
                  TripRepository.java
              infrastructure/
                persistence/
                  jpa/
                    adapters/
                      TripRepositoryImpl.java
                    assemblers/
                      TripPersistenceAssembler.java
                    converters/
                      DriverIdPersistenceConverter.java
                      TripIdPersistenceConverter.java
                      VehicleIdPersistenceConverter.java
                    embeddables/
                      TripLocationPersistenceEmbeddable.java
                      TripRoutePlanPersistenceEmbeddable.java
                      TripSchedulePersistenceEmbeddable.java
                    entities/
                      TripPersistenceEntity.java
                    repositories/
                      TripPersistenceRepository.java
              interfaces/
                rest/
                  controllers/
                    TripCommandController.java
                    TripQueryController.java
                  resources/
                    requests/
                      CancelTripRequest.java
                      CompleteTripRequest.java
                      CreateTripRequest.java
                      StartTripRequest.java
                    responses/
                      TripResponse.java
                  transform/
                    CancelTripCommandFromRequestAssembler.java
                    CompleteTripCommandFromRequestAssembler.java
                    CreateTripCommandFromRequestAssembler.java
                    StartTripCommandFromRequestAssembler.java
                    TripResponseFromEntityAssembler.java
            TraktoRouteApplication.java
```

# Files

## File: src/main/java/com/trakto/traktoroute/fleet/application/acl/profile/ProfileExistencePort.java
```java
package com.trakto.traktoroute.fleet.application.acl.profile;

import java.util.UUID;

public interface ProfileExistencePort {
    boolean profileExists(UUID profileId);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/driver/ActivateDriverCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

public record ActivateDriverCommand(DriverId driverId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/driver/ChangeDriverLicenseNumberCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;

public record ChangeDriverLicenseNumberCommand(DriverId driverId,
                                               LicenseNumber licenseNumber) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/driver/CreateDriverCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;

public record CreateDriverCommand(ProfileId profileId,
                                  LicenseNumber licenseNumber) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/driver/DeactivateDriverCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

public record DeactivateDriverCommand(DriverId driverId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/vehicle/ActivateVehicleCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

public record ActivateVehicleCommand(VehicleId vehicleId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/vehicle/ChangeVehicleCapacityCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

public record ChangeVehicleCapacityCommand(VehicleId vehicleId,
                                           VehicleCapacity capacity) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/vehicle/ChangeVehiclePlateNumberCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

public record ChangeVehiclePlateNumberCommand(VehicleId vehicleId,
                                               PlateNumber plateNumber) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/vehicle/CreateVehicleCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;

public record CreateVehicleCommand(PlateNumber plateNumber,
                                   VehicleCapacity capacity) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/commands/vehicle/DeactivateVehicleCommand.java
```java
package com.trakto.traktoroute.fleet.application.commands.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

public record DeactivateVehicleCommand(VehicleId vehicleId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/driver/GetAllDriversQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.driver;

public record GetAllDriversQuery() {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/driver/GetDriverByIdQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

public record GetDriverByIdQuery(DriverId driverId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/driver/GetDriverByProfileIdQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;

public record GetDriverByProfileIdQuery(ProfileId profileId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/driver/GetDriversByStatusQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.driver;

import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;

public record GetDriversByStatusQuery(DriverStatus status) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/vehicle/GetAllVehiclesQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.vehicle;

public record GetAllVehiclesQuery() {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/vehicle/GetVehicleByIdQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

public record GetVehicleByIdQuery(VehicleId vehicleId) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/queries/vehicle/GetVehiclesByStatusQuery.java
```java
package com.trakto.traktoroute.fleet.application.queries.vehicle;

import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;

public record GetVehiclesByStatusQuery(VehicleStatus status) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/services/driver/DriverQueryService.java
```java
package com.trakto.traktoroute.fleet.application.services.driver;

import com.trakto.traktoroute.fleet.application.queries.driver.GetAllDriversQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriverByIdQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriverByProfileIdQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriversByStatusQuery;
import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.domain.repositories.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DriverQueryService {

    private final DriverRepository driverRepository;

    public DriverQueryService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }

    public Optional<Driver> handle(GetDriverByIdQuery query) {
        return driverRepository.findById(query.driverId()
        );
    }

    public Optional<Driver> handle(GetDriverByProfileIdQuery query) {
        return driverRepository.findByProfileId(query.profileId()
        );
    }

    public List<Driver> handle(GetAllDriversQuery query) {
        return driverRepository.findAll();
    }

    public List<Driver> handle(GetDriversByStatusQuery query) {
        return driverRepository.findByStatus(query.status()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/services/vehicle/VehicleCommandService.java
```java
package com.trakto.traktoroute.fleet.application.services.vehicle;

import com.trakto.traktoroute.fleet.application.commands.vehicle.ActivateVehicleCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehicleCapacityCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehiclePlateNumberCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.CreateVehicleCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.DeactivateVehicleCommand;
import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.domain.repositories.VehicleRepository;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VehicleCommandService {

    private final VehicleRepository vehicleRepository;

    public VehicleCommandService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Transactional
    public Result<Vehicle, ApplicationError> handle(CreateVehicleCommand command) {

        if (vehicleRepository.existsByPlateNumber(command.plateNumber())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Vehicle",
                            "Plate number is already registered"
                    )
            );
        }

        Vehicle vehicle = Vehicle.create(
                command.plateNumber(),
                command.capacity()
        );

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return Result.success(savedVehicle);
    }

    @Transactional
    public Result<Vehicle, ApplicationError> handle(
            ChangeVehiclePlateNumberCommand command) {

        var vehicleOptional = vehicleRepository.findById(command.vehicleId());

        if (vehicleOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Vehicle",
                            command.vehicleId().value().toString()
                    )
            );
        }

        Vehicle vehicle = vehicleOptional.get();

        if (vehicle.getPlateNumber().equals(command.plateNumber())) {
            return Result.success(vehicle);
        }

        if (vehicleRepository.existsByPlateNumber(command.plateNumber())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Vehicle",
                            "Plate number is already registered"
                    )
            );
        }

        vehicle.changePlateNumber(command.plateNumber());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return Result.success(savedVehicle);
    }

    @Transactional
    public Result<Vehicle, ApplicationError> handle(
            ChangeVehicleCapacityCommand command) {

        var vehicleOptional = vehicleRepository.findById(command.vehicleId());

        if (vehicleOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Vehicle",
                            command.vehicleId().value().toString()
                    )
            );
        }

        Vehicle vehicle = vehicleOptional.get();

        if (vehicle.getCapacity().equals(command.capacity())) {
            return Result.success(vehicle);
        }

        vehicle.changeCapacity(command.capacity());

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return Result.success(savedVehicle);
    }

    @Transactional
    public Result<Vehicle, ApplicationError> handle(ActivateVehicleCommand command) {

        var vehicleOptional = vehicleRepository.findById(command.vehicleId());

        if (vehicleOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Vehicle",
                            command.vehicleId().value().toString()
                    )
            );
        }

        Vehicle vehicle = vehicleOptional.get();

        try {
            vehicle.activate();
        } catch (IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Vehicle activation",
                            e.getMessage()
                    )
            );
        }

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return Result.success(savedVehicle);
    }

    @Transactional
    public Result<Vehicle, ApplicationError> handle(
            DeactivateVehicleCommand command) {

        var vehicleOptional = vehicleRepository.findById(command.vehicleId());

        if (vehicleOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Vehicle",
                            command.vehicleId().value().toString()
                    )
            );
        }

        Vehicle vehicle = vehicleOptional.get();

        try {
            vehicle.deactivate();
        } catch (IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Vehicle deactivation",
                            e.getMessage()
                    )
            );
        }

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return Result.success(savedVehicle);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/services/vehicle/VehicleQueryService.java
```java
package com.trakto.traktoroute.fleet.application.services.vehicle;

import com.trakto.traktoroute.fleet.application.queries.vehicle.GetAllVehiclesQuery;
import com.trakto.traktoroute.fleet.application.queries.vehicle.GetVehicleByIdQuery;
import com.trakto.traktoroute.fleet.application.queries.vehicle.GetVehiclesByStatusQuery;
import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.domain.repositories.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleQueryService {

    private final VehicleRepository vehicleRepository;

    public VehicleQueryService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    public Optional<Vehicle> handle(GetVehicleByIdQuery query) {
        return vehicleRepository.findById(query.vehicleId()
        );
    }

    public List<Vehicle> handle(GetAllVehiclesQuery query) {
        return vehicleRepository.findAll();
    }

    public List<Vehicle> handle(GetVehiclesByStatusQuery query) {
        return vehicleRepository.findByStatus(query.status()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/enums/DriverStatus.java
```java
package com.trakto.traktoroute.fleet.domain.model.enums;

public enum DriverStatus {
    ACTIVE,
    INACTIVE
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/enums/VehicleStatus.java
```java
package com.trakto.traktoroute.fleet.domain.model.enums;

public enum VehicleStatus {
    ACTIVE,
    INACTIVE,
    MAINTENANCE
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/driver/DriverActivatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

import java.time.Instant;

public record DriverActivatedEvent(DriverId driverId,
                                   Instant occurredAt) {
    public DriverActivatedEvent {
        if (driverId == null) {
            throw new IllegalArgumentException("Driver id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/driver/DriverCreatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

import java.time.Instant;

public record DriverCreatedEvent(DriverId driverId,
                                Instant occurredAt) {
    public DriverCreatedEvent {
        if (driverId == null) {
            throw new IllegalArgumentException("Driver id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/driver/DriverDeactivatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

import java.time.Instant;

public record DriverDeactivatedEvent(DriverId driverId,
                                      Instant occurredAt) {
    public DriverDeactivatedEvent {
        if (driverId == null) {
            throw new IllegalArgumentException("Driver id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/vehicle/VehicleActivatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.time.Instant;

public record VehicleActivatedEvent(VehicleId vehicleId,
                                    Instant occurredAt) {
    public VehicleActivatedEvent {
        if (vehicleId == null) {
            throw new IllegalArgumentException("Vehicle id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/vehicle/VehicleCreatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.time.Instant;

public record VehicleCreatedEvent(VehicleId vehicleId,
                                  Instant occurredAt) {
    public VehicleCreatedEvent {
        if (vehicleId == null) {
            throw new IllegalArgumentException("Vehicle id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/events/vehicle/VehicleDeactivatedEvent.java
```java
package com.trakto.traktoroute.fleet.domain.model.events.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.time.Instant;

public record VehicleDeactivatedEvent(VehicleId vehicleId,
                                      Instant occurredAt) {
    public VehicleDeactivatedEvent {
        if (vehicleId == null) {
            throw new IllegalArgumentException("Vehicle id cannot be null");}

        if (occurredAt == null) {
            throw new IllegalArgumentException("Occurred at cannot be null");}
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/driver/LicenseNumber.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.driver;

import java.util.Locale;

public record LicenseNumber(String value) {

    public LicenseNumber {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("License number cannot be null or blank");
        }
        value = value.trim().toUpperCase(Locale.ROOT);
        if(!value.matches("[A-Z][0-9]{8}")) {
            throw new IllegalArgumentException("License value must be in the format of A12345678");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/driver/PhoneNumber.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.driver;

public record PhoneNumber(String value) {

    public PhoneNumber {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Phone number cannot be null or blank");
        }

        value = value.trim();

        if (!value.matches("9[0-9]{8}")) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/driver/ProfileId.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.driver;

import java.util.UUID;

public record ProfileId(UUID value) {

    public ProfileId {
        if (value == null) {
            throw new IllegalArgumentException("ProfileId cannot be null");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/vehicle/PlateNumber.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle;

import java.util.Locale;

public record PlateNumber(String value) {

    public PlateNumber {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Plate number cannot be null or blank");
        }

        value = value
                .trim()
                .toUpperCase(Locale.ROOT)
                .replace("-", "");

        if (!value.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Plate number must be in the format ABC-123");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/vehicle/VehicleCapacity.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle;

import java.math.BigDecimal;

public record VehicleCapacity(BigDecimal value) {

    public VehicleCapacity {
        if (value == null) {
            throw new IllegalArgumentException("Vehicle capacity cannot be null");
        }

        if (value.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Vehicle capacity must be greater than zero");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/vehicle/VehicleId.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle;

import java.util.UUID;

public record VehicleId(UUID value) {

    public VehicleId {
        if (value == null) {
            throw new IllegalArgumentException("Vehicle id cannot be null");
        }
    }

    public static VehicleId generate() {
        return new VehicleId(UUID.randomUUID());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/repositories/VehicleRepository.java
```java
package com.trakto.traktoroute.fleet.domain.repositories;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {

    Vehicle save(Vehicle vehicle);

    Optional<Vehicle> findById(VehicleId vehicleId);

    List<Vehicle> findAll();

    List<Vehicle> findByStatus(VehicleStatus status);

    boolean existsById(VehicleId vehicleId);

    boolean existsByPlateNumber(PlateNumber plateNumber);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/assemblers/driver/DriverPersistenceAssembler.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.assemblers.driver;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.driver.DriverPersistenceEntity;

import java.util.Objects;

public final class DriverPersistenceAssembler {

    private DriverPersistenceAssembler() {}

    // To Domain
    public static Driver toDomainFromPersistence(DriverPersistenceEntity entity) {
        Objects.requireNonNull(entity);

        return Driver.reconstruct(
                entity.getDriverId(),
                entity.getProfileId(),
                entity.getLicenseNumber(),
                entity.getStatus()
        );
    }

    // To Persistence
    public static DriverPersistenceEntity toPersistenceFromDomain(Driver driver) {
        Objects.requireNonNull(driver);

        return new DriverPersistenceEntity(
                driver.getId(),
                driver.getProfileId(),
                driver.getLicenseNumber(),
                driver.getStatus()
        );
    }

    // Update Persistence
    public static void updatePersistenceFromDomain(Driver driver,
                                                    DriverPersistenceEntity entity) {
        Objects.requireNonNull(driver);
        Objects.requireNonNull(entity);

        entity.setLicenseNumber(
                driver.getLicenseNumber());

        entity.setStatus(
                driver.getStatus());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/assemblers/vehicle/VehiclePersistenceAssembler.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.assemblers.vehicle;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.vehicle.VehiclePersistenceEntity;

import java.util.Objects;

public class VehiclePersistenceAssembler {

    private VehiclePersistenceAssembler() {}

    public static Vehicle toDomainFromPersistence(VehiclePersistenceEntity entity) {
        if (entity == null) {
            return null;
        }

        return Vehicle.reconstruct(
                entity.getVehicleId(),
                entity.getPlateNumber(),
                entity.getCapacity(),
                entity.getStatus()
        );
    }

    public static VehiclePersistenceEntity toPersistenceFromDomain(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }

        return new VehiclePersistenceEntity(
                vehicle.getId(),
                vehicle.getPlateNumber(),
                vehicle.getCapacity(),
                vehicle.getStatus()
        );
    }

    // Update Persistence
    public static void updatePersistenceFromDomain(Vehicle vehicle,
                                                   VehiclePersistenceEntity entity) {
        Objects.requireNonNull(vehicle);
        Objects.requireNonNull(entity);

        entity.setPlateNumber(vehicle.getPlateNumber());
        entity.setCapacity(vehicle.getCapacity());
        entity.setStatus(vehicle.getStatus());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/driver/DriverIdConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class DriverIdConverter
        implements AttributeConverter<DriverId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(DriverId attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public DriverId convertToEntityAttribute(UUID dbData) {
        return dbData != null
                ? new DriverId(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/driver/DriverStatusConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver;

import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class DriverStatusConverter
        implements AttributeConverter<DriverStatus, String> {

    @Override
    public String convertToDatabaseColumn(DriverStatus attribute) {
        return attribute != null
                ? attribute.name()
                : null;
    }

    @Override
    public DriverStatus convertToEntityAttribute(String dbData) {
        return dbData != null
                ? DriverStatus.valueOf(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/driver/LicenseNumberConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class LicenseNumberConverter
        implements AttributeConverter<LicenseNumber, String> {

    @Override
    public String convertToDatabaseColumn(LicenseNumber attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public LicenseNumber convertToEntityAttribute(String dbData) {
        return dbData != null
                ? new LicenseNumber(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/driver/ProfileIdConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class ProfileIdConverter
        implements AttributeConverter<ProfileId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(ProfileId attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public ProfileId convertToEntityAttribute(UUID dbData) {
        return dbData != null
                ? new ProfileId(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/vehicle/PlateNumberConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class PlateNumberConverter
        implements AttributeConverter<PlateNumber, String> {

    @Override
    public String convertToDatabaseColumn(PlateNumber attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public PlateNumber convertToEntityAttribute(String dbData) {
        return dbData != null
                ? new PlateNumber(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/vehicle/VehicleCapacityConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.math.BigDecimal;

@Converter
public class VehicleCapacityConverter
        implements AttributeConverter<VehicleCapacity, BigDecimal> {

    @Override
    public BigDecimal convertToDatabaseColumn(VehicleCapacity attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public VehicleCapacity convertToEntityAttribute(BigDecimal dbData) {
        return dbData != null
                ? new VehicleCapacity(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/vehicle/VehicleIdConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle;

import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class VehicleIdConverter
        implements AttributeConverter<VehicleId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(VehicleId attribute) {
        return attribute != null
                ? attribute.value()
                : null;
    }

    @Override
    public VehicleId convertToEntityAttribute(UUID dbData) {
        return dbData != null
                ? new VehicleId(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/converters/vehicle/VehicleStatusConverter.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle;

import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class VehicleStatusConverter
        implements AttributeConverter<VehicleStatus, String> {

    @Override
    public String convertToDatabaseColumn(VehicleStatus attribute) {
        return attribute != null
                ? attribute.name()
                : null;
    }

    @Override
    public VehicleStatus convertToEntityAttribute(String dbData) {
        return dbData != null
                ? VehicleStatus.valueOf(dbData)
                : null;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/entities/driver/DriverPersistenceEntity.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.driver;

import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver.DriverIdConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver.DriverStatusConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver.LicenseNumberConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.driver.ProfileIdConverter;
import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Entity
@Table(name = "drivers")
@NoArgsConstructor
public class DriverPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = DriverIdConverter.class)
    @Column(name = "driver_id",
            nullable = false,
            updatable = false,
            unique = true)
    private DriverId driverId;

    @Convert(converter = ProfileIdConverter.class)
    @Column(name = "profile_id",
            nullable = false,
            updatable = false,
            unique = true)
    private ProfileId profileId;

    @Setter
    @Convert(converter = LicenseNumberConverter.class)
    @Column(name = "license_number",
            nullable = false,
            length = 9,
            unique = true)
    private LicenseNumber licenseNumber;

    @Setter
    @Convert(converter = DriverStatusConverter.class)
    @Column(name = "status",
            nullable = false,
            length = 20)
    private DriverStatus status;

    public DriverPersistenceEntity(
            DriverId driverId,
            ProfileId profileId,
            LicenseNumber licenseNumber,
            DriverStatus status
    ) {
        this.driverId = Objects.requireNonNull(driverId, "Driver id cannot be null");
        this.profileId = Objects.requireNonNull(profileId, "Profile id cannot be null");
        this.licenseNumber = Objects.requireNonNull(licenseNumber, "License number cannot be null");
        this.status = Objects.requireNonNull(status, "Driver status cannot be null");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/entities/vehicle/VehiclePersistenceEntity.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.vehicle;

import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle.PlateNumberConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle.VehicleCapacityConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle.VehicleIdConverter;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.converters.vehicle.VehicleStatusConverter;
import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Entity
@Table(name = "vehicles")
@NoArgsConstructor
public class VehiclePersistenceEntity
        extends AuditableAbstractPersistenceEntity {

    @Convert(converter = VehicleIdConverter.class)
    @Column(name = "vehicle_id",
            nullable = false,
            updatable = false,
            unique = true)
    private VehicleId vehicleId;

    @Setter
    @Convert(converter = PlateNumberConverter.class)
    @Column(name = "plate_number",
            nullable = false,
            length = 7,
            unique = true)
    private PlateNumber plateNumber;

    @Setter
    @Convert(converter = VehicleCapacityConverter.class)
    @Column(name = "capacity",
            nullable = false,
            precision = 10,
            scale = 2)
    private VehicleCapacity capacity;

    @Setter
    @Convert(converter = VehicleStatusConverter.class)
    @Column(name = "status",
            nullable = false,
            length = 20)
    private VehicleStatus status;

    public VehiclePersistenceEntity(
            VehicleId vehicleId,
            PlateNumber plateNumber,
            VehicleCapacity capacity,
            VehicleStatus status) {
        this.vehicleId = Objects.requireNonNull(vehicleId, "Vehicle id cannot be null");
        this.plateNumber = Objects.requireNonNull(plateNumber, "Plate number cannot be null");
        this.capacity = Objects.requireNonNull(capacity, "Vehicle capacity cannot be null");
        this.status = Objects.requireNonNull(status, "Vehicle status cannot be null");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/repositories/driver/DriverPersistenceRepository.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.driver;

import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.driver.DriverPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DriverPersistenceRepository extends JpaRepository<DriverPersistenceEntity, Long> {

    Optional<DriverPersistenceEntity> findByDriverId(DriverId driverId);

    Optional<DriverPersistenceEntity> findByProfileId(ProfileId profileId);

    List<DriverPersistenceEntity> findByStatus(DriverStatus status);

    boolean existsByDriverId(DriverId driverId);

    boolean existsByProfileId(ProfileId profileId);

    boolean existsByLicenseNumber(LicenseNumber licenseNumber);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/repositories/vehicle/VehiclePersistenceRepository.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.vehicle;

import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.vehicle.VehiclePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehiclePersistenceRepository
        extends JpaRepository<VehiclePersistenceEntity, Long> {

    Optional<VehiclePersistenceEntity> findByVehicleId(VehicleId vehicleId);

    List<VehiclePersistenceEntity> findByStatus(VehicleStatus status);

    boolean existsByVehicleId(VehicleId vehicleId);

    boolean existsByPlateNumber(PlateNumber plateNumber);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/acl/profile/ProfilesContextAdapter.java
```java
package com.trakto.traktoroute.fleet.interfaces.acl.profile;

import com.trakto.traktoroute.fleet.application.acl.profile.ProfileExistencePort;
import com.trakto.traktoroute.profiles.interfaces.acl.ProfilesContextFacade;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfilesContextAdapter implements ProfileExistencePort {

    private final ProfilesContextFacade profilesContextFacade;

    public ProfilesContextAdapter(ProfilesContextFacade profilesContextFacade) {
        this.profilesContextFacade = profilesContextFacade;
    }

    @Override
    public boolean profileExists(UUID profileId) {
        return profilesContextFacade.existsProfile(profileId);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/acl/FleetContextFacade.java
```java
package com.trakto.traktoroute.fleet.interfaces.acl;

import java.util.UUID;

public interface FleetContextFacade {

    boolean isDriverActive(UUID driverId);

    boolean isVehicleActive(UUID vehicleId);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/requests/driver/ChangeDriverLicenseNumberRequest.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ChangeDriverLicenseNumberRequest",
        description = "Request to change a driver license number")
public record ChangeDriverLicenseNumberRequest(

        @Schema(description = "New driver license number",
                example = "B87654321",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String licenseNumber

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/requests/driver/CreateDriverRequest.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(name = "CreateDriverRequest",
        description = "Request to create a driver")
public record CreateDriverRequest(

        @Schema(description = "Profile unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001",
                requiredMode = Schema.RequiredMode.REQUIRED)
        UUID profileId,

        @Schema(description = "Driver license number",
                example = "A12345678",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String licenseNumber

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/requests/vehicle/ChangeVehicleCapacityRequest.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "ChangeVehicleCapacityRequest",
        description = "Request to change a vehicle capacity")
public record ChangeVehicleCapacityRequest(

        @Schema(description = "New vehicle capacity",
                example = "2000.00",
                requiredMode = Schema.RequiredMode.REQUIRED)
        BigDecimal capacity
) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/requests/vehicle/ChangeVehiclePlateNumberRequest.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ChangeVehiclePlateNumberRequest",
        description = "Request to change a vehicle plate number")
public record ChangeVehiclePlateNumberRequest(

        @Schema(description = "New vehicle plate number",
                example = "XYZ-456",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String plateNumber

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/requests/vehicle/CreateVehicleRequest.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "CreateVehicleRequest",
        description = "Request to create a vehicle")
public record CreateVehicleRequest(

        @Schema(description = "Vehicle plate number",
                example = "ABC-123",
                requiredMode = Schema.RequiredMode.REQUIRED)
        String plateNumber,

        @Schema(description = "Vehicle capacity",
                example = "1500.00",
                requiredMode = Schema.RequiredMode.REQUIRED)
        BigDecimal capacity

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/responses/driver/DriverResponse.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.driver;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(name = "DriverResponse",
        description = "Driver information response")
public record DriverResponse(

        @Schema(description = "Driver unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440000")
        UUID driverId,

        @Schema(description = "Profile unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID profileId,

        @Schema(description = "Driver license number",
                example = "A12345678")
        String licenseNumber,

        @Schema(description = "Current driver status",
                example = "ACTIVE",
                allowableValues = {"ACTIVE", "INACTIVE"})
        String status

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/resources/responses/vehicle/VehicleResponse.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.vehicle;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.UUID;

@Schema(name = "VehicleResponse",
        description = "Vehicle information response")
public record VehicleResponse(

        @Schema(description = "Vehicle unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440000")
        UUID vehicleId,

        @Schema(description = "Vehicle plate number",
                example = "ABC-123")
        String plateNumber,

        @Schema(description = "Vehicle capacity",
                example = "1500.00")
        BigDecimal capacity,

        @Schema(description = "Current vehicle status",
                example = "ACTIVE",
                allowableValues = {"ACTIVE", "INACTIVE"})
        String status

) {
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/driver/entities/DriverResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.entities;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.driver.DriverResponse;

public final class DriverResponseFromEntityAssembler {

    private DriverResponseFromEntityAssembler() {
    }

    public static DriverResponse toResponse(Driver driver) {
        return new DriverResponse(
                driver.getId().value(),
                driver.getProfileId().value(),
                driver.getLicenseNumber().value(),
                driver.getStatus().name()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/driver/path/ActivateDriverCommandFromPathAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.path;

import com.trakto.traktoroute.fleet.application.commands.driver.ActivateDriverCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

import java.util.UUID;

public final class ActivateDriverCommandFromPathAssembler {

    private ActivateDriverCommandFromPathAssembler() {
    }

    public static ActivateDriverCommand toCommand(UUID driverId) {
        return new ActivateDriverCommand(
                new DriverId(driverId)
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/driver/path/DeactivateDriverCommandFromPathAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.path;

import com.trakto.traktoroute.fleet.application.commands.driver.DeactivateDriverCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;

import java.util.UUID;

public final class DeactivateDriverCommandFromPathAssembler {

    private DeactivateDriverCommandFromPathAssembler() {
    }

    public static DeactivateDriverCommand toCommand(UUID driverId) {
        return new DeactivateDriverCommand(
                new DriverId(driverId)
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/driver/request/ChangeDriverLicenseNumberCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.request;

import com.trakto.traktoroute.fleet.application.commands.driver.ChangeDriverLicenseNumberCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver.ChangeDriverLicenseNumberRequest;

import java.util.UUID;

public final class ChangeDriverLicenseNumberCommandFromRequestAssembler {

    private ChangeDriverLicenseNumberCommandFromRequestAssembler() {
    }

    public static ChangeDriverLicenseNumberCommand toCommand(
            UUID driverId,
            ChangeDriverLicenseNumberRequest request) {

        return new ChangeDriverLicenseNumberCommand(
                new DriverId(driverId),
                new LicenseNumber(request.licenseNumber())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/driver/request/CreateDriverCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.request;

import com.trakto.traktoroute.fleet.application.commands.driver.CreateDriverCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver.CreateDriverRequest;

public final class CreateDriverCommandFromRequestAssembler {

    private CreateDriverCommandFromRequestAssembler() {
    }

    public static CreateDriverCommand toCommand(CreateDriverRequest request) {
        return new CreateDriverCommand(
                new ProfileId(request.profileId()),
                new LicenseNumber(request.licenseNumber())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/entities/VehicleResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.entities;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.vehicle.VehicleResponse;

public final class VehicleResponseFromEntityAssembler {

    private VehicleResponseFromEntityAssembler() {
    }

    public static VehicleResponse toResponse(Vehicle vehicle) {
        return new VehicleResponse(
                vehicle.getId().value(),
                vehicle.getPlateNumber().value(),
                vehicle.getCapacity().value(),
                vehicle.getStatus().name()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/path/ActivateVehicleCommandFromPathAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.path;

import com.trakto.traktoroute.fleet.application.commands.vehicle.ActivateVehicleCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.util.UUID;

public final class ActivateVehicleCommandFromPathAssembler {

    private ActivateVehicleCommandFromPathAssembler() {
    }

    public static ActivateVehicleCommand toCommand(UUID vehicleId) {
        return new ActivateVehicleCommand(
                new VehicleId(vehicleId)
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/path/DeactivateVehicleCommandFromPathAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.path;

import com.trakto.traktoroute.fleet.application.commands.vehicle.DeactivateVehicleCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;

import java.util.UUID;

public final class DeactivateVehicleCommandFromPathAssembler {

    private DeactivateVehicleCommandFromPathAssembler() {
    }

    public static DeactivateVehicleCommand toCommand(UUID vehicleId) {
        return new DeactivateVehicleCommand(
                new VehicleId(vehicleId)
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/request/ChangeVehicleCapacityCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request;

import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehicleCapacityCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.ChangeVehicleCapacityRequest;

import java.util.UUID;

public final class ChangeVehicleCapacityCommandFromRequestAssembler {

    private ChangeVehicleCapacityCommandFromRequestAssembler() {
    }

    public static ChangeVehicleCapacityCommand toCommand(
            UUID vehicleId,
            ChangeVehicleCapacityRequest request) {

        return new ChangeVehicleCapacityCommand(
                new VehicleId(vehicleId),
                new VehicleCapacity(request.capacity())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/request/ChangeVehiclePlateNumberCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request;

import com.trakto.traktoroute.fleet.application.commands.vehicle.ChangeVehiclePlateNumberCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.ChangeVehiclePlateNumberRequest;

import java.util.UUID;

public final class ChangeVehiclePlateNumberCommandFromRequestAssembler {

    private ChangeVehiclePlateNumberCommandFromRequestAssembler() {
    }

    public static ChangeVehiclePlateNumberCommand toCommand(
            UUID vehicleId,
            ChangeVehiclePlateNumberRequest request) {

        return new ChangeVehiclePlateNumberCommand(
                new VehicleId(vehicleId),
                new PlateNumber(request.plateNumber())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/transform/vehicle/request/CreateVehicleCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.request;

import com.trakto.traktoroute.fleet.application.commands.vehicle.CreateVehicleCommand;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.vehicle.CreateVehicleRequest;

public final class CreateVehicleCommandFromRequestAssembler {

    private CreateVehicleCommandFromRequestAssembler() {
    }

    public static CreateVehicleCommand toCommand(CreateVehicleRequest request) {
        return new CreateVehicleCommand(
                new PlateNumber(request.plateNumber()),
                new VehicleCapacity(request.capacity())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/commands/ChangeProfileFullNameCommand.java
```java
package com.trakto.traktoroute.profiles.application.commands;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;

import java.util.Objects;

public record ChangeProfileFullNameCommand(
        ProfileId profileId,
        PersonName personName
) {

    public ChangeProfileFullNameCommand {
        Objects.requireNonNull(
                profileId,
                "Profile ID cannot be null"
        );

        Objects.requireNonNull(
                personName,
                "Person name cannot be null"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/commands/CreateProfileCommand.java
```java
package com.trakto.traktoroute.profiles.application.commands;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import java.util.Objects;

public record CreateProfileCommand(
        UserReferenceId userReferenceId,
        PersonName personName
) {

    public CreateProfileCommand {
        Objects.requireNonNull(
                userReferenceId,
                "User reference ID cannot be null"
        );

        Objects.requireNonNull(
                personName,
                "Person name cannot be null"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/queries/GetAllProfilesQuery.java
```java
package com.trakto.traktoroute.profiles.application.queries;

public record GetAllProfilesQuery() {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/queries/GetProfileByIdQuery.java
```java
package com.trakto.traktoroute.profiles.application.queries;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;

import java.util.Objects;

public record GetProfileByIdQuery(
        ProfileId profileId
) {

    public GetProfileByIdQuery {
        Objects.requireNonNull(
                profileId,
                "Profile ID cannot be null"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/queries/GetProfileByUserReferenceIdQuery.java
```java
package com.trakto.traktoroute.profiles.application.queries;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import java.util.Objects;

public record GetProfileByUserReferenceIdQuery(
        UserReferenceId userReferenceId
) {

    public GetProfileByUserReferenceIdQuery {
        Objects.requireNonNull(
                userReferenceId,
                "User reference ID cannot be null"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/events/ProfileCreatedEvent.java
```java
package com.trakto.traktoroute.profiles.domain.model.events;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import java.time.Instant;

public record ProfileCreatedEvent(
        ProfileId profileId,
        UserReferenceId userReferenceId,
        PersonName personName,
        Instant occurredAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/events/ProfileFullNameChangedEvent.java
```java
package com.trakto.traktoroute.profiles.domain.model.events;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;

import java.time.Instant;

public record ProfileFullNameChangedEvent(
        ProfileId profileId,
        PersonName previousPersonName,
        PersonName personName,
        Instant occurredAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/valueobjects/EmailAddress.java
```java
package com.trakto.traktoroute.profiles.domain.model.valueobjects;

import jakarta.validation.constraints.Email;

import java.util.regex.Pattern;


public record EmailAddress(@Email String address) {
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public EmailAddress {
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Email address must not be null or blank");
        }
        if (!EMAIL_PATTERN.matcher(address).matches()) {
            throw new IllegalArgumentException("Email address must be a valid format");
        }
    }

    public String getAddress() {
        return address;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/valueobjects/PersonName.java
```java
package com.trakto.traktoroute.profiles.domain.model.valueobjects;

public record PersonName(String givenNames,
                         String paternalSurname,
                         String maternalSurname) {

    public PersonName {
        if (givenNames == null || givenNames.isBlank()) {
            throw new IllegalArgumentException("Given name must not be null or blank");
        }
        if (paternalSurname == null || paternalSurname.isBlank()) {
            throw new IllegalArgumentException("Paternal surname must not be null or blank");
        }
        if (maternalSurname == null || maternalSurname.isBlank()) {
            throw new IllegalArgumentException("Maternal surname must not be null or blank");
        }
    }

    public String getFullName() {
        return "%s %s %s".formatted(givenNames, paternalSurname, maternalSurname);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/valueobjects/ProfileId.java
```java
package com.trakto.traktoroute.profiles.domain.model.valueobjects;


import java.util.UUID;

public record ProfileId(UUID value) {

    public ProfileId {
        if (value == null) {
            throw new IllegalArgumentException("ProfileId cannot be null");
        }
    }
    public static ProfileId generate() {
        return new ProfileId(UUID.randomUUID());
    }

}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/valueobjects/UserReferenceId.java
```java
package com.trakto.traktoroute.profiles.domain.model.valueobjects;

import java.util.UUID;

public record UserReferenceId(UUID value) {

    public UserReferenceId {
        if (value == null) {
            throw new IllegalArgumentException("ProfileId cannot be null");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/repositories/ProfileRepository.java
```java
package com.trakto.traktoroute.profiles.domain.repositories;

import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import java.util.List;
import java.util.Optional;

public interface ProfileRepository {

    Optional<Profile> findById(ProfileId profileId);

    Optional<Profile> findByUserReferenceId(UserReferenceId userReferenceId);

    List<Profile> findAll();

    boolean existsById(ProfileId profileId);

    boolean existsByUserReferenceId(UserReferenceId userReferenceId);

    Profile save(Profile profile);
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/assemblers/ProfilePersistenceAssembler.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.assemblers;

import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.embeddables.PersonNamePersistenceEmbeddable;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.entities.ProfilePersistenceEntity;

import java.util.Objects;

public final class ProfilePersistenceAssembler {

    private ProfilePersistenceAssembler() {
    }

    public static Profile toDomainFromPersistence(
            ProfilePersistenceEntity entity
    ) {
        Objects.requireNonNull(
                entity,
                "Profile persistence entity cannot be null"
        );

        PersonNamePersistenceEmbeddable personName =
                Objects.requireNonNull(
                        entity.getPersonName(),
                        "Persisted person name cannot be null"
                );

        return Profile.reconstitute(
                entity.getProfileId(),
                entity.getUserReferenceId(),
                new PersonName(
                        personName.getGivenNames(),
                        personName.getPaternalSurname(),
                        personName.getMaternalSurname()
                )
        );
    }

    public static ProfilePersistenceEntity toPersistenceFromDomain(
            Profile profile
    ) {
        ProfilePersistenceEntity entity =
                new ProfilePersistenceEntity();

        updatePersistenceFromDomain(profile, entity);

        return entity;
    }

    public static void updatePersistenceFromDomain(
            Profile profile,
            ProfilePersistenceEntity entity
    ) {
        Objects.requireNonNull(
                profile,
                "Profile cannot be null"
        );

        Objects.requireNonNull(
                entity,
                "Profile persistence entity cannot be null"
        );

        entity.setProfileId(profile.getProfileId());
        entity.setUserReferenceId(profile.getUserReferenceId());

        PersonName personName = profile.getPersonName();

        entity.setPersonName(
                new PersonNamePersistenceEmbeddable(
                        personName.givenNames(),
                        personName.paternalSurname(),
                        personName.maternalSurname()
                )
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/converters/ProfileIdConverter.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter(autoApply = false)
public class ProfileIdConverter
        implements AttributeConverter<ProfileId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(ProfileId attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public ProfileId convertToEntityAttribute(UUID dbData) {
        return dbData == null ? null : new ProfileId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/converters/UserReferenceIdConverter.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter(autoApply = false)
public class UserReferenceIdConverter
        implements AttributeConverter<UserReferenceId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(UserReferenceId attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public UserReferenceId convertToEntityAttribute(UUID dbData) {
        return dbData == null ? null : new UserReferenceId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/embeddables/PersonNamePersistenceEmbeddable.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class PersonNamePersistenceEmbeddable {

    @Column(name = "given_names", nullable = false)
    private String givenNames;

    @Column(name = "paternal_surname", nullable = false)
    private String paternalSurname;

    @Column(name = "maternal_surname", nullable = false)
    private String maternalSurname;

    public PersonNamePersistenceEmbeddable(
            String givenNames,
            String paternalSurname,
            String maternalSurname
    ) {
        this.givenNames = givenNames;
        this.paternalSurname = paternalSurname;
        this.maternalSurname = maternalSurname;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/entities/ProfilePersistenceEntity.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.entities;

import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.converters.ProfileIdConverter;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.converters.UserReferenceIdConverter;
import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.embeddables.PersonNamePersistenceEmbeddable;

import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters.TripIdPersistenceConverter;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
public class ProfilePersistenceEntity
        extends AuditableAbstractPersistenceEntity {

    @Convert(converter = ProfileIdConverter.class)
    @Column(
            name = "profile_id",
            nullable = false,
            unique = true,
            updatable = false
    )
    private ProfileId profileId;

    @Convert(converter = UserReferenceIdConverter.class)
    @Column(
            name = "user_reference_id",
            nullable = false,
            unique = true,
            updatable = false
    )
    private UserReferenceId userReferenceId;

    @Embedded
    private PersonNamePersistenceEmbeddable personName;
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/repositories/ProfilePersistenceRepository.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.entities.ProfilePersistenceEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfilePersistenceRepository extends JpaRepository<ProfilePersistenceEntity, Long> {

    Optional<ProfilePersistenceEntity> findByProfileId(ProfileId profileId);

    Optional<ProfilePersistenceEntity> findByUserReferenceId(UserReferenceId userReferenceId);

    boolean existsByProfileId(ProfileId profileId);

    boolean existsByUserReferenceId(UserReferenceId userReferenceId);
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/acl/ProfilesContextFacade.java
```java
package com.trakto.traktoroute.profiles.interfaces.acl;

import java.util.UUID;

public interface ProfilesContextFacade {

    boolean existsProfile(UUID profileId);
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/controllers/ProfileCommandController.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.controllers;

import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.trakto.traktoroute.profiles.application.services.ProfileCommandService;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.requests.ChangeProfileFullNameRequest;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.requests.CreateProfileRequest;
import com.trakto.traktoroute.profiles.interfaces.rest.transform.ChangeProfileFullNameCommandFromRequestAssembler;
import com.trakto.traktoroute.profiles.interfaces.rest.transform.CreateProfileCommandFromRequestAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/profiles")
@Tag(name = "Profile - Command",
        description = "Profile management")
public class ProfileCommandController {

    private final ProfileCommandService profileCommandService;

    public ProfileCommandController(
            ProfileCommandService profileCommandService
    ) {
        this.profileCommandService = profileCommandService;
    }

    @PostMapping
    @Operation(
            summary = "Create a profile",
            description = "Creates a profile associated with an IAM user"
    )
    public ResponseEntity<?> createProfile(
            @Valid @RequestBody CreateProfileRequest request
    ) {
        var command =
                CreateProfileCommandFromRequestAssembler.toCommand(request);

        var result = profileCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                profileId -> Map.of("profileId", profileId.value()),
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/{profileId}/full-name")
    @Operation(
            summary = "Change a profile full name",
            description = "Changes the given names and surnames of a profile"
    )
    public ResponseEntity<?> changeFullName(
            @PathVariable("profileId") UUID profileId,
            @Valid @RequestBody ChangeProfileFullNameRequest request
    ) {
        var command =
                ChangeProfileFullNameCommandFromRequestAssembler.toCommand(
                        profileId,
                        request
                );

        var result = profileCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/controllers/ProfileQueryController.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.controllers;

import com.trakto.traktoroute.profiles.application.queries.GetAllProfilesQuery;
import com.trakto.traktoroute.profiles.application.queries.GetProfileByIdQuery;
import com.trakto.traktoroute.profiles.application.queries.GetProfileByUserReferenceIdQuery;
import com.trakto.traktoroute.profiles.application.services.ProfileQueryService;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.responses.ProfileResponse;
import com.trakto.traktoroute.profiles.interfaces.rest.transform.ProfileResponseFromEntityAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/profiles")
@Tag(name = "Profile - Query",
        description = "Profile information queries")
public class ProfileQueryController {

    private final ProfileQueryService profileQueryService;

    public ProfileQueryController(
            ProfileQueryService profileQueryService
    ) {
        this.profileQueryService = profileQueryService;
    }

    @GetMapping("/{profileId}")
    @Operation(
            summary = "Get profile by ID",
            description = "Returns a profile using its unique identifier"
    )
    public ResponseEntity<ProfileResponse> getProfileById(
            @PathVariable("profileId") UUID profileId
    ) {
        var query = new GetProfileByIdQuery(
                new ProfileId(profileId)
        );

        var profile = profileQueryService.handle(query);

        var response =
                ProfileResponseFromEntityAssembler.toResourceFromEntity(
                        profile
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/users/{userReferenceId}")
    @Operation(
            summary = "Get profile by user ID",
            description = "Returns the profile associated with an IAM user"
    )
    public ResponseEntity<ProfileResponse> getProfileByUserReferenceId(
            @PathVariable("userReferenceId") UUID userReferenceId
    ) {
        var query = new GetProfileByUserReferenceIdQuery(
                new UserReferenceId(userReferenceId)
        );

        var profile = profileQueryService.handle(query);

        var response =
                ProfileResponseFromEntityAssembler.toResourceFromEntity(
                        profile
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(
            summary = "Get all profiles",
            description = "Returns all registered profiles"
    )
    public ResponseEntity<List<ProfileResponse>> getAllProfiles() {
        var query = new GetAllProfilesQuery();

        var profiles = profileQueryService.handle(query);

        var response = profiles.stream()
                .map(ProfileResponseFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            IllegalArgumentException exception
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message",
                        exception.getMessage()
                ));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/resources/requests/ChangeProfileFullNameRequest.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(name = "ChangeProfileFullNameRequest",
        description = "Request to change a profile full name")
public record ChangeProfileFullNameRequest(

        @NotBlank(message = "Given names are required")
        @Schema(description = "Person given names",
                example = "Alexander José Luis")
        String givenNames,

        @NotBlank(message = "Paternal surname is required")
        @Schema(description = "Person paternal surname",
                example = "Fernandez")
        String paternalSurname,

        @NotBlank(message = "Maternal surname is required")
        @Schema(description = "Person maternal surname",
                example = "García")
        String maternalSurname
) {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/resources/requests/CreateProfileRequest.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Schema(name = "CreateProfileRequest",
        description = "Request to create a profile")
public record CreateProfileRequest(

        @NotNull(message = "User reference ID is required")
        @Schema(description = "Associated IAM user unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID userReferenceId,

        @NotBlank(message = "Given names are required")
        @Schema(description = "Person given names",
                example = "Alexander José")
        String givenNames,

        @NotBlank(message = "Paternal surname is required")
        @Schema(description = "Person paternal surname",
                example = "Fernandez")
        String paternalSurname,

        @NotBlank(message = "Maternal surname is required")
        @Schema(description = "Person maternal surname",
                example = "García")
        String maternalSurname
) {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/resources/responses/ProfileResponse.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.resources.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(name = "ProfileResponse",
        description = "Profile information response")
public record ProfileResponse(

        @Schema(description = "Profile unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440000")
        UUID profileId,

        @Schema(description = "Associated IAM user unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID userReferenceId,

        @Schema(description = "Person given names",
                example = "Alexander José")
        String givenNames,

        @Schema(description = "Person paternal surname",
                example = "Fernandez")
        String paternalSurname,

        @Schema(description = "Person maternal surname",
                example = "García")
        String maternalSurname
) {
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/transform/ChangeProfileFullNameCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.transform;

import com.trakto.traktoroute.profiles.application.commands.ChangeProfileFullNameCommand;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.requests.ChangeProfileFullNameRequest;

import java.util.UUID;

public final class ChangeProfileFullNameCommandFromRequestAssembler {

    private ChangeProfileFullNameCommandFromRequestAssembler() {
    }

    public static ChangeProfileFullNameCommand toCommand(
            UUID profileId,
            ChangeProfileFullNameRequest request
    ) {
        return new ChangeProfileFullNameCommand(
                new ProfileId(profileId),
                new PersonName(
                        request.givenNames(),
                        request.paternalSurname(),
                        request.maternalSurname()
                )
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/transform/CreateProfileCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.transform;

import com.trakto.traktoroute.profiles.application.commands.CreateProfileCommand;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.requests.CreateProfileRequest;

public final class CreateProfileCommandFromRequestAssembler {

    private CreateProfileCommandFromRequestAssembler() {
    }

    public static CreateProfileCommand toCommand(
            CreateProfileRequest request
    ) {
        return new CreateProfileCommand(
                new UserReferenceId(request.userReferenceId()),
                new PersonName(
                        request.givenNames(),
                        request.paternalSurname(),
                        request.maternalSurname()
                )
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/interfaces/rest/transform/ProfileResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.profiles.interfaces.rest.transform;

import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.responses.ProfileResponse;

public final class ProfileResponseFromEntityAssembler {

    private ProfileResponseFromEntityAssembler() {
    }

    public static ProfileResponse toResourceFromEntity(
            Profile profile
    ) {
        var personName = profile.getPersonName();

        return new ProfileResponse(
                profile.getProfileId().value(),
                profile.getUserReferenceId().value(),
                personName.givenNames(),
                personName.paternalSurname(),
                personName.maternalSurname()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/application/acl/RoutesContextFacadeImpl.java
```java
package com.trakto.traktoroute.routes.application.acl;

import com.trakto.traktoroute.routes.application.queries.ComputeRouteQuery;
import com.trakto.traktoroute.routes.application.services.RouteQueryService;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.interfaces.acl.RouteSummary;
import com.trakto.traktoroute.routes.interfaces.acl.RoutesContextFacade;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class RoutesContextFacadeImpl implements RoutesContextFacade {

    private final RouteQueryService routeQueryService;

    public RoutesContextFacadeImpl(RouteQueryService routeQueryService) {
        this.routeQueryService = routeQueryService;
    }

    @Override
    public Result<RouteSummary, ApplicationError> computeRoute(
            double originLatitude,
            double originLongitude,
            double destinationLatitude,
            double destinationLongitude) {

        ComputeRouteQuery query;

        try {
            query = new ComputeRouteQuery(
                    new GeoPoint(originLatitude, originLongitude),
                    new GeoPoint(destinationLatitude, destinationLongitude)
            );
        } catch (IllegalArgumentException | NullPointerException e) {
            return Result.failure(ApplicationError
                    .validationError("Route", e.getMessage())
            );
        }

        return routeQueryService.handle(query)
                .map(route -> new RouteSummary(
                        route.distanceKm(),
                        route.durationMinutes(),
                        route.encodedPolyline(),
                        route.calculatedAt()
                ));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/application/queries/ComputeRouteQuery.java
```java
package com.trakto.traktoroute.routes.application.queries;

import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;

import java.util.Objects;

public record ComputeRouteQuery(
        GeoPoint origin,
        GeoPoint destination
) {

    public ComputeRouteQuery {
        Objects.requireNonNull(origin, "Origin is required");
        Objects.requireNonNull(destination, "Destination is required");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/application/services/RouteQueryService.java
```java
package com.trakto.traktoroute.routes.application.services;

import com.trakto.traktoroute.routes.application.queries.ComputeRouteQuery;
import com.trakto.traktoroute.routes.domain.exceptions.RoutingUnavailableException;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;

@Service
public class RouteQueryService {

    private final RoutingGateway routingGateway;

    public RouteQueryService(RoutingGateway routingGateway) {
        this.routingGateway = routingGateway;
    }

    public Result<RouteResult, ApplicationError> handle(ComputeRouteQuery query) {

        if (query.origin().equals(query.destination())) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Route",
                            "Origin and destination must be different"
                    )
            );
        }

        try {
            var routeOptional = routingGateway.computeRoute(
                    query.origin(),
                    query.destination()
            );


            return routeOptional.<Result<RouteResult, ApplicationError>>map(Result::success).orElseGet(() -> Result.failure(
                    ApplicationError.notFound(
                            "Route",
                            "no route between the given origin and destination"
                    )
            ));
            /*
            if (routeOptional.isEmpty()) {
                return Result.failure(
                        ApplicationError.notFound(
                                "Route",
                                "no route between the given origin and destination"
                        )
                );
            }
             */

        } catch (RoutingUnavailableException e) {
            return Result.failure(
                    ApplicationError.unexpected(
                            "Route calculation",
                            e.getMessage()
                    )
            );
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/domain/exceptions/RoutingUnavailableException.java
```java
package com.trakto.traktoroute.routes.domain.exceptions;

public class RoutingUnavailableException extends RuntimeException {
    public RoutingUnavailableException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/domain/model/valueobjects/GeoPoint.java
```java
package com.trakto.traktoroute.routes.domain.model.valueobjects;

public record GeoPoint(
        double latitude,
        double longitude
) {
    public GeoPoint {
        if (!Double.isFinite(latitude)
                || latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Invalid latitude");
        }

        if (!Double.isFinite(longitude)
                || longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Invalid longitude");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/domain/model/valueobjects/RouteResult.java
```java
package com.trakto.traktoroute.routes.domain.model.valueobjects;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

public record RouteResult(
        long distanceMeters,
        long durationSeconds,
        String encodedPolyline,
        Instant calculatedAt
) {
    public RouteResult {
        if (distanceMeters <= 0 || durationSeconds <= 0) {
            throw new IllegalArgumentException("Invalid route");
        }
        if (encodedPolyline == null || encodedPolyline.isBlank()) {
            throw new IllegalArgumentException("Route polyline cannot be null or blank");
        }
        if (calculatedAt == null) {
            throw new IllegalArgumentException("Calculated at cannot be null");
        }
    }

    public BigDecimal distanceKm() {
        return BigDecimal.valueOf(distanceMeters)
                .divide(BigDecimal.valueOf(1000), 2, RoundingMode.HALF_UP);
    }

    public int durationMinutes() {
        return (int) Math.ceil(durationSeconds / 60.0);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/domain/port/gateway/RoutingGateway.java
```java
package com.trakto.traktoroute.routes.domain.port.gateway;

import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;

import java.util.List;
import java.util.Optional;

public interface RoutingGateway {
    /** Optional.empty() = Google respondió pero no hay ruta.
     *  Lanza RoutingUnavailableException si el proveedor falla. */
    Optional<RouteResult> computeRoute(GeoPoint origin, GeoPoint destination);
}
```

## File: src/main/java/com/trakto/traktoroute/routes/infrastructure/google/adapters/GoogleRoutingGatewayAdapter.java
```java
package com.trakto.traktoroute.routes.infrastructure.google.adapters;

import com.google.api.gax.rpc.ApiException;
import com.google.maps.routing.v2.RoutesClient;
import com.trakto.traktoroute.routes.domain.exceptions.RoutingUnavailableException;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import com.trakto.traktoroute.routes.infrastructure.google.assembler.GoogleRouteAssembler;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
public class GoogleRoutingGatewayAdapter implements RoutingGateway {

    private final RoutesClient routesClient;

    public GoogleRoutingGatewayAdapter(RoutesClient routesClient) {
        this.routesClient = routesClient;
    }

    @Override
    public Optional<RouteResult> computeRoute(GeoPoint origin, GeoPoint destination) {
        var request = GoogleRouteAssembler.toGoogleFromDomain(origin, destination);

        try {
            var response = routesClient.computeRoutes(request);

            if (response.getRoutesCount() == 0) {
                return Optional.empty();
            }

            return Optional.of(
                    GoogleRouteAssembler.toDomainFromGoogle(
                            response.getRoutes(0),
                            Instant.now()
                    )
            );
        } catch (ApiException e) {
            throw new RoutingUnavailableException(
                    "Google Routes API call failed", e);
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/infrastructure/google/assembler/GoogleRouteAssembler.java
```java
package com.trakto.traktoroute.routes.infrastructure.google.assembler;

import com.google.maps.routing.v2.*;
import com.google.type.LatLng;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;

import java.time.Instant;

public final class GoogleRouteAssembler {

    private GoogleRouteAssembler() {}


    public static ComputeRoutesRequest toGoogleFromDomain(GeoPoint origin,
                                                          GeoPoint destination) {
        return ComputeRoutesRequest.newBuilder()
                .setOrigin(toWaypoint(origin))
                .setDestination(toWaypoint(destination))
                .setTravelMode(RouteTravelMode.DRIVE)
                .setRoutingPreference(RoutingPreference.TRAFFIC_AWARE)
                .setPolylineEncoding(PolylineEncoding.ENCODED_POLYLINE)
                .setUnits(Units.METRIC)
                .build();
    }
    // Google -> Domain
    public static RouteResult toDomainFromGoogle(Route route, Instant calculatedAt) {
        return new RouteResult(
                route.getDistanceMeters(),
                route.getDuration().getSeconds(),
                route.getPolyline().getEncodedPolyline(),
                calculatedAt
        );
    }

    private static Waypoint toWaypoint(GeoPoint point) {
        return Waypoint.newBuilder()
                .setLocation(Location.newBuilder()
                        .setLatLng(LatLng.newBuilder()
                                .setLatitude(point.latitude())
                                .setLongitude(point.longitude())))
                .build();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/infrastructure/google/config/GoogleMapsApiKey.java
```java
package com.trakto.traktoroute.routes.infrastructure.google.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GoogleMapsApiKey   {
    private final String value;

    GoogleMapsApiKey(@Value("${maps.api.key}")String value){
        if (value == null || value.isBlank()){
            throw new IllegalStateException("MAPS_API_KEY not set. Set env var MAPS_API_KEY before running.");
        }
        this.value = value;
    }
    public String value(){
        return value;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/infrastructure/google/config/GoogleMapsConfiguration.java
```java
package com.trakto.traktoroute.routes.infrastructure.google.config;

import com.google.api.gax.core.NoCredentialsProvider;
import com.google.api.gax.rpc.FixedHeaderProvider;
import com.google.maps.routing.v2.RoutesClient;
import com.google.maps.routing.v2.RoutesSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;

@Configuration
public class GoogleMapsConfiguration {

    private static final String ROUTES_FIELD_MASK =
            "routes.distanceMeters,routes.duration,routes.polyline.encodedPolyline";

    @Bean
    RoutesClient routesClient(GoogleMapsApiKey apiKey) throws IOException {
        RoutesSettings.Builder builder = RoutesSettings.newBuilder()
                .setHeaderProvider(FixedHeaderProvider.create(Map.of(
                        "x-goog-api-key", apiKey.value(),
                        "x-goog-fieldmask", ROUTES_FIELD_MASK)))
                .setCredentialsProvider(NoCredentialsProvider.create());

        builder.computeRoutesSettings()
                .setRetrySettings(builder.computeRoutesSettings().getRetrySettings().toBuilder()
                        .setInitialRpcTimeoutDuration(Duration.ofSeconds(2))
                        .setMaxRpcTimeoutDuration(Duration.ofSeconds(2))
                        .setTotalTimeoutDuration(Duration.ofSeconds(5))
                        .setMaxAttempts(2)
                        .build()
                );
        return RoutesClient.create(builder.build());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/acl/RoutesContextFacade.java
```java
package com.trakto.traktoroute.routes.interfaces.acl;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;

public interface RoutesContextFacade {

    Result<RouteSummary, ApplicationError> computeRoute(
            double originLatitude,
            double originLongitude,
            double destinationLatitude,
            double destinationLongitude
    );
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/acl/RouteSummary.java
```java
package com.trakto.traktoroute.routes.interfaces.acl;

import java.math.BigDecimal;
import java.time.Instant;

public record RouteSummary(
        BigDecimal distanceKm,
        int durationMinutes,
        String encodedPolyline,
        Instant calculatedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/rest/controllers/RouteQueryController.java
```java
package com.trakto.traktoroute.routes.interfaces.rest.controllers;

import com.trakto.traktoroute.routes.application.queries.ComputeRouteQuery;
import com.trakto.traktoroute.routes.application.services.RouteQueryService;
import com.trakto.traktoroute.routes.interfaces.rest.dto.requests.ComputeRouteRequest;
import com.trakto.traktoroute.routes.interfaces.rest.transform.ComputeRouteQueryFromRequestAssembler;
import com.trakto.traktoroute.routes.interfaces.rest.transform.RouteResponseFromResultAssembler;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/routes")
@Tag(name = "Route - Query",
        description = "Route calculation")
public class RouteQueryController {

    private final RouteQueryService routeQueryService;

    public RouteQueryController(RouteQueryService routeQueryService) {
        this.routeQueryService = routeQueryService;
    }

    @GetMapping
    @Operation(
            summary = "Compute a route",
            description = "Computes the driving route between an origin and a destination, "
                    + "including the encoded polyline to draw it"
    )
    public ResponseEntity<?> computeRoute(
            @Valid @ParameterObject ComputeRouteRequest request
    ) {
        ComputeRouteQuery query;

        try {
            query = ComputeRouteQueryFromRequestAssembler.toQuery(request);
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("Route", e.getMessage())
            );
        }

        var result = routeQueryService.handle(query);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                RouteResponseFromResultAssembler::toResponse,
                HttpStatus.OK
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/rest/dto/requests/ComputeRouteRequest.java
```java
package com.trakto.traktoroute.routes.interfaces.rest.dto.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

@Schema(name = "ComputeRouteRequest",
        description = "Request to compute a route between two points")
public record ComputeRouteRequest(

        @NotNull(message = "Origin latitude is required")
        @DecimalMin(value = "-90.0", message = "Origin latitude must be at least -90")
        @DecimalMax(value = "90.0", message = "Origin latitude must be at most 90")
        @Schema(description = "Origin latitude", example = "-12.043")
        Double originLatitude,

        @NotNull(message = "Origin longitude is required")
        @DecimalMin(value = "-180.0", message = "Origin longitude must be at least -180")
        @DecimalMax(value = "180.0", message = "Origin longitude must be at most 180")
        @Schema(description = "Origin longitude", example = "-76.971")
        Double originLongitude,

        @NotNull(message = "Destination latitude is required")
        @DecimalMin(value = "-90.0", message = "Destination latitude must be at least -90")
        @DecimalMax(value = "90.0", message = "Destination latitude must be at most 90")
        @Schema(description = "Destination latitude", example = "-12.121")
        Double destinationLatitude,

        @NotNull(message = "Destination longitude is required")
        @DecimalMin(value = "-180.0", message = "Destination longitude must be at least -180")
        @DecimalMax(value = "180.0", message = "Destination longitude must be at most 180")
        @Schema(description = "Destination longitude", example = "-77.029")
        Double destinationLongitude
) {
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/rest/dto/responses/RouteResponse.java
```java
package com.trakto.traktoroute.routes.interfaces.rest.dto.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;

@Schema(name = "RouteResponse",
        description = "Computed route between two points")
public record RouteResponse(

        @Schema(description = "Route distance in meters", example = "21500")
        long distanceMeters,

        @Schema(description = "Route distance in kilometers", example = "21.50")
        BigDecimal distanceKm,

        @Schema(description = "Estimated duration in seconds", example = "3300")
        long durationSeconds,

        @Schema(description = "Estimated duration in minutes", example = "55")
        int durationMinutes,

        @Schema(description = "Google encoded polyline to draw the route on a map",
                example = "o~fnKnzdvLiBsA...")
        String encodedPolyline,

        @Schema(description = "Date and time when the route was calculated",
                example = "2026-11-04T18:00:00Z")
        Instant calculatedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/rest/transform/ComputeRouteQueryFromRequestAssembler.java
```java
package com.trakto.traktoroute.routes.interfaces.rest.transform;

import com.trakto.traktoroute.routes.application.queries.ComputeRouteQuery;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.interfaces.rest.dto.requests.ComputeRouteRequest;

public final class ComputeRouteQueryFromRequestAssembler {

    private ComputeRouteQueryFromRequestAssembler() {
    }

    public static ComputeRouteQuery toQuery(ComputeRouteRequest request) {
        return new ComputeRouteQuery(
                new GeoPoint(
                        request.originLatitude(),
                        request.originLongitude()
                ),
                new GeoPoint(
                        request.destinationLatitude(),
                        request.destinationLongitude()
                )
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/routes/interfaces/rest/transform/RouteResponseFromResultAssembler.java
```java
package com.trakto.traktoroute.routes.interfaces.rest.transform;

import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.interfaces.rest.dto.responses.RouteResponse;

public final class RouteResponseFromResultAssembler {

    private RouteResponseFromResultAssembler() {
    }

    public static RouteResponse toResponse(RouteResult route) {
        return new RouteResponse(
                route.distanceMeters(),
                route.distanceKm(),
                route.durationSeconds(),
                route.durationMinutes(),
                route.encodedPolyline(),
                route.calculatedAt()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/acl/TrackingContextFacadeImpl.java
```java
package com.trakto.traktoroute.tracking.application.acl;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.tracking.application.commands.CreateTrackingCommand;
import com.trakto.traktoroute.tracking.application.commands.FinishTrackingCommand;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByTripIdQuery;
import com.trakto.traktoroute.tracking.application.services.TrackingCommandService;
import com.trakto.traktoroute.tracking.application.services.TrackingQueryService;
import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.interfaces.acl.TrackingContextFacade;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TrackingContextFacadeImpl implements TrackingContextFacade {

    private final TrackingCommandService trackingCommandService;
    private final TrackingQueryService trackingQueryService;

    public TrackingContextFacadeImpl(TrackingCommandService trackingCommandService,
                                     TrackingQueryService trackingQueryService
    ) {
        this.trackingCommandService = trackingCommandService;
        this.trackingQueryService = trackingQueryService;
    }

    @Override
    public Result<Void, ApplicationError> startTracking(UUID tripId) {

        var command = new CreateTrackingCommand(new TripReferenceId(tripId));

        return trackingCommandService.handle(command)
                .map(tracking -> (Void) null);
    }

    @Override
    public Result<Void, ApplicationError> finishTracking(UUID tripId) {

        Tracking tracking;

        try {
            var query = new GetTrackingByTripIdQuery(new TripReferenceId(tripId));

            tracking = trackingQueryService.handle(query);

        } catch (IllegalArgumentException e) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Tracking",
                            tripId.toString()
                    )
            );
        }

        var command = new FinishTrackingCommand(
                tracking.getTrackingId()
        );

        return trackingCommandService.handle(command)
                .map(savedTracking -> (Void) null);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/commands/ChangeStopReasonCommand.java
```java
package com.trakto.traktoroute.tracking.application.commands;

import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;

import java.util.Objects;

public record ChangeStopReasonCommand(
        TrackingId trackingId,
        StopId stopId,
        StopReason reason
) {

    public ChangeStopReasonCommand {
        Objects.requireNonNull(
                trackingId,
                "Tracking ID is required"
        );

        Objects.requireNonNull(
                stopId,
                "Stop ID is required"
        );

        Objects.requireNonNull(
                reason,
                "Stop reason is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/commands/CreateTrackingCommand.java
```java
package com.trakto.traktoroute.tracking.application.commands;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Objects;

public record CreateTrackingCommand(TripReferenceId tripReferenceId) {

    public CreateTrackingCommand {
        Objects.requireNonNull(tripReferenceId, "Trip reference ID is required");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/commands/FinishTrackingCommand.java
```java
package com.trakto.traktoroute.tracking.application.commands;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;

import java.util.Objects;

public record FinishTrackingCommand(
        TrackingId trackingId
) {

    public FinishTrackingCommand {
        Objects.requireNonNull(
                trackingId,
                "Tracking ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/commands/RegisterPositionCommand.java
```java
package com.trakto.traktoroute.tracking.application.commands;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;

import java.util.Objects;

public record RegisterPositionCommand(
        TrackingId trackingId,
        PositionReport positionReport
) {

    public RegisterPositionCommand {
        Objects.requireNonNull(
                trackingId,
                "Tracking ID is required"
        );

        Objects.requireNonNull(
                positionReport,
                "Position report is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/queries/GetLastPositionByTripIdQuery.java
```java
package com.trakto.traktoroute.tracking.application.queries;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Objects;

public record GetLastPositionByTripIdQuery(
        TripReferenceId tripReferenceId
) {

    public GetLastPositionByTripIdQuery {
        Objects.requireNonNull(
                tripReferenceId,
                "Trip reference ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/queries/GetStopByTripIdAndStopIdQuery.java
```java
package com.trakto.traktoroute.tracking.application.queries;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Objects;

public record GetStopByTripIdAndStopIdQuery(
        TripReferenceId tripReferenceId,
        StopId stopId
) {

    public GetStopByTripIdAndStopIdQuery {
        Objects.requireNonNull(
                tripReferenceId,
                "Trip reference ID is required"
        );

        Objects.requireNonNull(
                stopId,
                "Stop ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/queries/GetStopsByTripIdQuery.java
```java
package com.trakto.traktoroute.tracking.application.queries;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Objects;

public record GetStopsByTripIdQuery(
        TripReferenceId tripReferenceId
) {

    public GetStopsByTripIdQuery {
        Objects.requireNonNull(
                tripReferenceId,
                "Trip reference ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/queries/GetTrackingByIdQuery.java
```java
package com.trakto.traktoroute.tracking.application.queries;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;

import java.util.Objects;

public record GetTrackingByIdQuery(
        TrackingId trackingId
) {

    public GetTrackingByIdQuery {
        Objects.requireNonNull(
                trackingId,
                "Tracking ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/queries/GetTrackingByTripIdQuery.java
```java
package com.trakto.traktoroute.tracking.application.queries;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Objects;

public record GetTrackingByTripIdQuery(
        TripReferenceId tripReferenceId
) {

    public GetTrackingByTripIdQuery {
        Objects.requireNonNull(
                tripReferenceId,
                "Trip reference ID is required"
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/entities/TrackingStop.java
```java
package com.trakto.traktoroute.tracking.domain.model.entities;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import lombok.Getter;

import java.time.Instant;

@Getter
public class TrackingStop {

    private final StopId stopId;
    private final GeoLocation location;
    private final Instant startedAt;

    private Instant endedAt;
    private StopReason reason;

    // Crear una parada detectada automáticamente
    public TrackingStop(GeoLocation location, Instant startedAt) {
        this(
                StopId.generate(),
                location,
                startedAt,
                null,
                StopReason.UNKNOWN
        );
    }

    // Reconstruir una parada desde persistencia
    public TrackingStop(
            StopId stopId,
            GeoLocation location,
            Instant startedAt,
            Instant endedAt,
            StopReason reason
    ) {
        if (stopId == null) {
            throw new IllegalArgumentException("Stop ID is required");
        }

        if (location == null) {
            throw new IllegalArgumentException("Location is required");
        }

        if (startedAt == null) {
            throw new IllegalArgumentException("Start time is required");
        }

        if (reason == null) {
            throw new IllegalArgumentException("Stop reason is required");
        }

        if (endedAt != null && endedAt.isBefore(startedAt)) {
            throw new IllegalArgumentException(
                    "End time cannot be before start time"
            );
        }

        this.stopId = stopId;
        this.location = location;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.reason = reason;
    }

    public void finish(Instant endedAt) {
        if (!isOpen()) {
            throw new IllegalStateException("Stop is already finished");
        }

        if (endedAt == null) {
            throw new IllegalArgumentException("End time is required");
        }

        if (endedAt.isBefore(startedAt)) {
            throw new IllegalArgumentException(
                    "End time cannot be before start time");
        }

        this.endedAt = endedAt;
    }

    public void changeReason(StopReason reason) {
        if (reason == null) {
            throw new IllegalArgumentException("Stop reason is required");
        }

        this.reason = reason;
    }

    public boolean isOpen() {
        return endedAt == null;
    }



    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof TrackingStop other)) {
            return false;
        }

        return stopId.equals(other.stopId);
    }

    @Override
    public int hashCode() {
        return stopId.hashCode();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/enums/StopReason.java
```java
package com.trakto.traktoroute.tracking.domain.model.enums;

public enum StopReason {
    TRAFFIC,
    REST,
    LOADING,
    UNLOADING,
    BREAKDOWN,
    UNKNOWN
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/enums/TrackingStatus.java
```java
package com.trakto.traktoroute.tracking.domain.model.enums;

public enum TrackingStatus {
    ACTIVE,
    FINISHED
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/events/TrackingFinishedEvent.java
```java
package com.trakto.traktoroute.tracking.domain.model.events;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.time.Instant;

public record TrackingFinishedEvent(
        TrackingId trackingId,
        TripReferenceId tripReferenceId,
        Instant finishedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/events/TrackingStartedEvent.java
```java
package com.trakto.traktoroute.tracking.domain.model.events;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.time.Instant;

public record TrackingStartedEvent(
        TrackingId trackingId,
        TripReferenceId tripReferenceId,
        Instant startedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/events/TrackingStopDetectedEvent.java
```java
package com.trakto.traktoroute.tracking.domain.model.events;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.time.Instant;

public record TrackingStopDetectedEvent(
        TrackingId trackingId,
        TripReferenceId tripReferenceId,
        StopId stopId,
        GeoLocation location,
        Instant startedAt,
        Instant detectedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/events/TrackingStopFinishedEvent.java
```java
package com.trakto.traktoroute.tracking.domain.model.events;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.time.Instant;

public record TrackingStopFinishedEvent(
        TrackingId trackingId,
        TripReferenceId tripReferenceId,
        StopId stopId,
        Instant endedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/events/TrackingStopReasonChangedEvent.java
```java
package com.trakto.traktoroute.tracking.domain.model.events;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.time.Instant;

public record TrackingStopReasonChangedEvent(
        TrackingId trackingId,
        TripReferenceId tripReferenceId,
        StopId stopId,
        StopReason previousReason,
        StopReason newReason,
        Instant occurredAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/valueobjects/GeoLocation.java
```java
package com.trakto.traktoroute.tracking.domain.model.valueobjects;

public record GeoLocation(double latitude,
                          double longitude) {

    public GeoLocation {
        if (!Double.isFinite(latitude) || latitude < -90 || latitude > 90) {
            throw new IllegalArgumentException("Latitude must be between -90 and 90");
        }

        if (!Double.isFinite(longitude) || longitude < -180 || longitude > 180) {
            throw new IllegalArgumentException("Longitude must be between -180 and 180");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/valueobjects/PositionReport.java
```java
package com.trakto.traktoroute.tracking.domain.model.valueobjects;

import java.time.Instant;

public record PositionReport(GeoLocation location,
                             Instant recordedAt) {

    public PositionReport {
        if (location == null) {
            throw new IllegalArgumentException("Location is required");
        }

        if (recordedAt == null) {
            throw new IllegalArgumentException("Recorded time is required");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/valueobjects/StopId.java
```java
package com.trakto.traktoroute.tracking.domain.model.valueobjects;

import java.util.UUID;

public record StopId(UUID value) {

    public StopId {
        if (value == null) {
            throw new IllegalArgumentException("Stop ID is required");
        }
    }

    public static StopId generate() {
        return new StopId(UUID.randomUUID());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/valueobjects/TrackingId.java
```java
package com.trakto.traktoroute.tracking.domain.model.valueobjects;

import java.util.UUID;

public record TrackingId(UUID value) {

    public TrackingId {
        if (value == null) {
            throw new IllegalArgumentException("Tracking ID is required");
        }
    }

    public static TrackingId generate() {
        return new TrackingId(UUID.randomUUID());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/valueobjects/TripReferenceId.java
```java
package com.trakto.traktoroute.tracking.domain.model.valueobjects;

import java.util.UUID;

public record TripReferenceId(UUID value) {

    public TripReferenceId {
        if (value == null) {
            throw new IllegalArgumentException("Trip reference ID is required");
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/assemblers/TrackingPersistenceAssembler.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.assemblers;

import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.entities.TrackingStop;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.GeoLocationPersistenceEmbeddable;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.PositionReportPersistenceEmbeddable;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities.TrackingPersistenceEntity;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities.TrackingStopPersistenceEntity;

import java.util.HashMap;
import java.util.Map;

public final class TrackingPersistenceAssembler {

    private TrackingPersistenceAssembler() {
    }

    public static Tracking toDomainFromPersistence(
            TrackingPersistenceEntity entity
    ) {
        PositionReport lastPositionReport = null;

        if (entity.getLastPositionReport() != null) {
            var report = entity.getLastPositionReport();

            lastPositionReport = new PositionReport(
                    new GeoLocation(
                            report.getLocation().getLatitude(),
                            report.getLocation().getLongitude()
                    ),
                    report.getRecordedAt()
            );
        }

        GeoLocation stationaryLocation = null;

        if (entity.getStationaryLocation() != null) {
            var location = entity.getStationaryLocation();

            stationaryLocation = new GeoLocation(
                    location.getLatitude(),
                    location.getLongitude()
            );
        }

        var stops = entity.getStops()
                .stream()
                .map(TrackingStopPersistenceAssembler::toDomainFromPersistence)
                .toList();

        return Tracking.reconstitute(
                entity.getTrackingId(),
                entity.getTripReferenceId(),
                entity.getStatus(),
                lastPositionReport,
                stationaryLocation,
                entity.getStationarySince(),
                stops
        );
    }

    public static TrackingPersistenceEntity toPersistenceFromDomain(
            Tracking tracking
    ) {
        var entity = new TrackingPersistenceEntity(
                tracking.getTrackingId(),
                tracking.getTripReferenceId(),
                tracking.getStatus()
        );

        updatePersistenceFromDomain(tracking, entity);

        return entity;
    }

    public static void updatePersistenceFromDomain(
            Tracking tracking,
            TrackingPersistenceEntity entity
    ) {
        entity.setStatus(tracking.getStatus());

        PositionReport lastPositionReport = tracking.getLastPositionReport();

        entity.setLastPositionReport(
                lastPositionReport == null
                        ? null
                        : new PositionReportPersistenceEmbeddable(
                        new GeoLocationPersistenceEmbeddable(
                                lastPositionReport.location().latitude(),
                                lastPositionReport.location().longitude()
                        ),
                        lastPositionReport.recordedAt()
                )
        );

        GeoLocation stationaryLocation = tracking.getStationaryLocation();

        entity.setStationaryLocation(
                stationaryLocation == null
                        ? null
                        : new GeoLocationPersistenceEmbeddable(
                        stationaryLocation.latitude(),
                        stationaryLocation.longitude()
                )
        );

        entity.setStationarySince(tracking.getStationarySince());

        Map<StopId, TrackingStopPersistenceEntity> existingStops =
                new HashMap<>();

        for (TrackingStopPersistenceEntity stopEntity : entity.getStops()) {
            existingStops.put(stopEntity.getStopId(), stopEntity);
        }

        for (TrackingStop stop : tracking.getStops()) {
            TrackingStopPersistenceEntity existingStop =
                    existingStops.get(stop.getStopId());

            if (existingStop == null) {
                TrackingStopPersistenceEntity newStop =
                        TrackingStopPersistenceAssembler
                                .toPersistenceFromDomain(stop);

                entity.addStop(newStop);
                existingStops.put(stop.getStopId(), newStop);
            } else {
                TrackingStopPersistenceAssembler
                        .updatePersistenceFromDomain(stop, existingStop);
            }
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/assemblers/TrackingStopPersistenceAssembler.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.assemblers;

import com.trakto.traktoroute.tracking.domain.model.entities.TrackingStop;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.GeoLocationPersistenceEmbeddable;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities.TrackingStopPersistenceEntity;

public final class TrackingStopPersistenceAssembler {

    private TrackingStopPersistenceAssembler() {
    }

    public static TrackingStop toDomainFromPersistence(
            TrackingStopPersistenceEntity entity
    ) {
        return new TrackingStop(
                entity.getStopId(),
                new GeoLocation(
                        entity.getLocation().getLatitude(),
                        entity.getLocation().getLongitude()
                ),
                entity.getStartedAt(),
                entity.getEndedAt(),
                entity.getReason()
        );
    }

    public static TrackingStopPersistenceEntity toPersistenceFromDomain(
            TrackingStop stop
    ) {
        return new TrackingStopPersistenceEntity(
                stop.getStopId(),
                new GeoLocationPersistenceEmbeddable(
                        stop.getLocation().latitude(),
                        stop.getLocation().longitude()
                ),
                stop.getStartedAt(),
                stop.getEndedAt(),
                stop.getReason()
        );
    }

    public static void updatePersistenceFromDomain(
            TrackingStop stop,
            TrackingStopPersistenceEntity entity
    ) {
        entity.setLocation(
                new GeoLocationPersistenceEmbeddable(
                        stop.getLocation().latitude(),
                        stop.getLocation().longitude()
                )
        );

        entity.setStartedAt(stop.getStartedAt());
        entity.setEndedAt(stop.getEndedAt());
        entity.setReason(stop.getReason());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/converters/StopIdConverter.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class StopIdConverter implements AttributeConverter<StopId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(StopId attribute) {
        return attribute == null
                ? null
                : attribute.value();
    }

    @Override
    public StopId convertToEntityAttribute(UUID dbData) {
        return dbData == null
                ? null
                : new StopId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/converters/StopReasonConverter.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class StopReasonConverter
        implements AttributeConverter<StopReason, String> {

    @Override
    public String convertToDatabaseColumn(StopReason attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public StopReason convertToEntityAttribute(String dbData) {
        return dbData == null ? null : StopReason.valueOf(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/converters/TrackingIdConverter.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class TrackingIdConverter implements AttributeConverter<TrackingId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(TrackingId attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public TrackingId convertToEntityAttribute(UUID dbData) {
        return dbData == null ? null : new TrackingId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/converters/TrackingStatusConverter.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.tracking.domain.model.enums.TrackingStatus;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class TrackingStatusConverter
        implements AttributeConverter<TrackingStatus, String> {

    @Override
    public String convertToDatabaseColumn(TrackingStatus attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public TrackingStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : TrackingStatus.valueOf(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/converters/TripReferenceIdConverter.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class TripReferenceIdConverter
        implements AttributeConverter<TripReferenceId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(TripReferenceId attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public TripReferenceId convertToEntityAttribute(UUID dbData) {
        return dbData == null ? null : new TripReferenceId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/embeddables/GeoLocationPersistenceEmbeddable.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeoLocationPersistenceEmbeddable {

    @Column(name = "latitude")
    private Double latitude;

    @Column(name = "longitude")
    private Double longitude;
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/embeddables/PositionReportPersistenceEmbeddable.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PositionReportPersistenceEmbeddable {

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "latitude",
                    column = @Column(name = "position_latitude")
            ),
            @AttributeOverride(
                    name = "longitude",
                    column = @Column(name = "position_longitude")
            )
    })
    private GeoLocationPersistenceEmbeddable location;

    @Column(name = "position_recorded_at")
    private Instant recordedAt;
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/entities/TrackingPersistenceEntity.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities;

import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.enums.TrackingStatus;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters.TrackingIdConverter;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters.TripReferenceIdConverter;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.GeoLocationPersistenceEmbeddable;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.PositionReportPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trip_trackings")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TrackingPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = TrackingIdConverter.class)
    @Column(name = "tracking_id", nullable = false, updatable = false,unique = true)
    private TrackingId trackingId;

    @Convert(converter = TripReferenceIdConverter.class)
    @Column(name = "trip_reference_id", nullable = false, updatable = false,unique = true)
    private TripReferenceId tripReferenceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private TrackingStatus status;

    @Embedded
    private PositionReportPersistenceEmbeddable lastPositionReport;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "latitude",
                    column = @Column(name = "stationary_latitude")
            ),
            @AttributeOverride(
                    name = "longitude",
                    column = @Column(name = "stationary_longitude")
            )
    })
    private GeoLocationPersistenceEmbeddable stationaryLocation;

    @Column(name = "stationary_since")
    private Instant stationarySince;

    @OneToMany(mappedBy = "tracking",
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            },
            fetch = FetchType.LAZY)
    @OrderBy("startedAt ASC")
    private List<TrackingStopPersistenceEntity> stops = new ArrayList<>();

    public TrackingPersistenceEntity(
            TrackingId trackingId,
            TripReferenceId tripReferenceId,
            TrackingStatus status
    ) {
        this.trackingId = trackingId;
        this.tripReferenceId = tripReferenceId;
        this.status = status;
    }

    public void addStop(TrackingStopPersistenceEntity stop) {
        stops.add(stop);
        stop.setTracking(this);
    }

    public void removeStop(TrackingStopPersistenceEntity stop) {
        if (stops.remove(stop)) {
            stop.setTracking(null);
        }
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/entities/TrackingStopPersistenceEntity.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities;

import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters.StopIdConverter;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.converters.StopReasonConverter;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.embeddables.GeoLocationPersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "tracking_stops")
@Setter
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TrackingStopPersistenceEntity
        extends AuditableAbstractPersistenceEntity {

    @Convert(converter = StopIdConverter.class)
    @Column(name = "stop_id", nullable = false, updatable = false,unique = true)
    private StopId stopId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "latitude",
                    column = @Column(
                            name = "stop_latitude",
                            nullable = false
                    )
            ),
            @AttributeOverride(
                    name = "longitude",
                    column = @Column(
                            name = "stop_longitude",
                            nullable = false
                    )
            )
    })
    private GeoLocationPersistenceEmbeddable location;

    @Column(name = "started_at", nullable = false)
    private Instant startedAt;


    @Column(name = "ended_at")
    private Instant endedAt;

    @Convert(converter = StopReasonConverter.class)
    @Column(name = "reason", nullable = false, length = 20)
    private StopReason reason;

    @ManyToOne(fetch = FetchType.LAZY,
                optional = false)
    @JoinColumn(name = "trip_tracking_id",
            nullable = false,
            updatable = false)
    private TrackingPersistenceEntity tracking;

    public TrackingStopPersistenceEntity(
            StopId stopId,
            GeoLocationPersistenceEmbeddable location,
            Instant startedAt,
            Instant endedAt,
            StopReason reason
    ) {
        this.stopId = stopId;
        this.location = location;
        this.startedAt = startedAt;
        this.endedAt = endedAt;
        this.reason = reason;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/repositories/TrackingJpaRepository.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities.TrackingPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrackingJpaRepository
        extends JpaRepository<TrackingPersistenceEntity, Long> {

    Optional<TrackingPersistenceEntity> findByTrackingId(
            TrackingId trackingId
    );

    Optional<TrackingPersistenceEntity> findByTripReferenceId(
            TripReferenceId tripReferenceId
    );

    boolean existsByTripReferenceId(
            TripReferenceId tripReferenceId
    );
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/acl/TrackingContextFacade.java
```java
package com.trakto.traktoroute.tracking.interfaces.acl;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;

import java.util.UUID;

public interface TrackingContextFacade {

    Result<Void, ApplicationError> startTracking(UUID tripId);

    Result<Void, ApplicationError> finishTracking(UUID tripId);
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/controllers/TrackingCommandController.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.controllers;

import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.trakto.traktoroute.tracking.application.commands.FinishTrackingCommand;
import com.trakto.traktoroute.tracking.application.services.TrackingCommandService;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.ChangeStopReasonRequest;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.CreateTrackingRequest;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.RegisterPositionRequest;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.ChangeStopReasonCommandFromRequestAssembler;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.CreateTrackingCommandFromRequestAssembler;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.RegisterPositionCommandFromRequestAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trackings")
@Tag(name = "Tracking - Command",
        description = "Tracking management")
public class TrackingCommandController {

    private final TrackingCommandService trackingCommandService;

    public TrackingCommandController(
            TrackingCommandService trackingCommandService
    ) {
        this.trackingCommandService = trackingCommandService;
    }

    @PostMapping
    @Operation(
            summary = "Create tracking",
            description = "Creates tracking for a trip"
    )
    public ResponseEntity<?> createTracking(
            @Valid @RequestBody CreateTrackingRequest request
    ) {
        var command =
                CreateTrackingCommandFromRequestAssembler.toCommand(request);

        var result = trackingCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                tracking -> Map.of(
                        "trackingId",
                        tracking.getTrackingId().value()
                ),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/{trackingId}/positions")
    @Operation(
            summary = "Register a GPS position",
            description = "Registers a position and evaluates automatic stops"
    )
    public ResponseEntity<?> registerPosition(
            @PathVariable("trackingId") UUID trackingId,
            @Valid @RequestBody RegisterPositionRequest request
    ) {
        var command =
                RegisterPositionCommandFromRequestAssembler.toCommand(
                        trackingId,
                        request
                );

        var result = trackingCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }

    @PatchMapping("/{trackingId}/stops/{stopId}/reason")
    @Operation(
            summary = "Change a stop reason",
            description = "Changes the reason of a stop belonging to the tracking"
    )
    public ResponseEntity<?> changeStopReason(
            @PathVariable("trackingId") UUID trackingId,
            @PathVariable("stopId") UUID stopId,
            @Valid @RequestBody ChangeStopReasonRequest request
    ) {
        var command =
                ChangeStopReasonCommandFromRequestAssembler.toCommand(
                        trackingId,
                        stopId,
                        request
                );

        var result = trackingCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }

    @PatchMapping("/{trackingId}/finish")
    @Operation(
            summary = "Finish tracking",
            description = "Finishes tracking and closes any open stop"
    )
    public ResponseEntity<?> finishTracking(
            @PathVariable("trackingId") UUID trackingId
    ) {
        var command = new FinishTrackingCommand(
                new TrackingId(trackingId)
        );

        var result = trackingCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/controllers/TrackingQueryController.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.controllers;

import com.trakto.traktoroute.tracking.application.queries.GetLastPositionByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopByTripIdAndStopIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopsByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByTripIdQuery;
import com.trakto.traktoroute.tracking.application.services.TrackingQueryService;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.responses.TrackingResponse;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.responses.TrackingStopResponse;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.TrackingResponseFromEntityAssembler;
import com.trakto.traktoroute.tracking.interfaces.rest.transform.TrackingStopResponseFromEntityAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trackings")
@Tag(name = "Tracking - Query",
        description = "Tracking information queries")
public class TrackingQueryController {

    private final TrackingQueryService trackingQueryService;

    public TrackingQueryController(
            TrackingQueryService trackingQueryService
    ) {
        this.trackingQueryService = trackingQueryService;
    }

    @GetMapping("/{trackingId}")
    @Operation(
            summary = "Get tracking by ID",
            description = "Returns tracking information using its unique identifier"
    )
    public ResponseEntity<TrackingResponse> getTrackingById(
            @PathVariable("trackingId") UUID trackingId
    ) {
        var query = new GetTrackingByIdQuery(
                new TrackingId(trackingId)
        );

        var tracking = trackingQueryService.handle(query);

        var response =
                TrackingResponseFromEntityAssembler.toResourceFromEntity(
                        tracking
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/trips/{tripId}")
    @Operation(
            summary = "Get tracking by trip ID",
            description = "Returns the tracking associated with a trip"
    )
    public ResponseEntity<TrackingResponse> getTrackingByTripId(
            @PathVariable("tripId") UUID tripId
    ) {
        var query = new GetTrackingByTripIdQuery(
                new TripReferenceId(tripId)
        );

        var tracking = trackingQueryService.handle(query);

        var response =
                TrackingResponseFromEntityAssembler.toResourceFromEntity(
                        tracking
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/trips/{tripId}/last-position")
    @Operation(
            summary = "Get the last GPS position of a trip",
            description = "Returns 204 when tracking exists but has no GPS reports"
    )
    public ResponseEntity<PositionReport> getLastPositionByTripId(
            @PathVariable("tripId") UUID tripId
    ) {
        var query = new GetLastPositionByTripIdQuery(
                new TripReferenceId(tripId)
        );

        var positionOptional = trackingQueryService.handle(query);

        if (positionOptional.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(positionOptional.get());
    }

    @GetMapping("/trips/{tripId}/stops")
    @Operation(
            summary = "Get stops by trip ID",
            description = "Returns the automatically detected stops of a trip"
    )
    public ResponseEntity<List<TrackingStopResponse>> getStopsByTripId(
            @PathVariable("tripId") UUID tripId
    ) {
        var query = new GetStopsByTripIdQuery(
                new TripReferenceId(tripId)
        );

        var stops = trackingQueryService.handle(query);

        var response = stops.stream()
                .map(TrackingStopResponseFromEntityAssembler::toResourceFromEntity)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/trips/{tripId}/stops/{stopId}")
    @Operation(
            summary = "Get a stop by trip ID and stop ID",
            description = "Returns a specific stop belonging to the trip"
    )
    public ResponseEntity<TrackingStopResponse> getStopByTripIdAndStopId(
            @PathVariable("tripId") UUID tripId,
            @PathVariable("stopId") UUID stopId
    ) {
        var query = new GetStopByTripIdAndStopIdQuery(
                new TripReferenceId(tripId),
                new StopId(stopId)
        );

        var stop = trackingQueryService.handle(query);

        var response =
                TrackingStopResponseFromEntityAssembler.toResourceFromEntity(
                        stop
                );

        return ResponseEntity.ok(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleNotFound(
            IllegalArgumentException exception
    ) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "message",
                        exception.getMessage()
                ));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/resources/requests/ChangeStopReasonRequest.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;

@Schema(name = "ChangeStopReasonRequest",
        description = "Request to change a stop reason")
public record ChangeStopReasonRequest(

        @NotNull(message = "Stop reason is required")
        @Schema(description = "New stop reason",
                example = "REST")
        StopReason reason
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/resources/requests/CreateTrackingRequest.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Schema(name = "CreateTrackingRequest",
        description = "Request to create tracking for a trip")
public record CreateTrackingRequest(

        @NotNull(message = "Trip reference ID is required")
        @Schema(description = "Associated trip unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID tripReferenceId
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/resources/requests/RegisterPositionRequest.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Schema(name = "RegisterPositionRequest",
        description = "Request to register a GPS position")
public record RegisterPositionRequest(

        @NotNull(message = "Latitude is required")
        @DecimalMin(value = "-90.0",
                message = "Latitude must be at least -90")
        @DecimalMax(value = "90.0",
                message = "Latitude must be at most 90")
        @Schema(description = "Reported latitude",
                example = "-12.043")
        Double latitude,

        @NotNull(message = "Longitude is required")
        @DecimalMin(value = "-180.0",
                message = "Longitude must be at least -180")
        @DecimalMax(value = "180.0",
                message = "Longitude must be at most 180")
        @Schema(description = "Reported longitude",
                example = "-76.971")
        Double longitude,

        @NotNull(message = "Position report time is required")
        @Schema(description = "Date and time when the GPS position was recorded",
                example = "2026-10-03T14:20:00Z")
        Instant recordedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/resources/responses/TrackingResponse.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.resources.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(name = "TrackingResponse",
        description = "Tracking information response")
public record TrackingResponse(

        @Schema(description = "Tracking unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440000")
        UUID trackingId,

        @Schema(description = "Associated trip unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID tripReferenceId,

        @Schema(description = "Current tracking status",
                example = "ACTIVE")
        String status,

        @Schema(description = "Last reported latitude",
                example = "-12.043",
                nullable = true)
        Double lastLatitude,

        @Schema(description = "Last reported longitude",
                example = "-76.971",
                nullable = true)
        Double lastLongitude,

        @Schema(description = "Date and time of the last GPS report",
                example = "2026-10-03T14:00:00Z",
                nullable = true)
        Instant lastPositionRecordedAt,

        @Schema(description = "Stationary period reference latitude",
                example = "-12.043",
                nullable = true)
        Double stationaryLatitude,

        @Schema(description = "Stationary period reference longitude",
                example = "-76.971",
                nullable = true)
        Double stationaryLongitude,

        @Schema(description = "Date and time when the stationary period began",
                example = "2026-10-03T13:50:00Z",
                nullable = true)
        Instant stationarySince,

        @Schema(description = "Automatically detected stops")
        List<TrackingStopResponse> stops
) {

    public TrackingResponse {
        stops = List.copyOf(stops);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/resources/responses/TrackingStopResponse.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.resources.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "TrackingStopResponse",
        description = "Tracking stop information response")
public record TrackingStopResponse(

        @Schema(description = "Stop unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440002")
        UUID stopId,

        @Schema(description = "Stop latitude",
                example = "-12.043")
        double latitude,

        @Schema(description = "Stop longitude",
                example = "-76.971")
        double longitude,

        @Schema(description = "Date and time when the stop began",
                example = "2026-10-03T13:50:00Z")
        Instant startedAt,

        @Schema(description = "Date and time when the stop ended",
                example = "2026-10-03T14:05:00Z",
                nullable = true)
        Instant endedAt,

        @Schema(description = "Stop reason",
                example = "REST")
        String reason
) {
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/transform/ChangeStopReasonCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.transform;

import com.trakto.traktoroute.tracking.application.commands.ChangeStopReasonCommand;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.StopId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.ChangeStopReasonRequest;

import java.util.UUID;

public final class ChangeStopReasonCommandFromRequestAssembler {

    private ChangeStopReasonCommandFromRequestAssembler() {
    }

    public static ChangeStopReasonCommand toCommand(
            UUID trackingId,
            UUID stopId,
            ChangeStopReasonRequest request
    ) {
        return new ChangeStopReasonCommand(
                new TrackingId(trackingId),
                new StopId(stopId),
                request.reason()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/transform/CreateTrackingCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.transform;

import com.trakto.traktoroute.tracking.application.commands.CreateTrackingCommand;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.CreateTrackingRequest;

public final class CreateTrackingCommandFromRequestAssembler {

    private CreateTrackingCommandFromRequestAssembler() {
    }

    public static CreateTrackingCommand toCommand(
            CreateTrackingRequest request
    ) {
        return new CreateTrackingCommand(
                new TripReferenceId(request.tripReferenceId())
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/transform/RegisterPositionCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.transform;

import com.trakto.traktoroute.tracking.application.commands.RegisterPositionCommand;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.requests.RegisterPositionRequest;

import java.util.UUID;

public final class RegisterPositionCommandFromRequestAssembler {

    private RegisterPositionCommandFromRequestAssembler() {
    }

    public static RegisterPositionCommand toCommand(
            UUID trackingId,
            RegisterPositionRequest request
    ) {
        GeoLocation location = new GeoLocation(
                request.latitude(),
                request.longitude()
        );

        PositionReport positionReport = new PositionReport(
                location,
                request.recordedAt()
        );

        return new RegisterPositionCommand(
                new TrackingId(trackingId),
                positionReport
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/transform/TrackingResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.transform;

import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.responses.TrackingResponse;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.responses.TrackingStopResponse;

import java.util.List;

public final class TrackingResponseFromEntityAssembler {

    private TrackingResponseFromEntityAssembler() {
    }

    public static TrackingResponse toResourceFromEntity(
            Tracking tracking
    ) {
        PositionReport lastPositionReport =
                tracking.getLastPositionReport();

        GeoLocation stationaryLocation =
                tracking.getStationaryLocation();

        List<TrackingStopResponse> stops = tracking.getStops().stream()
                .map(TrackingStopResponseFromEntityAssembler::toResourceFromEntity)
                .toList();

        return new TrackingResponse(
                tracking.getTrackingId().value(),
                tracking.getTripReferenceId().value(),
                tracking.getStatus().name(),

                lastPositionReport != null
                        ? lastPositionReport.location().latitude()
                        : null,

                lastPositionReport != null
                        ? lastPositionReport.location().longitude()
                        : null,

                lastPositionReport != null
                        ? lastPositionReport.recordedAt()
                        : null,

                stationaryLocation != null
                        ? stationaryLocation.latitude()
                        : null,

                stationaryLocation != null
                        ? stationaryLocation.longitude()
                        : null,

                tracking.getStationarySince(),
                stops
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/interfaces/rest/transform/TrackingStopResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.tracking.interfaces.rest.transform;

import com.trakto.traktoroute.tracking.domain.model.entities.TrackingStop;
import com.trakto.traktoroute.tracking.interfaces.rest.resources.responses.TrackingStopResponse;

public final class TrackingStopResponseFromEntityAssembler {

    private TrackingStopResponseFromEntityAssembler() {
    }

    public static TrackingStopResponse toResourceFromEntity(
            TrackingStop stop
    ) {
        return new TrackingStopResponse(
                stop.getStopId().value(),
                stop.getLocation().latitude(),
                stop.getLocation().longitude(),
                stop.getStartedAt(),
                stop.getEndedAt(),
                stop.getReason().name()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/fleet/FleetAvailabilityPort.java
```java
package com.trakto.traktoroute.trip.application.acl.fleet;

import java.util.UUID;

public interface FleetAvailabilityPort {

    boolean canAssignDriver(UUID driverId);

    boolean canAssignVehicle(UUID vehicleId);
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/fleet/FleetContextAdapter.java
```java
package com.trakto.traktoroute.trip.application.acl.fleet;

import com.trakto.traktoroute.fleet.interfaces.acl.FleetContextFacade;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FleetContextAdapter implements FleetAvailabilityPort {

    private final FleetContextFacade fleetContextFacade;

    public FleetContextAdapter(
            FleetContextFacade fleetContextFacade
    ) {
        this.fleetContextFacade = fleetContextFacade;
    }

    @Override
    public boolean canAssignDriver(UUID driverId) {
        return fleetContextFacade.isDriverActive(driverId);
    }

    @Override
    public boolean canAssignVehicle(UUID vehicleId) {
        return fleetContextFacade.isVehicleActive(vehicleId);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/routes/RoutePlanningPort.java
```java
package com.trakto.traktoroute.trip.application.acl.routes;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripLocation;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripRoutePlan;

public interface RoutePlanningPort {

    Result<TripRoutePlan, ApplicationError> planRoute(
            TripLocation origin,
            TripLocation destination
    );
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/routes/RoutesContextAdapter.java
```java
package com.trakto.traktoroute.trip.application.acl.routes;

import com.trakto.traktoroute.routes.interfaces.acl.RoutesContextFacade;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripLocation;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripRoutePlan;
import org.springframework.stereotype.Service;

@Service
public class RoutesContextAdapter implements RoutePlanningPort {

    private final RoutesContextFacade routesContextFacade;

    public RoutesContextAdapter(RoutesContextFacade routesContextFacade) {
        this.routesContextFacade = routesContextFacade;
    }

    @Override
    public Result<TripRoutePlan, ApplicationError> planRoute(
            TripLocation origin,
            TripLocation destination
    ) {
        return routesContextFacade.computeRoute(
                        origin.latitude().doubleValue(),
                        origin.longitude().doubleValue(),
                        destination.latitude().doubleValue(),
                        destination.longitude().doubleValue()
                )
                .map(summary -> new TripRoutePlan(
                        summary.distanceKm(),
                        summary.durationMinutes(),
                        summary.encodedPolyline(),
                        summary.calculatedAt()
                ));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/tracking/TrackingContextAdapter.java
```java
package com.trakto.traktoroute.trip.application.acl.tracking;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.tracking.interfaces.acl.TrackingContextFacade;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class TrackingContextAdapter implements TrackingManagementPort {

    private final TrackingContextFacade trackingContextFacade;

    public TrackingContextAdapter(TrackingContextFacade trackingContextFacade) {
        this.trackingContextFacade = trackingContextFacade;
    }

    @Override
    public Result<Void, ApplicationError> startTracking(UUID tripId) {
        return trackingContextFacade.startTracking(tripId);
    }

    @Override
    public Result<Void, ApplicationError> finishTracking(UUID tripId) {
        return trackingContextFacade.finishTracking(tripId);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/acl/tracking/TrackingManagementPort.java
```java
package com.trakto.traktoroute.trip.application.acl.tracking;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;

import java.util.UUID;

public interface TrackingManagementPort {

    Result<Void, ApplicationError> startTracking(UUID tripId);

    Result<Void, ApplicationError> finishTracking(UUID tripId);
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/commands/CancelTripCommand.java
```java
package com.trakto.traktoroute.trip.application.commands;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;

import java.time.Instant;

public record CancelTripCommand(
        TripId tripId,
        Instant cancelledAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/commands/CompleteTripCommand.java
```java
package com.trakto.traktoroute.trip.application.commands;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;

import java.time.Instant;

public record CompleteTripCommand(
        TripId tripId,
        Instant completedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/commands/StartTripCommand.java
```java
package com.trakto.traktoroute.trip.application.commands;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;

import java.time.Instant;

public record StartTripCommand(
        TripId tripId,
        Instant startedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/queries/GetAllTripsQuery.java
```java
package com.trakto.traktoroute.trip.application.queries;

public record GetAllTripsQuery() {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/queries/GetTripByIdQuery.java
```java
package com.trakto.traktoroute.trip.application.queries;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;

public record GetTripByIdQuery(TripId tripId) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/queries/GetTripsByStatusQuery.java
```java
package com.trakto.traktoroute.trip.application.queries;

import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;

public record GetTripsByStatusQuery(TripStatus status) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/enums/TripStatus.java
```java
package com.trakto.traktoroute.trip.domain.model.enums;

public enum TripStatus {
    SCHEDULED,
    IN_PROGRESS,
    COMPLETED,
    CANCELLED
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/DriverId.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;


import java.util.UUID;

public record DriverId(UUID value){

    public DriverId {
        if (value == null)
            throw new IllegalArgumentException("TripId cannot be null");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/VehicleId.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;


import java.util.UUID;

public record VehicleId(UUID value){

    public VehicleId {
        if (value == null)
            throw new IllegalArgumentException("TripId cannot be null");
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/converters/DriverIdPersistenceConverter.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.trip.domain.model.valueobjects.DriverId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class DriverIdPersistenceConverter implements AttributeConverter<DriverId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(DriverId attribute) {
        return attribute == null
                ? null
                : attribute.value();
    }

    @Override
    public DriverId convertToEntityAttribute(UUID dbData) {
        return dbData == null
                ? null
                : new DriverId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/converters/TripIdPersistenceConverter.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class TripIdPersistenceConverter
        implements AttributeConverter<TripId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(TripId attribute) {
        return attribute == null
                ? null
                : attribute.value();
    }

    @Override
    public TripId convertToEntityAttribute(UUID dbData) {
        return dbData == null
                ? null
                : new TripId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/converters/VehicleIdPersistenceConverter.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters;

import com.trakto.traktoroute.trip.domain.model.valueobjects.VehicleId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

@Converter
public class VehicleIdPersistenceConverter
        implements AttributeConverter<VehicleId, UUID> {

    @Override
    public UUID convertToDatabaseColumn(VehicleId attribute) {
        return attribute == null
                ? null
                : attribute.value();
    }

    @Override
    public VehicleId convertToEntityAttribute(UUID dbData) {
        return dbData == null
                ? null
                : new VehicleId(dbData);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/resources/requests/CancelTripRequest.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "CancelTripRequest",
        description = "Request to cancel a trip")
public record CancelTripRequest(

        @Schema(description = "Trip cancellation time",
                example = "2026-09-24T18:30:00Z")
        Instant cancelledAt
){
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/resources/requests/CompleteTripRequest.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "CompleteTripRequest",
        description = "Request to complete an active trip")
public record CompleteTripRequest(

        @Schema(description = "Trip completion time",
                example = "2026-09-24T20:30:00Z")
        Instant completedAt
){
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/resources/requests/StartTripRequest.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

@Schema(name = "StartTripRequest",
        description = "Request to start an existing trip")
public record StartTripRequest(

        @Schema(description = "Actual trip start time",
                example = "2026-09-24T18:05:00Z")
        Instant startedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/resources/responses/TripResponse.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.resources.responses;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Schema(name = "TripResponse",
        description = "Trip information response")
public record TripResponse(

        @Schema(description = "Trip unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440000")
        UUID tripId,

        @Schema(description = "Driver unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID driverId,

        @Schema(description = "Vehicle unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440002")
        UUID vehicleId,

        @Schema(description = "Trip origin address",
                example = "Santa Anita, Lima")
        String originAddress,

        @Schema(description = "Trip origin latitude",
                example = "-12.043")
        BigDecimal originLatitude,

        @Schema(description = "Trip origin longitude",
                example = "-76.971")
        BigDecimal originLongitude,

        @Schema(description = "Trip destination address",
                example = "Miraflores, Lima")
        String destinationAddress,

        @Schema(description = "Trip destination latitude",
                example = "-12.121")
        BigDecimal destinationLatitude,

        @Schema(description = "Trip destination longitude",
                example = "-77.029")
        BigDecimal destinationLongitude,

        @Schema(description = "Current trip status",
                example = "IN_PROGRESS")
        String status,

        @Schema(description = "Scheduled trip start time",
                example = "2026-09-24T18:00:00Z")
        Instant scheduledAt,

        @Schema(description = "Actual trip start time",
                example = "2026-09-24T18:05:00Z")
        Instant startedAt,

        @Schema(description = "Trip completion time",
                example = "2026-09-24T19:20:00Z")
        Instant completedAt,

        @Schema(description = "Trip cancellation time",
                example = "2026-09-24T18:45:00Z")
        Instant cancelledAt,

        @Schema(description = "Route distance in kilometers",
                example = "21.50")
        BigDecimal distanceKm,

        @Schema(description = "Estimated route duration in minutes",
                example = "55")
        int durationMinutes,

        @Schema(description = "External route reference",
                example = "route-123")
        String routeReference,

        @Schema(description = "Date and time when the route was calculated",
                example = "2026-09-24T17:50:00Z")
        Instant calculatedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/transform/TripResponseFromEntityAssembler.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.transform;

import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.interfaces.rest.resources.responses.TripResponse;

public class TripResponseFromEntityAssembler {

    private TripResponseFromEntityAssembler() {
    }

    public static TripResponse toResponse(Trip trip) {

        return new TripResponse(
                trip.getId().value(),
                trip.getDriverId().value(),
                trip.getVehicleId().value(),

                trip.getOrigin().address(),
                trip.getOrigin().latitude(),
                trip.getOrigin().longitude(),

                trip.getDestination().address(),
                trip.getDestination().latitude(),
                trip.getDestination().longitude(),

                trip.getStatus().name(),

                trip.getSchedule().scheduledAt(),
                trip.getSchedule().startedAt(),
                trip.getSchedule().completedAt(),
                trip.getSchedule().cancelledAt(),

                trip.getRoutePlan().distanceKm(),
                trip.getRoutePlan().durationMinutes(),
                trip.getRoutePlan().routeReference(),
                trip.getRoutePlan().calculatedAt()
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/acl/FleetContextFacadeImpl.java
```java
package com.trakto.traktoroute.fleet.application.acl;

import com.trakto.traktoroute.fleet.interfaces.acl.FleetContextFacade;
import com.trakto.traktoroute.fleet.application.services.driver.DriverQueryService;
import com.trakto.traktoroute.fleet.application.services.vehicle.VehicleQueryService;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriverByIdQuery;
import com.trakto.traktoroute.fleet.application.queries.vehicle.GetVehicleByIdQuery;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FleetContextFacadeImpl implements FleetContextFacade {

    private final DriverQueryService driverQueryService;
    private final VehicleQueryService vehicleQueryService;

    public FleetContextFacadeImpl(DriverQueryService driverQueryService,
                                  VehicleQueryService vehicleQueryService) {
        this.driverQueryService = driverQueryService;
        this.vehicleQueryService = vehicleQueryService;
    }

    @Override
    public boolean isDriverActive(UUID driverId) {

        var query = new GetDriverByIdQuery(
                new DriverId(driverId)
        );

        return driverQueryService.handle(query)
                .map(driver -> driver.isActive())
                .orElse(false);
    }

    @Override
    public boolean isVehicleActive(UUID vehicleId) {

        var query = new GetVehicleByIdQuery(
                new VehicleId(vehicleId)
        );

        return vehicleQueryService.handle(query)
                .map(vehicle -> vehicle.isActive())
                .orElse(false);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/application/services/driver/DriverCommandService.java
```java
package com.trakto.traktoroute.fleet.application.services.driver;

import com.trakto.traktoroute.fleet.application.acl.profile.ProfileExistencePort;
import com.trakto.traktoroute.fleet.application.commands.driver.ActivateDriverCommand;
import com.trakto.traktoroute.fleet.application.commands.driver.ChangeDriverLicenseNumberCommand;
import com.trakto.traktoroute.fleet.application.commands.driver.CreateDriverCommand;
import com.trakto.traktoroute.fleet.application.commands.driver.DeactivateDriverCommand;
import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.domain.repositories.DriverRepository;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DriverCommandService {

    private final DriverRepository driverRepository;
    private final ProfileExistencePort profileExistencePort;

    public DriverCommandService(DriverRepository driverRepository,
                                ProfileExistencePort profileExistencePort) {
        this.driverRepository = driverRepository;
        this.profileExistencePort = profileExistencePort;
    }

    @Transactional
    public Result<Driver, ApplicationError> handle(CreateDriverCommand command) {

        if (!profileExistencePort.profileExists(command.profileId().value())) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Profile",
                            command.profileId().value().toString()
                    )
            );
        }


        if (driverRepository.existsByProfileId(command.profileId())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Driver",
                            "A driver already exists for this profile"
                    )
            );
        }

        if (driverRepository.existsByLicenseNumber(command.licenseNumber())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Driver",
                            "License number is already registered"
                    )
            );
        }

        Driver driver = Driver.create(
                command.profileId(),
                command.licenseNumber()
        );

        Driver savedDriver = driverRepository.save(driver);
        return Result.success(savedDriver);
    }

    @Transactional
    public Result<Driver, ApplicationError> handle(
            ChangeDriverLicenseNumberCommand command) {

        var driverOptional = driverRepository.findById(command.driverId());

        if (driverOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Driver",
                            command.driverId().value().toString()
                    )
            );
        }

        Driver driver = driverOptional.get();

        if (driver.getLicenseNumber().equals(command.licenseNumber())) {
            return Result.success(driver);
        }

        if (driverRepository.existsByLicenseNumber(command.licenseNumber())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Driver",
                            "License number is already registered"
                    )
            );
        }

        driver.changeLicenseNumber(command.licenseNumber());

        Driver savedDriver = driverRepository.save(driver);
        return Result.success(savedDriver);
    }

    @Transactional
    public Result<Driver, ApplicationError> handle(ActivateDriverCommand command) {

        var driverOptional = driverRepository.findById(command.driverId());

        if (driverOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Driver",
                            command.driverId().value().toString()
                    )
            );
        }

        Driver driver = driverOptional.get();

        try {
            driver.activate();
        } catch (IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Driver activation",
                            e.getMessage()
                    )
            );
        }

        Driver savedDriver = driverRepository.save(driver);
        return Result.success(savedDriver);
    }

    @Transactional
    public Result<Driver, ApplicationError> handle(DeactivateDriverCommand command) {

        var driverOptional = driverRepository.findById(command.driverId());

        if (driverOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Driver",
                            command.driverId().value().toString()
                    )
            );
        }

        Driver driver = driverOptional.get();

        try {
            driver.deactivate();
        } catch (IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Driver deactivation",
                            e.getMessage()
                    )
            );
        }

        Driver savedDriver = driverRepository.save(driver);
        return Result.success(savedDriver);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/aggregates/Driver.java
```java
package com.trakto.traktoroute.fleet.domain.model.aggregates;

import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.events.driver.DriverActivatedEvent;
import com.trakto.traktoroute.fleet.domain.model.events.driver.DriverCreatedEvent;
import com.trakto.traktoroute.fleet.domain.model.events.driver.DriverDeactivatedEvent;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.shared.domain.models.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Driver extends AbstractDomainAggregateRoot<Driver> {

    private final DriverId id;
    private final ProfileId profileId;
    private LicenseNumber licenseNumber;
    private DriverStatus status;

    private Driver(
            DriverId id,
            ProfileId profileId,
            LicenseNumber licenseNumber,
            DriverStatus status
    ) {
        this.id = Objects.requireNonNull(id, "Driver id cannot be null");
        this.profileId = Objects.requireNonNull(profileId, "Profile id cannot be null");
        this.licenseNumber = Objects.requireNonNull(licenseNumber, "License number cannot be null");
        this.status = Objects.requireNonNull(status, "Driver status cannot be null");
    }

    public static Driver create(ProfileId profileId,
                                LicenseNumber licenseNumber) {
        var driver = new Driver(
                DriverId.generate(),
                profileId,
                licenseNumber,
                DriverStatus.ACTIVE
        );

        driver.registerDomainEvent(
                new DriverCreatedEvent(
                        driver.id,
                        Instant.now()
                )
        );

        return driver;
    }

    public static Driver reconstruct(
            DriverId id,
            ProfileId profileId,
            LicenseNumber licenseNumber,
            DriverStatus status
    ) {
        return new Driver(
                id,
                profileId,
                licenseNumber,
                status
        );
    }

    public void activate() {
        if (status == DriverStatus.ACTIVE) {
            throw new IllegalStateException("Driver is already active");
        }

        status = DriverStatus.ACTIVE;

        registerDomainEvent(
                new DriverActivatedEvent(
                        id,
                        Instant.now()
                )
        );
    }

    public void deactivate() {
        if (status == DriverStatus.INACTIVE) {
            throw new IllegalStateException("Driver is already inactive");
        }

        status = DriverStatus.INACTIVE;

        registerDomainEvent(
                new DriverDeactivatedEvent(
                        id,
                        Instant.now()
                )
        );
    }

    public void changeLicenseNumber(
            LicenseNumber licenseNumber
    ) {
        this.licenseNumber = Objects.requireNonNull(licenseNumber, "License number cannot be null");
    }

    public boolean isActive() {
        return status == DriverStatus.ACTIVE;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/valueobjects/driver/DriverId.java
```java
package com.trakto.traktoroute.fleet.domain.model.valueobjects.driver;

import java.util.UUID;

public record DriverId(UUID value) {
    public DriverId {
        if (value == null) {
            throw new IllegalArgumentException("DriverId cannot be null");
        }
    }
    public static DriverId generate() {
        return new DriverId(UUID.randomUUID());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/repositories/DriverRepository.java
```java
package com.trakto.traktoroute.fleet.domain.repositories;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;

import java.util.List;
import java.util.Optional;

public interface DriverRepository {

    Driver save(Driver driver);

    Optional<Driver> findById(DriverId driverId);

    Optional<Driver> findByProfileId(ProfileId profileId);

    List<Driver> findAll();

    List<Driver> findByStatus(DriverStatus status);

    boolean existsById(DriverId driverId);

    boolean existsByProfileId(ProfileId profileId);

    boolean existsByLicenseNumber(LicenseNumber licenseNumber);
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/controllers/driver/DriverCommandController.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.controllers.driver;

import com.trakto.traktoroute.fleet.application.commands.driver.ChangeDriverLicenseNumberCommand;
import com.trakto.traktoroute.fleet.application.commands.driver.CreateDriverCommand;
import com.trakto.traktoroute.fleet.application.services.driver.DriverCommandService;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver.ChangeDriverLicenseNumberRequest;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.requests.driver.CreateDriverRequest;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.path.ActivateDriverCommandFromPathAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.request.ChangeDriverLicenseNumberCommandFromRequestAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.request.CreateDriverCommandFromRequestAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.path.DeactivateDriverCommandFromPathAssembler;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.entities.DriverResponseFromEntityAssembler;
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
@RequestMapping("/api/v1/drivers")
@Tag(name = "Driver - Command",
        description = "Fleet management")
public class DriverCommandController {

    private final DriverCommandService driverCommandService;

    public DriverCommandController(DriverCommandService driverCommandService) {
        this.driverCommandService = driverCommandService;
    }

    @PostMapping
    @Operation(summary = "Create a driver")
    public ResponseEntity<?> createDriver(@RequestBody CreateDriverRequest request) {

        CreateDriverCommand command;

        try {
            command = CreateDriverCommandFromRequestAssembler.toCommand(request);
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("Driver", e.getMessage())
            );
        }

        var result = driverCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DriverResponseFromEntityAssembler::toResponse,
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/{driverId}/license-number")
    @Operation(summary = "Change a driver license number")
    public ResponseEntity<?> changeLicenseNumber(@PathVariable("driverId") UUID driverId,
                                                @RequestBody ChangeDriverLicenseNumberRequest request) {

            ChangeDriverLicenseNumberCommand command;

        try {
            command = ChangeDriverLicenseNumberCommandFromRequestAssembler.toCommand(
                        driverId,
                        request);
        } catch (IllegalArgumentException | NullPointerException e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError(
                            "LicenseNumber",
                            e.getMessage()
                    )
            );
        }

        var result = driverCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DriverResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @PatchMapping("/{driverId}/activate")
    @Operation(summary = "Activate a driver")
    public ResponseEntity<?> activateDriver(
            @PathVariable("driverId") UUID driverId) {

        var command =
                ActivateDriverCommandFromPathAssembler.toCommand(driverId);

        var result = driverCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DriverResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }

    @PatchMapping("/{driverId}/deactivate")
    @Operation(summary = "Deactivate a driver")
    public ResponseEntity<?> deactivateDriver(
            @PathVariable("driverId") UUID driverId) {

        var command =
                DeactivateDriverCommandFromPathAssembler.toCommand(driverId);

        var result = driverCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DriverResponseFromEntityAssembler::toResponse,
                HttpStatus.OK
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/controllers/driver/DriverQueryController.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.controllers.driver;

import com.trakto.traktoroute.fleet.application.queries.driver.GetAllDriversQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriverByIdQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriverByProfileIdQuery;
import com.trakto.traktoroute.fleet.application.queries.driver.GetDriversByStatusQuery;
import com.trakto.traktoroute.fleet.application.services.driver.DriverQueryService;
import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.driver.DriverResponse;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.entities.DriverResponseFromEntityAssembler;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/drivers")
@Tag(name = "Driver - Queries",
        description = "Fleet management")
public class DriverQueryController {

    private final DriverQueryService driverQueryService;

    public DriverQueryController(DriverQueryService driverQueryService) {
        this.driverQueryService = driverQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all drivers")
    public ResponseEntity<List<DriverResponse>> getAllDrivers() {

        var drivers = driverQueryService.handle(new GetAllDriversQuery());

        var responses = drivers.stream()
                .map(DriverResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{driverId}")
    @Operation(summary = "Get driver by ID")
    public ResponseEntity<?> getDriverById(
            @PathVariable("driverId") UUID driverId) {

        var query = new GetDriverByIdQuery(new DriverId(driverId));
        var driverOptional = driverQueryService.handle(query);

        if (driverOptional.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound(
                            "Driver",
                            driverId.toString()
                    )
            );
        }
        var responses = DriverResponseFromEntityAssembler.toResponse(driverOptional.get());
        return ResponseEntity.ok(responses);

    }

    @GetMapping("/profile/{profileId}")
    @Operation(summary = "Get driver by profile ID")
    public ResponseEntity<?> getDriverByProfileId(
            @PathVariable("profileId") UUID profileId) {

        var query = new GetDriverByProfileIdQuery(new ProfileId(profileId));
        var driverOptional = driverQueryService.handle(query);

        if (driverOptional.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound(
                            "Driver",
                            "profileId=" + profileId
                    )
            );
        }

        return ResponseEntity.ok(
                DriverResponseFromEntityAssembler.toResponse(
                        driverOptional.get()
                )
        );
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get drivers by status")
    public ResponseEntity<List<DriverResponse>> getDriversByStatus(
            @PathVariable("status") DriverStatus status) {

        var query = new GetDriversByStatusQuery(status);
        var drivers = driverQueryService.handle(query);

        var responses = drivers.stream()
                .map(DriverResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/controllers/vehicle/VehicleCommandController.java
```java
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

    public VehicleCommandController(
            VehicleCommandService vehicleCommandService) {
        this.vehicleCommandService = vehicleCommandService;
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
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/interfaces/rest/controllers/vehicle/VehicleQueryController.java
```java
package com.trakto.traktoroute.fleet.interfaces.rest.controllers.vehicle;

import com.trakto.traktoroute.fleet.application.queries.vehicle.GetAllVehiclesQuery;
import com.trakto.traktoroute.fleet.application.queries.vehicle.GetVehicleByIdQuery;
import com.trakto.traktoroute.fleet.application.queries.vehicle.GetVehiclesByStatusQuery;
import com.trakto.traktoroute.fleet.application.services.vehicle.VehicleQueryService;
import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.interfaces.rest.resources.responses.vehicle.VehicleResponse;
import com.trakto.traktoroute.fleet.interfaces.rest.transform.vehicle.entities.VehicleResponseFromEntityAssembler;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/vehicles")
@Tag(name = "Vehicle - Query",
    description = "Fleet management")
public class VehicleQueryController {

    private final VehicleQueryService vehicleQueryService;

    public VehicleQueryController(VehicleQueryService vehicleQueryService) {
        this.vehicleQueryService = vehicleQueryService;
    }

    @GetMapping
    @Operation(summary = "Get all vehicles")
    public ResponseEntity<List<VehicleResponse>> getAllVehicles() {

        var vehicles = vehicleQueryService.handle(new GetAllVehiclesQuery());

        var responses = vehicles.stream()
                .map(VehicleResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{vehicleId}")
    @Operation(summary = "Get vehicle by ID")
    public ResponseEntity<?> getVehicleById(
            @PathVariable("vehicleId") UUID vehicleId) {

        var query = new GetVehicleByIdQuery(new VehicleId(vehicleId));
        var vehicleOptional = vehicleQueryService.handle(query);

        if (vehicleOptional.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.notFound(
                            "Vehicle",
                            vehicleId.toString()
                    )
            );
        }

        return ResponseEntity.ok(
                VehicleResponseFromEntityAssembler.toResponse(
                        vehicleOptional.get()
                )
        );
    }

    @GetMapping("/status/{status}")
    @Operation(summary = "Get vehicles by status")
    public ResponseEntity<List<VehicleResponse>> getVehiclesByStatus(
            @PathVariable("status") VehicleStatus status) {

        var query = new GetVehiclesByStatusQuery(status);
        var vehicles = vehicleQueryService.handle(query);

        var responses = vehicles.stream()
                .map(VehicleResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/acl/ProfilesContextFacadeImpl.java
```java
package com.trakto.traktoroute.profiles.application.acl;

import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.repositories.ProfileRepository;
import com.trakto.traktoroute.profiles.interfaces.acl.ProfilesContextFacade;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfilesContextFacadeImpl implements ProfilesContextFacade {

    private final ProfileRepository profileRepository;

    public ProfilesContextFacadeImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public boolean existsProfile(UUID profileId){
        return profileRepository.existsById(new ProfileId(profileId));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/services/ProfileCommandService.java
```java
package com.trakto.traktoroute.profiles.application.services;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.profiles.application.commands.ChangeProfileFullNameCommand;
import com.trakto.traktoroute.profiles.application.commands.CreateProfileCommand;
import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.repositories.ProfileRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProfileCommandService {

    private final ProfileRepository profileRepository;

    public ProfileCommandService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Transactional
    public Result<ProfileId, ApplicationError> handle(
            CreateProfileCommand command
    ) {
        if (profileRepository.existsByUserReferenceId(
                command.userReferenceId()
        )) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Profile",
                            "A profile already exists for this user"
                    )
            );
        }

        Profile profile;

        try {
            profile = Profile.create(
                    command.userReferenceId(),
                    command.personName()
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Profile",
                            e.getMessage()
                    )
            );
        }

        Profile savedProfile = profileRepository.save(profile);

        return Result.success(savedProfile.getProfileId());
    }

    @Transactional
    public Result<Void, ApplicationError> handle(
            ChangeProfileFullNameCommand command
    ) {
        var profileOptional = profileRepository.findById(
                command.profileId()
        );

        if (profileOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Profile",
                            command.profileId().value().toString()
                    )
            );
        }

        Profile profile = profileOptional.get();

        if (profile.getPersonName().equals(command.personName())) {
            return Result.success(null);
        }

        try {
            profile.changeFullName(command.personName());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Profile",
                            e.getMessage()
                    )
            );
        }

        profileRepository.save(profile);

        return Result.success(null);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/application/services/ProfileQueryService.java
```java
package com.trakto.traktoroute.profiles.application.services;

import com.trakto.traktoroute.profiles.application.queries.GetAllProfilesQuery;
import com.trakto.traktoroute.profiles.application.queries.GetProfileByIdQuery;
import com.trakto.traktoroute.profiles.application.queries.GetProfileByUserReferenceIdQuery;
import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.domain.repositories.ProfileRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProfileQueryService {

    private final ProfileRepository profileRepository;

    public ProfileQueryService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    public Profile handle(GetProfileByIdQuery query) {
        return profileRepository.findById(query.profileId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Profile not found")
                );
    }

    public Profile handle(GetProfileByUserReferenceIdQuery query) {
        return profileRepository.findByUserReferenceId(
                        query.userReferenceId()
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Profile not found for this user"
                        )
                );
    }

    public List<Profile> handle(GetAllProfilesQuery query) {
        return profileRepository.findAll();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/domain/model/aggregates/Profile.java
```java
package com.trakto.traktoroute.profiles.domain.model.aggregates;

import com.trakto.traktoroute.shared.domain.models.aggregates.AbstractDomainAggregateRoot;
import com.trakto.traktoroute.profiles.domain.model.events.ProfileCreatedEvent;
import com.trakto.traktoroute.profiles.domain.model.events.ProfileFullNameChangedEvent;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;

import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Profile extends AbstractDomainAggregateRoot<Profile> {

    private final ProfileId profileId;
    private final UserReferenceId userReferenceId;

    private PersonName personName;

    private Profile(
            ProfileId profileId,
            UserReferenceId userReferenceId,
            PersonName personName
    ) {
        this.profileId = Objects.requireNonNull(
                profileId, "Profile ID cannot be null"
        );

        this.userReferenceId = Objects.requireNonNull(
                userReferenceId, "User reference ID cannot be null"
        );

        this.personName = Objects.requireNonNull(
                personName, "Person name cannot be null"
        );
    }

    public static Profile create(
            UserReferenceId userReferenceId,
            PersonName personName
    ) {
        Profile profile = new Profile(
                ProfileId.generate(),
                userReferenceId,
                personName
        );

        profile.registerDomainEvent(
                new ProfileCreatedEvent(
                        profile.profileId,
                        profile.userReferenceId,
                        profile.personName,
                        Instant.now()
                )
        );

        return profile;
    }

    public static Profile reconstitute(
            ProfileId profileId,
            UserReferenceId userReferenceId,
            PersonName personName
    ) {
        return new Profile(
                profileId,
                userReferenceId,
                personName
        );
    }

    public void changeFullName(PersonName personName) {
        Objects.requireNonNull(
                personName,
                "Person name cannot be null"
        );

        if (this.personName.equals(personName)) {
            return;
        }

        PersonName previousPersonName = this.personName;
        this.personName = personName;

        registerDomainEvent(
                new ProfileFullNameChangedEvent(
                        profileId,
                        previousPersonName,
                        personName,
                        Instant.now()
                )
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/profiles/infrastructure/persistence/jpa/adapters/ProfileRepositoryImpl.java
```java
package com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.adapters;

import com.trakto.traktoroute.profiles.domain.model.aggregates.Profile;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.ProfileId;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.domain.repositories.ProfileRepository;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.assemblers.ProfilePersistenceAssembler;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.entities.ProfilePersistenceEntity;
import com.trakto.traktoroute.profiles.infrastructure.persistence.jpa.repositories.ProfilePersistenceRepository;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class ProfileRepositoryImpl implements ProfileRepository {

    private final ProfilePersistenceRepository profilePersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public ProfileRepositoryImpl(
            ProfilePersistenceRepository profilePersistenceRepository,
            ApplicationEventPublisher eventPublisher
    ) {
        this.profilePersistenceRepository = profilePersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Profile> findById(ProfileId profileId) {
        return profilePersistenceRepository
                .findByProfileId(profileId)
                .map(ProfilePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Profile> findByUserReferenceId(
            UserReferenceId userReferenceId
    ) {
        return profilePersistenceRepository
                .findByUserReferenceId(userReferenceId)
                .map(ProfilePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Profile> findAll() {
        return profilePersistenceRepository
                .findAll()
                .stream()
                .map(ProfilePersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    @Transactional
    public Profile save(Profile profile) {

        Optional<ProfilePersistenceEntity> existingEntity = profilePersistenceRepository
                .findByProfileId(profile.getProfileId());
        Profile saved;
        if (existingEntity.isPresent()) {
            ProfilePersistenceEntity entity = existingEntity.get();
            ProfilePersistenceAssembler.updatePersistenceFromDomain(profile, entity);

            ProfilePersistenceEntity savedEntity = profilePersistenceRepository.save(entity);
            saved = ProfilePersistenceAssembler.toDomainFromPersistence(savedEntity);

        } else {
            ProfilePersistenceEntity newEntity = ProfilePersistenceAssembler.toPersistenceFromDomain(profile);
            ProfilePersistenceEntity savedEntity = profilePersistenceRepository.save(newEntity);
            saved = ProfilePersistenceAssembler.toDomainFromPersistence(savedEntity);
        }
        profile.domainEvents().forEach(eventPublisher::publishEvent);
        profile.clearDomainEvents();

        return saved;

    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(ProfileId profileId) {
        return profilePersistenceRepository.existsByProfileId(profileId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByUserReferenceId(
            UserReferenceId userReferenceId
    ) {
        return profilePersistenceRepository.existsByUserReferenceId(
                userReferenceId
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/application/result/Result.java
```java
package com.trakto.traktoroute.shared.application.result;

import java.util.Optional;
import java.util.function.Function;

public sealed interface Result<T,E> {

    record Success<TT, TE>(TT value) implements Result<TT, TE> {
    }

    record Failure<TT, TE>(TE error) implements Result<TT, TE> {
    }

    static <TT, TE> Result<TT, TE> success(TT value) {
        return new Success<>(value); // Java interpetra q parametro usar
    }

    static <TT, TE> Result<TT, TE> failure(TE error) {
        return new Failure<>(error); // Java interpetra q parametro usar
    }

    default boolean isSuccess() {
        return this instanceof Success;
    }

    default boolean isFailure() {
        return this instanceof Failure;
    }

    default Optional<T> toOptional() {
        return switch (this) {
            case Success<T, E> s -> Optional.of(s.value);
            case Failure<T, E> f -> Optional.empty();
        };
    }
    default T getOrElse(T defaultValue) {
        return switch (this) {
            case Success<T, E> s -> s.value;
            case Failure<T, E> f -> defaultValue;
        };
    }
    default <E2> Result<T, E2> mapError(Function<E, E2> converter) {
        return switch (this) {
            case Success<T, E> s -> Result.success(s.value);
            case Failure<T, E> failure -> Result.failure(converter.apply(failure.error));
        };
    }
    default <T2> Result<T2, E> flatMap(Function<T, Result<T2, E>> converter) {
        return switch (this) {
            case Success<T, E> s -> converter.apply(s.value);
            case Failure<T, E> failure -> Result.failure(failure.error);
        };
    }

    default <T2> Result<T2, E> map(Function<T, T2> converter) {
        return switch (this) {
            case Success<T, E> s -> Result.success(converter.apply(s.value));
            case Failure<T, E> failure -> Result.failure(failure.error);
        };
    }

    default Result<T, E> recover(Function<E, Result<T, E>> converter) {
        return switch (this) {
            case Success<T, E> s -> this;
            case Failure<T, E> failure -> converter.apply(failure.error);
        };
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/domain/models/aggregates/AbstractDomainAggregateRoot.java
```java
package com.trakto.traktoroute.shared.domain.models.aggregates;

import org.jspecify.annotations.NullMarked;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.util.Collection;

@NullMarked
public class AbstractDomainAggregateRoot<T extends AbstractDomainAggregateRoot<T>>
        extends AbstractAggregateRoot<T> {

    protected void registerDomainEvent(Object event) {
        super.registerEvent(event);
    }

    @Override
    public Collection<Object> domainEvents() {
        return super.domainEvents();
    }

    @Override
    public void clearDomainEvents() {
        super.clearDomainEvents();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/infrastructure/i18n/configuration/LocaleConfiguration.java
```java
package com.trakto.traktoroute.shared.infrastructure.i18n.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.List;
import java.util.Locale;

@Configuration
public class LocaleConfiguration {

    @Bean
    public LocaleResolver localeResolver(){
        var resolver = new AcceptHeaderLocaleResolver();
        resolver.setDefaultLocale(Locale.ENGLISH);
        resolver.setSupportedLocales(List.of(Locale.ENGLISH, Locale.forLanguageTag("es")));
        return resolver;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/infrastructure/persistence/jpa/configuration/strategy/SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java
```java
package com.trakto.traktoroute.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy  implements PhysicalNamingStrategy{
    // Columnas
    @Override
    public Identifier toPhysicalColumnName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }
    // Tablas
    @Override
    public Identifier toPhysicalTableName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(this.toPlural(identifier));
    }
    //Schemas
    @Override
    public Identifier toPhysicalSchemaName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }
    //Catalogs
    @Override
    public Identifier toPhysicalCatalogName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }
    //Genera numeros - Etiquetar u Ordenar
    @Override
    public Identifier toPhysicalSequenceName(Identifier identifier, JdbcEnvironment jdbcEnvironment) {
        return this.toSnakeCase(identifier);
    }


    private Identifier toSnakeCase(final Identifier identifier){
        if(identifier == null) return null;

        final String regex = "([a-z])([A-Z])";
        final String replacement = "$1_$2";
        final String newName = identifier.getText()
                .replaceAll(regex, replacement)
                .toLowerCase();
        return Identifier.toIdentifier(newName);
    }

    private Identifier toPlural(final Identifier identifier){
        final String newName = pluralize(identifier.getText());
        return Identifier.toIdentifier(newName);
    }

}
```

## File: src/main/java/com/trakto/traktoroute/shared/infrastructure/persistence/jpa/entities/AuditableAbstractPersistenceEntity.java
```java
package com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@Getter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableAbstractPersistenceEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private Date createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private Date updatedAt;

    public void setId(Long id) {
        this.id = id;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/interfaces/rest/resources/ErrorResource.java
```java
package com.trakto.traktoroute.shared.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.annotation.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResource(String code,
                            String message,
                            @Nullable String details) {

    public ErrorResource(String code, String message) {
        this(code, message, null);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/interfaces/rest/resources/MessageResource.java
```java
package com.trakto.traktoroute.shared.interfaces.rest.resources;

public record MessageResource(String message) {
}
```

## File: src/main/java/com/trakto/traktoroute/shared/interfaces/rest/transform/ErrorResponseAssembler.java
```java
package com.trakto.traktoroute.shared.interfaces.rest.transform;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.resources.ErrorResource;
import org.jspecify.annotations.NullMarked;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.MissingResourceException;
import java.util.ResourceBundle;

@NullMarked
public final class ErrorResponseAssembler {
    private static final String MESSAGES_BASENAME = "messages";

    private ErrorResponseAssembler() {
    }

    private static String toSpecificMessageKeyFromErrorCode(String errorCode) {
        return "error.%s.message".formatted(errorCode.toLowerCase(Locale.ROOT).replace('_', '-'));
    }

    private static String toMessageKeyFromErrorCode(String errorCode) {
        return switch (errorCode) {
            case "VALIDATION_ERROR" -> "error.validation.message";
            case "BUSINESS_RULE_VIOLATION" -> "error.business-rule.message";
            case "UNEXPECTED_ERROR" -> "error.unexpected.message";
            case String s when s.endsWith("_NOT_FOUND") -> "error.not-found.message";
            case String s when s.endsWith("_CONFLICT") -> "error.conflict.message";
            default -> "error.generic.message";
        };
    }

    private static String toEntityNameFromErrorCode(String errorCode) {
        if (errorCode.endsWith("_NOT_FOUND")) {
            return errorCode.replace("_NOT_FOUND", "").toLowerCase(Locale.ROOT);
        }
        if (errorCode.endsWith("_CONFLICT")) {
            return errorCode.replace("_CONFLICT", "").toLowerCase(Locale.ROOT);
        }
        return "resource";
    }

    private static String toLocalizedMessageOrNull(String key, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            ResourceBundle bundle = ResourceBundle.getBundle(MESSAGES_BASENAME, locale);
            if (!bundle.containsKey(key)) {
                return null;
            }
            String template = bundle.getString(key);
            return MessageFormat.format(template, args);
        } catch (MissingResourceException ex) { // no se encontro el recurso solicitado
            return null;
        }
    }

    private static String toLocalizedMessageWithFallback(String key, String fallback, Object... args) {
        Locale locale = LocaleContextHolder.getLocale();
        try {
            ResourceBundle bundle = ResourceBundle.getBundle(MESSAGES_BASENAME, locale);
            if (!bundle.containsKey(key)) {
                return fallback;
            }
            String template = bundle.getString(key);
            return MessageFormat.format(template, args);
        } catch (MissingResourceException ex) { // no se encontro el recurso solicitado
            return fallback;
        }
    }

    public static HttpStatusCode toStatusFromErrorCode(String errorCode) {
        return switch (errorCode) {
            case "VALIDATION_ERROR" -> HttpStatus.BAD_REQUEST; // devuelve 400 Bad Request
            case String s when s.endsWith("_NOT_FOUND") -> HttpStatus.NOT_FOUND;
            case "BUSINESS_RULE_VIOLATION" -> HttpStatusCode.valueOf(422);
            case String s when s.endsWith("_CONFLICT") -> HttpStatus.CONFLICT;
            case "UNEXPECTED_ERROR" -> HttpStatus.INTERNAL_SERVER_ERROR;
            default -> HttpStatus.INTERNAL_SERVER_ERROR;
        };
    }

    private static String toLocalizedMessageFromApplicationError(ApplicationError error) {
        String specificKey = toSpecificMessageKeyFromErrorCode(error.code());
        String specificMessage = toLocalizedMessageOrNull(specificKey, error.details(), toEntityNameFromErrorCode(error.code()));
        if (specificMessage != null) {
            return specificMessage;
        }

        String fallbackKey = toMessageKeyFromErrorCode(error.code());
        return toLocalizedMessageWithFallback(
                fallbackKey,
                error.message(),
                error.details(),
                toEntityNameFromErrorCode(error.code())
        );
    }

    public static ResponseEntity<ErrorResource> toErrorResponseFromApplicationError(ApplicationError error) {
        HttpStatusCode status = toStatusFromErrorCode(error.code());
        String localizedMessage = toLocalizedMessageFromApplicationError(error);
        ErrorResource resource = new ErrorResource(error.code(), localizedMessage, error.details());
        return new ResponseEntity<>(resource, status);
    }

}
```

## File: src/main/java/com/trakto/traktoroute/shared/interfaces/rest/transform/ResponseEntityAssembler.java
```java
package com.trakto.traktoroute.shared.interfaces.rest.transform;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.jspecify.annotations.NullMarked;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;

import java.util.function.Function;

@NullMarked
public final class ResponseEntityAssembler {

    private ResponseEntityAssembler() {
    }


    public static <T, R> ResponseEntity<?> toResponseEntityFromResult(
            Result<T, ApplicationError> result,
            Function<T, R> successResourceAssembler,
            HttpStatusCode successStatus
    ) {
        return switch (result) {
            case Result.Success<T, ApplicationError> success ->
                    new ResponseEntity<>(successResourceAssembler.apply(success.value()), successStatus);
            case Result.Failure<T, ApplicationError> failure ->
                    ErrorResponseAssembler.toErrorResponseFromApplicationError(failure.error());
        };
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/services/TrackingCommandService.java
```java
package com.trakto.traktoroute.tracking.application.services;

import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.tracking.application.commands.ChangeStopReasonCommand;
import com.trakto.traktoroute.tracking.application.commands.CreateTrackingCommand;
import com.trakto.traktoroute.tracking.application.commands.FinishTrackingCommand;
import com.trakto.traktoroute.tracking.application.commands.RegisterPositionCommand;
import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.repositories.TrackingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class TrackingCommandService {

    private final TrackingRepository trackingRepository;

    public TrackingCommandService(TrackingRepository trackingRepository) {
        this.trackingRepository = trackingRepository;
    }

    @Transactional
    public Result<Tracking, ApplicationError> handle(CreateTrackingCommand command) {
        if (trackingRepository.existsByTripReferenceId(command.tripReferenceId())) {
            return Result.failure(
                    ApplicationError.conflict(
                            "Tracking",
                            "A tracking already exists for this trip"
                    )
            );
        }

        Tracking tracking = Tracking.create(command.tripReferenceId());

        Tracking savedTracking = trackingRepository.save(tracking);

        return Result.success(savedTracking);
    }

    @Transactional
    public Result<Tracking, ApplicationError> handle(
            RegisterPositionCommand command
    ) {
        var trackingOptional = trackingRepository.findById(
                command.trackingId()
        );

        if (trackingOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Tracking",
                            command.trackingId().value().toString()
                    )
            );
        }

        Tracking tracking = trackingOptional.get();

        try {
            tracking.registerPosition(command.positionReport());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Tracking position registration",
                            e.getMessage()
                    )
            );
        }

        Tracking savedTracking = trackingRepository.save(tracking);

        return Result.success(savedTracking);
    }

    @Transactional
    public Result<Tracking, ApplicationError> handle(
            ChangeStopReasonCommand command
    ) {
        var trackingOptional = trackingRepository.findById(
                command.trackingId()
        );

        if (trackingOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Tracking",
                            command.trackingId().value().toString()
                    )
            );
        }

        Tracking tracking = trackingOptional.get();

        var stopOptional = tracking.getStops().stream()
                .filter(stop -> stop.getStopId().equals(command.stopId()))
                .findFirst();

        if (stopOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "TrackingStop",
                            command.stopId().value().toString()
                    )
            );
        }

        if (stopOptional.get().getReason() == command.reason()) {
            return Result.success(tracking);
        }

        try {
            tracking.changeStopReason(
                    command.stopId(),
                    command.reason()
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Tracking stop reason change",
                            e.getMessage()
                    )
            );
        }

        Tracking savedTracking = trackingRepository.save(tracking);

        return Result.success(savedTracking);
    }

    @Transactional
    public Result<Tracking, ApplicationError> handle(
            FinishTrackingCommand command
    ) {
        var trackingOptional = trackingRepository.findById(
                command.trackingId()
        );

        if (trackingOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound(
                            "Tracking",
                            command.trackingId().value().toString()
                    )
            );
        }

        Tracking tracking = trackingOptional.get();

        try {
            tracking.finish(Instant.now());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Tracking finish",
                            e.getMessage()
                    )
            );
        }

        Tracking savedTracking = trackingRepository.save(tracking);

        return Result.success(savedTracking);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/application/services/TrackingQueryService.java
```java
package com.trakto.traktoroute.tracking.application.services;

import com.trakto.traktoroute.tracking.application.queries.GetLastPositionByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopByTripIdAndStopIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetStopsByTripIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByIdQuery;
import com.trakto.traktoroute.tracking.application.queries.GetTrackingByTripIdQuery;
import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.entities.TrackingStop;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.domain.repositories.TrackingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class TrackingQueryService {

    private final TrackingRepository trackingRepository;

    public TrackingQueryService(TrackingRepository trackingRepository) {
        this.trackingRepository = trackingRepository;
    }

    public Tracking handle(GetTrackingByIdQuery query) {
        return trackingRepository.findById(query.trackingId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Tracking not found")
                );
    }

    public Tracking handle(GetTrackingByTripIdQuery query) {
        return findTrackingByTripOrThrow(
                query.tripReferenceId()
        );
    }

    public Optional<PositionReport> handle(
            GetLastPositionByTripIdQuery query
    ) {
        Tracking tracking = findTrackingByTripOrThrow(
                query.tripReferenceId()
        );

        return Optional.ofNullable(
                tracking.getLastPositionReport()
        );
    }

    public List<TrackingStop> handle(
            GetStopsByTripIdQuery query
    ) {
        Tracking tracking = findTrackingByTripOrThrow(
                query.tripReferenceId()
        );

        return tracking.getStops();
    }

    public TrackingStop handle(
            GetStopByTripIdAndStopIdQuery query
    ) {
        Tracking tracking = findTrackingByTripOrThrow(
                query.tripReferenceId()
        );

        return tracking.getStops().stream()
                .filter(stop ->
                        stop.getStopId().equals(query.stopId())
                )
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Stop not found for this trip"
                        )
                );
    }

    private Tracking findTrackingByTripOrThrow(
            TripReferenceId tripReferenceId
    ) {
        return trackingRepository.findByTripReferenceId(
                        tripReferenceId
                )
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Tracking not found for this trip"
                        )
                );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/model/aggregates/Tracking.java
```java
package com.trakto.traktoroute.tracking.domain.model.aggregates;

import com.trakto.traktoroute.shared.domain.models.aggregates.AbstractDomainAggregateRoot;
import com.trakto.traktoroute.tracking.domain.model.entities.TrackingStop;
import com.trakto.traktoroute.tracking.domain.model.enums.StopReason;
import com.trakto.traktoroute.tracking.domain.model.enums.TrackingStatus;
import com.trakto.traktoroute.tracking.domain.model.events.*;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.*;
import lombok.Getter;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Getter
public class Tracking extends AbstractDomainAggregateRoot<Tracking> {

    private static final Duration MINIMUM_STOP_DURATION =
            Duration.ofMinutes(10);

    private static final double STOP_RADIUS_METERS = 20.0;
    private static final double EARTH_RADIUS_METERS = 6_371_000.0;

    private final TrackingId trackingId;
    private final TripReferenceId tripReferenceId;

    private TrackingStatus status;
    private PositionReport lastPositionReport;

    private GeoLocation stationaryLocation;
    private Instant stationarySince;

    private final List<TrackingStop> stops;

    private Tracking(
            TrackingId trackingId,
            TripReferenceId tripReferenceId,
            TrackingStatus status,
            PositionReport lastPositionReport,
            GeoLocation stationaryLocation,
            Instant stationarySince,
            List<TrackingStop> stops
    ) {
        this.trackingId = Objects.requireNonNull(
                trackingId, "Tracking id cannot be null"
        );
        this.tripReferenceId = Objects.requireNonNull(
                tripReferenceId, "Trip reference id cannot be null"
        );
        this.status = Objects.requireNonNull(
                status, "Tracking status cannot be null"
        );

        this.lastPositionReport = lastPositionReport;
        this.stationaryLocation = stationaryLocation;
        this.stationarySince = stationarySince;

        Objects.requireNonNull(stops, "Stops cannot be null");

        if (stops.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException(
                    "Stops cannot contain null"
            );
        }

        this.stops = new ArrayList<>();

        for (TrackingStop stop : stops) {
            this.stops.add(copyStop(stop));
        }

        validateState();
    }

    public static Tracking create(TripReferenceId tripReferenceId) {
        var tracking = new Tracking(
                TrackingId.generate(),
                tripReferenceId,
                TrackingStatus.ACTIVE,
                null,
                null,
                null,
                List.of()
        );

        tracking.registerDomainEvent(
                new TrackingStartedEvent(
                        tracking.trackingId,
                        tracking.tripReferenceId,
                        Instant.now()
                )
        );

        return tracking;
    }

    public static Tracking reconstitute(
            TrackingId trackingId,
            TripReferenceId tripReferenceId,
            TrackingStatus status,
            PositionReport lastPositionReport,
            GeoLocation stationaryLocation,
            Instant stationarySince,
            List<TrackingStop> stops
    ) {
        return new Tracking(
                trackingId,
                tripReferenceId,
                status,
                lastPositionReport,
                stationaryLocation,
                stationarySince,
                stops
        );
    }

    public void registerPosition(PositionReport positionReport) {
        ensureActive();

        Objects.requireNonNull(
                positionReport, "Position report cannot be null"
        );

        if (lastPositionReport != null
                && !positionReport.recordedAt()
                .isAfter(lastPositionReport.recordedAt())) {
            throw new IllegalArgumentException(
                    "Position report must be newer than the previous report"
            );
        }

        GeoLocation location = positionReport.location();
        Instant recordedAt = positionReport.recordedAt();

        if (stationaryLocation == null) {
            beginStationaryPeriod(location, recordedAt);
        } else
            if (distanceInMeters(stationaryLocation, location) > STOP_RADIUS_METERS) {

            TrackingStop openStop = findOpenStop();

            if (openStop != null) {
                finishStop(openStop, recordedAt);
            }

            beginStationaryPeriod(location, recordedAt);
        } else {
            Duration stationaryDuration = Duration.between(stationarySince, recordedAt);

            if (stationaryDuration.compareTo(MINIMUM_STOP_DURATION) >= 0
                    && findOpenStop() == null) {

                var stop = new TrackingStop(
                        stationaryLocation,
                        stationarySince
                );

                stops.add(stop);

                registerDomainEvent(
                        new TrackingStopDetectedEvent(
                                trackingId,
                                tripReferenceId,
                                stop.getStopId(),
                                stop.getLocation(),
                                stop.getStartedAt(),
                                recordedAt
                        )
                );
            }
        }

        lastPositionReport = positionReport;
    }

    public void changeStopReason(StopId stopId, StopReason reason) {
        Objects.requireNonNull(stopId, "Stop id cannot be null");
        Objects.requireNonNull(reason, "Stop reason cannot be null");

        TrackingStop stop = stops.stream()
                .filter(item -> item.getStopId().equals(stopId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Stop does not belong to this tracking"
                ));

        StopReason previousReason = stop.getReason();

        if (previousReason == reason) {
            return;
        }

        stop.changeReason(reason);

        registerDomainEvent(
                new TrackingStopReasonChangedEvent(
                        trackingId,
                        tripReferenceId,
                        stopId,
                        previousReason,
                        reason,
                        Instant.now()
                )
        );
    }

    public void finish(Instant finishedAt) {
        Objects.requireNonNull(
                finishedAt, "Finish time cannot be null"
        );

        ensureActive();

        if (lastPositionReport != null
                && finishedAt.isBefore(lastPositionReport.recordedAt())) {
            throw new IllegalArgumentException(
                    "Finish time cannot precede the last position report"
            );
        }

        TrackingStop openStop = findOpenStop();

        if (openStop != null) {
            finishStop(openStop, finishedAt);
        }

        status = TrackingStatus.FINISHED;
        stationaryLocation = null;
        stationarySince = null;

        registerDomainEvent(
                new TrackingFinishedEvent(
                        trackingId,
                        tripReferenceId,
                        finishedAt
                )
        );
    }

    private void finishStop(TrackingStop stop, Instant endedAt) {
        stop.finish(endedAt);

        registerDomainEvent(
                new TrackingStopFinishedEvent(
                        trackingId,
                        tripReferenceId,
                        stop.getStopId(),
                        endedAt
                )
        );
    }

    private void beginStationaryPeriod(
            GeoLocation location,
            Instant recordedAt
    ) {
        stationaryLocation = location;
        stationarySince = recordedAt;
    }

    private TrackingStop findOpenStop() {
        return stops.stream()
                .filter(TrackingStop::isOpen)
                .findFirst()
                .orElse(null);
    }

    private void ensureActive() {
        if (status != TrackingStatus.ACTIVE) {
            throw new IllegalStateException(
                    "Tracking has already finished"
            );
        }
    }

    private void validateState() {
        if ((stationaryLocation == null) != (stationarySince == null)) {
            throw new IllegalArgumentException(
                    "Stationary location and time must be provided together"
            );
        }

        long distinctStopIds = stops.stream()
                .map(TrackingStop::getStopId)
                .distinct()
                .count();

        if (distinctStopIds != stops.size()) {
            throw new IllegalArgumentException(
                    "Stop ids must be unique"
            );
        }

        long openStops = stops.stream()
                .filter(TrackingStop::isOpen)
                .count();

        if (openStops > 1) {
            throw new IllegalArgumentException(
                    "Tracking cannot have multiple open stops"
            );
        }

        if (status == TrackingStatus.FINISHED
                && (openStops > 0 || stationarySince != null)) {
            throw new IllegalArgumentException(
                    "Finished tracking cannot have an open stationary period"
            );
        }

        if (status == TrackingStatus.ACTIVE
                && (lastPositionReport == null)
                != (stationarySince == null)) {
            throw new IllegalArgumentException(
                    "Active tracking position and stationary period are inconsistent"
            );
        }

        if (stationarySince != null) {
            if (lastPositionReport == null) {
                throw new IllegalArgumentException(
                        "Stationary period requires a position report"
                );
            }

            if (stationarySince.isAfter(lastPositionReport.recordedAt())) {
                throw new IllegalArgumentException(
                        "Stationary time cannot follow the last position report"
                );
            }
        }

        if (openStops == 1) {
            TrackingStop openStop = findOpenStop();

            if (stationarySince == null
                    || !openStop.getStartedAt().equals(stationarySince)
                    || !openStop.getLocation().equals(stationaryLocation)) {
                throw new IllegalArgumentException(
                        "Open stop must match the stationary period"
                );
            }
        }
    }

    private static double distanceInMeters(
            GeoLocation origin,
            GeoLocation destination
    ) {
        double originLatitude = Math.toRadians(origin.latitude());
        double destinationLatitude = Math.toRadians(destination.latitude());

        double latitudeDifference = destinationLatitude - originLatitude;

        double longitudeDifference =
                Math.toRadians(destination.longitude() - origin.longitude());

        // Haversine
        double a = Math.pow(Math.sin(latitudeDifference / 2), 2)
                        + Math.cos(originLatitude)
                        * Math.cos(destinationLatitude)
                        * Math.pow(Math.sin(longitudeDifference / 2), 2);

        a = Math.clamp(a, 0.0, 1.0);

        return EARTH_RADIUS_METERS
                * 2
                * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    }

    private static TrackingStop copyStop(TrackingStop stop) {
        return new TrackingStop(
                stop.getStopId(),
                stop.getLocation(),
                stop.getStartedAt(),
                stop.getEndedAt(),
                stop.getReason()
        );
    }

    public List<TrackingStop> getStops() {
        return stops.stream()
                .map(Tracking::copyStop)
                .toList();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/tracking/domain/repositories/TrackingRepository.java
```java
package com.trakto.traktoroute.tracking.domain.repositories;

import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;

import java.util.Optional;

public interface TrackingRepository {

    Tracking save(Tracking tripTracking);

    Optional<Tracking> findById(TrackingId trackingId);

    Optional<Tracking> findByTripReferenceId(TripReferenceId tripReferenceId);

    boolean existsByTripReferenceId(TripReferenceId tripReferenceId);

}
```

## File: src/main/java/com/trakto/traktoroute/tracking/infrastructure/persistence/jpa/adapters/TrackingRepositoryImpl.java
```java
package com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.adapters;

import com.trakto.traktoroute.tracking.domain.model.aggregates.Tracking;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TrackingId;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.tracking.domain.repositories.TrackingRepository;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.assemblers.TrackingPersistenceAssembler;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.entities.TrackingPersistenceEntity;
import com.trakto.traktoroute.tracking.infrastructure.persistence.jpa.repositories.TrackingJpaRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public class TrackingRepositoryImpl implements TrackingRepository {

    private final TrackingJpaRepository trackingJpaRepository;
    private final ApplicationEventPublisher eventPublisher;

    public TrackingRepositoryImpl(
            TrackingJpaRepository trackingJpaRepository,
            ApplicationEventPublisher eventPublisher
    ) {
        this.trackingJpaRepository = trackingJpaRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tracking> findById(TrackingId trackingId) {
        return trackingJpaRepository
                .findByTrackingId(trackingId)
                .map(TrackingPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Tracking> findByTripReferenceId(
            TripReferenceId tripReferenceId
    ) {
        return trackingJpaRepository
                .findByTripReferenceId(tripReferenceId)
                .map(TrackingPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    @Transactional
    public Tracking save(Tracking tracking) {
        Optional<TrackingPersistenceEntity> existingEntity = trackingJpaRepository
                .findByTrackingId(tracking.getTrackingId());
        Tracking saved;
        if (existingEntity.isPresent()) {
            TrackingPersistenceEntity entity = existingEntity.get();
            TrackingPersistenceAssembler.updatePersistenceFromDomain(tracking,entity);

            TrackingPersistenceEntity savedEntity = trackingJpaRepository.save(entity);
            saved = TrackingPersistenceAssembler.toDomainFromPersistence(savedEntity);
        } else {
            TrackingPersistenceEntity newEntity = TrackingPersistenceAssembler.toPersistenceFromDomain(tracking);
            TrackingPersistenceEntity savedEntity = trackingJpaRepository.save(newEntity);
            saved = TrackingPersistenceAssembler.toDomainFromPersistence(savedEntity);
        }
        tracking.domainEvents().forEach(eventPublisher::publishEvent);
        tracking.clearDomainEvents();

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByTripReferenceId(
            TripReferenceId tripReferenceId
    ) {
        return trackingJpaRepository
                .existsByTripReferenceId(tripReferenceId);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/commands/CreateTripCommand.java
```java
package com.trakto.traktoroute.trip.application.commands;

import com.trakto.traktoroute.trip.domain.model.valueobjects.*;

public record CreateTripCommand(
        DriverId driverId,
        VehicleId vehicleId,
        TripLocation origin,
        TripLocation destination,
        TripSchedule schedule) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/services/TripQueryService.java
```java
package com.trakto.traktoroute.trip.application.services;

import com.trakto.traktoroute.trip.application.queries.GetAllTripsQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripByIdQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripsByStatusQuery;
import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class TripQueryService {

    private final TripRepository tripRepository;

    public TripQueryService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    public Trip handle(GetTripByIdQuery query) {
        return tripRepository.findById(query.tripId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Trip not found")
                );
    }

    public List<Trip> handle(GetAllTripsQuery query) {
        return tripRepository.findAll();
    }

    public List<Trip> handle(GetTripsByStatusQuery query) {
        return tripRepository.findByStatus(query.status());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/events/TripCancelledEvent.java
```java
package com.trakto.traktoroute.trip.domain.model.events;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import java.time.Instant;

public record TripCancelledEvent(
        TripId tripId,
        Instant cancelledAt
) {}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/events/TripCompletedEvent.java
```java
package com.trakto.traktoroute.trip.domain.model.events;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import java.time.Instant;

public record TripCompletedEvent(
        TripId tripId,
        Instant completedAt
) {}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/events/TripCreatedEvent.java
```java
package com.trakto.traktoroute.trip.domain.model.events;

import com.trakto.traktoroute.trip.domain.model.valueobjects.DriverId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.VehicleId;

import java.time.Instant;

public record TripCreatedEvent(
        TripId tripId,
        DriverId driverId,
        VehicleId vehicleId,
        Instant occurredAt
) {}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/events/TripStartedEvent.java
```java
package com.trakto.traktoroute.trip.domain.model.events;

import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import java.time.Instant;

public record TripStartedEvent(
        TripId tripId,
        Instant startedAt
) {}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/TripId.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;

import java.util.UUID;

public record TripId(UUID value){
    public TripId {
        if (value == null)
            throw new IllegalArgumentException("TripId cannot be null");
    }
    public static TripId generate(){
        return new TripId(UUID.randomUUID());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/TripLocation.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;

import java.math.BigDecimal;

public record TripLocation (String address,
                            BigDecimal latitude,
                            BigDecimal longitude){

    private static final BigDecimal MIN_LATITUDE = BigDecimal.valueOf(-90);
    private static final BigDecimal MAX_LATITUDE = BigDecimal.valueOf(90);

    private static final BigDecimal MIN_LONGITUDE = BigDecimal.valueOf(-180);
    private static final BigDecimal MAX_LONGITUDE = BigDecimal.valueOf(180);


    public TripLocation{
        if(address == null || address.isBlank()){
            throw new IllegalArgumentException("Invalid trip location");
        }
        if(latitude == null || latitude.compareTo(MIN_LATITUDE) < 0 || latitude.compareTo(MAX_LATITUDE) > 0){
            throw new IllegalArgumentException("Invalid trip location");
        }
        if(longitude == null || longitude.compareTo(MIN_LONGITUDE) < 0 || longitude.compareTo(MAX_LONGITUDE) > 0){
            throw new IllegalArgumentException("Invalid trip location");
        }
        address = address.trim();
    }

}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/TripRoutePlan.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;

import java.math.BigDecimal;
import java.time.Instant;

public record TripRoutePlan(BigDecimal distanceKm,
                            int durationMinutes,
                            String routeReference,
                            Instant calculatedAt) {
    public TripRoutePlan {
        if (distanceKm == null || distanceKm.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Distance must be greater than zero");
        }
        if (durationMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero");
        }
        if (routeReference == null || routeReference.isBlank()) {
            throw new IllegalArgumentException("Route reference cannot be null or blank");
        }
        if (calculatedAt == null) {
            throw new IllegalArgumentException("Calculated at cannot be null");
        }

        routeReference = routeReference.trim();
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/embeddables/TripLocationPersistenceEmbeddable.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class TripLocationPersistenceEmbeddable {

    @Column(name = "address", nullable = false, length = 255)
    private String address;

    @Column(name = "latitude", nullable = false, precision = 9, scale = 6)
    private BigDecimal latitude;

    @Column(name = "longitude", nullable = false, precision = 9, scale = 6)
    private BigDecimal longitude;

    public TripLocationPersistenceEmbeddable(String address,
                                             BigDecimal latitude,
                                             BigDecimal longitude) {
        this.address = address;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/embeddables/TripSchedulePersistenceEmbeddable.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class TripSchedulePersistenceEmbeddable {

    @Column(name = "scheduled_at", nullable = false)
    private Instant scheduledAt;

    @Column(name = "started_at")
    private Instant startedAt;

    @Column(name = "completed_at")
    private Instant completedAt;

    @Column(name = "cancelled_at")
    private Instant cancelledAt;

    public TripSchedulePersistenceEmbeddable(Instant scheduledAt,
                                             Instant startedAt,
                                             Instant completedAt,
                                             Instant cancelledAt) {
        this.scheduledAt = scheduledAt;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.cancelledAt = cancelledAt;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/resources/requests/CreateTripRequest.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.resources.requests;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Schema(name = "CreateTripRequest",
        description = "Request to create a new trip")
public record CreateTripRequest(

        @Schema(description = "Driver unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440001")
        UUID driverId,

        @Schema(description = "Vehicle unique identifier",
                example = "550e8400-e29b-41d4-a716-446655440002")
        UUID vehicleId,

        @Schema(description = "Trip origin address",
                example = "Santa Anita, Lima")
        String originAddress,

        @Schema(description = "Trip origin latitude",
                example = "-12.043")
        BigDecimal originLatitude,

        @Schema(description = "Trip origin longitude",
                example = "-76.971")
        BigDecimal originLongitude,

        @Schema(description = "Trip destination address",
                example = "Miraflores, Lima")
        String destinationAddress,

        @Schema(description = "Trip destination latitude",
                example = "-12.121")
        BigDecimal destinationLatitude,

        @Schema(description = "Trip destination longitude",
                example = "-77.029")
        BigDecimal destinationLongitude,

        @Schema(description = "Scheduled trip start time",
                example = "2026-09-25T14:00:00Z")
        Instant scheduledAt,

        @Schema(description = "Date and time when the route was calculated",
                example = "2026-09-24T18:00:00Z")
        Instant calculatedAt
) {
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/transform/CancelTripCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.transform;

import com.trakto.traktoroute.trip.application.commands.CancelTripCommand;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CancelTripRequest;

import java.util.UUID;

public class CancelTripCommandFromRequestAssembler {

    private CancelTripCommandFromRequestAssembler() {}

    public static CancelTripCommand toCommand(UUID tripId,
                                              CancelTripRequest request) {
        return new CancelTripCommand(
                new TripId(tripId),
                request.cancelledAt());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/transform/CompleteTripCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.transform;

import com.trakto.traktoroute.trip.application.commands.CompleteTripCommand;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CompleteTripRequest;

import java.util.UUID;

public class CompleteTripCommandFromRequestAssembler {

    private CompleteTripCommandFromRequestAssembler() {}

    public static CompleteTripCommand toCommand(UUID tripId,
                                                CompleteTripRequest request) {

        return new CompleteTripCommand(
                new TripId(tripId),
                request.completedAt());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/transform/StartTripCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.transform;

import com.trakto.traktoroute.trip.application.commands.StartTripCommand;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.StartTripRequest;

import java.util.UUID;

public class StartTripCommandFromRequestAssembler {

    private StartTripCommandFromRequestAssembler() {}

    public static StartTripCommand toCommand(UUID tripId,
                                              StartTripRequest request) {

        return new StartTripCommand(
                new TripId(tripId),
                request.startedAt());
    }
}
```

## File: src/main/java/com/trakto/traktoroute/TraktoRouteApplication.java
```java
package com.trakto.traktoroute;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class TraktoRouteApplication {

    public static void main(String[] args) {
        SpringApplication.run(TraktoRouteApplication.class, args);
    }

}
```

## File: src/main/java/com/trakto/traktoroute/fleet/domain/model/aggregates/Vehicle.java
```java
package com.trakto.traktoroute.fleet.domain.model.aggregates;

import com.trakto.traktoroute.fleet.domain.model.events.vehicle.VehicleActivatedEvent;
import com.trakto.traktoroute.fleet.domain.model.events.vehicle.VehicleCreatedEvent;
import com.trakto.traktoroute.fleet.domain.model.events.vehicle.VehicleDeactivatedEvent;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.shared.domain.models.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Vehicle extends AbstractDomainAggregateRoot<Vehicle> {

    private VehicleId id;
    private PlateNumber plateNumber;
    private VehicleCapacity capacity;
    private VehicleStatus status;

    private Vehicle(
            VehicleId id,
            PlateNumber plateNumber,
            VehicleCapacity capacity,
            VehicleStatus status
    ) {
        this.id = Objects.requireNonNull(id,"Vehicle id cannot be null");
        this.plateNumber = Objects.requireNonNull(plateNumber,"Plate number cannot be null");
        this.capacity = Objects.requireNonNull(capacity,"Vehicle capacity cannot be null");
        this.status = Objects.requireNonNull(status,"Vehicle status cannot be null");
    }

    public static Vehicle create(PlateNumber plateNumber,
                                 VehicleCapacity capacity) {
        var vehicle = new Vehicle(
                VehicleId.generate(),
                plateNumber,
                capacity,
                VehicleStatus.ACTIVE
        );
        vehicle.registerDomainEvent(
                new VehicleCreatedEvent(
                        vehicle.id,
                        Instant.now())
        );

        return vehicle;
    }

    public static Vehicle reconstruct(
            VehicleId id,
            PlateNumber plateNumber,
            VehicleCapacity capacity,
            VehicleStatus status
    ) {
        return new Vehicle(
                id,
                plateNumber,
                capacity,
                status
        );
    }

    public void activate() {
        if (status == VehicleStatus.ACTIVE) {
            throw new IllegalStateException("Vehicle is already active");
        }

        status = VehicleStatus.ACTIVE;

        registerDomainEvent(
                new VehicleActivatedEvent(
                    id,
                    Instant.now()));
    }

    public void deactivate() {
        if (status == VehicleStatus.INACTIVE) {
            throw new IllegalStateException("Vehicle is already inactive");
        }

        status = VehicleStatus.INACTIVE;

        registerDomainEvent(
                new VehicleDeactivatedEvent(
                    id,
                    Instant.now()));
    }

    public void changePlateNumber(PlateNumber plateNumber) {
        this.plateNumber = Objects.requireNonNull(plateNumber, "Plate number cannot be null");
    }

    public boolean isActive() {
        return status == VehicleStatus.ACTIVE;
    }

    public void changeCapacity(VehicleCapacity capacity) {
        this.capacity = Objects.requireNonNull(
                capacity,
                "Vehicle capacity cannot be null"
        );
    }

}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/adapters/driver/DriverRepositoryIml.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.adapters.driver;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.domain.model.enums.DriverStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.DriverId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.domain.repositories.DriverRepository;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.assemblers.driver.DriverPersistenceAssembler;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.entities.driver.DriverPersistenceEntity;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.driver.DriverPersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DriverRepositoryIml implements DriverRepository {

    private final DriverPersistenceRepository driverPersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public DriverRepositoryIml(DriverPersistenceRepository driverPersistenceRepository,
                               ApplicationEventPublisher eventPublisher) {
        this.driverPersistenceRepository = driverPersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Driver save(Driver driver) {

        Optional<DriverPersistenceEntity> existingEntity = driverPersistenceRepository.findByDriverId(driver.getId());

        Driver saved;

        if (existingEntity.isPresent()) {
            var entity = existingEntity.get();

            DriverPersistenceAssembler.updatePersistenceFromDomain(
                    driver,
                    entity);

            var savedEntity = driverPersistenceRepository.save(entity);
            saved = DriverPersistenceAssembler.toDomainFromPersistence(savedEntity);
        } else {
            var newEntity = DriverPersistenceAssembler.toPersistenceFromDomain(driver);
            var savedEntity = driverPersistenceRepository.save(newEntity);
            saved = DriverPersistenceAssembler.toDomainFromPersistence(savedEntity);

        }
        driver.domainEvents().forEach(eventPublisher::publishEvent);
        driver.clearDomainEvents();

        return saved;

    }


    @Override
    public Optional<Driver> findById(DriverId driverId) {
        return driverPersistenceRepository.findByDriverId(driverId)
                .map(DriverPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public Optional<Driver> findByProfileId(ProfileId profileId) {
        return driverPersistenceRepository.findByProfileId(profileId)
                .map(DriverPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Driver> findAll() {
        return driverPersistenceRepository.findAll()
                .stream()
                .map(DriverPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public List<Driver> findByStatus(DriverStatus status) {
        return driverPersistenceRepository.findByStatus(status)
                .stream()
                .map(DriverPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public boolean existsById(DriverId driverId) {
        return driverPersistenceRepository.existsByDriverId(driverId);
    }

    @Override
    public boolean existsByProfileId(ProfileId profileId) {
        return driverPersistenceRepository.existsByProfileId(profileId);
    }

    @Override
    public boolean existsByLicenseNumber(LicenseNumber licenseNumber) {
        return driverPersistenceRepository.existsByLicenseNumber(licenseNumber);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/fleet/infrastructure/persistence/jpa/adapters/vehicle/VehicleRepositoryIml.java
```java
package com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.adapters.vehicle;

import com.trakto.traktoroute.fleet.domain.model.aggregates.Vehicle;
import com.trakto.traktoroute.fleet.domain.model.enums.VehicleStatus;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId;
import com.trakto.traktoroute.fleet.domain.repositories.VehicleRepository;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.assemblers.vehicle.VehiclePersistenceAssembler;
import com.trakto.traktoroute.fleet.infrastructure.persistence.jpa.repositories.vehicle.VehiclePersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class VehicleRepositoryIml implements VehicleRepository {

    private final VehiclePersistenceRepository vehicleRepositoryIml;
    private final ApplicationEventPublisher eventPublisher;

    public VehicleRepositoryIml(VehiclePersistenceRepository vehicleRepositoryIml,
                                ApplicationEventPublisher eventPublisher) {
        this.vehicleRepositoryIml = vehicleRepositoryIml;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Vehicle save(Vehicle vehicle) {

        var existingEntity = vehicleRepositoryIml.findByVehicleId(vehicle.getId());

        Vehicle saved;

        if (existingEntity.isPresent()) {

            var entity = existingEntity.get();
            VehiclePersistenceAssembler.updatePersistenceFromDomain(
                    vehicle,
                    entity
            );

            var savedEntity = vehicleRepositoryIml.save(entity);
            saved = VehiclePersistenceAssembler.toDomainFromPersistence(savedEntity);
        }else {
            var newEntity = VehiclePersistenceAssembler.toPersistenceFromDomain(vehicle);
            var savedEntity = vehicleRepositoryIml.save(newEntity);
            saved = VehiclePersistenceAssembler.toDomainFromPersistence(savedEntity);
        }

        vehicle.domainEvents().forEach(eventPublisher::publishEvent);
        vehicle.clearDomainEvents();
        return saved;
    }

    @Override
    public Optional<Vehicle> findById(VehicleId vehicleId) {
        return vehicleRepositoryIml
                .findByVehicleId(vehicleId)
                .map(VehiclePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<Vehicle> findAll() {
        return vehicleRepositoryIml
                .findAll()
                .stream()
                .map(VehiclePersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public List<Vehicle> findByStatus(VehicleStatus status) {
        return vehicleRepositoryIml
                .findByStatus(status)
                .stream()
                .map(VehiclePersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public boolean existsById(VehicleId vehicleId) {
        return vehicleRepositoryIml.existsByVehicleId(vehicleId);
    }

    @Override
    public boolean existsByPlateNumber(PlateNumber plateNumber) {
        return vehicleRepositoryIml.existsByPlateNumber(plateNumber);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/application/result/ApplicationError.java
```java
package com.trakto.traktoroute.shared.application.result;

import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;

@NullMarked
public record ApplicationError(
        String code,
        String message,
        @Nullable String details) {

    public ApplicationError(String code, String message) {
        this(code, message, null);
    }

    public static ApplicationError validationError(String fieldOrConcept, String reason) {
        return new ApplicationError(
                "VALIDATION_ERROR",
                "Validation failed: %s".formatted(fieldOrConcept),
                reason);
    }

    public static ApplicationError notFound(String resourceType, String identifier) {
        return new ApplicationError(
                "%s_NOT_FOUND".formatted(resourceType.toUpperCase()),
                "%s not found: %s".formatted(resourceType, identifier),
                null);
    }

    public static ApplicationError businessRuleViolation(String rule, String reason) {
        return new ApplicationError(
                "BUSINESS_RULE_VIOLATION",
                "Business rule violation: %s".formatted(rule),
                reason);
    }

    public static ApplicationError conflict(String resource, String reason) {
        return new ApplicationError(
                "%s_CONFLICT".formatted(resource.toUpperCase()),
                "Conflict with %s".formatted(resource),
                reason);
    }

    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError(
                "UNEXPECTED_ERROR",
                "Unexpected error in %s".formatted(context),
                reason);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/valueobjects/TripSchedule.java
```java
package com.trakto.traktoroute.trip.domain.model.valueobjects;

import org.jspecify.annotations.Nullable;

import java.time.Instant;
import java.util.Objects;

public record TripSchedule(
        Instant scheduledAt,
        @Nullable Instant startedAt,
        @Nullable Instant completedAt,
        @Nullable Instant cancelledAt
) {

    public TripSchedule {

        if (scheduledAt == null) {
            throw new IllegalArgumentException("ScheduledAt cannot be null");
        }

        if (completedAt != null && startedAt == null) {
            throw new IllegalArgumentException("Trip cannot be completed without being started");
        }

        if (startedAt != null
                && completedAt != null
                && completedAt.isBefore(startedAt)) {
            throw new IllegalArgumentException("CompletedAt cannot be before startedAt");
        }

        if (startedAt != null
                && cancelledAt != null
                && cancelledAt.isBefore(startedAt)) {

            throw new IllegalArgumentException("CancelledAt cannot be before startedAt");
        }

        if (completedAt != null && cancelledAt != null) {
            throw new IllegalArgumentException("Trip cannot be both completed and cancelled");
        }
    }

    public static TripSchedule scheduled(Instant scheduledAt) {
        return new TripSchedule(
                scheduledAt,
                null,
                null,
                null
        );
    }

    public TripSchedule start(Instant startedAt) {
        Objects.requireNonNull(startedAt);

        if (this.startedAt != null) {
            throw new IllegalStateException("Trip has already started");
        }

        if (cancelledAt != null) {
            throw new IllegalStateException("Cancelled trip cannot be started");
        }

        return new TripSchedule(
                scheduledAt,
                startedAt,
                completedAt,
                cancelledAt
        );
    }

    public TripSchedule complete(Instant completedAt) {
        Objects.requireNonNull(completedAt);

        if (startedAt == null) {
            throw new IllegalStateException("Trip has not started");
        }

        if (this.completedAt != null) {
            throw new IllegalStateException("Trip has already been completed");
        }

        if (cancelledAt != null) {
            throw new IllegalStateException("Cancelled trip cannot be completed");
        }

        return new TripSchedule(
                scheduledAt,
                startedAt,
                completedAt,
                cancelledAt
        );
    }

    public TripSchedule cancel(Instant cancelledAt) {
        Objects.requireNonNull(cancelledAt);

        if (this.cancelledAt != null) {
            throw new IllegalStateException("Trip has already been cancelled");
        }

        if (completedAt != null) {
            throw new IllegalStateException("Completed trip cannot be cancelled");
        }

        if (startedAt != null && cancelledAt.isBefore(startedAt)) {

            throw new IllegalArgumentException("Cancellation cannot be before trip start");
        }

        return new TripSchedule(
                scheduledAt,
                startedAt,
                completedAt,
                cancelledAt
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/repositories/TripRepository.java
```java
package com.trakto.traktoroute.trip.domain.repositories;

import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;

import java.util.List;
import java.util.Optional;

public interface TripRepository {

    Optional<Trip> findById(TripId tripId);
    List<Trip> findAll();
    List<Trip> findByStatus(TripStatus status);
    Trip save(Trip trip);
    boolean existsById(TripId tripId);
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/embeddables/TripRoutePlanPersistenceEmbeddable.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class TripRoutePlanPersistenceEmbeddable {

    @Column(name = "route_distance_km", nullable = false)
    private BigDecimal distanceKm;

    @Column(name = "route_duration_minutes", nullable = false)
    private Integer durationMinutes;

    @Column(name = "route_reference", nullable = false, columnDefinition = "LONGTEXT")
    private String routeReference;

    @Column(name = "route_calculated_at", nullable = false)
    private Instant calculatedAt;

    public TripRoutePlanPersistenceEmbeddable(BigDecimal distanceKm,
                                              Integer durationMinutes,
                                              String routeReference,
                                              Instant calculatedAt) {
        this.distanceKm = distanceKm;
        this.durationMinutes = durationMinutes;
        this.routeReference = routeReference;
        this.calculatedAt = calculatedAt;
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/controllers/TripCommandController.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.controllers;

import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import com.trakto.traktoroute.trip.application.services.TripCommandService;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CancelTripRequest;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CompleteTripRequest;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CreateTripRequest;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.StartTripRequest;
import com.trakto.traktoroute.trip.interfaces.rest.transform.CancelTripCommandFromRequestAssembler;
import com.trakto.traktoroute.trip.interfaces.rest.transform.CompleteTripCommandFromRequestAssembler;
import com.trakto.traktoroute.trip.interfaces.rest.transform.CreateTripCommandFromRequestAssembler;
import com.trakto.traktoroute.trip.interfaces.rest.transform.StartTripCommandFromRequestAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trips")
@Tag(name = "Trip - Command",
        description = "Trip management")
public class TripCommandController {

    private final TripCommandService tripCommandService;

    public TripCommandController(TripCommandService tripCommandService) {
        this.tripCommandService = tripCommandService;
    }

    @PostMapping
    @Operation(
            summary = "Create a trip",
            description = "Creates a new trip with the provided trip information"
    )
    public ResponseEntity<?> createTrip(
            @RequestBody CreateTripRequest request
    ) {
        var command =
                CreateTripCommandFromRequestAssembler.toCommand(request);

        var result = tripCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                tripId -> Map.of("tripId", tripId.value()),
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/{tripId}/start")
    @Operation(
            summary = "Start a trip",
            description = "Starts a scheduled trip using its unique identifier"
    )
    public ResponseEntity<?> startTrip(
            @PathVariable UUID tripId,
            @RequestBody StartTripRequest request
    ) {
        var command =
                StartTripCommandFromRequestAssembler.toCommand(tripId, request);

        var result = tripCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }

    @PatchMapping("/{tripId}/complete")
    @Operation(
            summary = "Complete a trip",
            description = "Marks an in-progress trip as completed"
    )
    public ResponseEntity<?> completeTrip(
            @PathVariable UUID tripId,
            @RequestBody CompleteTripRequest request
    ) {
        var command =
                CompleteTripCommandFromRequestAssembler.toCommand(tripId, request);

        var result = tripCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }

    @PatchMapping("/{tripId}/cancel")
    @Operation(
            summary = "Cancel a trip",
            description = "Cancels a trip using its unique identifier"
    )
    public ResponseEntity<?> cancelTrip(
            @PathVariable UUID tripId,
            @RequestBody CancelTripRequest request
    ) {
        var command =
                CancelTripCommandFromRequestAssembler.toCommand(tripId, request);

        var result = tripCommandService.handle(command);

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                ignored -> null,
                HttpStatus.NO_CONTENT
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/transform/CreateTripCommandFromRequestAssembler.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.transform;

import com.trakto.traktoroute.trip.application.commands.CreateTripCommand;
import com.trakto.traktoroute.trip.domain.model.valueobjects.DriverId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripLocation;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripRoutePlan;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripSchedule;
import com.trakto.traktoroute.trip.domain.model.valueobjects.VehicleId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.requests.CreateTripRequest;

public class CreateTripCommandFromRequestAssembler {

    private CreateTripCommandFromRequestAssembler() {}

    public static CreateTripCommand toCommand(CreateTripRequest request) {

        var driverId = new DriverId(request.driverId());

        var vehicleId = new VehicleId(request.vehicleId());

        var origin = new TripLocation(
                request.originAddress(),
                request.originLatitude(),
                request.originLongitude());

        var destination = new TripLocation(
                request.destinationAddress(),
                request.destinationLatitude(),
                request.destinationLongitude());

        var schedule = new TripSchedule(
                request.scheduledAt(),
                null,
                null,
                null);


        return new CreateTripCommand(driverId,
                                    vehicleId,
                                    origin,
                                    destination,
                                    schedule);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/shared/infrastructure/documentation/openapi/configuration/OpenApiConfiguration.java
```java
package com.trakto.traktoroute.shared.infrastructure.documentation.openapi.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfiguration {
    @Value("${documentation.application.title}")
    String applicationName;

    @Value("${documentation.application.description}")
    String applicationDescription;

    @Value("${documentation.application.version}")
    String applicationVersion;

    @Bean
    public OpenAPI platformOpenApi(){
        return new OpenAPI()
                .info(new Info()
                        .title(this.applicationName)
                        .description(this.applicationDescription)
                        .version(this.applicationVersion)
                        .contact(new Contact()
                                .name("Trakto")
                                .url("https://github.com/1ACC0238-2620-4939"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("https://trakto-backend.onrender.com")
                                .description("Local Development Environment")));
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/application/services/TripCommandService.java
```java
package com.trakto.traktoroute.trip.application.services;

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

        if (!fleetAvailabilityPort.canAssignDriver(
                command.driverId().value())) {

            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Trip",
                            "Driver does not exist or is inactive"
                    )
            );
        }

        if (!fleetAvailabilityPort.canAssignVehicle(
                command.vehicleId().value())) {

            return Result.failure(
                    ApplicationError.businessRuleViolation(
                            "Trip",
                            "Vehicle does not exist or is inactive"
                    )
            );
        }

        var routePlanResult = routePlanningPort.planRoute(
                command.origin(),
                command.destination()
        );

        if (routePlanResult.isFailure()) {
            return routePlanResult.map(plan -> null);
        }

        TripRoutePlan routePlan = routePlanResult.getOrElse(null);

        Trip trip;

        try {
            trip = Trip.create(
                    command.driverId(),
                    command.vehicleId(),
                    command.origin(),
                    command.destination(),
                    command.schedule(),
                    routePlan
            );
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Trip", e.getMessage()
                    )
            );
        }

        Trip savedTrip = tripRepository.save(trip);

        return Result.success(savedTrip.getId());
    }

    @Transactional
    public Result<Void, ApplicationError> handle(
            StartTripCommand command
    ) {
        var tripOptional = tripRepository.findById(command.tripId());

        if (tripOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound("Trip", "Trip not found")
            );
        }

        Trip trip = tripOptional.get();

        try {
            trip.start(command.startedAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Trip", e.getMessage()
                    )
            );
        }

        var trackingResult = trackingManagementPort.startTracking(
                trip.getId().value()
        );

        if (trackingResult.isFailure()) {
            return trackingResult;
        }

        tripRepository.save(trip);

        return Result.success(null);
    }

    @Transactional
    public Result<Void, ApplicationError> handle(
            CompleteTripCommand command
    ) {
        var tripOptional = tripRepository.findById(command.tripId());

        if (tripOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound("Trip", "Trip not found")
            );
        }

        Trip trip = tripOptional.get();

        try {
            trip.complete(command.completedAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Trip", e.getMessage()
                    )
            );
        }

        var trackingResult = trackingManagementPort.finishTracking(
                trip.getId().value()
        );

        if (trackingResult.isFailure()) {
            return trackingResult;
        }

        tripRepository.save(trip);

        return Result.success(null);
    }

    @Transactional
    public Result<Void, ApplicationError> handle(
            CancelTripCommand command
    ) {
        var tripOptional = tripRepository.findById(command.tripId());

        if (tripOptional.isEmpty()) {
            return Result.failure(
                    ApplicationError.notFound("Trip", "Trip not found")
            );
        }

        Trip trip = tripOptional.get();

        boolean wasInProgress =
                trip.getStatus() == TripStatus.IN_PROGRESS;

        try {
            trip.cancel(command.cancelledAt());
        } catch (IllegalArgumentException | IllegalStateException e) {
            return Result.failure(
                    ApplicationError.validationError(
                            "Trip", e.getMessage()
                    )
            );
        }

        if (wasInProgress) {

            var trackingResult =
                    trackingManagementPort.finishTracking(
                            trip.getId().value()
                    );

            if (trackingResult.isFailure()) {
                return trackingResult;
            }
        }

        tripRepository.save(trip);

        return Result.success(null);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/domain/model/aggregates/Trip.java
```java
package com.trakto.traktoroute.trip.domain.model.aggregates;

import com.trakto.traktoroute.shared.domain.models.aggregates.AbstractDomainAggregateRoot;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.events.*;
import com.trakto.traktoroute.trip.domain.model.valueobjects.*;
import lombok.Getter;

import java.time.Instant;
import java.util.Objects;

@Getter
public class Trip extends AbstractDomainAggregateRoot<Trip> {

    private final TripId id;

    private DriverId driverId;
    private VehicleId vehicleId;

    private TripLocation origin;
    private TripLocation destination;

    private TripStatus status;
    private TripSchedule schedule;
    private TripRoutePlan routePlan;

    private Trip(
            TripId id,
            DriverId driverId,
            VehicleId vehicleId,
            TripLocation origin,
            TripLocation destination,
            TripStatus status,
            TripSchedule schedule,
            TripRoutePlan routePlan
    ) {
        this.id = Objects.requireNonNull(
                id, "Trip id cannot be null"
        );
        this.driverId = Objects.requireNonNull(
                driverId, "Driver id cannot be null"
        );
        this.vehicleId = Objects.requireNonNull(
                vehicleId, "Vehicle id cannot be null"
        );
        this.origin = Objects.requireNonNull(
                origin, "Origin cannot be null"
        );
        this.destination = Objects.requireNonNull(
                destination, "Destination cannot be null"
        );
        this.status = Objects.requireNonNull(
                status, "Trip status cannot be null"
        );
        this.schedule = Objects.requireNonNull(
                schedule, "Trip schedule cannot be null"
        );
        this.routePlan = Objects.requireNonNull(
                routePlan, "Trip route plan cannot be null"
        );
    }

    public static Trip create(
            DriverId driverId,
            VehicleId vehicleId,
            TripLocation origin,
            TripLocation destination,
            TripSchedule schedule,
            TripRoutePlan routePlan
    ) {
        var trip = new Trip(
                TripId.generate(),
                driverId,
                vehicleId,
                origin,
                destination,
                TripStatus.SCHEDULED,
                schedule,
                routePlan
        );

        trip.registerDomainEvent(
                new TripCreatedEvent(
                        trip.id,
                        driverId,
                        vehicleId,
                        Instant.now()
                )
        );

        return trip;
    }

    public static Trip reconstitute(
            TripId id,
            DriverId driverId,
            VehicleId vehicleId,
            TripLocation origin,
            TripLocation destination,
            TripStatus status,
            TripSchedule schedule,
            TripRoutePlan routePlan
    ) {
        return new Trip(
                id,
                driverId,
                vehicleId,
                origin,
                destination,
                status,
                schedule,
                routePlan
        );
    }

    public void start(Instant startedAt) {
        Objects.requireNonNull(
                startedAt, "Start time cannot be null"
        );

        if (status != TripStatus.SCHEDULED) {
            throw new IllegalStateException(
                    "Only scheduled trips can be started"
            );
        }

        this.schedule = schedule.start(startedAt);
        this.status = TripStatus.IN_PROGRESS;

        registerDomainEvent(
                new TripStartedEvent(id, startedAt)
        );
    }

    public void complete(Instant completedAt) {
        Objects.requireNonNull(
                completedAt, "Completion time cannot be null"
        );

        if (status != TripStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Only trips in progress can be completed"
            );
        }

        this.schedule = schedule.complete(completedAt);
        this.status = TripStatus.COMPLETED;

        registerDomainEvent(
                new TripCompletedEvent(id, completedAt)
        );
    }

    public void cancel(Instant cancelledAt) {
        Objects.requireNonNull(
                cancelledAt, "Cancellation time cannot be null"
        );

        if (status == TripStatus.COMPLETED) {
            throw new IllegalStateException(
                    "Completed trip cannot be cancelled"
            );
        }

        if (status == TripStatus.CANCELLED) {
            throw new IllegalStateException(
                    "Trip is already cancelled"
            );
        }

        this.schedule = schedule.cancel(cancelledAt);
        this.status = TripStatus.CANCELLED;

        registerDomainEvent(
                new TripCancelledEvent(id, cancelledAt)
        );
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/adapters/TripRepositoryImpl.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.adapters;

import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.assemblers.TripPersistenceAssembler;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.entities.TripPersistenceEntity;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.repositories.TripPersistenceRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public class TripRepositoryImpl implements TripRepository {

    private final TripPersistenceRepository tripPersistenceRepository;
    private final ApplicationEventPublisher eventPublisher;

    public TripRepositoryImpl(TripPersistenceRepository tripPersistenceRepository,
                              ApplicationEventPublisher eventPublisher) {
        this.tripPersistenceRepository = tripPersistenceRepository;
        this.eventPublisher = eventPublisher;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Trip> findById(TripId tripId) {
        return tripPersistenceRepository
                .findByTripId(tripId)
                .map(TripPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Trip> findAll() {
        return tripPersistenceRepository
                .findAll()
                .stream()
                .map(TripPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Trip> findByStatus(TripStatus status) {
        return tripPersistenceRepository
                .findByStatus(status)
                .stream()
                .map(TripPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    @Transactional
    public Trip save(Trip trip) {
        Optional<TripPersistenceEntity> existingEntity =
                tripPersistenceRepository.findByTripId(trip.getId());

        Trip saved;

        if (existingEntity.isPresent()) {
            TripPersistenceEntity entity = existingEntity.get();
            TripPersistenceAssembler.updatePersistenceFromDomain(trip, entity);

            TripPersistenceEntity savedEntity = tripPersistenceRepository.save(entity);
            saved = TripPersistenceAssembler.toDomainFromPersistence(savedEntity);
        } else {
            TripPersistenceEntity newEntity =
                    TripPersistenceAssembler.toPersistenceFromDomain(trip);

            TripPersistenceEntity savedEntity = tripPersistenceRepository.save(newEntity);
            saved = TripPersistenceAssembler.toDomainFromPersistence(savedEntity);
        }

        trip.domainEvents().forEach(eventPublisher::publishEvent);
        trip.clearDomainEvents();

        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsById(TripId tripId) {
        return tripPersistenceRepository.existsByTripId(tripId);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/entities/TripPersistenceEntity.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.entities;

import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.DriverId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.domain.model.valueobjects.VehicleId;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters.DriverIdPersistenceConverter;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters.TripIdPersistenceConverter;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.converters.VehicleIdPersistenceConverter;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripLocationPersistenceEmbeddable;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripRoutePlanPersistenceEmbeddable;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripSchedulePersistenceEmbeddable;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "trips")
@Getter
@Setter
@NoArgsConstructor
public class TripPersistenceEntity extends AuditableAbstractPersistenceEntity {

    @Convert(converter = TripIdPersistenceConverter.class)
    @Column(name = "trip_id",
            nullable = false,
            unique = true,
            updatable = false)
    private TripId tripId;

    @Convert(converter = DriverIdPersistenceConverter.class)
    @Column(name = "driver_id", nullable = false)
    private DriverId driverId;

    @Convert(converter = VehicleIdPersistenceConverter.class)
    @Column(name = "vehicle_id", nullable = false)
    private VehicleId vehicleId;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "address",
                    column = @Column(
                            name = "origin_address",
                            nullable = false
                    )
            ),
            @AttributeOverride(
                    name = "latitude",
                    column = @Column(
                            name = "origin_latitude",
                            nullable = false
                    )
            ),
            @AttributeOverride(
                    name = "longitude",
                    column = @Column(
                            name = "origin_longitude",
                            nullable = false
                    )
            )
    })
    private TripLocationPersistenceEmbeddable origin;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(
                    name = "address",
                    column = @Column(
                            name = "destination_address",
                            nullable = false
                    )
            ),
            @AttributeOverride(
                    name = "latitude",
                    column = @Column(
                            name = "destination_latitude",
                            nullable = false
                    )
            ),
            @AttributeOverride(
                    name = "longitude",
                    column = @Column(
                            name = "destination_longitude",
                            nullable = false
                    )
            )
    })
    private TripLocationPersistenceEmbeddable destination;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private TripStatus status;

    @Embedded
    private TripSchedulePersistenceEmbeddable schedule;

    @Embedded
    private TripRoutePlanPersistenceEmbeddable routePlan;
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/repositories/TripPersistenceRepository.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.entities.TripPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TripPersistenceRepository
        extends JpaRepository<TripPersistenceEntity, Long> {

    Optional<TripPersistenceEntity> findByTripId(TripId tripId);

    List<TripPersistenceEntity> findByStatus(TripStatus status);

    boolean existsByTripId(TripId tripId);
}
```

## File: src/main/java/com/trakto/traktoroute/trip/interfaces/rest/controllers/TripQueryController.java
```java
package com.trakto.traktoroute.trip.interfaces.rest.controllers;

import com.trakto.traktoroute.trip.application.queries.GetAllTripsQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripByIdQuery;
import com.trakto.traktoroute.trip.application.queries.GetTripsByStatusQuery;
import com.trakto.traktoroute.trip.application.services.TripQueryService;
import com.trakto.traktoroute.trip.domain.model.enums.TripStatus;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripId;
import com.trakto.traktoroute.trip.interfaces.rest.resources.responses.TripResponse;
import com.trakto.traktoroute.trip.interfaces.rest.transform.TripResponseFromEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Locale;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/trips")
@Tag(name = "Trip - Queries",
        description = "Trip management")
public class TripQueryController {

    private final TripQueryService tripQueryService;

    public TripQueryController(TripQueryService tripQueryService) {
        this.tripQueryService = tripQueryService;
    }

    @GetMapping
    @Operation(
            summary = "Get all trips",
            description = "Returns all registered trips"
    )
    public ResponseEntity<List<TripResponse>> getAllTrips() {
        var trips = tripQueryService.handle(new GetAllTripsQuery());

        var responses = trips.stream()
                .map(TripResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{tripId}")
    @Operation(
            summary = "Get trip by ID",
            description = "Returns a specific trip using its unique identifier"
    )
    public ResponseEntity<TripResponse> getTripById(
            @PathVariable UUID tripId
    ) {
        var query = new GetTripByIdQuery(new TripId(tripId));

        var trip = tripQueryService.handle(query);

        return ResponseEntity.ok(
                TripResponseFromEntityAssembler.toResponse(trip)
        );
    }

    @GetMapping("/status/{status}")
    @Operation(
            summary = "Get trips by status",
            description = "Returns all trips that match the specified status"
    )
    public ResponseEntity<List<TripResponse>> getTripsByStatus(
            @PathVariable String status
    ) {
        var query = new GetTripsByStatusQuery(
                TripStatus.valueOf(status.toUpperCase(Locale.ROOT))
        );

        var trips = tripQueryService.handle(query);

        var responses = trips.stream()
                .map(TripResponseFromEntityAssembler::toResponse)
                .toList();

        return ResponseEntity.ok(responses);
    }
}
```

## File: src/main/java/com/trakto/traktoroute/trip/infrastructure/persistence/jpa/assemblers/TripPersistenceAssembler.java
```java
package com.trakto.traktoroute.trip.infrastructure.persistence.jpa.assemblers;

import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripLocation;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripRoutePlan;
import com.trakto.traktoroute.trip.domain.model.valueobjects.TripSchedule;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripLocationPersistenceEmbeddable;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripRoutePlanPersistenceEmbeddable;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.embeddables.TripSchedulePersistenceEmbeddable;
import com.trakto.traktoroute.trip.infrastructure.persistence.jpa.entities.TripPersistenceEntity;

import java.util.Objects;

public final class TripPersistenceAssembler {

    private TripPersistenceAssembler() {
    }

    // To Domain

    private static TripLocation toDomainLocation(
            TripLocationPersistenceEmbeddable location
    ) {
        return new TripLocation(
                location.getAddress(),
                location.getLatitude(),
                location.getLongitude()
        );
    }

    private static TripSchedule toDomainSchedule(
            TripSchedulePersistenceEmbeddable schedule
    ) {
        return new TripSchedule(
                schedule.getScheduledAt(),
                schedule.getStartedAt(),
                schedule.getCompletedAt(),
                schedule.getCancelledAt()
        );
    }

    private static TripRoutePlan toDomainRoutePlan(
            TripRoutePlanPersistenceEmbeddable routePlan
    ) {
        return new TripRoutePlan(
                routePlan.getDistanceKm(),
                routePlan.getDurationMinutes(),
                routePlan.getRouteReference(),
                routePlan.getCalculatedAt()
        );
    }

    public static Trip toDomainFromPersistence(
            TripPersistenceEntity entity
    ) {
        Objects.requireNonNull(entity, "Trip entity cannot be null");

        return Trip.reconstitute(
                entity.getTripId(),
                entity.getDriverId(),
                entity.getVehicleId(),
                toDomainLocation(entity.getOrigin()),
                toDomainLocation(entity.getDestination()),
                entity.getStatus(),
                toDomainSchedule(entity.getSchedule()),
                toDomainRoutePlan(entity.getRoutePlan())
        );
    }

    // To Persistence

    private static TripLocationPersistenceEmbeddable toPersistenceLocation(
            TripLocation location
    ) {
        return new TripLocationPersistenceEmbeddable(
                location.address(),
                location.latitude(),
                location.longitude()
        );
    }

    private static TripSchedulePersistenceEmbeddable toPersistenceSchedule(
            TripSchedule schedule
    ) {
        return new TripSchedulePersistenceEmbeddable(
                schedule.scheduledAt(),
                schedule.startedAt(),
                schedule.completedAt(),
                schedule.cancelledAt()
        );
    }

    private static TripRoutePlanPersistenceEmbeddable toPersistenceRoutePlan(
            TripRoutePlan routePlan
    ) {
        return new TripRoutePlanPersistenceEmbeddable(
                routePlan.distanceKm(),
                routePlan.durationMinutes(),
                routePlan.routeReference(),
                routePlan.calculatedAt()
        );
    }

    public static TripPersistenceEntity toPersistenceFromDomain(Trip trip) {
        Objects.requireNonNull(trip, "Trip cannot be null");

        var entity = new TripPersistenceEntity();

        entity.setTripId(trip.getId());
        updatePersistenceFromDomain(trip, entity);

        return entity;
    }

    // Update Persistence

    public static void updatePersistenceFromDomain(
            Trip trip,
            TripPersistenceEntity entity
    ) {
        Objects.requireNonNull(trip, "Trip cannot be null");
        Objects.requireNonNull(entity, "Trip entity cannot be null");

        entity.setDriverId(trip.getDriverId());
        entity.setVehicleId(trip.getVehicleId());
        entity.setOrigin(toPersistenceLocation(trip.getOrigin()));
        entity.setDestination(toPersistenceLocation(trip.getDestination()));
        entity.setStatus(trip.getStatus());
        entity.setSchedule(toPersistenceSchedule(trip.getSchedule()));
        entity.setRoutePlan(toPersistenceRoutePlan(trip.getRoutePlan()));
    }
}
```
