package testing;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    Calculator calculator;
    @BeforeEach
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testSum() {
        Calculator calculator = new Calculator();
        int actualSum = calculator.sum(5, 10);
        assertEquals(15, actualSum); // first ma expected linxa, second ma actual
    }

    @Test
    public void testProduct() {
        double product = calculator.product(2.5, 2, 2.5);
        assertEquals(12.3, product);
    }

    @Test
    public void testCheckEvenOdd() {
        boolean isEven = calculator.checkEvenOdd(20);
        //assertFalse(isEven);
        assertTrue(isEven);
    }

}
