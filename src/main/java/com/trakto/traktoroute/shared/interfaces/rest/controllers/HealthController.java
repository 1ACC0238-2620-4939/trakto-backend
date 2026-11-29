package com.trakto.traktoroute.shared.interfaces.rest.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/health")
@Tag(name = "Health", description = "Service readiness and liveness probe")
public class HealthController {

    private final String routingProvider;

    public HealthController(
            @Value("${trakto.routing.provider:ors}") String routingProvider
    ) {
        this.routingProvider = routingProvider;
    }

    @GetMapping
    @Operation(summary = "Health check", description = "Returns basic service health status for local and Render probes")
    public ResponseEntity<Map<String, Object>> health() {
        return ResponseEntity.ok(Map.of(
                "status", "UP",
                "service", "TraktoRoute",
                "routingProvider", routingProvider,
                "timestamp", Instant.now().toString()
        ));
    }
}
