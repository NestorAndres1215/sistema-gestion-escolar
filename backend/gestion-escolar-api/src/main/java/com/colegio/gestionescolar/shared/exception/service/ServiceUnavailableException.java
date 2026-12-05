package com.colegio.gestionescolar.shared.exception.service;

/**
 * Se utiliza cuando un servicio necesario
 * no está disponible temporalmente.
 * HTTP 503 - Service Unavailable.
 */
public class ServiceUnavailableException extends RuntimeException {

    public ServiceUnavailableException(String message) {
        super(message);
    }
}