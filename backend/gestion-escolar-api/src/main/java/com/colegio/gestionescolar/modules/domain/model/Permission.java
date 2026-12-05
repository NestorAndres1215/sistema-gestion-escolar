package com.colegio.gestionescolar.modules.user.domain.model;

import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Permission {

    private Long id;

    private String name;

    private String description;

    private String module;

    @Builder.Default
    private Set<Role> roles = new HashSet<>();
}
