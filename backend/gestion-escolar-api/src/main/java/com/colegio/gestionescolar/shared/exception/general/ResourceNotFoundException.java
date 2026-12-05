package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando no se encuentra el recurso solicitado.
 * HTTP 404 - Not Found.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}