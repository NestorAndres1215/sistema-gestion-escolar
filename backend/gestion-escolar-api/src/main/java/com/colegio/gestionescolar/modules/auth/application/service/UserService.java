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
import com.colegio.gestionescolar.shared.exception.general.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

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
    public UserResponse update(Long id, String email, String username, String role) {

        User existingUser = findUserById(id);
        userValidator.validateUserUpdate(existingUser, email, username);

        Role roleModel = findRoleByName(role);

        userMapper.updateDomain(existingUser, email, username, roleModel);

        User updatedUser = userRepositoryPort.save(existingUser);

        return userMapper.toResponse(updatedUser);
    }

    private Role findRoleByName(String name) {
        return roleRepositoryPort.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("Rol no encontrado"));
    }

    private UserStatus findUserStatusByName(String name) {
        return userStatusRepositoryPort.findByName(name)
                .orElseThrow(() -> new ResourceNotFoundException("No existe el estado de usuario " + name));
    }

    @Override
    public UserResponse findByEmail(String email) {
        return userRepositoryPort.findByEmail(email)
                .map(userMapper::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Correo electrónico no encontrado"));
    }

    @Override
    public UserResponse findById(Long id) {
        return userMapper.toResponse(findUserById(id));
    }

    @Override
    @Transactional
    public UserResponse changePassword(Long userId, PasswordRequest request) {

        User user = findUserById(userId);

        passwordValidator.validateChangePassword(user, request);

        user.setPassword(passwordEncoder.encode(request.newPassword()));

        User updatedUser = userRepositoryPort.save(user);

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
    }



    private User findUserById(Long id) {
        return userRepositoryPort.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
