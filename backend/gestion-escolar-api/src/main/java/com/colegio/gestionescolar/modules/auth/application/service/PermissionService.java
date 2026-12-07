package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PermissionRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.PermissionResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.PermissionMapper;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.PermissionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.PermissionUseCase;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PermissionService implements PermissionUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;
    private final PermissionMapper permissionMapper;


    @Override
    @Transactional
    public PermissionResponse create(PermissionRequest request) {

        if (permissionRepositoryPort.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("El permiso ya está registrado");
        }

        Permission permission = permissionMapper.toDomain(request);

        Permission savedPermission = permissionRepositoryPort.save(permission);

        return permissionMapper.toResponse(savedPermission);
    }


    @Override
    public List<PermissionResponse> findAll() {
        return permissionRepositoryPort.findAll()
                .stream()
                .map(permissionMapper::toResponse)
                .toList();
    }


    @Override
    public PermissionResponse findById(Long id) {
        return permissionMapper.toResponse(getPermissionById(id));
    }

    private Permission getPermissionById(Long id) {
        return permissionRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Permiso no encontrado"));
    }


    @Override
    @Transactional
    public PermissionResponse update(Long id, PermissionRequest request) {

        Permission permission = getPermissionById(id);

        if (!permission.getName().equals(request.name()) && permissionRepositoryPort.existsByName(request.name())) {

            throw new ResourceAlreadyExistsException("El nombre del permiso ya está registrado");
        }

        permissionMapper.updateDomain(request, permission);

        Permission updatedPermission = permissionRepositoryPort.save(permission);

        return permissionMapper.toResponse(updatedPermission);
    }

    @Override
    public List<PermissionResponse> findByModule(String module) {
        return permissionRepositoryPort.findByModule(module)
                .stream()
                .map(permissionMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(Long id) {
        Permission permission = getPermissionById(id);

        if (!permission.getRoles().isEmpty()) {
            throw new IllegalStateException(
                    "No se puede eliminar un permiso que está asignado a roles"
            );
        }

        permissionRepositoryPort.deleteById(id);
    }
}
