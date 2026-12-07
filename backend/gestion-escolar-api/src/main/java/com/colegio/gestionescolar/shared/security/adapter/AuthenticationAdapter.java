package com.colegio.gestionescolar.shared.security.adapter;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.shared.exception.general.UnauthorizedException;
import com.colegio.gestionescolar.shared.security.port.AuthenticationPort;
import com.colegio.gestionescolar.shared.security.user.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthenticationAdapter implements AuthenticationPort {

    private final AuthenticationManager authenticationManager;

    @Override
    public User authenticate(String login, String password) {

        try {
            Authentication authentication =
                    authenticationManager.authenticate(
                            new UsernamePasswordAuthenticationToken(login, password)
                    );

            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

            assert userDetails != null;
            return userDetails.getUser();

        } catch (AuthenticationException ex) {
            throw new UnauthorizedException("Usuario o contraseña incorrectos");
        }
    }
}