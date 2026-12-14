package com.colegio.gestionescolar.shared.security.service;

import com.colegio.gestionescolar.modules.auth.domain.model.User;
import com.colegio.gestionescolar.modules.auth.domain.port.repository.UserRepositoryPort;
import com.colegio.gestionescolar.shared.security.user.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepositoryPort userRepositoryPort;

    @Override
    @NonNull
    public UserDetails loadUserByUsername(@NonNull String login) {
        return toUserDetails(findUser(login));
    }

    public UserDetails loadUserById(Long id) {
        return userRepositoryPort.findById(id)
                .map(this::toUserDetails)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    private User findUser(String login) {
        return userRepositoryPort.findByUsername(login)
                .or(() -> userRepositoryPort.findByEmail(login))
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));
    }

    private UserDetails toUserDetails(User user) {
        return new CustomUserDetails(user);
    }
}