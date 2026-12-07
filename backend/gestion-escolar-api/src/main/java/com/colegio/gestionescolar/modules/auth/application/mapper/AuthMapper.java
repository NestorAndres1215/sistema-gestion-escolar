package com.colegio.gestionescolar.modules.application.mapper;

import com.colegio.gestionescolar.modules.application.dto.response.AuthResponse;
import com.colegio.gestionescolar.modules.application.dto.response.TokenResponse;
import com.colegio.gestionescolar.modules.domain.model.Permission;
import com.colegio.gestionescolar.modules.domain.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class AuthMapper {

    private final UserMapper userMapper;

    public TokenResponse toTokenResponse(
            String accessToken,
            String refreshToken,
            long accessTokenExpiration) {

        return new TokenResponse(
                accessToken,
                refreshToken,
                "Bearer",
                accessTokenExpiration / 1000
        );
    }

    public AuthResponse toAuthResponse(User user, TokenResponse tokens) {
        return new AuthResponse(
                userMapper.toResponse(user),
                tokens
        );
    }

    public List<String> toRoles(User user) {
        return user.getRoles()
                .stream()
                .filter(role -> Boolean.TRUE.equals(role.getActive()))
                .flatMap(role -> role.getPermissions().stream())
                .map(Permission::getName)
                .distinct()
                .toList();
    }

}