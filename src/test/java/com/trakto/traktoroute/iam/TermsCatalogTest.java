package com.trakto.traktoroute.iam;

import com.trakto.traktoroute.iam.application.services.TermsCatalog;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TermsCatalogTest {
    @Test void currentDocumentsAreAvailableAndUnknownVersionsRejected() {
        assertNotNull(TermsCatalog.text(TermsCatalog.CURRENT, "es_419"));
        assertNotNull(TermsCatalog.text(TermsCatalog.CURRENT, "en_US"));
        assertFalse(TermsCatalog.supports("old", "es_419"));
        assertFalse(TermsCatalog.supports(TermsCatalog.CURRENT, "fr"));
    }
}
