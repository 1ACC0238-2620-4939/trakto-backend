package com.trakto.traktoroute.incidents.infrastructure.persistence.jpa.entities;

import com.trakto.traktoroute.incidents.domain.model.enums.IncidentStatus;
import com.trakto.traktoroute.incidents.domain.model.enums.IncidentType;
import com.trakto.traktoroute.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "incident_records")
@Getter
@Setter
@NoArgsConstructor
public class IncidentRecordEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "incident_id", nullable = false, unique = true, updatable = false)
    private UUID incidentId;

    @Column(name = "trip_id", nullable = false)
    private UUID tripId;

    @Column(name = "carrier_organization_id")
    private UUID carrierOrganizationId;

    @Column(name = "client_organization_id")
    private UUID clientOrganizationId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false, length = 32)
    private IncidentType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 32)
    private IncidentStatus status;

    @Column(name = "title", nullable = false, length = 160)
    private String title;

    @Column(name = "description", nullable = false, length = 600)
    private String description;

    @Column(name = "latitude", precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(name = "longitude", precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "reported_at", nullable = false)
    private Instant reportedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;
}
