package com.trakto.traktoroute.shared.infrastructure.seed;

import com.trakto.traktoroute.fleet.application.commands.driver.CreateDriverCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.CreateVehicleCommand;
import com.trakto.traktoroute.fleet.application.commands.vehicle.DeactivateVehicleCommand;
import com.trakto.traktoroute.fleet.application.services.driver.DriverCommandService;
import com.trakto.traktoroute.fleet.application.services.vehicle.VehicleCommandService;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.PlateNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleCapacity;
import com.trakto.traktoroute.iam.application.commands.RegisterAccountCommand;
import com.trakto.traktoroute.iam.application.services.IamCommandService;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentStatus;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentType;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.entities.IncidentRecordEntity;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.repositories.IncidentJpaRepository;
import com.trakto.traktoroute.profiles.application.commands.CreateProfileCommand;
import com.trakto.traktoroute.profiles.application.services.ProfileCommandService;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.tracking.application.commands.CreateTrackingCommand;
import com.trakto.traktoroute.tracking.application.commands.RegisterPositionCommand;
import com.trakto.traktoroute.tracking.application.services.TrackingCommandService;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.GeoLocation;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.PositionReport;
import com.trakto.traktoroute.tracking.domain.model.valueobjects.TripReferenceId;
import com.trakto.traktoroute.trip.domain.model.aggregates.Trip;
import com.trakto.traktoroute.trip.domain.model.valueobjects.*;
import com.trakto.traktoroute.trip.domain.repositories.TripRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

/**
 * Idempotent demo data seeder for Trakto Route TB2 demonstrations.
 * Seeds Carrier (Trakto Transportes SAC) + 2 distinct Client organizations (Logistica Andina SAC,
 * Distribuidora Pacifico SAC) so multi-tenant isolation, Android carrier flows, and Flutter client
 * flows work immediately without manual Swagger setup.
 */
