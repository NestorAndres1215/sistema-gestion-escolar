package com.colegio.gestionescolar.shared.exception.general;

public class TooManyRequestsException extends RuntimeException {
    public TooManyRequestsException(String message) {
        super(message);
    }
}
