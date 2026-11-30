package com.trakto.traktoroute.iam.application.services;

import com.trakto.traktoroute.fleet.application.commands.driver.CreateDriverCommand;
import com.trakto.traktoroute.fleet.application.services.driver.DriverCommandService;
import com.trakto.traktoroute.fleet.domain.model.aggregates.Driver;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.LicenseNumber;
import com.trakto.traktoroute.fleet.domain.model.valueobjects.driver.ProfileId;
import com.trakto.traktoroute.iam.application.commands.RegisterAccountCommand;
import com.trakto.traktoroute.iam.application.commands.SignInCommand;
import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.iam.infrastructure.security.JwtTokenService;
import com.trakto.traktoroute.iam.infrastructure.security.PasswordHasher;
import com.trakto.traktoroute.profiles.application.commands.CreateProfileCommand;
import com.trakto.traktoroute.profiles.application.services.ProfileCommandService;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;
import java.util.UUID;

@Service
public class IamCommandService {

    private final UserAccountRepository userAccountRepository;
    private final PasswordHasher passwordHasher;
    private final JwtTokenService jwtTokenService;
    private final ProfileCommandService profileCommandService;
    private final DriverCommandService driverCommandService;
    private final boolean demoPinLoginEnabled;

    public IamCommandService(
            UserAccountRepository userAccountRepository,
            PasswordHasher passwordHasher,
            JwtTokenService jwtTokenService,
            ProfileCommandService profileCommandService,
            DriverCommandService driverCommandService,
            @Value("${trakto.demo.pin-login.enabled:false}") boolean demoPinLoginEnabled
    ) {
        this.userAccountRepository = userAccountRepository;
        this.passwordHasher = passwordHasher;
        this.jwtTokenService = jwtTokenService;
        this.profileCommandService = profileCommandService;
        this.driverCommandService = driverCommandService;
        this.demoPinLoginEnabled = demoPinLoginEnabled;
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
            UserAccount account = UserAccount.register(
                    normalizedEmail,
                    hashed,
                    command.fullName(),
                    command.role(),
                    command.organizationId(),
                    command.organizationName(),
                    command.demoPin()
            );
            UserAccount saved = userAccountRepository.save(account);
            ensureLinkedProfile(saved.getId(), saved.getFullName());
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

    @Transactional(readOnly = true)
    public Result<AuthResult, ApplicationError> handleDemoPin(String pin) {
        if (!demoPinLoginEnabled) {
            return Result.failure(ApplicationError.forbidden("Demo PIN", "Demo PIN login is disabled in this environment"));
        }
        if (pin == null || pin.isBlank()) {
            return Result.failure(ApplicationError.validationError("pin", "Demo PIN is required"));
        }
        var accountOpt = userAccountRepository.findByDemoPin(pin.trim());
        if (accountOpt.isEmpty() || !accountOpt.get().isActive()) {
            return Result.failure(ApplicationError.unauthorized("Demo PIN", "Invalid demo PIN"));
        }
        UserAccount account = accountOpt.get();
        String token = jwtTokenService.generateToken(account);
        return Result.success(new AuthResult(account, token));
    }

    /**
     * Atomic supervisor operation: creates a linked Profile + Driver in one call from Android UI
     * without requiring manual Swagger profile creation.
     */
    @Transactional
    public Result<Driver, ApplicationError> registerDriverAtomically(
            String givenNames,
            String paternalSurname,
            String maternalSurname,
            String licenseNumber
    ) {
        try {
            UUID userRef = UUID.randomUUID();
            var personName = new PersonName(
                    givenNames == null ? "" : givenNames.trim(),
                    paternalSurname == null ? "" : paternalSurname.trim(),
                    (maternalSurname == null || maternalSurname.isBlank()) ? "-" : maternalSurname.trim()
            );
            var profileRes = profileCommandService.handle(
                    new CreateProfileCommand(new UserReferenceId(userRef), personName)
            );
            if (profileRes.isFailure()) {
                return profileRes.map(ignored -> null);
            }
            var createdProfileId = profileRes.getOrElse(null);
            return driverCommandService.handle(new CreateDriverCommand(
                    new ProfileId(createdProfileId.value()),
                    new LicenseNumber(licenseNumber)
            ));
        } catch (IllegalArgumentException e) {
            return Result.failure(ApplicationError.validationError("DriverRegistration", e.getMessage()));
        }
    }

    private void ensureLinkedProfile(UUID userId, String fullName) {
        String[] parts = fullName.trim().split("\\s+");
        String given = parts.length > 0 ? parts[0] : "Usuario";
        String paternal = parts.length > 1 ? parts[1] : "Trakto";
        String maternal = parts.length > 2 ? parts[2] : "Route";
        try {
            profileCommandService.handle(new CreateProfileCommand(
                    new UserReferenceId(userId),
                    new PersonName(given, paternal, maternal)
            ));
        } catch (Exception ignored) {
            // Profile already exists or non-blocking
        }
    }

    public record AuthResult(UserAccount account, String token) {
    }
}
