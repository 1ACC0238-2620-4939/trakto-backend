package com.trakto.traktoroute.iam.application.services;

import com.trakto.traktoroute.iam.application.commands.RegisterAccountCommand;
import com.trakto.traktoroute.iam.application.commands.SignInCommand;
import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.iam.infrastructure.security.JwtTokenService;
import com.trakto.traktoroute.iam.infrastructure.security.PasswordHasher;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class IamCommandService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordHasher passwordHasher;
    private final JwtTokenService jwtTokenService;

    public IamCommandService(
            UserAccountRepository userAccountRepository,
            PasswordHasher passwordHasher,
            JwtTokenService jwtTokenService
    ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordHasher = passwordHasher;
        this.jwtTokenService = jwtTokenService;
    }

    @Transactional
    public Result<AuthResult, ApplicationError> handle(RegisterAccountCommand command) {
        if (command.email() == null || command.email().isBlank() || !command.email().contains("@")) {
            return Result.failure(ApplicationError.validationError("email", "Valid email is required"));
        }
        String normalizedEmail = command.email().trim().toLowerCase(Locale.ROOT);
        if (userAccountRepository.existsByEmail(normalizedEmail)) {
            return Result.failure(ApplicationError.conflict("UserAccount", "Email is already registered"));
        }

        try {
            String hashed = passwordHasher.hash(command.password());
            UserAccount account = UserAccount.register(normalizedEmail, hashed, command.fullName(), command.role());
            UserAccount saved = userAccountRepository.save(account);
            String token = jwtTokenService.generateToken(saved);
            return Result.success(new AuthResult(saved, token));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("UserAccount", e.getMessage()));
        }
    }

    @Transactional(readOnly = true)
    public Result<AuthResult, ApplicationError> handle(SignInCommand command) {
        if (command.email() == null || command.email().isBlank() || command.password() == null || command.password().isBlank()) {
            return Result.failure(ApplicationError.validationError("credentials", "Email and password are required"));
        }
        String normalizedEmail = command.email().trim().toLowerCase(Locale.ROOT);
        var accountOpt = userAccountRepository.findByEmail(normalizedEmail);
        if (accountOpt.isEmpty()) {
            return Result.failure(ApplicationError.unauthorized("Sign-in", "Invalid email or password"));
        }
        UserAccount account = accountOpt.get();
        if (!account.isActive() || !passwordHasher.matches(command.password(), account.getPasswordHash())) {
            return Result.failure(ApplicationError.unauthorized("Sign-in", "Invalid email or password"));
        }
        String token = jwtTokenService.generateToken(account);
        return Result.success(new AuthResult(account, token));
    }

    public record AuthResult(UserAccount account, String token) {
    }
}
