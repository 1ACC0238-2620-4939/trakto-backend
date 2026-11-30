package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.adapters;

import com.trakto.traktoroute.iam.domain.model.aggregates.UserAccount;
import com.trakto.traktoroute.iam.domain.model.enums.UserRole;
import com.trakto.traktoroute.iam.domain.repositories.UserAccountRepository;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.UserAccountPersistenceEntity;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.UserAccountJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserAccountRepositoryImpl implements UserAccountRepository {

    private final UserAccountJpaRepository jpaRepository;

    public UserAccountRepositoryImpl(UserAccountJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public UserAccount save(UserAccount userAccount) {
        UserAccountPersistenceEntity entity = jpaRepository.findByUserId(userAccount.getId())
                .orElseGet(UserAccountPersistenceEntity::new);
        entity.setUserId(userAccount.getId());
        entity.setEmail(userAccount.getEmail());
        entity.setPasswordHash(userAccount.getPasswordHash());
        entity.setFullName(userAccount.getFullName());
        entity.setRole(userAccount.getRole());
        entity.setOrganizationId(userAccount.getOrganizationId());
        entity.setOrganizationName(userAccount.getOrganizationName());
        entity.setDemoPin(userAccount.getDemoPin());
        entity.setActive(userAccount.isActive());
        UserAccountPersistenceEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<UserAccount> findByEmail(String email) {
        return jpaRepository.findByEmail(email).map(UserAccountRepositoryImpl::toDomain);
    }

    @Override
    public Optional<UserAccount> findById(UUID id) {
        return jpaRepository.findByUserId(id).map(UserAccountRepositoryImpl::toDomain);
    }

    @Override
    public Optional<UserAccount> findByDemoPin(String demoPin) {
        return jpaRepository.findByDemoPin(demoPin).map(UserAccountRepositoryImpl::toDomain);
    }

    @Override
    public List<UserAccount> findByRole(UserRole role) {
        return jpaRepository.findByRole(role).stream().map(UserAccountRepositoryImpl::toDomain).toList();
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    private static UserAccount toDomain(UserAccountPersistenceEntity entity) {
        return UserAccount.reconstitute(
                entity.getUserId(),
                entity.getEmail(),
                entity.getPasswordHash(),
                entity.getFullName(),
                entity.getRole(),
                entity.getOrganizationId(),
                entity.getOrganizationName(),
                entity.getDemoPin(),
                entity.isActive()
        );
    }
}
