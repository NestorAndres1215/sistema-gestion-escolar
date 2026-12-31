package com.colegio.gestionescolar.shared.email.adapter;

import com.colegio.gestionescolar.shared.email.port.EmailPort;
import com.colegio.gestionescolar.shared.email.service.EmailTemplateService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class EmailAdapter implements EmailPort {

    private final EmailTemplateService emailTemplateService;

    @Override
    public void sendWelcomeEmail(String to, String name, String lastName) {
        sendWelcomeEmail(to, name, lastName, "estudiante");
    }

    @Override
    public void sendWelcomeEmail(String to, String name, String lastName, String role) {

        String subject = switch (role.toLowerCase()) {
            case "profesor" -> "¡Bienvenido profesor a nuestra plataforma!";
            case "estudiante" -> "¡Bienvenido estudiante a nuestra plataforma!";
            default -> throw new IllegalArgumentException("El rol indicado no es válido");
        };

        emailTemplateService.sendHtmlEmail(
                to,
                subject,
                "emails/welcome",
                Map.of(
                        "role", role,
                        "name", name,
                        "lastName", lastName
                )
        );
    }

    @Override
    public void sendVerificationCode(String to, String username, String code) {

        emailTemplateService.sendHtmlEmail(
                to,
                "Tu código de verificación",
                "emails/verification-code",
                Map.of(
                        "name", username,
                        "code", code,
                        "expirationMinutes", 5
                )
        );
    }
}