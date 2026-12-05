package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando se necesita lanzar explícitamente
 * un error interno del servidor.
 * HTTP 500 - Internal Server Error.
 */
public class InternalServerException extends RuntimeException {

    public InternalServerException(String message) {
        super(message);
    }
}