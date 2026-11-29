package com.trakto.traktoroute.iam.domain.repositories;

import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserAccountRepository {
    UserAccount save(UserAccount userAccount);
    Optional<UserAccount> findByEmail(String email);
    Optional<UserAccount> findById(UUID id);
    Optional<UserAccount> findByDemoPin(String demoPin);
    List<UserAccount> findByRole(UserRole role);
    boolean existsByEmail(String email);
}
