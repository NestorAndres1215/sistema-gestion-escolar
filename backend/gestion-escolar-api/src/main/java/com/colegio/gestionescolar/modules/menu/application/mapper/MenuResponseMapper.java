package com.colegio.gestionescolar.modules.menu.application.mapper;

import com.colegio.gestionescolar.modules.menu.application.dto.response.MenuResponse;
import com.colegio.gestionescolar.modules.menu.application.dto.response.RoleMenuResponse;
import com.colegio.gestionescolar.modules.menu.domain.model.Menu;
import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Objects;
import java.util.Set;

@Component
public class MenuResponseMapper {

    public MenuResponse toResponse(Menu menu) {
        if (menu == null) {
            return null;
        }

        return new MenuResponse(
                menu.getId(),
                menu.getCode(),
                menu.getName(),
                menu.getIcon(),
                menu.getRoute(),
                menu.getMenuOrder(),
                menu.getCategory(),
                null,
                toResponseList(menu.getChildren()),
                toRoleResponseList(menu.getRoles())
        );
    }

    private List<MenuResponse> toResponseList(Set<Menu> menus) {
        if (menus == null) {
            return List.of();
        }

        return menus.stream()
                .map(this::toResponse)
                .toList();
    }

    private List<RoleMenuResponse> toRoleResponseList(Set<Role> roles) {
        if (roles == null) {
            return List.of();
        }

        return roles.stream()
                .filter(Objects::nonNull)
                .map(this::toRoleResponse)
                .toList();
    }

    private RoleMenuResponse toRoleResponse(Role role) {
        return new RoleMenuResponse(
                role.getId(),
                role.getName()
        );
    }
}