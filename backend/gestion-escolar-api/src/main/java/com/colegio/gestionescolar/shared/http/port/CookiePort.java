package com.colegio.gestionescolar.shared.security.port;

import jakarta.servlet.http.Cookie;

public interface CookiePort {

    String getValue(Cookie[] cookies, String cookieName);

    void save(String name, String value, int maxAge);

    void delete(String name);

}