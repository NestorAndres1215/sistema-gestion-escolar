
package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.RoleRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.RoleResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.RoleMapper;
import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.PermissionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.RoleRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.RoleUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import com.colegio.gestionescolar.shared.exception.general.ResourceAlreadyExistsException;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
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
    private final RedisPort redisPort;

    private static final Duration CACHE_EXPIRATION = Duration.ofMinutes(30);

    private static final String CACHE_ALL_ROLES = "cache:roles:all";
    private static final String CACHE_ROLE_BY_ID = "cache:roles:id:";

    @Override
    public RoleResponse create(RoleRequest request) {

        if (roleRepositoryPort.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("El rol ya está registrado");
        }

        Role role = roleMapper.toDomain(request);

        Role savedRole = roleRepositoryPort.save(role);

        // Caché: invalida el listado de roles.
        redisPort.delete(CACHE_ALL_ROLES);

        return roleMapper.toResponse(savedRole);
    }

    @Override
    @Transactional
    public List<RoleResponse> findAll() {

        // Caché: consulta y guarda el listado de roles.
        List<RoleResponse> cachedRoles = redisPort.findList(
                CACHE_ALL_ROLES,
                RoleResponse.class
        );

        if (cachedRoles != null) {
            return cachedRoles;
        }

        List<RoleResponse> roles = roleRepositoryPort.findAll()
                .stream()
                .map(roleMapper::toResponse)
                .toList();

        redisPort.saveList(CACHE_ALL_ROLES, roles, CACHE_EXPIRATION);

        return roles;
    }

    @Override
    @Transactional
    public RoleResponse findById(Long id) {

        // Caché: consulta y guarda el rol por ID.
        String cacheKey = CACHE_ROLE_BY_ID + id;

        RoleResponse cachedRole = redisPort.find(
                cacheKey,
                RoleResponse.class
        );

        if (cachedRole != null) {
            return cachedRole;
        }

        RoleResponse role = roleMapper.toResponse(getRoleById(id));

        redisPort.save(cacheKey, role, CACHE_EXPIRATION);

        return role;
    }

    @Override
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

        // Caché: invalida el listado y el rol actualizado.
        invalidateRoleCache(id);

        return roleMapper.toResponse(updatedRole);
    }

    @Override
    public void changeStatus(Long id, StatusEnum active) {

        Role role = getRoleById(id);

        role.setStatus(active);

        roleRepositoryPort.save(role);

        // Caché: invalida el listado y el rol actualizado.
        invalidateRoleCache(id);
    }

    @Override
    public RoleResponse assignPermissions(Long id, Set<Long> permissionIds) {

        Role role = getRoleById(id);

        List<Permission> permissions =
                permissionRepositoryPort.findAllById(permissionIds);

        if (permissions.size() != permissionIds.size()) {
            throw new ResourceNotFoundException("Uno o más permisos no existen");
        }

        role.setPermissions(new HashSet<>(permissions));

        Role updatedRole = roleRepositoryPort.save(role);

        // Caché: invalida el listado y el rol actualizado.
        invalidateRoleCache(id);

        return roleMapper.toResponse(updatedRole);
    }

    private void invalidateRoleCache(Long id) {
        redisPort.delete(CACHE_ALL_ROLES);
        redisPort.delete(CACHE_ROLE_BY_ID + id);
    }

    private Role getRoleById(Long id) {
        return roleRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró el rol con ID: " + id
                ));
    }
}
