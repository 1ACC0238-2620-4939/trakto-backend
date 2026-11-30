package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.UserAccountPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserAccountJpaRepository extends JpaRepository<UserAccountPersistenceEntity, Long> {
    // TiDB rejects Hibernate's MySQL syntax "FOR UPDATE OF <alias>".
    // A native locking read retains the transactional row lock without the alias.
    @Query(value = "select * from user_accounts where user_id = :userId for update", nativeQuery = true)
    Optional<UserAccountPersistenceEntity> lockByUserId(@Param("userId") UUID userId);
    Optional<UserAccountPersistenceEntity> findByEmail(String email);
    Optional<UserAccountPersistenceEntity> findByUserId(UUID userId);
    Optional<UserAccountPersistenceEntity> findByDemoPin(String demoPin);
    List<UserAccountPersistenceEntity> findByRole(UserRole role);
    boolean existsByEmail(String email);
}
