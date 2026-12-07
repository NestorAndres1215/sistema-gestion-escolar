package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.RoleRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.RoleResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.RoleMapper;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.PermissionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.RoleRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.RoleUseCase;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService implements RoleUseCase {

    private final RoleMapper roleMapper;
    private final RoleRepositoryPort roleRepositoryPort;
    private final PermissionRepositoryPort permissionRepositoryPort;

    @Override
    @Transactional
    public RoleResponse create(RoleRequest request) {

        if (roleRepositoryPort.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("El rol ya está registrado");
        }

        Role role = roleMapper.toDomain(request);

        Role savedRole = roleRepositoryPort.save(role);

        return roleMapper.toResponse(savedRole);
    }

    @Override
    public List<RoleResponse> findAll() {
        return roleRepositoryPort.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .toList();
    }

    @Override
    public RoleResponse findById(Long id) {
        return roleMapper.toResponse(getRoleById(id));
    }

    @Override
    @Transactional
    public RoleResponse update(Long id, RoleRequest request) {

        Role role = getRoleById(id);

        if (!role.getName().equals(request.name())
                && roleRepositoryPort.existsByName(request.name())) {

            throw new ResourceAlreadyExistsException(
                    "El nombre del rol ya está registrado"
            );
        }

        roleMapper.updateDomain(request, role);

        Role updatedRole = roleRepositoryPort.save(role);

        return roleMapper.toResponse(updatedRole);
    }

    @Override
    @Transactional
    public void changeStatus(Long id, Boolean active) {

        Role role = getRoleById(id);

        role.setActive(active);

        roleRepositoryPort.save(role);
    }

    @Override
    @Transactional
    public RoleResponse assignPermissions(Long id, Set<Long> permissionIds) {

        Role role = getRoleById(id);

        List<Permission> permissions = permissionRepositoryPort.findAllById(permissionIds);

        if (permissions.size() != permissionIds.size()) {
            throw new ResourceNotFoundException("Uno o más permisos no existen");
        }

        role.setPermissions(new HashSet<>(permissions));

        Role updatedRole = roleRepositoryPort.save(role);

        return roleMapper.toResponse(updatedRole);
    }


    private Role getRoleById(Long id) {
        return roleRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el rol con ID: " + id
                ));
    }
}
