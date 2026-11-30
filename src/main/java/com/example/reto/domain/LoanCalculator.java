// TODO(reto): archivo stubbeado; implementa los cuerpos.
package com.example.reto.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

@Service
public class LoanCalculator {

    private static final BigDecimal MAX_LOAN_AMOUNT = new BigDecimal("1000000");
    private static final BigDecimal MIN_LOAN_AMOUNT = new BigDecimal("1000");
    private static final int MAX_TERM_MONTHS = 360;
    private static final int MIN_TERM_MONTHS = 1;

    public InterestResponse calculateInterest(BigDecimal amount, int termMonths, BigDecimal rate, boolean isFixedRate)
            throws LoanValidationException {
              throw new UnsupportedOperationException("TODO(reto): calculateInterest");
            }

    private void validateLoanParameters(BigDecimal amount, int termMonths, BigDecimal rate)
            throws LoanValidationException {
        if (amount == null || amount.compareTo(MIN_LOAN_AMOUNT) < 0 || amount.compareTo(MAX_LOAN_AMOUNT) > 0) {
            throw new LoanValidationException("El monto del préstamo debe estar entre " +
                    MIN_LOAN_AMOUNT + " y " + MAX_LOAN_AMOUNT);
        }
        if (termMonths < MIN_TERM_MONTHS || termMonths > MAX_TERM_MONTHS) {
            throw new LoanValidationException("El plazo debe estar entre " +
                    MIN_TERM_MONTHS + " y " + MAX_TERM_MONTHS + " meses");
        }
        if (rate == null) {
            throw new LoanValidationException("La tasa de interés no puede ser nula");
        }
    }

    private BigDecimal calculateFixedInterest(BigDecimal amount, int termMonths, BigDecimal rate) {
      throw new UnsupportedOperationException("TODO(reto): calculateFixedInterest");
    }

    private BigDecimal calculateVariableInterest(BigDecimal amount, int termMonths, BigDecimal referenceRate) {
      throw new UnsupportedOperationException("TODO(reto): calculateVariableInterest");
    }
}