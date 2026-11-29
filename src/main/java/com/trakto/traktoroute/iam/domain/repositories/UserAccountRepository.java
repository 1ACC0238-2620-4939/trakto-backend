package com.trakto.traktoroute.iam.domain.repositories;

import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;

import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository {
    UserAccount save(UserAccount userAccount);
    Optional<UserAccount> findByEmail(String email);
    Optional<UserAccount> findById(UUID id);
    boolean existsByEmail(String email);
}
