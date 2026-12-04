package com.kiklex.calculator;

import com.kiklex.calculator.calculator.Calculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    void testAddition() {
        assertEquals(8, Calculator.calculate(5, 3, "+"));
    }

    @Test
    void testSubtraction() {
        assertEquals(7, Calculator.calculate(10, 3, "-"));
    }

    @Test
    void testMultiplication() {
        assertEquals(24, Calculator.calculate(4, 6, "*"));
    }

    @Test
    void testDivision() {
        assertEquals(2, Calculator.calculate(5, 2, "/"));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> Calculator.calculate(5, 0, "/"));
    }

    @Test
    void testUnknownOperator() {
        assertThrows(IllegalArgumentException.class,
                () -> Calculator.calculate(5, 3, "%"));
    }
}