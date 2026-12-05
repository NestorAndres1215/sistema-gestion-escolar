package com.colegio.gestionescolar.shared.exception.service;

/**
 * Se utiliza cuando ocurre un error al enviar
 * o procesar correos electrónicos.
 * HTTP 500 - Internal Server Error.
 */
public class MailException extends RuntimeException {

    public MailException(String message) {
        super(message);
    }
}