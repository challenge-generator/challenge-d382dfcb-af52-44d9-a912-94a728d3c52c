package com.example.reto.domain;

import java.math.BigDecimal;

public class LoanValidationException extends Exception {
    private final String errorCode;
    private final BigDecimal invalidValue;
    private final String parameterName;

    public LoanValidationException(String message) {
        super(message);
        this.errorCode = "VALIDATION_ERROR";
        this.invalidValue = null;
        this.parameterName = null;
    }

    public LoanValidationException(String message, String parameterName, BigDecimal invalidValue) {
        super(message);
        this.errorCode = "INVALID_PARAMETER";
        this.parameterName = parameterName;
        this.invalidValue = invalidValue;
    }

    public LoanValidationException(String message, Throwable cause) {
        super(message, cause);
        this.errorCode = "INTERNAL_ERROR";
        this.invalidValue = null;
        this.parameterName = null;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public BigDecimal getInvalidValue() {
        return invalidValue;
    }

    public String getParameterName() {
        return parameterName;
    }

    public ErrorResponse toErrorResponse() {
        return new ErrorResponse(
                errorCode,
                getMessage(),
                parameterName != null ? parameterName : "",
                invalidValue != null ? invalidValue.toString() : ""
        );
    }
}