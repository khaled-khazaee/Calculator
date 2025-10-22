package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void add_shouldReturnSum() {
        assertEquals(7.0, calc.add(3, 4));
        assertEquals(0.3, calc.add(0.1, 0.2), 1e-9);
    }

    @Test
    void subtract_shouldReturnDifference() {
        assertEquals(-1.0, calc.subtract(3, 4));
        assertEquals(1.5, calc.subtract(3.5, 2.0), 1e-9);
    }

    @Test
    void multiply_shouldReturnProduct() {
        assertEquals(12.0, calc.multiply(3, 4));
        assertEquals(0.0, calc.multiply(0, 999));
    }

    @Test
    void divide_shouldReturnQuotient() {
        assertEquals(2.0, calc.divide(8, 4));
        assertEquals(2.5, calc.divide(5, 2), 1e-9);
    }

    @Test
    void divide_byZero_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
    }
}
