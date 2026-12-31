package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.adapter;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserEntity;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.mapper.UserPersistenceMapper;
import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository.JpaUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final JpaUserRepository jpaUserRepository;
    private final UserPersistenceMapper userPersistenceMapper;

    @Override
    public Page<User> getByStatus(String status, String search, Pageable pageable) {
        return jpaUserRepository.searchByStatus(status, search, pageable)
                .map(userPersistenceMapper::toDomain);
    }


    @Override
    public List<User> search(String search, int limit) {

        Pageable pageable = PageRequest.of(0, limit);

        return jpaUserRepository.searchActive(search, pageable)
                .stream()
                .map(userPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public List<User> findRandom(int limit) {

        Pageable pageable = PageRequest.of(0, limit);

        return jpaUserRepository.findRandom(pageable)
                .stream()
                .map(userPersistenceMapper::toDomain)
                .toList();
    }


    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaUserRepository.findById(id)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return jpaUserRepository.findByUsername(username)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findByUsernameOrEmail(String username, String email) {
        return jpaUserRepository.findByUsernameOrEmail(username, email)
                .map(userPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByUsername(String username) {
        return jpaUserRepository.existsByUsername(username);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }

    @Override
    public List<User> findByStatusName(String name) {
        return jpaUserRepository.findByStatusName(name)
                .stream()
                .map(userPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public User save(User user) {
        UserEntity entity = userPersistenceMapper.toEntity(user);
        UserEntity saved = jpaUserRepository.save(entity);
        return userPersistenceMapper.toDomain(saved);
    }
}