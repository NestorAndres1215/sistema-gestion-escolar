package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.RoleRepositoryPort;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.RoleEntity;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.RolePersistenceMapper;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository.JpaRoleRepository;
import com.colegio.gestionescolar.shared.enums.StatusEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class RoleRepositoryAdapter implements RoleRepositoryPort {

    private final JpaRoleRepository jpaRoleRepository;
    private final RolePersistenceMapper rolePersistenceMapper;

    @Override
    public Optional<Role> findById(Long id) {
        return jpaRoleRepository.findById(id)
                .map(rolePersistenceMapper::toDomain);
    }

    @Override
    public Optional<Role> findByName(String name) {
        return jpaRoleRepository.findByName(name)
                .map(rolePersistenceMapper::toDomain);
    }

    @Override
    public List<Role> findAll() {
        return jpaRoleRepository.findAll()
                .stream()
                .map(rolePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public boolean existsByName(String name) {
        return jpaRoleRepository.existsByName(name);
    }

    @Override
    public List<Role> findByActiveTrue() {
        return jpaRoleRepository.findByStatus(StatusEnum.ACTIVE)
                .stream()
                .map(rolePersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public Role save(Role role) {
        RoleEntity entity = rolePersistenceMapper.toEntity(role);
        RoleEntity saved = jpaRoleRepository.save(entity);
        return rolePersistenceMapper.toDomain(saved);
    }
}