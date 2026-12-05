package com.colegio.gestionescolar.shared.exception.file;

/**
 * Se utiliza cuando ocurre un error al guardar,
 * leer, mover o eliminar archivos.
 * HTTP 500 - Internal Server Error.
 */
public class FileStorageException extends RuntimeException {

    public FileStorageException(String message) {
        super(message);
    }
}