package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "terms_acceptances")
public class TermsAcceptanceEntity {
    @Id @Column(name = "user_id", nullable = false, length = 36)
    private String userId;
    @Column(nullable = false, length = 32)
    private String version;
    @Column(nullable = false, length = 16)
    private String language;
    @Column(name = "accepted_at", nullable = false)
    private Instant acceptedAt;
    protected TermsAcceptanceEntity() {}
    public TermsAcceptanceEntity(UUID userId, String version, String language, Instant acceptedAt) {
        this.userId = userId.toString(); this.version = version; this.language = language; this.acceptedAt = acceptedAt;
    }
    public String getVersion() { return version; }
    public String getLanguage() { return language; }
    public Instant getAcceptedAt() { return acceptedAt; }
}
