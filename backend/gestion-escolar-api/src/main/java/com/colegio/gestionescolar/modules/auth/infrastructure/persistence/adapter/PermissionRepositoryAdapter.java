package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.auth.domain.model.Permission;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.PermissionRepositoryPort;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.PermissionEntity;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.PermissionPersistenceMapper;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository.JpaPermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class PermissionRepositoryAdapter implements PermissionRepositoryPort {

    private final JpaPermissionRepository jpaPermissionRepository;
    private final PermissionPersistenceMapper permissionPersistenceMapper;

    @Override
    public Optional<Permission> findById(Long id) {
        return jpaPermissionRepository.findById(id)
                .map(permissionPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Permission> findByName(String name) {
        return jpaPermissionRepository.findByName(name)
                .map(permissionPersistenceMapper::toDomain);
    }

    @Override
    public Permission save(Permission permission) {
        PermissionEntity entity = permissionPersistenceMapper.toEntity(permission);

        PermissionEntity saved = jpaPermissionRepository.save(entity);

        return permissionPersistenceMapper.toDomain(saved);
    }

    @Override
    public List<Permission> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(Long id) {
        jpaPermissionRepository.deleteById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return jpaPermissionRepository.existsByName(name);
    }

    @Override
    public List<Permission> findByModule(String module) {
        return jpaPermissionRepository.findByModule(module)
                .stream()
                .map(permissionPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<Permission> findAllById(Set<Long> ids) {
        return jpaPermissionRepository.findAllById(ids)
                .stream()
                .map(permissionPersistenceMapper::toDomain)
                .toList();
    }

}