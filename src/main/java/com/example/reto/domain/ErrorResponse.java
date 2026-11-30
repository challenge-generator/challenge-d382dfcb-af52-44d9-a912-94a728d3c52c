package com.example.reto.domain;

public record ErrorResponse(
        String errorCode,
        String message,
        String parameterName,
        String invalidValue) {

    public ErrorResponse {
        if (errorCode == null || errorCode.isBlank()) {
            throw new IllegalArgumentException("El código de error es obligatorio");
        }
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje de error es obligatorio");
        }
    }
}