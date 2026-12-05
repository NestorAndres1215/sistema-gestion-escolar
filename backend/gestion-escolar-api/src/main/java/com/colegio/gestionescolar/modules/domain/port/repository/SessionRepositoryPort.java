package com.colegio.gestionescolar.modules.domain.port;

import com.colegio.gestionescolar.modules.domain.model.Session;

public interface SessionRepositoryPort {
    Session findById(Long id);
}
