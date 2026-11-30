package com.eurekabank.security;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Utilidad para proteccion CSRF por sesion y validacion de claves de idempotencia emitidas en el servidor.
 */
public final class CsrfUtil {

    public static final String CSRF_SESSION_ATTR = "csrfToken";
    public static final String CSRF_PARAM = "csrfToken";
    private static final String IDEMPOTENCY_KEYS_ATTR = "issuedIdempotencyKeys";

    private CsrfUtil() {
    }

    public static String obtenerOGenerarToken(HttpSession session) {
        Object existing = session.getAttribute(CSRF_SESSION_ATTR);
        if (existing instanceof String token && !token.isBlank()) {
            return token;
        }
        String token = UUID.randomUUID().toString();
        session.setAttribute(CSRF_SESSION_ATTR, token);
        return token;
    }

    public static boolean esTokenValido(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return false;
        }
        Object expectedObj = session.getAttribute(CSRF_SESSION_ATTR);
        String actual = request.getParameter(CSRF_PARAM);
        if (!(expectedObj instanceof String expected) || actual == null) {
            return false;
        }
        return MessageDigest.isEqual(
            expected.getBytes(StandardCharsets.UTF_8),
            actual.getBytes(StandardCharsets.UTF_8)
        );
    }

    @SuppressWarnings("unchecked")
    public static void registrarClaveIdempotencia(HttpSession session, String clave) {
        synchronized (session) {
            Set<String> claves = (Set<String>) session.getAttribute(IDEMPOTENCY_KEYS_ATTR);
            if (claves == null) {
                claves = new HashSet<>();
                session.setAttribute(IDEMPOTENCY_KEYS_ATTR, claves);
            }
            claves.add(clave);
        }
    }

    @SuppressWarnings("unchecked")
    public static boolean fueClaveEmitidaEnSesion(HttpSession session, String clave) {
        if (session == null || clave == null) {
            return false;
        }
        synchronized (session) {
            Set<String> claves = (Set<String>) session.getAttribute(IDEMPOTENCY_KEYS_ATTR);
            return claves != null && claves.contains(clave);
        }
    }
}
