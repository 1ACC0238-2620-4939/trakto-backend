package com.trakto.traktoroute.iam.infrastructure.security;

import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@Component
public class JwtTokenService {

    private final SecretKey secretKey;
    private final long expirationSeconds;

    public JwtTokenService(
            @Value("${trakto.security.jwt.secret:}") String configuredSecret,
            @Value("${trakto.security.jwt.expiration-seconds:86400}") long expirationSeconds
    ) {
        String effectiveSecret = (configuredSecret == null || configuredSecret.isBlank())
                ? "trakto-route-ephemeral-dev-only-" + UUID.randomUUID()
                : configuredSecret;
        this.secretKey = deriveKey(effectiveSecret);
        this.expirationSeconds = expirationSeconds > 0 ? expirationSeconds : 86400;
    }

    private static SecretKey deriveKey(String secret) {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256")
                    .digest(secret.getBytes(StandardCharsets.UTF_8));
            return Keys.hmacShaKeyFor(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    public String generateToken(UserAccount user) {
        Instant now = Instant.now();
        Instant expiresAt = now.plusSeconds(expirationSeconds);
        return Jwts.builder()
                .subject(user.getId().toString())
                .claim("email", user.getEmail())
                .claim("role", user.getRole().name())
                .claim("fullName", user.getFullName())
                .claim("organizationId", user.getOrganizationId().toString())
                .claim("organizationName", user.getOrganizationName())
                .issuedAt(Date.from(now))
                .expiration(Date.from(expiresAt))
                .signWith(secretKey)
                .compact();
    }

    public Optional<AuthenticatedPrincipal> parseToken(String token) {
        if (token == null || token.isBlank()) {
            return Optional.empty();
        }
        try {
            Claims claims = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
            UUID userId = UUID.fromString(claims.getSubject());
            String email = claims.get("email", String.class);
            String role = claims.get("role", String.class);
            String fullName = claims.get("fullName", String.class);
            String orgIdStr = claims.get("organizationId", String.class);
            UUID organizationId = orgIdStr != null ? UUID.fromString(orgIdStr) : userId;
            String organizationName = claims.get("organizationName", String.class);
            return Optional.of(new AuthenticatedPrincipal(userId, email, role, fullName, organizationId, organizationName));
        } catch (JwtException | IllegalArgumentException e) {
            return Optional.empty();
        }
    }

    public record AuthenticatedPrincipal(
            UUID userId,
            String email,
            String role,
            String fullName,
            UUID organizationId,
            String organizationName
    ) {
        public boolean isOperator() {
            return "OPERATOR".equalsIgnoreCase(role) || "ADMIN".equalsIgnoreCase(role);
        }

        public boolean isClient() {
            return "CLIENT".equalsIgnoreCase(role);
        }
    }
}
