package com.colegio.gestionescolar.shared.security.response;

import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

public interface HttpResponseWriter {

    void write(HttpServletResponse response, Object body) throws IOException;

}