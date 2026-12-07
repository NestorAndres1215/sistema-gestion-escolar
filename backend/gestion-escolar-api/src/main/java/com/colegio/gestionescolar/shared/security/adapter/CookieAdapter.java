
package com.colegio.gestionescolar.shared.security.adapter;

import com.colegio.gestionescolar.shared.security.port.CookiePort;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CookieAdapter implements CookiePort {

    private static final String JWT_COOKIE = "jwt";
    private static final String REFRESH_TOKEN_COOKIE = "refresh_token";

    private static final int MAX_AGE = 7 * 24 * 60 * 60;

    private final HttpServletResponse response;

    @Override
    public String getValue(Cookie[] cookies, String cookieName) {

        if (cookies == null) {
            return null;
        }

        for (Cookie cookie : cookies) {
            if (cookieName.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }

        return null;
    }

    @Override
    public void saveJwt(String token) {
        addCookie(JWT_COOKIE, token, MAX_AGE);
    }

    @Override
    public void deleteJwt() {
        addCookie(JWT_COOKIE, "", 0);
    }

    @Override
    public void saveRefreshToken(String token) {
        addCookie(REFRESH_TOKEN_COOKIE, token, MAX_AGE);
    }

    @Override
    public void deleteRefreshToken() {
        addCookie(REFRESH_TOKEN_COOKIE, "", 0);
    }

    private void addCookie(String name, String value, int maxAge) {

        Cookie cookie = new Cookie(name, value);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(maxAge);

        response.addCookie(cookie);
    }
}
