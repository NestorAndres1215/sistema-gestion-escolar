
package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PermissionRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.PermissionResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.PermissionMapper;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.PermissionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.PermissionUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PermissionService implements PermissionUseCase {

    private final PermissionRepositoryPort permissionRepositoryPort;
    private final PermissionMapper permissionMapper;
    private final RedisPort redisPort;

    private static final Duration CACHE_EXPIRATION = Duration.ofMinutes(30);

    private static final String CACHE_ALL_PERMISSIONS = "cache:permissions:all";
    private static final String CACHE_PERMISSION_BY_ID = "cache:permissions:id:";
    private static final String CACHE_PERMISSIONS_BY_MODULE = "cache:permissions:module:";

    @Override
    public PermissionResponse create(PermissionRequest request) {

        if (permissionRepositoryPort.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("El permiso ya está registrado");
        }

        Permission permission = permissionMapper.toDomain(request);

        Permission savedPermission = permissionRepositoryPort.save(permission);

        // Caché: invalida los listados de permisos.
        invalidatePermissionCache();

        return permissionMapper.toResponse(savedPermission);
    }

    @Override
    @Transactional
    public List<PermissionResponse> findAll() {

        // Caché: consulta y guarda el listado de permisos.
        List<PermissionResponse> cachedPermissions = redisPort.findList(
                CACHE_ALL_PERMISSIONS,
                PermissionResponse.class
        );

        if (cachedPermissions != null) {
            return cachedPermissions;
        }

        List<PermissionResponse> permissions = permissionRepositoryPort.findAll()
                .stream()
                .map(permissionMapper::toResponse)
                .toList();

        redisPort.saveList(
                CACHE_ALL_PERMISSIONS,
                permissions,
                CACHE_EXPIRATION
        );

        return permissions;
    }

    @Override
    @Transactional
    public PermissionResponse findById(Long id) {

        // Caché: consulta y guarda el permiso por ID.
        String cacheKey = CACHE_PERMISSION_BY_ID + id;

        PermissionResponse cachedPermission = redisPort.find(
                cacheKey,
                PermissionResponse.class
        );

        if (cachedPermission != null) {
            return cachedPermission;
        }

        PermissionResponse permission = permissionMapper.toResponse(
                getPermissionById(id)
        );

        redisPort.save(cacheKey, permission, CACHE_EXPIRATION);

        return permission;
    }

    @Override
    public PermissionResponse update(Long id, PermissionRequest request) {

        Permission permission = getPermissionById(id);

        if (!permission.getName().equals(request.name())
                && permissionRepositoryPort.existsByName(request.name())) {

            throw new ResourceAlreadyExistsException(
                    "El nombre del permiso ya está registrado"
            );
        }

        permissionMapper.updateDomain(request, permission);

        Permission updatedPermission = permissionRepositoryPort.save(permission);

        // Caché: invalida los listados y el permiso actualizado.
        invalidatePermissionCache(id);

        return permissionMapper.toResponse(updatedPermission);
    }

    @Override
    @Transactional
    public List<PermissionResponse> findByModule(String module) {

        // Caché: consulta y guarda los permisos por módulo.
        String cacheKey = CACHE_PERMISSIONS_BY_MODULE + module;

        List<PermissionResponse> cachedPermissions = redisPort.findList(
                cacheKey,
                PermissionResponse.class
        );

        if (cachedPermissions != null) {
            return cachedPermissions;
        }

        List<PermissionResponse> permissions = permissionRepositoryPort
                .findByModule(module)
                .stream()
                .map(permissionMapper::toResponse)
                .toList();

        redisPort.saveList(
                cacheKey,
                permissions,
                CACHE_EXPIRATION
        );

        return permissions;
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

        // Caché: invalida los listados y el permiso eliminado.
        invalidatePermissionCache(id);
    }

    private void invalidatePermissionCache() {
        redisPort.delete(CACHE_ALL_PERMISSIONS);
    }

    private void invalidatePermissionCache(Long id) {
        redisPort.delete(CACHE_ALL_PERMISSIONS);
        redisPort.delete(CACHE_PERMISSION_BY_ID + id);
    }

    private Permission getPermissionById(Long id) {
        return permissionRepositoryPort.findById(id)
                .orElseThrow(() -> new RuntimeException("Permiso no encontrado"));
    }
}
