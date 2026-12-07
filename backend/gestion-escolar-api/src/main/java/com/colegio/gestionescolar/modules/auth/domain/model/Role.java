package com.colegio.gestionescolar.modules.auth.domain.model;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Role {

    private Long id;

    private String name;

    private String description;

    @Builder.Default
    private Boolean active = true;

    @Builder.Default
    private Set<User> users = new HashSet<>();

    @Builder.Default
    private Set<Permission> permissions = new HashSet<>();
}