package com.colegio.gestionescolar.shared.exception.general;

/**
 * Se utiliza cuando se incumple una regla de negocio.
 * HTTP 400 - Bad Request.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }
}