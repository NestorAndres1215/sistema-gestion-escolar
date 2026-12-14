package com.colegio.gestionescolar.shared.security.service;

import com.colegio.gestionescolar.shared.exception.general.UnauthorizedException;
import com.colegio.gestionescolar.shared.security.adapter.JwtAdapter;
import com.colegio.gestionescolar.shared.security.port.TokenAuthenticationPort;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenAuthenticationService implements TokenAuthenticationPort {

    private final JwtAdapter jwtAdapter;

    private final CustomUserDetailsService userDetailsService;

    @Override
    public UserDetails authenticate(String token) {

        String userId = jwtAdapter.extractUserId(token);

        if (!jwtAdapter.validateToken(token, userId)) {
            throw new UnauthorizedException("Token inválido o expirado");
        }

        return userDetailsService.loadUserById(Long.valueOf(userId));
    }
}