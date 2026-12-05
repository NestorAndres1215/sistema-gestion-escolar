package com.colegio.gestionescolar.shared.security.port;

public interface AccessTokenPort {

    void save(Long sessionId, String accessToken, long expirationMs);

    boolean isValid(Long sessionId, String accessToken);

    void revoke(Long sessionId);
}