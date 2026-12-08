package com.colegio.gestionescolar.modules.menu.application.dto.response;

import java.util.List;

public record MenuResponse(
        Long id,
        String code,
        String name,
        String icon,
        String route,
        Integer menuOrder,
        String category,
        MenuResponse parent,
        List<MenuResponse> children,
        List<RoleMenuResponse> roles
) {
}