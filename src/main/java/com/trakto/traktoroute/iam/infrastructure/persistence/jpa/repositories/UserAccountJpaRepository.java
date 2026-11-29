package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.UserAccountPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserAccountJpaRepository extends JpaRepository<UserAccountPersistenceEntity, Long> {
    Optional<UserAccountPersistenceEntity> findByEmail(String email);
    Optional<UserAccountPersistenceEntity> findByUserId(UUID userId);
    Optional<UserAccountPersistenceEntity> findByDemoPin(String demoPin);
    List<UserAccountPersistenceEntity> findByRole(UserRole role);
    boolean existsByEmail(String email);
}
