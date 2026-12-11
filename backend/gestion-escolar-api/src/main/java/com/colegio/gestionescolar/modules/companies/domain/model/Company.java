
package com.colegio.gestionescolar.modules.companies.domain.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Company {

    private Long id;
    private String code;
    private String name;
    private String businessName;
    private String taxId;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String country;
    private String logoUrl;
    private String website;
    private Long status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
