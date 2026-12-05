package com.colegio.gestionescolar.shared.exception.document;

/**
 * Se utiliza cuando ocurre un error al leer,
 * interpretar o procesar documentos PDF o Excel.
 * HTTP 400 o 422, dependiendo del problema.
 */
public class DocumentProcessingException extends RuntimeException {

    public DocumentProcessingException(String message) {
        super(message);
    }
}