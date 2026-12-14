package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    private final Calculator calc = new Calculator();

    @Test
    void addTest() {
        assertEquals(5, calc.add(2, 2));
    }

    @Test
    void multiplyTest() {
        assertEquals(6, calc.multiply(2, 3));
    }
}