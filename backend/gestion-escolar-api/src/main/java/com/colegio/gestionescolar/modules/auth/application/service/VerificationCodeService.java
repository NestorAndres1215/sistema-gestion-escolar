package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.AuthRateLimitUseCase;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.VerificationCodeUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.email.port.EmailPort;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class VerificationCodeService implements VerificationCodeUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final RedisPort redisPort;
    private final EmailPort emailPort;
    private final AuthRateLimitUseCase authRateLimitUseCase;

    @Override
    public String passwordRecoveryVerification(String username) {

        authRateLimitUseCase.validatePasswordRecoveryRateLimit(username);

        User user = findByEmail(username);

        String key = "verification:password:" + user.getEmail();

        if (redisPort.exists(key)) {
            redisPort.delete(key);
        }

        String code = generateCode();

        redisPort.saveString(
                key,
                code,
                Duration.ofMinutes(5)
        );

        emailPort.sendVerificationCode(
                user.getEmail(),
                user.getUsername(),
                code
        );

        return "Código de recuperación enviado al correo electrónico";
    }


    @Override
    public boolean verificationCode(String username, String verificationCode) {

        User user = findByEmail(username);

        String key = "verification:password:" + user.getEmail();

        String storedCode = redisPort.findString(key);

        if (storedCode == null || !storedCode.equals(verificationCode)) {
            return false;
        }

        redisPort.delete(key);

        return true;
    }

    public User findByEmail(String email) {
        return userRepositoryPort.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Correo no encontrado"));
    }

    public static String generateCode() {
        return UUID.randomUUID()
                .toString()
                .substring(0, 6)
                .toUpperCase();
    }
}