package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.TermsAcceptanceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TermsAcceptanceJpaRepository extends JpaRepository<TermsAcceptanceEntity, String> {}
