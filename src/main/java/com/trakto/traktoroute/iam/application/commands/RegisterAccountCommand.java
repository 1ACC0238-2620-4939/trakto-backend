package com.trakto.traktoroute.iam.application.commands;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;

import java.util.UUID;

public record RegisterAccountCommand(
        String email,
        String password,
        String fullName,
        UserRole role,
        UUID organizationId,
        String organizationName,
        String demoPin
) {
    public RegisterAccountCommand(String email, String password, String fullName, UserRole role) {
        this(email, password, fullName, role, null, null, null);
    }
}
