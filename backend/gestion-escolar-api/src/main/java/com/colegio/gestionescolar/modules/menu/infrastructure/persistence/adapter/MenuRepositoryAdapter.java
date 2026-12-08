package com.colegio.gestionescolar.modules.menu.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.menu.domain.model.Menu;
import com.colegio.gestionescolar.modules.menu.domain.port.repository.MenuRepositoryPort;
import com.colegio.gestionescolar.modules.menu.infrastructure.persistence.mapper.MenuPersistenceMapper;
import com.colegio.gestionescolar.modules.menu.infrastructure.persistence.repository.JpaMenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class MenuRepositoryAdapter implements MenuRepositoryPort {

    private final JpaMenuRepository jpaMenuRepository;
    private final MenuPersistenceMapper menuMapperPersistence;

    @Override
    public List<Menu> findAllWithChildren() {
        Set<Long> visited = new HashSet<>();

        return jpaMenuRepository.findAllWithChildren().stream()
                .map(menuEntity ->
                        menuMapperPersistence.toDomain(menuEntity, visited)
                )
                .toList();
    }

    @Override
    public List<Menu> findAllWithRoles() {
        Set<Long> visited = new HashSet<>();

        return jpaMenuRepository.findAllWithRoles().stream()
                .map(menuEntity ->
                        menuMapperPersistence.toDomain(menuEntity, visited)
                )
                .toList();
    }
}