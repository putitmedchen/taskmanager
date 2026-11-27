package com.linkedin.taskmanager.firsttddtest;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    @Test
    void testDivideTwoPositiveNumbers() {
        // arrange
        Calculator calculator = new Calculator();

        // act
        double result = calculator.divide(6, 2);

        // assert
        assertEquals(3.0, result);
    }

    @Test
    void divideByZero() {
        Calculator calculator = new Calculator();
        assertThrows(ArithmeticException.class, () -> calculator.divide(4, 0));
    }

    @Test
    void divideNegativeNumbers() {
        Calculator calculator = new Calculator();
        assertEquals(3.0, calculator.divide(-6, -2));
    }
}
