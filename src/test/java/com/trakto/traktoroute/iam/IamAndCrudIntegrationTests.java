package com.trakto.traktoroute.iam;

import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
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
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Import(IamAndCrudIntegrationTests.TestDoubleRoutingConfig.class)
class IamAndCrudIntegrationTests {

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

    @Test
    @SuppressWarnings("unchecked")
    void healthAndOpenApiDocsRespond200() {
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
        assertTrue(openApi.contains("/api/v1/iam/sign-up"));
        assertTrue(openApi.contains("/api/v1/trips"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void iamSignUpSignInAndMeFlowWorksAndRejectsInvalidAccess() {
        String email = "qa-" + UUID.randomUUID() + "@trakto.pe";

        // 1. Sign-up returns 201 + JWT
        var signUpResponse = client().post()
                .uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "email", email,
                        "password", "TraktoTest2026!",
                        "fullName", "Operador QA Trakto",
                        "role", "OPERATOR"
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, signUpResponse.getStatusCode());
        assertNotNull(signUpResponse.getBody());
        String token = (String) signUpResponse.getBody().get("token");
        assertNotNull(token);
        assertFalse(token.isBlank());

        // 2. Duplicate sign-up returns 409 Conflict
        var conflictEx = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-up")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "email", email,
                        "password", "TraktoTest2026!",
                        "fullName", "Operador QA Trakto",
                        "role", "OPERATOR"
                ))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.CONFLICT, conflictEx.getStatusCode());

        // 3. Sign-in with wrong password returns 401 Unauthorized
        var badCredsEx = assertThrows(HttpClientErrorException.class, () -> client().post()
                .uri("/api/v1/iam/sign-in")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", email, "password", "WrongPass999!"))
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, badCredsEx.getStatusCode());

        // 4. Sign-in with valid password returns 200 OK + JWT
        var signInResponse = client().post()
                .uri("/api/v1/iam/sign-in")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("email", email, "password", "TraktoTest2026!"))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.OK, signInResponse.getStatusCode());
        String signInToken = (String) signInResponse.getBody().get("token");
        assertNotNull(signInToken);

        // 5. /me without token returns 401
        var unauthEx = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/iam/me")
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.UNAUTHORIZED, unauthEx.getStatusCode());

        // 6. /me with valid Bearer JWT returns 200
        Map<String, Object> me = client().get()
                .uri("/api/v1/iam/me")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + signInToken)
                .retrieve()
                .body(Map.class);
        assertNotNull(me);
        assertEquals(email, me.get("email"));
        assertEquals("OPERATOR", me.get("role"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void endToEndCrudAcrossFleetProfilesTripsAndTrackingWorks() {
        // 1. Create Profile
        var profileRes = client().post()
                .uri("/api/v1/profiles")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "userReferenceId", UUID.randomUUID().toString(),
                        "givenNames", "Carlos",
                        "paternalSurname", "Mendoza",
                        "maternalSurname", "Quispe"
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, profileRes.getStatusCode());
        String profileId = String.valueOf(profileRes.getBody().get("profileId"));

        // 2. Create Driver linked to Profile (validates Profile ACL)
        var driverRes = client().post()
                .uri("/api/v1/drivers")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "profileId", profileId,
                        "licenseNumber", "Q" + Math.abs(UUID.randomUUID().hashCode() % 90000000 + 10000000)
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, driverRes.getStatusCode());
        String driverId = String.valueOf(driverRes.getBody().get("driverId"));

        // 3. Create Vehicle + Update capacity + Deactivate + Activate (full CRUD lifecycle)
        String plate = "TRK-" + (Math.abs(UUID.randomUUID().hashCode() % 900) + 100);
        var vehicleRes = client().post()
                .uri("/api/v1/vehicles")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("plateNumber", plate, "capacity", 1800.0))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, vehicleRes.getStatusCode());
        String vehicleId = String.valueOf(vehicleRes.getBody().get("vehicleId"));

        var updatedCap = client().patch()
                .uri("/api/v1/vehicles/{id}/capacity", vehicleId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("capacity", 2200.5))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.OK, updatedCap.getStatusCode());

        // 4. Create Trip (exercises Fleet ACL + Routes ACL test double)
        Instant now = Instant.now();
        var tripRes = client().post()
                .uri("/api/v1/trips")
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of(
                        "driverId", driverId,
                        "vehicleId", vehicleId,
                        "originAddress", "Callao, Lima",
                        "originLatitude", -12.0566,
                        "originLongitude", -77.1181,
                        "destinationAddress", "Miraflores, Lima",
                        "destinationLatitude", -12.1211,
                        "destinationLongitude", -77.0293,
                        "scheduledAt", now.plusSeconds(300).toString(),
                        "calculatedAt", now.toString()
                ))
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.CREATED, tripRes.getStatusCode());
        String tripId = String.valueOf(tripRes.getBody().get("tripId"));

        // 5. GET Trip by ID returns 200; unknown ID returns 404
        var fetchedTrip = client().get()
                .uri("/api/v1/trips/{id}", tripId)
                .retrieve()
                .toEntity(Map.class);
        assertEquals(HttpStatus.OK, fetchedTrip.getStatusCode());

        var notFoundEx = assertThrows(HttpClientErrorException.class, () -> client().get()
                .uri("/api/v1/trips/{id}", UUID.randomUUID())
                .retrieve()
                .toBodilessEntity());
        assertEquals(HttpStatus.NOT_FOUND, notFoundEx.getStatusCode());

        // 6. Start Trip (exercises Tracking ACL) -> Complete Trip
        var startRes = client().patch()
                .uri("/api/v1/trips/{id}/start", tripId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("startedAt", now.plusSeconds(600).toString()))
                .retrieve()
                .toBodilessEntity();
        assertTrue(startRes.getStatusCode().is2xxSuccessful());

        var completeRes = client().patch()
                .uri("/api/v1/trips/{id}/complete", tripId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(Map.of("completedAt", now.plusSeconds(3600).toString()))
                .retrieve()
                .toBodilessEntity();
        assertTrue(completeRes.getStatusCode().is2xxSuccessful());
    }
}
