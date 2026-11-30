package com.example.reto.domain;

import java.math.BigDecimal;

public record InterestResponse(
        BigDecimal loanAmount,
        int termMonths,
        BigDecimal rate,
        boolean isFixedRate,
        BigDecimal interest,
        BigDecimal totalAmount) {

    public InterestResponse {
        if (loanAmount == null || loanAmount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto del préstamo debe ser positivo");
        }
        if (termMonths <= 0) {
            throw new IllegalArgumentException("El plazo debe ser positivo");
        }
        if (rate == null || rate.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La tasa debe ser positiva");
        }
        if (interest == null || interest.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El interés no puede ser negativo");
        }
        if (totalAmount == null || totalAmount.compareTo(loanAmount) < 0) {
            throw new IllegalArgumentException("El monto total debe ser mayor o igual al préstamo");
        }
    }
}