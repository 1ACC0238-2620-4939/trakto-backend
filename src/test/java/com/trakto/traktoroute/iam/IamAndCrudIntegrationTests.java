package com.trakto.traktoroute.iam;

import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import com.trakto.traktoroute.shared.infrastructure.seed.DemoDataSeeder;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.UserAccountJpaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(IamAndCrudIntegrationTests.TestDoubleRoutingConfig.class)
class IamAndCrudIntegrationTests {

    @Autowired UserAccountJpaRepository accountRepository;
    @Autowired com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.TermsAcceptanceJpaRepository legacyTerms;
    @Autowired com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.VersionedTermsAcceptanceJpaRepository versionedTerms;

    @Test
    void versionedTermsHistoryPreservesLegacyAndRejectsDuplicateOrUnknownVersions() {
        String email = "terms-history-" + UUID.randomUUID() + "@example.test";
        Map<?, ?> created = client().post().uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", email, "password", "LocalTest123!", "fullName", "Test User",
                        "role", "CLIENT", "acceptTerms", true, "termsVersion", "2026-11-29-v1", "termsLanguage", "en_US"))
                .retrieve().body(Map.class);
        assertNotNull(created);
        String auth = "Bearer " + created.get("token");
        UUID uid = accountRepository.findByEmail(email).orElseThrow().getUserId();
        String key = uid + "|2026-11-29-v1";
        Map<?, ?> state = client().get().uri("/api/v1/iam/terms/history")
                .header(HttpHeaders.AUTHORIZATION, auth).retrieve().body(Map.class);
        assertNotNull(state);
        assertEquals(false, state.get("requiresAcceptance"));
        List<?> list = (List<?>) state.get("acceptances");
        assertEquals(1, list.size());
        assertEquals(64, ((String) ((Map<?, ?>) list.getFirst()).get("textSha256")).length());
        var denied = assertThrows(HttpClientErrorException.class, () -> client().get().uri("/api/v1/iam/terms/history")
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, denied.getStatusCode());
        // Isolated test fixture: simulate a legacy v1 account and a future-version row without publishing it.
        var original = versionedTerms.findById(key).orElseThrow();
        legacyTerms.saveAndFlush(new com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.TermsAcceptanceEntity(
                uid, original.getVersion(), original.getLanguage(), original.getAcceptedAt()));
        versionedTerms.deleteById(key);
        var duplicate = assertThrows(HttpClientErrorException.class, () -> client().post().uri("/api/v1/iam/terms/accepted")
                .header(HttpHeaders.AUTHORIZATION, auth).contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("acceptTerms", true, "version", "2026-11-29-v1", "language", "es_419"))
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.CONFLICT, duplicate.getStatusCode());
        var unknown = assertThrows(HttpClientErrorException.class, () -> client().post().uri("/api/v1/iam/terms/accepted")
                .header(HttpHeaders.AUTHORIZATION, auth).contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("acceptTerms", true, "version", "test-only-v2", "language", "en_US"))
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.BAD_REQUEST, unknown.getStatusCode());
        versionedTerms.saveAndFlush(new com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.VersionedTermsAcceptanceEntity(
                uid.toString(), "test-only-v2", "en_US", original.getAcceptedAt().plusSeconds(1), "0".repeat(64)));
        state = client().get().uri("/api/v1/iam/terms/history").header(HttpHeaders.AUTHORIZATION, auth).retrieve().body(Map.class);
        assertNotNull(state);
        list = (List<?>) state.get("acceptances");
        assertEquals(2, list.size());
        var old = (Map<?, ?>) list.get(1);
        assertEquals("2026-11-29-v1", old.get("version"));
        assertEquals("en_US", old.get("language"));
        assertNull(old.get("textSha256"));
        assertEquals(1, versionedTerms.findByUserIdOrderByAcceptedAtDesc(uid.toString()).size());
    }


    @Test
    void jwtIsRejectedWhenAccountIsDeactivated() {
        String email = "inactive-" + UUID.randomUUID() + "@example.test";
        Map<?, ?> created = client().post().uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", email, "password", "LocalTest123!", "fullName", "Test User",
                        "role", "CLIENT", "acceptTerms", true, "termsVersion", "2026-11-29-v1", "termsLanguage", "en_US"))
                .retrieve().body(Map.class);
        assertNotNull(created);
        String token = (String) created.get("token");
        var account = accountRepository.findByEmail(email).orElseThrow();
        account.setActive(false);
        accountRepository.saveAndFlush(account);
        var ex = assertThrows(HttpClientErrorException.class, () -> client().get().uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token).retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, ex.getStatusCode());
        account.setActive(true);
        account.setRole(UserRole.OPERATOR);
        accountRepository.saveAndFlush(account);
        var staleRole = assertThrows(HttpClientErrorException.class, () -> client().get().uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token).retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, staleRole.getStatusCode());
        account.setRole(UserRole.CLIENT);
        account.setOrganizationId(UUID.randomUUID());
        accountRepository.saveAndFlush(account);
        var staleOrganization = assertThrows(HttpClientErrorException.class, () -> client().get().uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token).retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, staleOrganization.getStatusCode());
    }

    @LocalServerPort
    private int port;

    /**
     * Explicit test double for RoutingGateway so automated tests never call external APIs.
     */
    @TestConfiguration
    static class TestDoubleRoutingConfig {
        @Bean
        @Primary
        RoutingGateway testDoubleRoutingGateway() {
            return (GeoPoint origin, GeoPoint destination) -> Optional.of(
                    new RouteResult(14500L, 1200L, "test_double_encoded_polyline", Instant.now())
            );
        }
    }

    private RestClient client() {
        return RestClient.builder()
                .baseUrl("http://localhost:" + port)
                .build();
    }

    @SuppressWarnings("unchecked")
    private String loginWithDemoPin(String pin) {
        Map<String, Object> body = client().post()
                .uri("/api/v1/iam/demo-pin")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("pin", pin))
                .retrieve()
                .body(Map.class);
        assertNotNull(body);
        String token = (String) body.get("token");
        assertNotNull(token);
        return token;
    }

    @Test
    @SuppressWarnings("unchecked")
    void healthOpenApiSecuritySchemeAnd401WithoutJwtWork() {
        Map<String, Object> health = client().get()
                .uri("/api/v1/health")
                .retrieve()
                .body(Map.class);
        assertNotNull(health);
        assertEquals("UP", health.get("status"));

        String openApi = client().get()
                .uri("/v3/api-docs")
                .retrieve()
                .body(String.class);
        assertNotNull(openApi);
        assertTrue(openApi.contains("bearerAuth"));
        assertTrue(openApi.contains("/api/v1/incidents"));
        assertTrue(openApi.contains("/api/v1/trips/metrics"));

        // Operational endpoints MUST reject unauthenticated access with 401
        var exTrips = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/trips").retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, exTrips.getStatusCode());

        var exVehicles = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/vehicles").retrieve().toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, exVehicles.getStatusCode());
    }

    @Test
    @SuppressWarnings("unchecked")
    void iamSignUpRejectsAdminSelfAssignmentAndEnforcesCredentials() {
        // 1. Public sign-up cannot self-assign ADMIN
        var adminEx = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "email", "admin-" + UUID.randomUUID() + "@trakto.pe",
                        "password", "StrongPass2026!",
                        "fullName", "Intento Admin",
                        "role", "ADMIN"
                ))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, adminEx.getStatusCode());

        // 2. Valid OPERATOR sign-up + duplicate 409 + sign-in + /me + /profiles/me
        String email = "qa-" + UUID.randomUUID() + "@trakto.pe";
        var signUp = client().post()
                .uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "email", email,
                        "password", "TraktoTest2026!",
                        "fullName", "Operador QA Trakto",
                        "role", "OPERATOR",
                        "organizationName", "Transportes QA SAC",
                        "acceptTerms", true, "termsVersion", "2026-11-29-v1", "termsLanguage", "es_419"
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, signUp.getStatusCode());
        String token = (String) signUp.getBody().get("token");

        var conflictEx = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "email", email,
                        "password", "TraktoTest2026!",
                        "fullName", "Operador QA Trakto",
                        "role", "OPERATOR", "acceptTerms", true,
                        "termsVersion", "2026-11-29-v1", "termsLanguage", "es_419"
                ))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.CONFLICT, conflictEx.getStatusCode());

        Map<?, ?> accepted = client().get().uri("/api/v1/iam/terms/accepted")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token).retrieve().body(Map.class);
        assertNotNull(accepted);
        assertEquals("2026-11-29-v1", accepted.get("version"));
        assertNotNull(accepted.get("acceptedAt"));

        var noConsent = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-up").contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", "no-consent-" + UUID.randomUUID() + "@example.org",
                        "password", "StrongPass2026!", "fullName", "Test User", "role", "CLIENT"))
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.BAD_REQUEST, noConsent.getStatusCode());

        var badCreds = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-in")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", email, "password", "WrongPass999!"))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, badCreds.getStatusCode());

        Map<String, Object> me = client().get()
                .uri("/api/v1/iam/me")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(Map.class);
        assertEquals(email, me.get("email"));

        // Own profile GET & PATCH (US03, US04)
        Map<String, Object> myProfile = client().get()
                .uri("/api/v1/profiles/me")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .retrieve()
                .body(Map.class);
        assertNotNull(myProfile.get("profileId"));

        Map<String, Object> updatedProfile = client().patch()
                .uri("/api/v1/profiles/me")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("givenNames", "Carlos Editado", "paternalSurname", "Mendoza", "maternalSurname", "Vega"))
                .retrieve()
                .body(Map.class);
        assertEquals("Carlos Editado", updatedProfile.get("givenNames"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void crossTenantClientIsolationAndRoleSeparationAreStrictlyEnforced() {
        String andinaToken = loginWithDemoPin("2026");
        String pacificoToken = loginWithDemoPin("7777");

        Map<?, ?> pacificoProfile = client().get().uri("/api/v1/profiles/me")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + pacificoToken)
                .retrieve().body(Map.class);
        assertNotNull(pacificoProfile.get("profileId"));
        var crossProfile = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/profiles/{id}", pacificoProfile.get("profileId"))
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, crossProfile.getStatusCode());
        var allProfiles = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/profiles")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, allProfiles.getStatusCode());
        var crossUserProfile = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/profiles/users/{id}", pacificoProfile.get("userReferenceId"))
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, crossUserProfile.getStatusCode());
        var crossProfileUpdate = assertThrows(HttpClientErrorException.class, () -> client().patch()
                .uri("/api/v1/profiles/{id}/full-name", pacificoProfile.get("profileId"))
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("givenNames", "Test", "paternalSurname", "Test", "maternalSurname", "Test"))
                .retrieve().toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, crossProfileUpdate.getStatusCode());

        // Andina sees ONLY Andina trips
        List<Map<String, Object>> andinaTrips = client().get()
                .uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .body(List.class);
        assertNotNull(andinaTrips);
        assertFalse(andinaTrips.isEmpty());
        assertTrue(andinaTrips.stream().allMatch(t ->
                DemoDataSeeder.CLIENT_ANDINA_ORG_ID.toString().equals(String.valueOf(t.get("clientOrganizationId")))));

        // Pacifico sees ONLY Pacifico trips
        List<Map<String, Object>> pacificoTrips = client().get()
                .uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + pacificoToken)
                .retrieve()
                .body(List.class);
        assertNotNull(pacificoTrips);
        assertFalse(pacificoTrips.isEmpty());
        String pacificoTripId = String.valueOf(pacificoTrips.get(0).get("tripId"));

        // Andina CANNOT read Pacifico's trip, progress or events (US40 -> 403 Forbidden)
        var forbiddenTrip = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/trips/{id}", pacificoTripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, forbiddenTrip.getStatusCode());

        var forbiddenProgress = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/trips/{id}/progress", pacificoTripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, forbiddenProgress.getStatusCode());

        // Client CANNOT mutate fleet/trips/incidents (403 Forbidden)
        var forbiddenMutate = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/vehicles")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("plateNumber", "HCK-999", "capacity", 1000.0))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.FORBIDDEN, forbiddenMutate.getStatusCode());

        // Andina CAN read progress & events of its own trip
        String andinaTripId = String.valueOf(andinaTrips.get(0).get("tripId"));
        Map<String, Object> progress = client().get()
                .uri("/api/v1/trips/{id}/progress", andinaTripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .body(Map.class);
        assertNotNull(progress);
        assertEquals(andinaTripId, String.valueOf(progress.get("tripId")));

        List<?> events = client().get()
                .uri("/api/v1/trips/{id}/events", andinaTripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .body(List.class);
        assertNotNull(events);
        assertFalse(events.isEmpty());
    }

    @Test
    @SuppressWarnings("unchecked")
    void supervisorEndToEndFlowAtomicDriverVehicleCrudIncidentsAndMetricsWork() {
        String supToken = loginWithDemoPin("4939");
        String andinaToken = loginWithDemoPin("2026");

        // 1. Atomic Driver Registration from Android UI (solves 00:49:34-00:50:02)
        var driverRes = client().post()
                .uri("/api/v1/iam/register-driver")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "givenNames", "Pedro",
                        "paternalSurname", "Ramirez",
                        "maternalSurname", "Soto",
                        "licenseNumber", "Q" + (Math.abs(UUID.randomUUID().hashCode() % 80000000) + 10000000)
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, driverRes.getStatusCode());
        String driverId = String.valueOf(driverRes.getBody().get("driverId"));

        // 2. Full Vehicle CRUD including safe DELETE on disposable unreferenced vehicle
        String tempPlate = "TMP-" + (Math.abs(UUID.randomUUID().hashCode() % 899) + 100);
        var tempVehicle = client().post()
                .uri("/api/v1/vehicles")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("plateNumber", tempPlate, "capacity", 5000.0))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, tempVehicle.getStatusCode());
        String tempVehicleId = String.valueOf(tempVehicle.getBody().get("vehicleId"));

        var delRes = client().delete()
                .uri("/api/v1/vehicles/{id}", tempVehicleId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .retrieve()
                .toBodilessEntity();
        assertEquals(HttpStatus.NO_CONTENT, delRes.getStatusCode());

        // Create vehicle to assign to a trip -> DELETE must fail with 409 Conflict!
        String activePlate = "TRK-" + (Math.abs(UUID.randomUUID().hashCode() % 899) + 100);
        var activeVehicle = client().post()
                .uri("/api/v1/vehicles")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("plateNumber", activePlate, "capacity", 14000.0))
                .retrieve()
                .toEntity(Map.class);
        String vehicleId = String.valueOf(activeVehicle.getBody().get("vehicleId"));

        // 3. Create Trip for Logistica Andina SAC -> Start -> Report Incident -> Resolve -> Complete
        Instant now = Instant.now();
        var tripRes = client().post()
                .uri("/api/v1/trips")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.ofEntries(
                        Map.entry("driverId", driverId),
                        Map.entry("vehicleId", vehicleId),
                        Map.entry("clientOrganizationId", DemoDataSeeder.CLIENT_ANDINA_ORG_ID.toString()),
                        Map.entry("clientOrganizationName", "Logistica Andina SAC"),
                        Map.entry("originAddress", "Callao, Lima"),
                        Map.entry("originLatitude", -12.0566),
                        Map.entry("originLongitude", -77.1181),
                        Map.entry("destinationAddress", "Miraflores, Lima"),
                        Map.entry("destinationLatitude", -12.1211),
                        Map.entry("destinationLongitude", -77.0293),
                        Map.entry("scheduledAt", now.plusSeconds(300).toString()),
                        Map.entry("calculatedAt", now.toString())
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, tripRes.getStatusCode());
        String tripId = String.valueOf(tripRes.getBody().get("tripId"));

        // Referenced vehicle CANNOT be physically deleted (409 Conflict)
        var conflictDel = assertThrows(HttpClientErrorException.class, () -> client().delete()
                .uri("/api/v1/vehicles/{id}", vehicleId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.CONFLICT, conflictDel.getStatusCode());

        // Start trip
        client().patch()
                .uri("/api/v1/trips/{id}/start", tripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("startedAt", now.plusSeconds(600).toString()))
                .retrieve()
                .toBodilessEntity();

        // Report Incident (US11/31) -> Update status (US34) -> Visible to Andina Client (US35/36)
        var incRes = client().post()
                .uri("/api/v1/incidents")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "tripId", tripId,
                        "type", "PROBLEM",
                        "title", "Revision de neumatico",
                        "description", "Parada preventiva en kilometro 45."
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, incRes.getStatusCode());
        String incidentId = String.valueOf(incRes.getBody().get("incidentId"));

        var resolvedInc = client().patch()
                .uri("/api/v1/incidents/{id}/status", incidentId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("status", "RESOLVED"))
                .retrieve()
                .body(Map.class);
        assertEquals("RESOLVED", resolvedInc.get("status"));

        Map<String, Object> clientSeenInc = client().get()
                .uri("/api/v1/incidents/{id}", incidentId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + andinaToken)
                .retrieve()
                .body(Map.class);
        assertEquals(incidentId, String.valueOf(clientSeenInc.get("incidentId")));

        // Complete trip & verify metrics (US37)
        client().patch()
                .uri("/api/v1/trips/{id}/complete", tripId)
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("completedAt", now.plusSeconds(3600).toString()))
                .retrieve()
                .toBodilessEntity();

        Map<String, Object> metrics = client().get()
                .uri("/api/v1/trips/metrics")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + supToken)
                .retrieve()
                .body(Map.class);
        assertNotNull(metrics);
        assertTrue(((Number) metrics.get("completed")).longValue() >= 2L);
    }
}
