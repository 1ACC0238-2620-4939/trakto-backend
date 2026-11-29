package com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.repositories;

import com.trakto.traktoroute.incidents.domain.model.enums.IncidentStatus;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentType;
import com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.entities.IncidentRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IncidentJpaRepository extends JpaRepository<IncidentRecordEntity, Long> {
    Optional<IncidentRecordEntity> findByIncidentId(UUID incidentId);
    List<IncidentRecordEntity> findByTripIdOrderByReportedAtDesc(UUID tripId);
    List<IncidentRecordEntity> findAllByOrderByReportedAtDesc();
    long countByCarrierOrganizationIdAndStatusNot(UUID carrierOrganizationId, IncidentStatus status);
    List<IncidentRecordEntity> findByTypeOrderByReportedAtDesc(IncidentType type);
}
