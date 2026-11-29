package com.trakto.traktoroute.iam.domain.model.aggregates;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;

import java.util.Locale;
import java.util.UUID;

public class UserAccount {

    private final UUID id;
    private final String email;
    private final String passwordHash;
    private final String fullName;
    private final UserRole role;
    private final UUID organizationId;
    private final String organizationName;
    private final String demoPin;
    private final boolean active;

    private UserAccount(
            UUID id,
            String email,
            String passwordHash,
            String fullName,
            UserRole role,
            UUID organizationId,
            String organizationName,
            String demoPin,
            boolean active
    ) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.role = role;
        this.organizationId = organizationId;
        this.organizationName = organizationName;
        this.demoPin = demoPin;
        this.active = active;
    }

    public static UserAccount register(
            String email,
            String passwordHash,
            String fullName,
            UserRole role,
            UUID organizationId,
            String organizationName,
            String demoPin
    ) {
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password hash is required");
        }
        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name is required");
        }
        UserRole effectiveRole = role == null ? UserRole.OPERATOR : role;
        UUID effectiveOrgId = organizationId != null ? organizationId : UUID.randomUUID();
        String effectiveOrgName = (organizationName == null || organizationName.isBlank())
                ? (effectiveRole == UserRole.CLIENT ? "Organización Cliente" : "Trakto Transportes SAC")
                : organizationName.trim();
        return new UserAccount(
                UUID.randomUUID(),
                email.trim().toLowerCase(Locale.ROOT),
                passwordHash,
                fullName.trim(),
                effectiveRole,
                effectiveOrgId,
                effectiveOrgName,
                demoPin == null || demoPin.isBlank() ? null : demoPin.trim(),
                true
        );
    }

    public static UserAccount reconstitute(
            UUID id,
            String email,
            String passwordHash,
            String fullName,
            UserRole role,
            UUID organizationId,
            String organizationName,
            String demoPin,
            boolean active
    ) {
        return new UserAccount(id, email, passwordHash, fullName, role, organizationId, organizationName, demoPin, active);
    }

    public UUID getId() { return id; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public String getFullName() { return fullName; }
    public UserRole getRole() { return role; }
    public UUID getOrganizationId() { return organizationId; }
    public String getOrganizationName() { return organizationName; }
    public String getDemoPin() { return demoPin; }
    public boolean isActive() { return active; }
}
