
package com.colegio.gestionescolar.modules.menu.application.service;

import com.colegio.gestionescolar.modules.menu.application.dto.response.MenuResponse;
import com.colegio.gestionescolar.modules.menu.application.mapper.MenuResponseMapper;
import com.colegio.gestionescolar.modules.menu.domain.model.Menu;
import com.colegio.gestionescolar.modules.menu.domain.port.repository.MenuRepositoryPort;
import com.colegio.gestionescolar.modules.menu.domain.port.usecase.MenuUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MenuService implements MenuUseCase {

    private final MenuRepositoryPort menuRepositoryPort;
    private final MenuResponseMapper menuResponseMapper;
    private final RedisPort redisPort;

    private static final Duration CACHE_EXPIRATION = Duration.ofMinutes(30);

    @Override
    @Transactional(readOnly = true)
    public List<MenuResponse> findAllWithChildren(List<String> roles) {

        String cacheKey = buildCacheKey(roles);
/*
        List<MenuResponse> cachedMenus = redisPort.findList(
                cacheKey,
                MenuResponse.class
        );

        if (cachedMenus != null) {
            return cachedMenus;
        }*/

        List<Menu> menus = menuRepositoryPort.findAllWithChildren();

        Map<Long, Menu> menusById = getMenusById();

        Set<String> userRoles = Set.copyOf(roles);

        List<MenuResponse> responses = filterMenusByRoles(
                menus,
                menusById,
                userRoles
        ).stream()
                .map(menuResponseMapper::toResponse)
                .toList();

      //  redisPort.saveList(cacheKey, responses, CACHE_EXPIRATION);

        return responses;
    }

    private String buildCacheKey(List<String> roles) {
        String rolesKey = roles.stream()
                .filter(Objects::nonNull)
                .sorted()
                .collect(Collectors.joining(","));

        return "cache:menu:" + rolesKey;
    }

    private Map<Long, Menu> getMenusById() {
        return menuRepositoryPort.findAllWithRoles().stream()
                .filter(Objects::nonNull)
                .filter(menu -> menu.getId() != null)
                .collect(Collectors.toMap(
                        Menu::getId,
                        Function.identity(),
                        (existing, replacement) -> existing
                ));
    }

    private List<Menu> filterMenusByRoles(
            List<Menu> menus,
            Map<Long, Menu> menusById,
            Set<String> userRoles
    ) {
        return menus.stream()
                .filter(Objects::nonNull)
                .filter(menu -> hasUserRole(menu, menusById, userRoles))
                .toList();
    }

    private boolean hasUserRole(
            Menu menu,
            Map<Long, Menu> menusById,
            Set<String> userRoles
    ) {
        Menu menuWithRoles = menusById.get(menu.getId());

        return menuWithRoles != null
                && menuWithRoles.getRoles() != null
                && menuWithRoles.getRoles().stream()
                .filter(Objects::nonNull)
                .anyMatch(role -> role.getName() != null
                        && userRoles.contains(role.getName()));
    }
}
