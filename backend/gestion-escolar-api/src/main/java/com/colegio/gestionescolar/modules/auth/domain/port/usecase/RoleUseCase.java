package com.colegio.gestionescolar.modules.auth.domain.port.usecase;

import com.colegio.gestionescolar.modules.auth.application.dto.request.RoleRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.RoleResponse;

import java.util.List;
import java.util.Set;

public interface RoleUseCase {

    RoleResponse create(RoleRequest request);

    List<RoleResponse> findAll();

    RoleResponse findById(Long id);

    RoleResponse update(Long id, RoleRequest request);

    void changeStatus(Long id, Boolean active);

    RoleResponse assignPermissions(Long id, Set<Long> permissionIds);
}