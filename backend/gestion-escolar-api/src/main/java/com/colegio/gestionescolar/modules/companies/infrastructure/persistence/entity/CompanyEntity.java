package com.colegio.gestionescolar.modules.companies.infrastructure.persistence.entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "company")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyEntity {

    // Identificador único de la empresa.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Código único y obligatorio de la empresa.
    @Column(unique = true, nullable = false)
    private String code;

    // Nombre comercial de la empresa.
    private String name;

    // Razón social registrada de la empresa.
    @Column(name = "business_name")
    private String businessName;

    // Número de identificación tributaria único de la empresa.
    @Column(name = "tax_id", unique = true)
    private String taxId;

    // Correo electrónico único de contacto de la empresa.
    @Column(unique = true)
    private String email;

    // Número telefónico único de contacto de la empresa.
    @Column(unique = true)
    private String phone;

    // Dirección física de la empresa.
    private String address;

    // Ciudad donde se encuentra ubicada la empresa.
    private String city;

    // País donde se encuentra ubicada la empresa.
    private String country;

    // URL del logotipo de la empresa.
    @Column(name = "logo_url")
    private String logoUrl;

    // Sitio web oficial de la empresa.
    private String website;

    // Estado actual de la empresa.
    private Long status;

    // Fecha y hora de creación del registro.
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Fecha y hora de la última actualización del registro.
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}