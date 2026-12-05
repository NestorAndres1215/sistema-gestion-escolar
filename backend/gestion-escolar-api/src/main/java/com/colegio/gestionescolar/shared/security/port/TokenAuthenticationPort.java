package com.colegio.gestionescolar.shared.security.port;

import org.springframework.security.core.userdetails.UserDetails;

public interface TokenAuthenticationPort {

    UserDetails authenticate(String token);
}