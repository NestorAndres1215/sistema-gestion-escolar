package com.colegio.gestionescolar.shared.exception.file;

/**
 * Se utiliza cuando un archivo supera el tamaño máximo permitido.
 * HTTP 413 - Payload Too Large.
 */
public class FileSizeExceededException extends RuntimeException {

    public FileSizeExceededException(String message) {
        super(message);
    }
}