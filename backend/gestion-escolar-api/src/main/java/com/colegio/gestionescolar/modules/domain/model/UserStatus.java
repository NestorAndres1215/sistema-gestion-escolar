package com.colegio.gestionescolar.modules.user.domain.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserStatus {

    private Long id;

    private String name;

    private String description;

    @Builder.Default
    private List<User> users = new ArrayList<>();
}