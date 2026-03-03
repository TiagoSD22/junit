package com.poc;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator")
class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("all basic operations pass simultaneously")
    void allBasicOperationsPass() {
        assertAll("calculator operations",
            () -> assertEquals(9.0,  calculator.add(4, 5)),
            () -> assertEquals(2.0,  calculator.subtract(5, 3)),
            () -> assertEquals(12.0, calculator.multiply(3, 4)),
            () -> assertEquals(2.5,  calculator.divide(5, 2))
        );
    }

    @Nested
    @DisplayName("Addition")
    class AdditionTests {

        @Test
        @DisplayName("sums two positive numbers")
        void sumsTwoPositiveNumbers() {
            assertEquals(5.0, calculator.add(2, 3));
        }

        @Test
        @DisplayName("sums a positive and a negative number")
        void sumsPositiveAndNegative() {
            assertEquals(-1.0, calculator.add(2, -3));
        }

        @ParameterizedTest(name = "{0} + {1} = {2}")
        @CsvSource({
            "1,   2,   3",
            "10, -5,   5",
            "-3, -7, -10",
            "0,   0,   0"
        })
        @DisplayName("handles various inputs")
        void handlesVariousInputs(double a, double b, double expected) {
            assertEquals(expected, calculator.add(a, b));
        }
    }

    @Nested
    @DisplayName("Division")
    class DivisionTests {

        @Test
        @DisplayName("divides two numbers")
        void dividesTwoNumbers() {
            assertEquals(2.5, calculator.divide(5, 2));
        }

        @Test
        @DisplayName("throws ArithmeticException on divide by zero")
        void throwsOnDivideByZero() {
            ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
            );
            assertEquals("Division by zero", ex.getMessage());
        }
    }

    @Nested
    @DisplayName("Multiplication")
    class MultiplicationTests {

        @ParameterizedTest(name = "{0} * {1} = {2}")
        @CsvSource({
            "2,  3,  6",
            "-2, 3, -6",
            "0,  5,  0"
        })
        @DisplayName("handles various inputs")
        void handlesVariousInputs(double a, double b, double expected) {
            assertEquals(expected, calculator.multiply(a, b));
        }
    }
}
