package org.example.lambda;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class FactorialTest {

    @Test
    void testFactorial() {
        assertEquals(120, Factorial.calculate(5));
    }

    @Test
    void testZeroFactorial() {
        assertEquals(1, Factorial.calculate(0));
    }

    @Test
    void testOneFactorial() {
        assertEquals(1, Factorial.calculate(1));
    }

    @Test
    void testLargeFactorial() {
        assertEquals(2432902008176640000L,
                Factorial.calculate(20));
    }

    @Test
    void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.calculate(-5));
    }

    @Test
    void testTooLargeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.calculate(21));
    }
}