@Component
public class DemoDataSeeder implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(DemoDataSeeder.class);

    public static final UUID CARRIER_ORG_ID = UUID.fromString("11111111-1111-4111-8111-111111111111");
    public static final UUID CLIENT_ANDINA_ORG_ID = UUID.fromString("22222222-2222-4222-8222-222222222222");
    public static final UUID CLIENT_PACIFICO_ORG_ID = UUID.fromString("33333333-3333-4333-8333-333333333333");

    private final boolean enabled;
    private final String supervisorPassword;
    private final String clientAndinaPassword;
    private final String clientPacificoPassword;

    private final UserAccountRepository userAccountRepository;
    private final IamCommandService iamCommandService;
    private final ProfileCommandService profileCommandService;
    private final DriverCommandService driverCommandService;
    private final VehicleCommandService vehicleCommandService;
    private final TripRepository tripRepository;
    private final TrackingCommandService trackingCommandService;
    private final IncidentJpaRepository incidentRepository;

    public DemoDataSeeder(
            @Value("${trakto.demo.seed.enabled:true}") boolean enabled,
            @Value("${trakto.demo.supervisor-password:TraktoSup2026!}") String supervisorPassword,
            @Value("${trakto.demo.client-password:AndinaCli2026!}") String clientAndinaPassword,
            @Value("${trakto.demo.client2-password:PacificoCli2026!}") String clientPacificoPassword,
            UserAccountRepository userAccountRepository,
            IamCommandService iamCommandService,
            ProfileCommandService profileCommandService,
            DriverCommandService driverCommandService,
            VehicleCommandService vehicleCommandService,
            TripRepository tripRepository,
            TrackingCommandService trackingCommandService,
            IncidentJpaRepository incidentRepository
    ) {
        this.enabled = enabled;
        this.supervisorPassword = supervisorPassword;
        this.clientAndinaPassword = clientAndinaPassword;
        this.clientPacificoPassword = clientPacificoPassword;
        this.userAccountRepository = userAccountRepository;
        this.iamCommandService = iamCommandService;
        this.profileCommandService = profileCommandService;
        this.driverCommandService = driverCommandService;
        this.vehicleCommandService = vehicleCommandService;
        this.tripRepository = tripRepository;
        this.trackingCommandService = trackingCommandService;
        this.incidentRepository = incidentRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (!enabled) {
            return;
        }
        if (userAccountRepository.existsByEmail("supervisor@trakto.pe")) {
            log.info("DemoDataSeeder: demo accounts already present, skipping seed.");
            return;
        }

        log.info("DemoDataSeeder: seeding idempotent Trakto Route TB2 demo dataset...");

        // 1. Accounts (Supervisor + 2 distinct Client organizations)
        iamCommandService.handle(new RegisterAccountCommand(
                "supervisor@trakto.pe", supervisorPassword, "Carlos Mendoza",
                UserRole.OPERATOR, CARRIER_ORG_ID, "Trakto Transportes SAC", "4939"
        ));
        iamCommandService.handle(new RegisterAccountCommand(
                "cliente@andina.pe", clientAndinaPassword, "Andrea Salazar",
                UserRole.CLIENT, CLIENT_ANDINA_ORG_ID, "Logistica Andina SAC", "2026"
        ));
        iamCommandService.handle(new RegisterAccountCommand(
                "cliente@pacifico.pe", clientPacificoPassword, "Roberto Quispe",
                UserRole.CLIENT, CLIENT_PACIFICO_ORG_ID, "Distribuidora Pacifico SAC", "7777"
        ));

        // 2. Drivers (with linked profiles)
        UUID p1 = profileCommandService.handle(new CreateProfileCommand(
                new UserReferenceId(UUID.randomUUID()), new PersonName("Luis Alberto", "Paredes", "Huaman")
        )).getOrElse(null).value();
        UUID p2 = profileCommandService.handle(new CreateProfileCommand(
                new UserReferenceId(UUID.randomUUID()), new PersonName("Marcos Antonio", "Silva", "Rojas")
        )).getOrElse(null).value();
        UUID p3 = profileCommandService.handle(new CreateProfileCommand(
                new UserReferenceId(UUID.randomUUID()), new PersonName("Jorge Eduardo", "Campos", "Diaz")
        )).getOrElse(null).value();

        UUID d1 = driverCommandService.handle(new CreateDriverCommand(new ProfileId(p1), new LicenseNumber("Q45821903")))
                .getOrElse(null).getId().value();
        UUID d2 = driverCommandService.handle(new CreateDriverCommand(new ProfileId(p2), new LicenseNumber("Q78234109")))
                .getOrElse(null).getId().value();
        UUID d3 = driverCommandService.handle(new CreateDriverCommand(new ProfileId(p3), new LicenseNumber("Q61904522")))
                .getOrElse(null).getId().value();

        // 3. Vehicles (2 active + 1 inactive)
        UUID v1 = vehicleCommandService.handle(new CreateVehicleCommand(new PlateNumber("ABC-741"), new VehicleCapacity(new BigDecimal("18000.00"))))
                .getOrElse(null).getId().value();
        UUID v2 = vehicleCommandService.handle(new CreateVehicleCommand(new PlateNumber("TRK-502"), new VehicleCapacity(new BigDecimal("12500.00"))))
                .getOrElse(null).getId().value();
        UUID v3 = vehicleCommandService.handle(new CreateVehicleCommand(new PlateNumber("MNT-908"), new VehicleCapacity(new BigDecimal("8500.00"))))
                .getOrElse(null).getId().value();
        vehicleCommandService.handle(new DeactivateVehicleCommand(
                new com.trakto.traktoroute.fleet.domain.model.valueobjects.vehicle.VehicleId(v3)
        ));

        Instant now = Instant.now();

        // 4. Trip 1: IN_PROGRESS for Logistica Andina SAC (Callao -> Ica) with live Tracking + Incident
        Trip trip1 = Trip.create(
                new DriverId(d1), new VehicleId(v1),
                CARRIER_ORG_ID, CLIENT_ANDINA_ORG_ID, "Logistica Andina SAC",
                new TripLocation("Puerto del Callao, Lima", new BigDecimal("-12.0566"), new BigDecimal("-77.1181")),
                new TripLocation("Terminal Terrestre, Ica", new BigDecimal("-14.0678"), new BigDecimal("-75.7286")),
                TripSchedule.scheduled(now.minus(3, ChronoUnit.HOURS)),
                new TripRoutePlan(new BigDecimal("305.40"), 255, "l~phAb}tuM~pB_fD~qG_bE", now.minus(4, ChronoUnit.HOURS))
        );
        trip1.start(now.minus(2, ChronoUnit.HOURS));
        Trip savedTrip1 = tripRepository.save(trip1);

        var trackingRes = trackingCommandService.handle(new CreateTrackingCommand(new TripReferenceId(savedTrip1.getId().value())));
        if (trackingRes.isSuccess()) {
            var trackingId = trackingRes.getOrElse(null).getTrackingId();
            trackingCommandService.handle(new RegisterPositionCommand(
                    trackingId,
                    new PositionReport(new GeoLocation(-13.0790, -76.3850), now.minus(25, ChronoUnit.MINUTES))
            ));
            trackingCommandService.handle(new RegisterPositionCommand(
                    trackingId,
                    new PositionReport(new GeoLocation(-13.0791, -76.3851), now.minus(10, ChronoUnit.MINUTES))
            ));
        }

        IncidentRecordEntity inc1 = new IncidentRecordEntity();
        inc1.setIncidentId(UUID.randomUUID());
        inc1.setTripId(savedTrip1.getId().value());
        inc1.setCarrierOrganizationId(CARRIER_ORG_ID);
        inc1.setClientOrganizationId(CLIENT_ANDINA_ORG_ID);
        inc1.setType(IncidentType.DELAY);
        inc1.setStatus(IncidentStatus.OPEN);
        inc1.setTitle("Congestion en Peaje Chilca");
        inc1.setDescription("Demora estimada de 20 minutos por control de peso en Panamericana Sur.");
        inc1.setLatitude(new BigDecimal("-12.5172"));
        inc1.setLongitude(new BigDecimal("-76.7375"));
        inc1.setReportedAt(now.minus(45, ChronoUnit.MINUTES));
        incidentRepository.save(inc1);

        // 5. Trip 2: SCHEDULED for Logistica Andina SAC (Santa Anita -> Trujillo)
        Trip trip2 = Trip.create(
                new DriverId(d2), new VehicleId(v2),
                CARRIER_ORG_ID, CLIENT_ANDINA_ORG_ID, "Logistica Andina SAC",
                new TripLocation("Mercado Mayorista Santa Anita, Lima", new BigDecimal("-12.0432"), new BigDecimal("-76.9711")),
                new TripLocation("Parque Industrial, Trujillo", new BigDecimal("-8.1116"), new BigDecimal("-79.0288")),
                TripSchedule.scheduled(now.plus(4, ChronoUnit.HOURS)),
                new TripRoutePlan(new BigDecimal("558.20"), 490, "hwohA|rxtM}zM`nI", now.minus(1, ChronoUnit.HOURS))
        );
        tripRepository.save(trip2);

        // 6. Trip 3: COMPLETED for Logistica Andina SAC (Lurin -> Chincha)
        Trip trip3 = Trip.create(
                new DriverId(d3), new VehicleId(v2),
                CARRIER_ORG_ID, CLIENT_ANDINA_ORG_ID, "Logistica Andina SAC",
                new TripLocation("Almacen Industrial Lurin, Lima", new BigDecimal("-12.2736"), new BigDecimal("-76.8694")),
                new TripLocation("Centro Logistico Chincha, Ica", new BigDecimal("-13.4098"), new BigDecimal("-76.1323")),
                TripSchedule.scheduled(now.minus(30, ChronoUnit.HOURS)),
                new TripRoutePlan(new BigDecimal("176.80"), 155, "l`tiA`|ftM~xD_gC", now.minus(31, ChronoUnit.HOURS))
        );
        trip3.start(now.minus(29, ChronoUnit.HOURS));
        trip3.complete(now.minus(26, ChronoUnit.HOURS));
        tripRepository.save(trip3);

        // 7. Trip 4: SCHEDULED for Distribuidora Pacifico SAC (isolated cross-tenant client!)
        Trip trip4 = Trip.create(
                new DriverId(d3), new VehicleId(v2),
                CARRIER_ORG_ID, CLIENT_PACIFICO_ORG_ID, "Distribuidora Pacifico SAC",
                new TripLocation("Puerto del Callao, Lima", new BigDecimal("-12.0566"), new BigDecimal("-77.1181")),
                new TripLocation("Zona Industrial, Piura", new BigDecimal("-5.1945"), new BigDecimal("-80.6328")),
                TripSchedule.scheduled(now.plus(8, ChronoUnit.HOURS)),
                new TripRoutePlan(new BigDecimal("982.50"), 840, "l~phAb}tuM}uU`hO", now.minus(1, ChronoUnit.HOURS))
        );
        tripRepository.save(trip4);

        log.info("DemoDataSeeder: seeded 3 accounts, 3 drivers, 3 vehicles, 4 trips, 1 tracking, 1 incident.");
    }
}
