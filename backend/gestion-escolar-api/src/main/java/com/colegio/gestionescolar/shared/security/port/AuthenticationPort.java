package com.colegio.gestionescolar.shared.security.port;


import com.colegio.gestionescolar.modules.domain.model.User;

public interface AuthenticationPort {

    User authenticate(String login, String password);

}
