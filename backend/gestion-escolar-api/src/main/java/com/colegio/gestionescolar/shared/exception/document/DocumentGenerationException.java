package com.colegio.gestionescolar.shared.exception.document;

/**
 * Se utiliza cuando ocurre un error al generar
 * documentos como PDF o Excel.
 * HTTP 500 - Internal Server Error.
 */
public class DocumentGenerationException extends RuntimeException {

    public DocumentGenerationException(String message) {
        super(message);
    }
}
