package com.colegio.gestionescolar.shared.email.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "mail")
public record MailProperties(
        String host,
        int port,
        String username,
        String password
) {
}