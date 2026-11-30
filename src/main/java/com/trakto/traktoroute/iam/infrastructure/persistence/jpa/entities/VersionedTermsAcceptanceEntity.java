package com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities;

import jakarta.persistence.*;
import java.time.Instant;

/** Append-only consent record. A user can accept each published version once. */
@Entity
@Table(name = "terms_acceptance_history", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "version"}))
public class VersionedTermsAcceptanceEntity {
    @Id @Column(name = "acceptance_id", length = 80, nullable = false, updatable = false)
    private String acceptanceId;
    @Column(name = "user_id", length = 36, nullable = false, updatable = false)
    private String userId;
    @Column(length = 32, nullable = false, updatable = false)
    private String version;
    @Column(length = 16, nullable = false, updatable = false)
    private String language;
    @Column(name = "accepted_at", nullable = false, updatable = false)
    private Instant acceptedAt;
    @Column(name = "text_sha256", length = 64, nullable = false, updatable = false)
    private String textSha256;
    protected VersionedTermsAcceptanceEntity() {}
    public VersionedTermsAcceptanceEntity(String userId, String version, String language, Instant acceptedAt, String textSha256) {
        this.acceptanceId = userId + "|" + version;
        this.userId = userId;
        this.version = version;
        this.language = language;
        this.acceptedAt = acceptedAt;
        this.textSha256 = textSha256;
    }
    public String getVersion() { return version; }
    public String getLanguage() { return language; }
    public Instant getAcceptedAt() { return acceptedAt; }
    public String getTextSha256() { return textSha256; }
}
