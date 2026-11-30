package com.trakto.traktoroute.iam.application.services;

import java.util.Map;

/** Published versions must remain available without changing their content. */
public final class TermsCatalog {
    public static final String CURRENT = "2026-11-29-v1";
    private static final Map<String, String> V1_TEXT = Map.of(
        "es_419", "Trakto Route es un prototipo académico para coordinar transporte. Cada usuario debe proteger su cuenta, proporcionar información correcta y usar el servicio de forma autorizada. Los transportistas son responsables de sus operaciones y los clientes de consultar únicamente sus envíos. La ubicación se utiliza para seguimiento; compártala solo cuando corresponda. El servicio puede presentar interrupciones o datos desactualizados y usa servicios cartográficos de terceros. No garantiza rutas aptas para camiones. El proyecto promueve la honestidad, privacidad y responsabilidad profesional conforme a principios ACM/IEEE y CIP. Estas condiciones requieren revisión antes de uso comercial.",
        "en_US", "Trakto Route is an academic prototype for coordinating transport. Users must protect their accounts, provide accurate information and use the service only as authorized. Carriers are responsible for their operations and clients may view only their own shipments. Location is used for tracking and should be shared only when appropriate. The service may be unavailable or display stale data and uses third-party mapping services. Routes are not guaranteed suitable for trucks. The project promotes honesty, privacy and professional responsibility following ACM/IEEE and CIP principles. These terms require review before commercial use."
    );
    private static final Map<String, Map<String, String>> PUBLISHED = Map.of("2026-11-29-v1", V1_TEXT);
    private TermsCatalog() {}
    public static boolean supports(String version, String language) { return version != null && language != null && PUBLISHED.containsKey(version) && PUBLISHED.get(version).containsKey(language); }
    public static String text(String version, String language) { return supports(version, language) ? PUBLISHED.get(version).get(language) : null; }
}
