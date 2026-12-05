package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando se intenta ejecutar una operación
 * utilizando un método HTTP no permitido.
 * HTTP 405 - Method Not Allowed.
 */
public class MethodNotAllowedException extends RuntimeException {

    public MethodNotAllowedException(String message) {
        super(message);
    }
}