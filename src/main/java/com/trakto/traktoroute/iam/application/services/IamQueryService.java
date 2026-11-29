package com.trakto.traktoroute.iam.application.services;

import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.iam.infrastructure.security.JwtTokenService;
import com.trakto.traktoroute.shared.application.result.ApplicationError;
import com.trakto.traktoroute.shared.application.result.Result;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class IamQueryService {

    private final JwtTokenService jwtTokenService;
    private final UserAccountRepository userAccountRepository;

    public IamQueryService(
            JwtTokenService jwtTokenService,
            UserAccountRepository userAccountRepository
    ) {
        this.jwtTokenService = jwtTokenService;
        this.userAccountRepository = userAccountRepository;
    }

    public Result<UserAccount, ApplicationError> resolveAuthenticatedUser(String authorizationHeader) {
        if (authorizationHeader == null || !authorizationHeader.startsWith("Bearer ")) {
            return Result.failure(ApplicationError.unauthorized("Authentication", "Missing or malformed Bearer token"));
        }
        String token = authorizationHeader.substring(7).trim();
        var principalOpt = jwtTokenService.parseToken(token);
        if (principalOpt.isEmpty()) {
            return Result.failure(ApplicationError.unauthorized("Authentication", "Invalid or expired JWT token"));
        }
        var userOpt = userAccountRepository.findById(principalOpt.get().userId());
        if (userOpt.isEmpty() || !userOpt.get().isActive()) {
            return Result.failure(ApplicationError.unauthorized("Authentication", "User account is not active"));
        }
        return Result.success(userOpt.get());
    }
}
