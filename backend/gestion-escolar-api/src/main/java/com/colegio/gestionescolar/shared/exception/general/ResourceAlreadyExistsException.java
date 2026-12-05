package com.colegio.gestionescolar.shared.exception;

/**
 * Se utiliza cuando se intenta registrar un recurso
 * que ya existe en el sistema.
 * HTTP 409 - Conflict.
 */
public class ResourceAlreadyExistsException extends RuntimeException {

    public ResourceAlreadyExistsException(String message) {
        super(message);
    }
}