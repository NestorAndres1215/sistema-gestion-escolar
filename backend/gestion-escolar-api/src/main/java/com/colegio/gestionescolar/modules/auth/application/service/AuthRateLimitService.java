package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.domain.port.usecase.AuthRateLimitUseCase;
import com.colegio.gestionescolar.shared.cache.port.RateLimitPort;
import com.colegio.gestionescolar.shared.exception.general.TooManyRequestsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthRateLimitService implements AuthRateLimitUseCase {

    private final RateLimitPort rateLimitPort;

    private static final Duration RATE_LIMIT_EXPIRATION = Duration.ofMinutes(15);

    private static final int MAX_LOGIN_ATTEMPTS = 5;
    private static final int MAX_PASSWORD_RECOVERY_ATTEMPTS = 3;

    @Override
    public void validateLoginRateLimit(String usernameOrEmail, String ip) {

        String loginKey = usernameOrEmail.toLowerCase();

        String ipKey = "rate-limit:login:ip:" + ip;
        String userKey = "rate-limit:login:user:" + loginKey;

        if (!rateLimitPort.isAllowed(
                ipKey,
                MAX_LOGIN_ATTEMPTS,
                RATE_LIMIT_EXPIRATION
        ) || !rateLimitPort.isAllowed(
                userKey,
                MAX_LOGIN_ATTEMPTS,
                RATE_LIMIT_EXPIRATION
        )) {
            throw new TooManyRequestsException(
                    "Demasiados intentos de inicio de sesión. Inténtalo más tarde."
            );
        }
    }

    @Override
    public void validatePasswordRecoveryRateLimit(String username) {

        String key = "rate-limit:password-recovery:" + username.toLowerCase();

        if (!rateLimitPort.isAllowed(
                key,
                MAX_PASSWORD_RECOVERY_ATTEMPTS,
                RATE_LIMIT_EXPIRATION
        )) {
            throw new TooManyRequestsException(
                    "Demasiadas solicitudes de recuperación. Inténtalo más tarde."
            );
        }
    }
}