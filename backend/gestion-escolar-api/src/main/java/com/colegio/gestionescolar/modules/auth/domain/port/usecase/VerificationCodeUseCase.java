package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

public interface VerificationCodeUseCase {

    String passwordRecoveryVerification(String username);

    boolean verificationCode(String username, String verificationCode);
}