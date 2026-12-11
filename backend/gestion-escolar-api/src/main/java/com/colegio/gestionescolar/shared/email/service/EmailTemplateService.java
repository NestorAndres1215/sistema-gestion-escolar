package com.colegio.gestionescolar.shared.email.service;

import com.colegio.gestionescolar.modules.companies.application.dto.response.CompanyResponse;
import com.colegio.gestionescolar.modules.companies.domain.port.usecase.CompanyUseCase;
import com.colegio.gestionescolar.shared.exception.service.MailException;
import com.colegio.gestionescolar.shared.file.port.StoragePort;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.net.URLConnection;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmailTemplateService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private final CompanyUseCase companyUseCase;
    private final StoragePort storagePort;

    private static final String LOGO_CID = "companyLogo";
    private static final String COMPANY_CODE = "CSM001";

    public void sendHtmlEmail(
            String to,
            String subject,
            String template,
            Map<String, Object> variables
    ) {

        try {
            CompanyResponse company = companyUseCase.findByCode(COMPANY_CODE);

            byte[] logoBytes = loadLogo(company.logoUrl());
            boolean hasLogo = logoBytes != null && logoBytes.length > 0;

            Context context = new Context();

            variables.forEach(context::setVariable);

            context.setVariable("company", company.name());
            context.setVariable("companyLogo", hasLogo ? "cid:" + LOGO_CID : null);

            String htmlContent = templateEngine.process(template, context);

            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(
                    message,
                    true,
                    "UTF-8"
            );

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            if (hasLogo) {
                helper.addInline(
                        LOGO_CID,
                        new ByteArrayResource(logoBytes),
                        resolveContentType(company.logoUrl())
                );
            }

            mailSender.send(message);

        } catch (MessagingException | MailException exception) {
            throw new MailException("No se pudo enviar el correo electrónico");
        }
    }

    private byte[] loadLogo(String logoUrl) {
        try {
            return storagePort.getObject(logoUrl).readAllBytes();
        } catch (Exception exception) {
            return null;
        }
    }

    private String resolveContentType(String logoUrl) {
        String contentType = URLConnection.guessContentTypeFromName(logoUrl);
        return contentType != null ? contentType : "image/png";
    }
}