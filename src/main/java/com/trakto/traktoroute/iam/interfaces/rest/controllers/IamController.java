package com.trakto.traktoroute.iam.interfaces.rest.controllers;

import com.trakto.traktoroute.iam.application.commands.RegisterAccountCommand;
import com.trakto.traktoroute.iam.application.commands.SignInCommand;
import com.trakto.traktoroute.iam.application.services.IamCommandService;
import com.trakto.traktoroute.iam.application.services.IamQueryService;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/iam")
@Tag(name = "IAM - Authentication", description = "Account registration, sign-in and JWT verification")
public class IamController {

    private final IamCommandService iamCommandService;
    private final IamQueryService iamQueryService;

    public IamController(IamCommandService iamCommandService, IamQueryService iamQueryService) {
        this.iamCommandService = iamCommandService;
        this.iamQueryService = iamQueryService;
    }

    @PostMapping("/sign-up")
    @Operation(summary = "Register a new user account", description = "Creates a user account with salted PBKDF2 password hashing and returns a signed JWT")
    public ResponseEntity<?> signUp(@RequestBody SignUpRequest request) {
        UserRole role = UserRole.OPERATOR;
        if (request.role() != null && !request.role().isBlank()) {
            try {
                role = UserRole.valueOf(request.role().trim().toUpperCase());
            } catch (IllegalArgumentException e) {
                return ResponseEntityAssembler.toResponseEntityFromResult(
                        com.trakto.traktoroute.shared.application.result.Result.failure(
                                com.trakto.traktoroute.shared.application.result.ApplicationError.validationError("role", "Invalid role")
                        ),
                        v -> v,
                        HttpStatus.BAD_REQUEST
                );
            }
        }

        var result = iamCommandService.handle(new RegisterAccountCommand(
                request.email(),
                request.password(),
                request.fullName(),
                role
        ));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                r -> new AuthResponse(
                        r.account().getId(),
                        r.account().getEmail(),
                        r.account().getFullName(),
                        r.account().getRole().name(),
                        r.token()
                ),
                HttpStatus.CREATED
        );
    }

    @PostMapping("/sign-in")
    @Operation(summary = "Authenticate user", description = "Validates credentials and returns a signed JWT token")
    public ResponseEntity<?> signIn(@RequestBody SignInRequest request) {
        var result = iamCommandService.handle(new SignInCommand(request.email(), request.password()));
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                r -> new AuthResponse(
                        r.account().getId(),
                        r.account().getEmail(),
                        r.account().getFullName(),
                        r.account().getRole().name(),
                        r.token()
                ),
                HttpStatus.OK
        );
    }

    @GetMapping("/me")
    @Operation(summary = "Get authenticated user", description = "Returns the current user resolved from the Authorization Bearer JWT header")
    public ResponseEntity<?> me(@RequestHeader(value = HttpHeaders.AUTHORIZATION, required = false) String authorization) {
        var result = iamQueryService.resolveAuthenticatedUser(authorization);
        return ResponseEntityAssembler.toResponseEntityFromResult(
                result,
                u -> new AuthenticatedUserResponse(
                        u.getId(),
                        u.getEmail(),
                        u.getFullName(),
                        u.getRole().name(),
                        u.isActive()
                ),
                HttpStatus.OK
        );
    }

    public record SignUpRequest(String email, String password, String fullName, String role) {
    }

    public record SignInRequest(String email, String password) {
    }

    public record AuthResponse(UUID userId, String email, String fullName, String role, String token) {
    }

    public record AuthenticatedUserResponse(UUID userId, String email, String fullName, String role, boolean active) {
    }
}
