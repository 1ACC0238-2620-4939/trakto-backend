package com.trakto.traktoroute.routes;

import com.trakto.traktoroute.routes.application.queries.ComputeRouteQuery;
import com.trakto.traktoroute.routes.application.services.RouteQueryService;
import com.trakto.traktoroute.routes.domain.exceptions.RoutingUnavailableException;
import com.trakto.traktoroute.routes.domain.model.valueobjects.GeoPoint;
import com.trakto.traktoroute.routes.domain.model.valueobjects.RouteResult;
import com.trakto.traktoroute.routes.domain.port.gateway.RoutingGateway;
import com.trakto.traktoroute.routes.infrastructure.ors.adapters.OpenRouteServiceRoutingGatewayAdapter;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class OpenRouteServiceRoutingGatewayAdapterTests {

    @Test
    void missingOrsApiKeyThrowsRoutingUnavailableInsteadOfFabricatingRoute() {
        var adapter = new OpenRouteServiceRoutingGatewayAdapter(
                "https://api.openrouteservice.org",
                "",
                "driving-car"
        );
        var origin = new GeoPoint(-12.0464, -77.0428);
        var destination = new GeoPoint(-12.1211, -77.0293);

        assertThrows(RoutingUnavailableException.class, () -> adapter.computeRoute(origin, destination));
    }

    @Test
    void routeQueryServiceRejectsIdenticalOriginAndDestination() {
        RoutingGateway stubGateway = (o, d) -> Optional.of(new RouteResult(1000, 120, "stub_polyline", Instant.now()));
        var service = new RouteQueryService(stubGateway);
        var point = new GeoPoint(-12.0464, -77.0428);

        var result = service.handle(new ComputeRouteQuery(point, point));
        assertTrue(result.isFailure());
    }
}
