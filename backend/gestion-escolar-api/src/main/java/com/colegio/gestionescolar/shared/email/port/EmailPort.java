package com.colegio.gestionescolar.shared.email.port;

import com.colegio.gestionescolar.modules.auth.application.dto.response.VerificationCodeResponse;

public interface EmailPort {

    void sendWelcomeEmail(String to, String name, String lastName);
    void sendWelcomeEmail(String to, String name, String lastName, String role);
    void sendVerificationCode(
            String to,
            String username,
            String code
    );
}
