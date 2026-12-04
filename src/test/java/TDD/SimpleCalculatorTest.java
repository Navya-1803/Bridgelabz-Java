
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimpleCalculatorTest {

    SimpleCalculator calculator = new SimpleCalculator();

    @Test
    void testAddition() {
        assertEquals(15, calculator.add(10, 5), 0.001);
    }

    @Test
    void testSubtraction() {
        assertEquals(5, calculator.subtract(10, 5), 0.001);
    }

    @Test
    void testMultiplication() {
        assertEquals(50, calculator.multiply(10, 5), 0.001);
    }

    @Test
    void testDivision() {
        assertEquals(2, calculator.divide(10, 5), 0.001);
    }

    @Test
    void testDivisionByZero() {

        assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0)
        );
    }

    @Test
    void testNegativeNumbers() {
        assertEquals(-15, calculator.add(-10, -5), 0.001);
    }
}
