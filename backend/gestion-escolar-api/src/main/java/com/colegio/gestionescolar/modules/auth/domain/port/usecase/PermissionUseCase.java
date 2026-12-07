package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PermissionRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.PermissionResponse;

import java.util.List;

public interface PermissionUseCase {

    PermissionResponse create(PermissionRequest request);

    List<PermissionResponse> findAll();

    PermissionResponse findById(Long id);

    PermissionResponse update(Long id, PermissionRequest request);

    List<PermissionResponse> findByModule(String module);

    void delete(Long id);
}