package com.trakto.traktoroute.iam.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Set;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import java.util.Objects;

/**
 * Enforces JWT Bearer authentication on all operational /api/v1/** endpoints
 * and prevents CLIENT accounts from mutating carrier-managed operational resources.
 */
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 10)
public class JwtAuthorizationFilter extends OncePerRequestFilter {

    private static final Set<String> PUBLIC_EXACT_PATHS = Set.of(
            "/api/v1/health",
            "/api/v1/iam/sign-up",
            "/api/v1/iam/sign-in",
            "/api/v1/iam/terms/current",
            "/api/v1/iam/demo-pin"
    );

    private static final Set<String> CARRIER_ONLY_MUTATION_PREFIXES = Set.of(
            "/api/v1/trips",
            "/api/v1/drivers",
            "/api/v1/vehicles",
            "/api/v1/trackings",
            "/api/v1/incidents",
            "/api/v1/iam/register-driver"
    );

    private final JwtTokenService jwtTokenService;
    private final boolean enforceAuth;
    private final UserAccountRepository accounts;

    public JwtAuthorizationFilter(
            JwtTokenService jwtTokenService,
            UserAccountRepository accounts,
            @Value("${trakto.security.enforce-auth:true}") boolean enforceAuth
    ) {
        this.jwtTokenService = jwtTokenService;
        this.accounts = accounts;
        this.enforceAuth = enforceAuth;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            String path = request.getRequestURI();
            String method = request.getMethod();

            // Always allow CORS preflight, Swagger/OpenAPI, non-API static paths, and explicit public endpoints
            if ("OPTIONS".equalsIgnoreCase(method)
                    || !path.startsWith("/api/v1/")
                    || PUBLIC_EXACT_PATHS.contains(path)) {
                filterChain.doFilter(request, response);
                return;
            }

            String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                String token = authHeader.substring(7).trim();
                var principalOpt = jwtTokenService.parseToken(token);
                if (principalOpt.isPresent()) {
                    var principal = principalOpt.get();
                    var account = accounts.findById(principal.userId());
                    if (account.isEmpty() || !account.get().isActive()
                            || !account.get().getRole().name().equals(principal.role())
                            || !Objects.equals(account.get().getOrganizationId(), principal.organizationId())) {
                        writeError(response, HttpServletResponse.SC_UNAUTHORIZED, "UNAUTHORIZED", "Account is inactive or session is no longer valid");
                        return;
                    }
                    RequestAuthContext.set(principal);

                    // Legacy profile endpoints do not enforce tenant ownership. Clients
                    // must use /profiles/me, which resolves the authenticated user.
                    if ("CLIENT".equalsIgnoreCase(principal.role())
                            && (path.equals("/api/v1/profiles") || path.startsWith("/api/v1/profiles/"))
                            && !path.equals("/api/v1/profiles/me")) {
                        writeError(response, HttpServletResponse.SC_FORBIDDEN, "FORBIDDEN",
                                "Clients can access only their own profile");
                        return;
                    }

                    // Enforce role separation: CLIENT cannot mutate carrier operational resources
                    if ("CLIENT".equalsIgnoreCase(principal.role())
                            && !"GET".equalsIgnoreCase(method)
                            && isCarrierMutationPath(path)) {
                        writeError(response, HttpServletResponse.SC_FORBIDDEN, "FORBIDDEN",
                                "Client role is not allowed to modify carrier operations");
                        return;
                    }

                    // Operator-only read endpoints
                    if ("CLIENT".equalsIgnoreCase(principal.role())
                            && (path.equals("/api/v1/trips/metrics")
                            || path.equals("/api/v1/iam/organizations/clients")
                            || path.startsWith("/api/v1/drivers")
                            || path.startsWith("/api/v1/vehicles"))) {
                        writeError(response, HttpServletResponse.SC_FORBIDDEN, "FORBIDDEN",
                                "Client role cannot access carrier fleet administration endpoints");
                        return;
                    }

                    filterChain.doFilter(request, response);
                    return;
                }
            }

            if (enforceAuth) {
                writeError(response, HttpServletResponse.SC_UNAUTHORIZED, "UNAUTHORIZED",
                        "Valid Authorization Bearer JWT token is required");
                return;
            }

            filterChain.doFilter(request, response);
        } finally {
            RequestAuthContext.clear();
        }
    }

    private static boolean isCarrierMutationPath(String path) {
        for (String prefix : CARRIER_ONLY_MUTATION_PREFIXES) {
            if (path.startsWith(prefix)) {
                return true;
            }
        }
        return false;
    }

    private static void writeError(HttpServletResponse response, int status, String code, String message) throws IOException {
        response.setStatus(status);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"code\":\"" + code + "\",\"message\":\"" + message + "\",\"details\":null}");
    }
}
