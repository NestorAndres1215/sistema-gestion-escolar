package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando el usuario está autenticado,
 * pero no tiene permisos para realizar una operación.
 * HTTP 403 - Forbidden.
 */
public class ForbiddenException extends RuntimeException {

    public ForbiddenException(String message) {
        super(message);
    }
}