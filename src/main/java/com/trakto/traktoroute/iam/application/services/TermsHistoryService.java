package com.trakto.traktoroute.iam.application.services;

import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.entities.VersionedTermsAcceptanceEntity;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.TermsAcceptanceJpaRepository;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.VersionedTermsAcceptanceJpaRepository;
import com.trakto.traktoroute.iam.infrastructure.persistence.jpa.repositories.UserAccountJpaRepository;
import jakarta.persistence.EntityManager;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TermsHistoryService {
    private final TermsAcceptanceJpaRepository legacy;
    private final VersionedTermsAcceptanceJpaRepository history;
    private final UserAccountJpaRepository accounts;
    private final EntityManager entityManager;

    public TermsHistoryService(TermsAcceptanceJpaRepository legacy, VersionedTermsAcceptanceJpaRepository history,
                               UserAccountJpaRepository accounts, EntityManager entityManager) {
        this.legacy = legacy;
        this.history = history;
        this.accounts = accounts;
        this.entityManager = entityManager;
    }

    public record Acceptance(String version, String language, Instant acceptedAt, String text, String textSha256) {}

    @Transactional(readOnly = true)
    public List<Acceptance> all(UUID userId) {
        String id = userId.toString();
        Map<String, Acceptance> byVersion = new LinkedHashMap<>();
        // Keep original legacy record authoritative for its version; do not fabricate an original hash.
        legacy.findById(id).ifPresent(a -> byVersion.put(a.getVersion(), new Acceptance(a.getVersion(),
            a.getLanguage(), a.getAcceptedAt(), TermsCatalog.text(a.getVersion(), a.getLanguage()), null)));
        for (var a : history.findByUserIdOrderByAcceptedAtDesc(id)) {
            byVersion.putIfAbsent(a.getVersion(), new Acceptance(a.getVersion(), a.getLanguage(),
                a.getAcceptedAt(), TermsCatalog.text(a.getVersion(), a.getLanguage()), a.getTextSha256()));
        }
        return byVersion.values().stream().sorted(Comparator.comparing(Acceptance::acceptedAt).reversed()).toList();
    }

    @Transactional
    public boolean acceptCurrent(UUID userId, String version, String language) {
        if (!TermsCatalog.CURRENT.equals(version) || !TermsCatalog.supports(version, language)) {
            throw new IllegalArgumentException("Current terms required");
        }
        // Serialize acceptance requests for the same user. No overwrites on retry.
        accounts.lockByUserId(userId).orElseThrow();
        if (all(userId).stream().anyMatch(a -> version.equals(a.version()))) return false;
        String text = TermsCatalog.text(version, language);
        entityManager.persist(new VersionedTermsAcceptanceEntity(userId.toString(), version, language, Instant.now(), sha256(text)));
        entityManager.flush();
        return true;
    }

    private static String sha256(String text) {
        try {
            return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8)));
        } catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
}
