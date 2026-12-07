package com.colegio.gestionescolar.shared.security.port;


import com.colegio.gestionescolar.modules.auth.domain.model.User;

public interface AuthenticationPort {

    User authenticate(String login, String password);

}
