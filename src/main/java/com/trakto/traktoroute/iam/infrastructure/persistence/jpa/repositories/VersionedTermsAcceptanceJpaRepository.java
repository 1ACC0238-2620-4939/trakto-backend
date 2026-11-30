package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.VersionedTermsAcceptanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VersionedTermsAcceptanceJpaRepository extends JpaRepository<VersionedTermsAcceptanceEntity, String> {
    List<VersionedTermsAcceptanceEntity> findByUserIdOrderByAcceptedAtDesc(String userId);
}
