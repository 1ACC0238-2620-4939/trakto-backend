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
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/routes")
@Tag(name = "Route - Query", description = "Route calculation (OpenRouteService / OSM) and free place search")
public class RouteQueryController {

    private final RouteQueryService routeQueryService;
    private final RestClient nominatimClient;

    public RouteQueryController(RouteQueryService routeQueryService) {
        this.routeQueryService = routeQueryService;
        this.nominatimClient = RestClient.builder()
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeader(HttpHeaders.USER_AGENT, "TraktoRouteBackend/1.0 (UPC-Academic-1ACC0238)")
                .build();
    }

    @GetMapping
    @Operation(
            summary = "Compute a route",
            description = "Computes the driving route between an origin and a destination, including the encoded polyline"
    )
    public ResponseEntity<?> computeRoute(@Valid @ParameterObject ComputeRouteRequest request) {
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

    @GetMapping("/geocode")
    @Operation(
            summary = "Search places by address (OpenStreetMap Nominatim free)",
            description = "Resolves free-text Peruvian addresses into coordinates so mobile users never have to type raw lat/lon"
    )
    @SuppressWarnings("unchecked")
    public ResponseEntity<?> geocode(@RequestParam String query) {
        if (query == null || query.trim().length() < 3) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("query", "Search query must have at least 3 characters")
            );
        }
        try {
            String encoded = URLEncoder.encode(query.trim(), StandardCharsets.UTF_8);
            List<Map<String, Object>> results = nominatimClient.get()
                    .uri("/search?format=json&limit=5&countrycodes=pe&q=" + encoded)
                    .accept(MediaType.APPLICATION_JSON)
                    .retrieve()
                    .body(List.class);

            if (results == null) {
                return ResponseEntity.ok(List.of());
            }

            List<GeocodePlaceResponse> places = results.stream()
                    .map(item -> new GeocodePlaceResponse(
                            String.valueOf(item.getOrDefault("display_name", "")),
                            Double.parseDouble(String.valueOf(item.get("lat"))),
                            Double.parseDouble(String.valueOf(item.get("lon")))
                    ))
                    .toList();
            return ResponseEntity.ok(places);
        } catch (Exception e) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.unexpected("Geocoding", "OpenStreetMap Nominatim lookup failed: " + e.getMessage())
            );
        }
    }

    public record GeocodePlaceResponse(String displayName, double latitude, double longitude) {
    }
}
