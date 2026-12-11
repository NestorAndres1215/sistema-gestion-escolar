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

    private static final String WELCOME_TEMPLATE = "emails/welcome";
    private static final String VERIFICATION_CODE_TEMPLATE = "emails/verification-code";

    private static final String ROLE_STUDENT = "estudiante";
    private static final String ROLE_TEACHER = "profesor";

    private static final int VERIFICATION_CODE_EXPIRATION_MINUTES = 5;

    @Override
    public void sendWelcomeEmail(String to, String name, String lastName) {
        sendWelcomeEmail(to, name, lastName, ROLE_STUDENT);
    }

    @Override
    public void sendWelcomeEmail(String to, String name, String lastName, String role) {

        String normalizedRole = normalizeRole(role);

        emailTemplateService.sendHtmlEmail(
                to,
                buildWelcomeSubject(normalizedRole),
                WELCOME_TEMPLATE,
                Map.of(
                        "role", normalizedRole,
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
                VERIFICATION_CODE_TEMPLATE,
                Map.of(
                        "name", username,
                        "code", code,
                        "expirationMinutes", VERIFICATION_CODE_EXPIRATION_MINUTES
                )
        );
    }

    private String normalizeRole(String role) {
        return ROLE_TEACHER.equalsIgnoreCase(role) ? ROLE_TEACHER : ROLE_STUDENT;
    }

    private String buildWelcomeSubject(String role) {
        return ROLE_TEACHER.equals(role)
                ? "¡Bienvenido profesor a nuestra plataforma!"
                : "¡Bienvenido estudiante a nuestra plataforma!";
    }
}