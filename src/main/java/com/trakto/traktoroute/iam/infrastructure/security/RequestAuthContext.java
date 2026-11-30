package com.trakto.traktoroute.iam.infrastructure.security;

import java.util.Optional;

public final class RequestAuthContext {

    private static final ThreadLocal<JwtTokenService.AuthenticatedPrincipal> CURRENT = new ThreadLocal<>();

    private RequestAuthContext() {
    }

    public static void set(JwtTokenService.AuthenticatedPrincipal principal) {
        CURRENT.set(principal);
    }

    public static Optional<JwtTokenService.AuthenticatedPrincipal> get() {
        return Optional.ofNullable(CURRENT.get());
    }

    public static JwtTokenService.AuthenticatedPrincipal require() {
        var principal = CURRENT.get();
        if (principal == null) {
            throw new IllegalStateException("Authenticated principal is not available");
        }
        return principal;
    }

    public static void clear() {
        CURRENT.remove();
    }
}
