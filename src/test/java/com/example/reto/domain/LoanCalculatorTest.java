package com.example.reto.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("LoanCalculator - Pruebas unitarias del cálculo de intereses")
class LoanCalculatorTest {

    private final LoanCalculator calculator = new LoanCalculator();

    @Nested
    @DisplayName("Casos de éxito - Tasa Fija")
    class FixedRateSuccessCases {

        @Test
        @DisplayName("Debe calcular interés correctamente para tasa fija básica")
        void calculateFixedInterest_basicCase() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 12;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            assertEquals(principal, response.loanAmount());
            assertEquals(term, response.termMonths());
            assertEquals(rate, response.rate());
            assertTrue(response.isFixedRate());
            assertNotNull(response.interest());
            assertTrue(response.interest().compareTo(BigDecimal.ZERO) > 0);
            assertEquals(response.loanAmount().add(response.interest()), response.totalAmount());
        }

        @Test
        @DisplayName("Debe calcular interés para monto mayor a un año")
        void calculateFixedInterest_longTerm() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("50000");
            BigDecimal rate = new BigDecimal("10");
            int term = 36;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            BigDecimal expectedInterest = new BigDecimal("15000.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }

        @Test
        @DisplayName("Debe calcular interés con tasa baja")
        void calculateFixedInterest_lowRate() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("100000");
            BigDecimal rate = new BigDecimal("5");
            int term = 24;

            InterestResponse response = calculator.calculateInterest(principal, term, rate, true);

            assertNotNull(response);
            BigDecimal expectedInterest = new BigDecimal("10000.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }
    }

    @Nested
    @DisplayName("Casos de éxito - Tasa Variable")
    class VariableRateSuccessCases {

        @Test
        @DisplayName("Debe calcular interés correctamente para tasa variable")
        void calculateVariableInterest_basicCase() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("20000");
            BigDecimal referenceRate = new BigDecimal("8");
            int term = 24;

            InterestResponse response = calculator.calculateInterest(principal, term, referenceRate, false);

            assertNotNull(response);
            assertEquals(principal, response.loanAmount());
            assertEquals(term, response.termMonths());
            assertEquals(referenceRate, response.rate());
            assertFalse(response.isFixedRate());
            assertNotNull(response.interest());
            assertTrue(response.interest().compareTo(BigDecimal.ZERO) > 0);
        }

        @Test
        @DisplayName("Debe aplicar spread de 2% en tasa variable")
        void calculateVariableInterest_appliesSpread() throws LoanValidationException {
            BigDecimal principal = new BigDecimal("10000");
            BigDecimal referenceRate = new BigDecimal("10");
            int term = 12;

            InterestResponse response = calculator.calculateInterest(principal, term, referenceRate, false);

            BigDecimal expectedRateWithSpread = new BigDecimal("12");
            BigDecimal expectedInterest = new BigDecimal("1200.00");
            assertEquals(0, response.interest().compareTo(expectedInterest));
        }
    }

    @Nested
    @DisplayName("Validaciones de parámetros")
    class ParameterValidationTests {

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto es menor al mínimo")
        void shouldThrowException_whenAmountBelowMinimum() {
            BigDecimal amount = new BigDecimal("500");
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1000"));
            assertEquals("VALIDATION_ERROR", exception.getErrorCode());
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto excede el máximo")
        void shouldThrowException_whenAmountExceedsMaximum() {
            BigDecimal amount = new BigDecimal("2000000");
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1000000"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el plazo es menor al mínimo")
        void shouldThrowException_whenTermBelowMinimum() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 0;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("1"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el plazo excede el máximo")
        void shouldThrowException_whenTermExceedsMaximum() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 500;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().contains("360"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es cero")
        void shouldThrowException_whenRateIsZero() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = BigDecimal.ZERO;

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().toLowerCase().contains("tasa"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es negativa")
        void shouldThrowException_whenRateIsNegative() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = new BigDecimal("-5");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertTrue(exception.getMessage().toLowerCase().contains("tasa"));
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando el monto es null")
        void shouldThrowException_whenAmountIsNull() {
            BigDecimal amount = null;
            int term = 12;
            BigDecimal rate = new BigDecimal("10");

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertNotNull(exception.getMessage());
        }

        @Test
        @DisplayName("Debe lanzar excepción cuando la tasa es null")
        void shouldThrowException_whenRateIsNull() {
            BigDecimal amount = new BigDecimal("10000");
            int term = 12;
            BigDecimal rate = null;

            LoanValidationException exception = assertThrows(
                    LoanValidationException.class,
                    () -> calculator.calculateInterest(amount, term, rate, true)
            );

            assertNotNull(exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Casos extremos")
    class EdgeCases {

        @Test
        @DisplayName("Debe calcular correctamente con monto mínimo exacto")
        void calculateInterest_atMinimumAmount() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("1000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("10.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con monto máximo exacto")
        void calculateInterest_atMaximumAmount() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("1000000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("10000.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con plazo mínimo exacto")
        void calculateInterest_atMinimumTerm() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 1;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("100.00"), response.interest());
        }

        @Test
        @DisplayName("Debe calcular correctamente con plazo máximo exacto")
        void calculateInterest_atMaximumTerm() throws LoanValidationException {
            BigDecimal amount = new BigDecimal("10000");
            BigDecimal rate = new BigDecimal("12");
            int term = 360;

            InterestResponse response = calculator.calculateInterest(amount, term, rate, true);

            assertNotNull(response);
            assertEquals(new BigDecimal("36000.00"), response.interest());
        }
    }
}