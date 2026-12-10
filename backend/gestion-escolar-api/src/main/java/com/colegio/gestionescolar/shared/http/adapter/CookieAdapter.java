
package com.colegio.gestionescolar.shared.http.adapter;

import com.colegio.gestionescolar.shared.http.port.CookiePort;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CookieAdapter implements CookiePort {

    private final HttpServletResponse response;

    // Obtiene el valor de una cookie por su nombre.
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

    // Crea y guarda una cookie HTTP con el nombre, valor y tiempo de expiración especificados.
    @Override
    public void save(String name, String value, int maxAge) {
        Cookie cookie = new Cookie(name, value);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(maxAge);

        response.addCookie(cookie);
    }

    // Elimina una cookie estableciendo su tiempo de expiración en cero.
    @Override
    public void delete(String name) {
        save(name, "", 0);
    }

}
