package com.colegio.gestionescolar.shared.security.port;

public interface RefreshTokenPort {

    String generate(Long sessionId);

    String rotate(Long sessionId, String currentRefreshToken);

    Long extractSessionId(String refreshToken);

    void revoke(Long sessionId);

}
