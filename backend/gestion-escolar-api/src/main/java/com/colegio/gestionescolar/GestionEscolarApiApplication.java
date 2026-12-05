package com.colegio.gestionescolar;

import com.colegio.gestionescolar.shared.security.config.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(JwtProperties.class)
public class GestionEscolarApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(GestionEscolarApiApplication.class, args);
	}

}
