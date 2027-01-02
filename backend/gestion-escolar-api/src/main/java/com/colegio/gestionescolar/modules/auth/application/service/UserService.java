
package com.colegio.gestionescolar.modules.auth.application.service;

import com.colegio.gestionescolar.modules.auth.application.dto.request.PasswordRequest;
import com.colegio.gestionescolar.modules.auth.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.auth.application.mapper.UserMapper;
import com.colegio.gestionescolar.modules.auth.application.validator.PasswordValidator;
import com.colegio.gestionescolar.modules.auth.application.validator.UserValidator;
import com.colegio.gestionescolar.modules.auth.domain.model.Role;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.model.UserStatus;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.RoleRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserStatusRepositoryPort;
import com.colegio.gestionescolar.modules.auth.domain.port.usecase.UserUseCase;
import com.colegio.gestionescolar.shared.cache.port.RedisPort;
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService implements UserUseCase {

    private final UserRepositoryPort userRepositoryPort;
    private final RoleRepositoryPort roleRepositoryPort;
    private final UserMapper userMapper;
    private final UserValidator userValidator;
    private final UserStatusRepositoryPort userStatusRepositoryPort;
    private final PasswordEncoder passwordEncoder;
    private final PasswordValidator passwordValidator;
    private final RedisPort redisPort;

    private static final Duration CACHE_EXPIRATION = Duration.ofMinutes(30);
    private static final Duration HISTORY_EXPIRATION = Duration.ofDays(30);

    private static final String CACHE_USER_BY_ID = "cache:users:id:";
    private static final String CACHE_USER_BY_EMAIL = "cache:users:email:";
    private static final String SEARCH_HISTORY_KEY = "user:search-history:";

    private static final int MAX_HISTORY_DISPLAY = 5;

    @Override
    public Page<UserResponse> getByStatus(String status, String search, Pageable pageable) {
        return userRepositoryPort
                .getByStatus(status, search, pageable)
                .map(userMapper::toResponse);
    }

    @Override
    public List<UserResponse> search(String search) {

        List<User> users;

        if (search == null || search.isBlank()) {
            users = userRepositoryPort.findRandom(5);
        } else {
            users = userRepositoryPort.search(search.trim(), 5);
        }

        return users.stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public UserResponse save(String email, String username, String password, String role) {

        userValidator.validateUserDoesNotExist(email, username);

        Role roleModel = findRoleByName(role);
        UserStatus status = findUserStatusByName("ACTIVE");

        User user = userMapper.toDomain(email, username, password, roleModel, status);
        user.setPassword(passwordEncoder.encode(password));

        User savedUser = userRepositoryPort.save(user);

        return userMapper.toResponse(savedUser);
    }

    @Override
    @Transactional
    public UserResponse update(Long id, String email, String username, String role) {

        User existingUser = findUserById(id);

        userValidator.validateUserUpdate(existingUser, email, username);

        Role roleModel = findRoleByName(role);

        userMapper.updateDomain(existingUser, email, username, roleModel);

        User updatedUser = userRepositoryPort.save(existingUser);

        invalidateUserCache(id, existingUser.getEmail(), email);

        return userMapper.toResponse(updatedUser);
    }

    private Role findRoleByName(String name) {
        return roleRepositoryPort.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));
    }

    private UserStatus findUserStatusByName(String name) {
        return userStatusRepositoryPort.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe el estado de usuario " + name
                ));
    }

    @Override
    @Transactional
    public UserResponse findByEmail(String email) {

        String cacheKey = CACHE_USER_BY_EMAIL + email;

        UserResponse cachedUser = redisPort.find(cacheKey, UserResponse.class);

        if (cachedUser != null) {
            return cachedUser;
        }

        UserResponse user = userRepositoryPort.findByEmail(email)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Correo electrónico no encontrado"
                ));

        redisPort.save(cacheKey, user, CACHE_EXPIRATION);

        return user;
    }

    @Override
    @Transactional
    public UserResponse findById(Long id) {

        String cacheKey = CACHE_USER_BY_ID + id;

        UserResponse cachedUser = redisPort.find(cacheKey, UserResponse.class);

        if (cachedUser != null) {
            return cachedUser;
        }

        UserResponse user = userMapper.toResponse(findUserById(id));

        redisPort.save(cacheKey, user, CACHE_EXPIRATION);

        return user;
    }

    @Override
    @Transactional
    public UserResponse changePassword(Long userId, PasswordRequest request) {

        User user = findUserById(userId);

        passwordValidator.validateChangePassword(user, request);

        user.setPassword(passwordEncoder.encode(request.newPassword()));

        User updatedUser = userRepositoryPort.save(user);

        invalidateUserCache(userId, user.getEmail(), user.getEmail());

        return userMapper.toResponse(updatedUser);
    }

    @Override
    @Transactional
    public void activate(Long id) {
        changeStatus(id, "ACTIVE");
    }

    @Override
    @Transactional
    public void deactivate(Long id) {
        changeStatus(id, "INACTIVE");
    }

    private void changeStatus(Long id, String statusName) {

        User user = findUserById(id);

        UserStatus status = findUserStatusByName(statusName);
        user.setStatus(status);

        userRepositoryPort.save(user);

        invalidateUserCache(id, user.getEmail(), user.getEmail());
    }

    private void invalidateUserCache(Long id, String oldEmail, String newEmail) {
        redisPort.delete(CACHE_USER_BY_ID + id);
        redisPort.delete(CACHE_USER_BY_EMAIL + oldEmail);
        redisPort.delete(CACHE_USER_BY_EMAIL + newEmail);
    }

    private User findUserById(Long id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    // =====================================================
    // USER SEARCH HISTORY
    // =====================================================

    @Override
    public void addToSearchHistory(Long adminId, Long userId) {

        String key = getHistoryKey(adminId);

        List<Long> history = redisPort.findList(key, Long.class);

        if (history == null) {
            history = new ArrayList<>();
        }

        // Evita duplicados.
        history.remove(userId);

        // El usuario consultado pasa al primer lugar.
        history.add(0, userId);

        // Conserva el historial completo.
        redisPort.saveList(key, history, HISTORY_EXPIRATION);
    }

    @Override
    public List<UserResponse> getSearchHistory(Long adminId) {

        String key = getHistoryKey(adminId);

        List<Long> history = redisPort.findList(key, Long.class);

        if (history == null || history.isEmpty()) {
            return List.of();
        }

        List<UserResponse> users = new ArrayList<>();

        // Recupera solamente los cinco más recientes.
        for (Long userId : history.stream()
                .limit(MAX_HISTORY_DISPLAY)
                .toList()) {

            userRepositoryPort.findById(userId)
                    .map(userMapper::toResponse)
                    .ifPresent(users::add);
        }

        return users;
    }

    @Override
    public void removeFromSearchHistory(Long adminId, Long userId) {

        String key = getHistoryKey(adminId);

        List<Long> history = redisPort.findList(key, Long.class);

        if (history == null || history.isEmpty()) {
            return;
        }

        history.remove(userId);

        if (history.isEmpty()) {
            redisPort.delete(key);
            return;
        }

        redisPort.saveList(key, history, HISTORY_EXPIRATION);
    }

    @Override
    public void clearSearchHistory(Long adminId) {
        redisPort.delete(getHistoryKey(adminId));
    }

    private String getHistoryKey(Long adminId) {
        return SEARCH_HISTORY_KEY + adminId;
    }
}
