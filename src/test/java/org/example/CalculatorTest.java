package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calc = new Calculator();

    @Test
    void testAdd() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    void testAddNegative() {
        assertEquals(-5, calc.add(-2, -3));
    }

    @Test
    void testSubtract() {
        assertEquals(4, calc.subtract(8, 4));
    }

    @Test
    void testSubtractNegative() {
        assertEquals(-5, calc.subtract(2, 7));
    }

    @Test
    void testMultiply() {
        assertEquals(12, calc.multiply(3, 4));
    }

    @Test
    void testMultiplyNegative() {
        assertEquals(-12, calc.multiply(-3, 4));
    }

    @Test
    void testDivide() {
        assertEquals(5.0, calc.divide(10, 2));
    }

    @Test
    void testDivideNegative() {
        assertEquals(-5.0, calc.divide(-10, 2));
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calc.divide(10, 0));
    }
}