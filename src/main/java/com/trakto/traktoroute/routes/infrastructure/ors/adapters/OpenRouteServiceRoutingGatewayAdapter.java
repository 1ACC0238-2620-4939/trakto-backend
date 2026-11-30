package com.trakto.traktoroute.routes.infrastructure.ors.adapters;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.trakto.traktoroute.routes.domain.exceptions.RoutingUnavailableException;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Free-tier routing adapter powered by OpenRouteService (OpenStreetMap data)
 * with optional free public OSRM road-network fallback when ORS_API_KEY is unset.
 * Never fabricates routes if network/provider fails.
 */
@Component
@ConditionalOnProperty(name = "trakto.routing.provider", havingValue = "ors", matchIfMissing = true)
public class OpenRouteServiceRoutingGatewayAdapter implements RoutingGateway {

    private final HttpClient httpClient;
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String orsBaseUrl;
    private final String osrmBaseUrl;
    private final String apiKey;
    private final String profile;
    private final boolean osrmFallbackEnabled;

    public OpenRouteServiceRoutingGatewayAdapter(String baseUrl, String apiKey, String profile) {
        this(baseUrl, apiKey, profile, "https://router.project-osrm.org", false);
    }

    @Autowired
    public OpenRouteServiceRoutingGatewayAdapter(
            @Value("${trakto.routing.ors.base-url:https://api.openrouteservice.org}") String baseUrl,
            @Value("${trakto.routing.ors.api-key:}") String apiKey,
            @Value("${trakto.routing.ors.profile:driving-car}") String profile,
            @Value("${trakto.routing.osrm.base-url:https://router.project-osrm.org}") String osrmBaseUrl,
            @Value("${trakto.routing.osrm.fallback-enabled:true}") boolean osrmFallbackEnabled
    ) {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(8))
                .build();
        this.orsBaseUrl = baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl;
        this.osrmBaseUrl = osrmBaseUrl.endsWith("/") ? osrmBaseUrl.substring(0, osrmBaseUrl.length() - 1) : osrmBaseUrl;
        this.apiKey = apiKey == null ? "" : apiKey.trim();
        this.profile = (profile == null || profile.isBlank()) ? "driving-car" : profile.trim();
        this.osrmFallbackEnabled = osrmFallbackEnabled;
    }

    @Override
    public Optional<RouteResult> computeRoute(GeoPoint origin, GeoPoint destination) {
        if (apiKey.isBlank()) {
            if (osrmFallbackEnabled) {
                return computeViaOsrm(origin, destination);
            }
            throw new RoutingUnavailableException(
                    "OpenRouteService API key (ORS_API_KEY) is not configured. Register a free key at https://account.heigit.org/",
                    null
            );
        }

        Map<String, Object> payload = Map.of(
                "coordinates", List.of(
                        List.of(origin.longitude(), origin.latitude()),
                        List.of(destination.longitude(), destination.latitude())
                )
        );

        try {
            String jsonBody = objectMapper.writeValueAsString(payload);
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(orsBaseUrl + "/v2/directions/" + profile))
                    .timeout(Duration.ofSeconds(12))
                    .header("User-Agent", "TraktoRouteBackend/1.0 (UPC-Academic)")
                    .header("Authorization", apiKey)
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() < 200 || resp.statusCode() >= 300) {
                throw new RoutingUnavailableException("OpenRouteService returned HTTP " + resp.statusCode(), null);
            }
            String rawJson = resp.body();
            if (rawJson == null || rawJson.isBlank()) {
                return Optional.empty();
            }

            JsonNode routes = objectMapper.readTree(rawJson).path("routes");
            if (!routes.isArray() || routes.isEmpty()) {
                return Optional.empty();
            }

            JsonNode firstRoute = routes.get(0);
            JsonNode summary = firstRoute.path("summary");
            String encodedPolyline = firstRoute.path("geometry").asText("");
            double distance = summary.path("distance").asDouble(-1);
            double duration = summary.path("duration").asDouble(-1);
            if (distance <= 0 || duration <= 0 || encodedPolyline.isBlank()) {
                throw new RoutingUnavailableException("Unexpected OpenRouteService response format", null);
            }

            return Optional.of(new RouteResult(
                    Math.max(1L, Math.round(distance)),
                    Math.max(1L, Math.round(duration)),
                    encodedPolyline,
                    Instant.now()
            ));
        } catch (RoutingUnavailableException e) {
            throw e;
        } catch (Exception e) {
            throw new RoutingUnavailableException("OpenRouteService API call failed: " + e.getMessage(), e);
        }
    }

    private Optional<RouteResult> computeViaOsrm(GeoPoint origin, GeoPoint destination) {
        String coords = origin.longitude() + "," + origin.latitude() + ";" + destination.longitude() + "," + destination.latitude();
        URI uri = URI.create(osrmBaseUrl + "/route/v1/driving/" + coords + "?overview=simplified&geometries=polyline");
        try {
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(uri)
                    .timeout(Duration.ofSeconds(12))
                    .header("User-Agent", "TraktoRouteBackend/1.0 (UPC-Academic)")
                    .header("Accept", "application/json")
                    .GET()
                    .build();
            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() < 200 || resp.statusCode() >= 300) {
                throw new RoutingUnavailableException("OSRM returned HTTP " + resp.statusCode(), null);
            }
            String rawJson = resp.body();
            if (rawJson == null || rawJson.isBlank()) {
                return Optional.empty();
            }
            JsonNode root = objectMapper.readTree(rawJson);
            JsonNode routes = root.path("routes");
            if (!routes.isArray() || routes.isEmpty()) {
                return Optional.empty();
            }
            JsonNode firstRoute = routes.get(0);
            double distance = firstRoute.path("distance").asDouble(-1);
            double duration = firstRoute.path("duration").asDouble(-1);
            String encodedPolyline = firstRoute.path("geometry").asText("");
            if (distance <= 0 || duration <= 0 || encodedPolyline.isBlank()) {
                return Optional.empty();
            }
            return Optional.of(new RouteResult(
                    Math.max(1L, Math.round(distance)),
                    Math.max(1L, Math.round(duration)),
                    encodedPolyline,
                    Instant.now()
            ));
        } catch (RoutingUnavailableException e) {
            throw e;
        } catch (Exception e) {
            throw new RoutingUnavailableException(
                    "OpenRouteService API key is not configured and free OSM OSRM routing fallback failed: " + e.getMessage(), e
            );
        }
    }
}
