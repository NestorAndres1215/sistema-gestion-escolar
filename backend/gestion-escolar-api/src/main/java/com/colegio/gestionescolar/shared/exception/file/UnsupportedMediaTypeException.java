package com.colegio.gestionescolar.shared.exception.file;

/**
 * Se utiliza cuando se intenta subir un archivo
 * con un formato o tipo de contenido no permitido.
 * HTTP 415 - Unsupported Media Type.
 */
public class UnsupportedMediaTypeException extends RuntimeException {

    public UnsupportedMediaTypeException(String message) {
        super(message);
    }
}