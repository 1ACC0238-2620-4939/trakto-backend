package com.trakto.traktoroute.profiles.interfaces.rest.controllers;

import com.trakto.traktoroute.iam.infrastructure.security.RequestAuthContext;
import com.trakto.traktoroute.profiles.application.commands.ChangeProfileFullNameCommand;
import com.trakto.traktoroute.profiles.application.queries.GetProfileByUserReferenceIdQuery;
import com.trakto.traktoroute.profiles.application.services.ProfileCommandService;
import com.trakto.traktoroute.profiles.application.services.ProfileQueryService;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.PersonName;
import com.trakto.traktoroute.profiles.domain.model.valueobjects.UserReferenceId;
import com.trakto.traktoroute.profiles.interfaces.rest.resources.requests.ChangeProfileFullNameRequest;
import com.trakto.traktoroute.profiles.interfaces.rest.transform.ProfileResponseFromEntityAssembler;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.interfaces.rest.transform.ErrorResponseAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/profiles/me")
@Tag(name = "Profile - Current User", description = "View and edit own profile (US03, US04)")
public class CurrentProfileController {

    private final ProfileQueryService profileQueryService;
    private final ProfileCommandService profileCommandService;

    public CurrentProfileController(ProfileQueryService profileQueryService, ProfileCommandService profileCommandService) {
        this.profileQueryService = profileQueryService;
        this.profileCommandService = profileCommandService;
    }

    @GetMapping
    @Operation(summary = "Get authenticated user's own profile (US03)")
    public ResponseEntity<?> getMyProfile() {
        var principalOpt = RequestAuthContext.get();
        if (principalOpt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.unauthorized("Profile", "Authentication required")
            );
        }
        var profile = profileQueryService.handle(
                new GetProfileByUserReferenceIdQuery(new UserReferenceId(principalOpt.get().userId()))
        );
        return ResponseEntity.ok(ProfileResponseFromEntityAssembler.toResourceFromEntity(profile));
    }

    @PatchMapping
    @Operation(summary = "Update authenticated user's own profile name (US04)")
    public ResponseEntity<?> updateMyProfile(@Valid @RequestBody ChangeProfileFullNameRequest request) {
        var principalOpt = RequestAuthContext.get();
        if (principalOpt.isEmpty()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.unauthorized("Profile", "Authentication required")
            );
        }
        var profile = profileQueryService.handle(
                new GetProfileByUserReferenceIdQuery(new UserReferenceId(principalOpt.get().userId()))
        );
        var res = profileCommandService.handle(new ChangeProfileFullNameCommand(
                profile.getProfileId(),
                new PersonName(request.givenNames(), request.paternalSurname(), request.maternalSurname())
        ));
        if (res.isFailure()) {
            return ErrorResponseAssembler.toErrorResponseFromApplicationError(
                    ApplicationError.validationError("Profile", "Could not update profile")
            );
        }
        var updated = profileQueryService.handle(
                new GetProfileByUserReferenceIdQuery(new UserReferenceId(principalOpt.get().userId()))
        );
        return ResponseEntity.ok(ProfileResponseFromEntityAssembler.toResourceFromEntity(updated));
    }
}
