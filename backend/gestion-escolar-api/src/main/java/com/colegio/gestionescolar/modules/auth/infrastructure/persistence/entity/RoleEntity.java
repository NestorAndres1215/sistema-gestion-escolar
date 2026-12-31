package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity;

import com.colegio.gestionescolar.modules.menu.infrastructure.persistence.entity.MenuEntity;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RoleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(length = 150)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    @Builder.Default
    private StatusEnum status = StatusEnum.ACTIVE;

    @ManyToMany(mappedBy = "roles", fetch = FetchType.LAZY)
    @Builder.Default
    private Set<UserEntity> users = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "role_permissions",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "permission_id"),
            uniqueConstraints = @UniqueConstraint(
                    columnNames = {"role_id", "permission_id"}
            )
    )
    @Builder.Default
    private Set<PermissionEntity> permissions = new HashSet<>();


    @ManyToMany
    @JoinTable(
            name = "role_menu",
            joinColumns = @JoinColumn(name = "role_id"),
            inverseJoinColumns = @JoinColumn(name = "menu_id"),
            uniqueConstraints = @UniqueConstraint(
                    columnNames = {"role_id", "menu_id"}
            )
    )
    @Builder.Default
    private Set<MenuEntity> menus = new HashSet<>();

// private List<MenuEntity> menus;
}