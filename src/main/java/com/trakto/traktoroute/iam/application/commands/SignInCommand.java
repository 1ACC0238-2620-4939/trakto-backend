package com.trakto.traktoroute.iam.application.commands;

public record SignInCommand(
        String email,
        String password
) {
}
