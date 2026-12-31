package com.colegio.gestionescolar.shared.security.port;
import java.util.List;

public interface TokenProviderPort {

    String generateToken(Long userId, List<String> roles, Long sessionId);

    String extractUserId(String token);

    Long extractSessionId(String token);

    boolean validateToken(String token, String userId);

}