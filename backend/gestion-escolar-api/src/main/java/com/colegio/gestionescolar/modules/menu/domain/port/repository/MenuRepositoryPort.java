package com.colegio.gestionescolar.modules.menu.domain.port.repository;

import com.colegio.gestionescolar.modules.menu.domain.model.Menu;

import java.util.List;

public interface MenuRepositoryPort {

    List<Menu> findAllWithChildren();

    List<Menu> findAllWithRoles();
}