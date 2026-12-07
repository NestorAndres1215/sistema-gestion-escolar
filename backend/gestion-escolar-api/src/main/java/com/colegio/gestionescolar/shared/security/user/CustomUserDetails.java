package com.colegio.gestionescolar.shared.security.user;

import com.colegio.gestionescolar.modules.auth.domain.enums.StateEnum;
import com.colegio.gestionescolar.modules.auth.domain.model.User;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Optional;

@Getter
@RequiredArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final User user;

    @Override
    @NonNull
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return user.getRoles()
                .stream()
                .map(role ->
                        new SimpleGrantedAuthority(
                                role.getName().toUpperCase()
                        )
                )
                .toList();
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    @NonNull
    public String getUsername() {
        return Optional.ofNullable(user.getUsername())
                .filter(username -> !username.isBlank())
                .orElse(user.getEmail());
    }

    @Override
    public boolean isEnabled() {
        return user.getStatus() != null
                && StateEnum.ACTIVE.name().equals(user.getStatus().getName());
    }

    @Override
    public boolean isAccountNonLocked() {
        return user.getStatus() != null
                && !StateEnum.BLOCKED.name().equals(user.getStatus().getName());
    }

}