package com.istlc.backend.LFGL20260227_usuario.usuario.exception;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}