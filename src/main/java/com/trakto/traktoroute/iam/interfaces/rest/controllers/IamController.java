package com.trakto.traktoroute.iam.interfaces.rest.controllers;

import com.trakto.traktoroute.fleet.interfaces.rest.transform.driver.entities.DriverResponseFromEntityAssembler;
import com.trakto.traktoroute.iam.application.commands.RegisterAccountCommand;
import com.trakto.traktoroute.iam.application.commands.SignInCommand;
import com.trakto.traktoroute.iam.application.services.IamCommandService;
import com.trakto.traktoroute.iam.application.services.IamQueryService;
import com.trakto.traktoroute.iam.application.services.TermsCatalog;
import com.trakto.traktoroute.iam.application.services.TermsHistoryService;
import org.springframework.transaction.annotation.Transactional;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/iam")
@Tag(name = "IAM - Authentication", description = "Account registration, sign-in, organization directory and JWT verification")
public class IamController {

    private final IamCommandService iamCommandService;
    private final IamQueryService iamQueryService;
    private final UserAccountRepository userAccountRepository;
    private final TermsHistoryService acceptances;

    public IamController(
            IamCommandService iamCommandService,
            IamQueryService iamQueryService,
            UserAccountRepository userAccountRepository,
            TermsHistoryService acceptances
    ) {
        this.iamCommandService = iamCommandService;
        this.iamQueryService = iamQueryService;
        this.userAccountRepository = userAccountRepository;
        this.acceptances = acceptances;
    }

