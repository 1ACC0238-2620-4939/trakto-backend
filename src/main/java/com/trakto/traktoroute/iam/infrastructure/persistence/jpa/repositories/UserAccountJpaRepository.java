package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.UserAccountPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserAccountJpaRepository extends JpaRepository<UserAccountPersistenceEntity, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select a from UserAccountPersistenceEntity a where a.userId = :userId")
    Optional<UserAccountPersistenceEntity> lockByUserId(@Param("userId") UUID userId);
    Optional<UserAccountPersistenceEntity> findByEmail(String email);
    Optional<UserAccountPersistenceEntity> findByUserId(UUID userId);
    Optional<UserAccountPersistenceEntity> findByDemoPin(String demoPin);
    List<UserAccountPersistenceEntity> findByRole(UserRole role);
    boolean existsByEmail(String email);
}
