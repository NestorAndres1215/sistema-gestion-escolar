package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando el usuario no está autenticado
 * o sus credenciales no son válidas.
 * HTTP 401 - Unauthorized.
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}