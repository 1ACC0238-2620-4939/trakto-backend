package com.trakto.traktoroute.routes.infrastructure.ors.adapters;

import com.trakto.traktoroute.routes.domain.exceptions.RoutingUnavailableException;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Free-tier routing adapter powered by OpenRouteService (OpenStreetMap data).
 * Enabled by default via {@code trakto.routing.provider=ors}.
 * Does not fabricate routes when {@code ORS_API_KEY} is missing; instead fails explicitly
 * with {@link RoutingUnavailableException}.
 */
@Component
@ConditionalOnProperty(name = "trakto.routing.provider", havingValue = "ors", matchIfMissing = true)
public class OpenRouteServiceRoutingGatewayAdapter implements RoutingGateway {

    private final RestClient restClient;
    private final String apiKey;
    private final String profile;

    public OpenRouteServiceRoutingGatewayAdapter(
            @Value("${trakto.routing.ors.base-url:https://api.openrouteservice.org}") String baseUrl,
            @Value("${trakto.routing.ors.api-key:}") String apiKey,
            @Value("${trakto.routing.ors.profile:driving-car}") String profile
    ) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .defaultHeader(HttpHeaders.USER_AGENT, "TraktoRouteBackend/1.0 (UPC-Academic)")
                .build();
        this.apiKey = apiKey == null ? "" : apiKey.trim();
        this.profile = (profile == null || profile.isBlank()) ? "driving-car" : profile.trim();
    }

    @Override
    @SuppressWarnings("unchecked")
    public Optional<RouteResult> computeRoute(GeoPoint origin, GeoPoint destination) {
        if (apiKey.isBlank()) {
            throw new RoutingUnavailableException(
                    "OpenRouteService API key (ORS_API_KEY) is not configured. Register a free key at https://account.heigit.org/",
                    null
            );
        }

        // OpenRouteService expects [longitude, latitude] coordinate pairs
        Map<String, Object> payload = Map.of(
                "coordinates", List.of(
                        List.of(origin.longitude(), origin.latitude()),
                        List.of(destination.longitude(), destination.latitude())
                )
        );

        try {
            Map<String, Object> response = restClient.post()
                    .uri("/v2/directions/{profile}", profile)
                    .header(HttpHeaders.AUTHORIZATION, apiKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
                    .body(payload)
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                return Optional.empty();
            }

            Object routesObj = response.get("routes");
            if (!(routesObj instanceof List<?> routes) || routes.isEmpty()) {
                return Optional.empty();
            }

            Object firstObj = routes.get(0);
            if (!(firstObj instanceof Map<?, ?> firstRoute)) {
                return Optional.empty();
            }

            Object summaryObj = firstRoute.get("summary");
            Object geometryObj = firstRoute.get("geometry");
            if (!(summaryObj instanceof Map<?, ?> summary) || !(geometryObj instanceof String encodedPolyline)) {
                throw new RoutingUnavailableException("Unexpected OpenRouteService response format", null);
            }

            Number distanceNum = (Number) summary.get("distance");
            Number durationNum = (Number) summary.get("duration");
            if (distanceNum == null || durationNum == null || encodedPolyline.isBlank()) {
                return Optional.empty();
            }

            long distanceMeters = Math.max(1L, Math.round(distanceNum.doubleValue()));
            long durationSeconds = Math.max(1L, Math.round(durationNum.doubleValue()));

            return Optional.of(new RouteResult(
                    distanceMeters,
                    durationSeconds,
                    encodedPolyline,
                    Instant.now()
            ));
        } catch (RestClientException e) {
            throw new RoutingUnavailableException("OpenRouteService API call failed: " + e.getMessage(), e);
        }
    }
}
