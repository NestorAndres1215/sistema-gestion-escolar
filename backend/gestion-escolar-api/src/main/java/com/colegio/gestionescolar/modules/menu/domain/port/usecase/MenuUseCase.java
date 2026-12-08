package com.colegio.gestionescolar.modules.menu.domain.port.usecase;

import com.colegio.gestionescolar.modules.menu.application.dto.response.MenuResponse;
import com.colegio.gestionescolar.modules.menu.domain.model.Menu;

import java.util.List;

public interface MenuUseCase {

    List<MenuResponse> findAllWithChildren(List<String> roles);

}