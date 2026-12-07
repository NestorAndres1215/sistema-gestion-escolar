package com.colegio.gestionescolar.modules.application.mapper;

import com.colegio.gestionescolar.modules.application.dto.response.UserResponse;
import com.colegio.gestionescolar.modules.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.domain.model.Role;
import com.colegio.gestionescolar.modules.domain.model.User;
import com.colegio.gestionescolar.modules.domain.model.UserStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        if (user == null) {
            return null;
        }

        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getUsername(),
                user.getEmail(),
                user.getStatus() != null ? user.getStatus().getName() : null,
                user.getRoles()
                        .stream()
                        .map(Role::getName)
                        .collect(Collectors.toSet()),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }

    public User toDomain(String email, String username, String password, Role role, UserStatus status) {
        return User.builder()
                .email(email)
                .username(username)
                .password(password)
                .status(status)
                .roles(new HashSet<>(Set.of(role)))
                .build();
    }

    public void updateDomain(User user, String email, String username, Role role) {
        user.setEmail(email);
        user.setUsername(username);
        user.setRoles(new HashSet<>(Set.of(role)));
        user.setUpdatedAt(LocalDateTime.now());
    }

}