package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

public interface AuthRateLimitUseCase {

    void validateLoginRateLimit(String usernameOrEmail, String ip);

    void validatePasswordRecoveryRateLimit(String username);
}