    @PostMapping("/sign-up")
    @Transactional
    @Operation(summary = "Register a new user account", description = "Registers OPERATOR (carrier supervisor) or CLIENT account; rejects privileged ADMIN self-assignment")
    @ApiResponse(responseCode = "201", description = "Account created with signed JWT")
    @ApiResponse(responseCode = "403", description = "Privileged role self-assignment forbidden")
    @ApiResponse(responseCode = "409", description = "Email already registered")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequest request) {
        UserRole role = UserRole.OPERATOR;
        if (request.role() != null && !request.role().isBlank()) {
            try {
                role = UserRole.valueOf(request.role().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                return ResponseEntityAssembler.toResponseEntityFromResult(
                        Result.failure(ApplicationError.validationError("role", "Allowed public roles: OPERATOR, CLIENT")),
                        v -> v,
                        HttpStatus.BAD_REQUEST
                );
            }
        }
        if (role == UserRole.ADMIN) {
            return ResponseEntityAssembler.toResponseEntityFromResult(
                    Result.failure(ApplicationError.forbidden("role", "Public registration cannot self-assign ADMIN role")),
                    v -> v,
                    HttpStatus.FORBIDDEN
            );
        }

        if (!Boolean.TRUE.equals(request.acceptTerms()) || !TermsCatalog.CURRENT.equals(request.termsVersion()) || !TermsCatalog.supports(request.termsVersion(), request.termsLanguage())) {
            return ResponseEntity.badRequest().body(Map.of("error", "Current terms must be accepted"));
        }

        var result = iamCommandService.handle(new RegisterAccountCommand(
                request.email(),
                request.password(),
                request.fullName(),
                role,
                null,
                request.organizationName(),
                null
        ));
        result.toOptional().ifPresent(auth -> acceptances.acceptCurrent(
                auth.account().getId(), request.termsVersion(), request.termsLanguage()));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                IamController::toAuthResponse,
                HttpStatus.CREATED
        );
    }

    @GetMapping("/terms/current")
    public ResponseEntity<?> currentTerms(@RequestParam(defaultValue = "en_US") String language) {
        String text = TermsCatalog.text(TermsCatalog.CURRENT, language);
        if (text == null) return ResponseEntity.badRequest().build();
        return ResponseEntity.ok(Map.of("version", TermsCatalog.CURRENT, "language", language, "effectiveDate", "2026-11-29", "text", text));
    }

    @GetMapping("/terms/accepted")
    public ResponseEntity<?> acceptedTerms(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        var user = iamQueryService.resolveAuthenticatedUser(authorization).toOptional();
        if (user.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        return acceptances.all(user.get().getId()).stream().findFirst()
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }

    @GetMapping("/terms/history")
    public ResponseEntity<?> termsHistory(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        var user = iamQueryService.resolveAuthenticatedUser(authorization).toOptional();
        if (user.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        var history = acceptances.all(user.get().getId());
        return ResponseEntity.ok(Map.of("currentVersion", TermsCatalog.CURRENT,
                "requiresAcceptance", history.stream().noneMatch(a -> TermsCatalog.CURRENT.equals(a.version())),
                "acceptances", history));
    }

    @PostMapping("/terms/accepted")
    @Transactional
    public ResponseEntity<?> acceptTerms(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization,
                                          @RequestBody TermsRequest request) {
        var user = iamQueryService.resolveAuthenticatedUser(authorization).toOptional();
        if (user.isEmpty()) return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        if (!Boolean.TRUE.equals(request.acceptTerms()) || !TermsCatalog.CURRENT.equals(request.version()) || !TermsCatalog.supports(request.version(), request.language()))
            return ResponseEntity.badRequest().build();
        if (!acceptances.acceptCurrent(user.get().getId(), request.version(), request.language()))
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        return ResponseEntity.noContent().build();
    }

    public record TermsRequest(Boolean acceptTerms, String version, String language) {}

    @PostMapping("/sign-in")
    @Operation(summary = "Authenticate user", description = "Validates email/password and returns a signed JWT")
    @ApiResponse(responseCode = "200", description = "Authenticated")
    @ApiResponse(responseCode = "401", description = "Invalid credentials")
    public ResponseEntity<?> signIn(@RequestBody SignInRequest request) {
        var result = iamCommandService.handle(new SignInCommand(request.email(), request.password()));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                IamController::toAuthResponse,
                HttpStatus.OK
        );
    }

    @PostMapping("/demo-pin")
    @Operation(summary = "Local demo PIN sign-in (disabled in cloud)", description = "Quick 4-5 digit PIN sign-in strictly available only when trakto.demo.pin-login.enabled=true")
    @ApiResponse(responseCode = "200", description = "Authenticated via local demo PIN")
    @ApiResponse(responseCode = "403", description = "Disabled in cloud environments")
    public ResponseEntity<?> demoPin(@RequestBody DemoPinRequest request) {
        var result = iamCommandService.handleDemoPin(request != null ? request.pin() : null);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                IamController::toAuthResponse,
                HttpStatus.OK
        );
    }

    @GetMapping("/me")
    @Operation(summary = "Get authenticated user", description = "Returns current user profile and organization resolved from JWT Bearer token")
    @ApiResponse(responseCode = "200", description = "Authenticated user")
    @ApiResponse(responseCode = "401", description = "Missing or invalid token")
    public ResponseEntity<?> me(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        var result = iamQueryService.resolveAuthenticatedUser(authorization);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                u -> new AuthenticatedUserResponse(
                        u.getId(),
                        u.getEmail(),
                        u.getFullName(),
                        u.getRole().name(),
                        u.getOrganizationId(),
                        u.getOrganizationName(),
                        u.isActive()
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/organizations/clients")
    @Operation(summary = "List authorized client organizations", description = "Allows carrier supervisors to select a client organization without copying raw UUIDs")
    public ResponseEntity<List<ClientOrganizationResponse>> listClientOrganizations() {
        Map<UUID, ClientOrganizationResponse> unique = new LinkedHashMap<>();
        for (var account : userAccountRepository.findByRole(UserRole.CLIENT)) {
            unique.putIfAbsent(account.getOrganizationId(), new ClientOrganizationResponse(
                    account.getOrganizationId(),
                    account.getOrganizationName(),
                    account.getFullName(),
                    account.getEmail()
            ));
        }
        return ResponseEntity.ok(List.copyOf(unique.values()));
    }

    @PostMapping("/register-driver")
    @Operation(summary = "Register driver with linked profile atomically", description = "Creates a linked Profile and Driver in one step from the Android carrier app")
    @ApiResponse(responseCode = "201", description = "Driver created with linked profile")
    public ResponseEntity<?> registerDriver(@RequestBody RegisterDriverRequest request) {
        var result = iamCommandService.registerDriverAtomically(
                request.givenNames(),
                request.paternalSurname(),
                request.maternalSurname(),
                request.licenseNumber()
        );
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                DriverResponseFromEntityAssembler::toResponse,
                HttpStatus.CREATED
        );
    }

    private static AuthResponse toAuthResponse(IamCommandService.AuthResult r) {
        return new AuthResponse(
                r.account().getId(),
                r.account().getEmail(),
                r.account().getFullName(),
                r.account().getRole().name(),
                r.account().getOrganizationId(),
                r.account().getOrganizationName(),
                r.token()
        );
    }

    public record SignUpRequest(String email, String password, String fullName, String role, String organizationName, Boolean acceptTerms, String termsVersion, String termsLanguage) {
    }

    public record SignInRequest(String email, String password) {
    }

    public record DemoPinRequest(String pin) {
    }

    public record RegisterDriverRequest(String givenNames, String paternalSurname, String maternalSurname, String licenseNumber) {
    }

    public record ClientOrganizationResponse(UUID organizationId, String organizationName, String contactName, String contactEmail) {
    }

    public record AuthResponse(
            UUID userId,
            String email,
            String fullName,
            String role,
            UUID organizationId,
            String organizationName,
            String token
    ) {
    }

    public record AuthenticatedUserResponse(
            UUID userId,
            String email,
            String fullName,
            String role,
            UUID organizationId,
            String organizationName,
            boolean active
    ) {
    }
}
