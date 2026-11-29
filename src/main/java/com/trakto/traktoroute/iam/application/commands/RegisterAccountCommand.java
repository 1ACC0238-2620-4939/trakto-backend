package com.trakto.traktoroute.iam.application.commands;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;

public record RegisterAccountCommand(
        String email,
        String password,
        String fullName,
        UserRole role
) {
}
