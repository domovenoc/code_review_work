import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(10, calculator.add(4, 6));
        assertEquals(-2, calculator.add(-5, 3));
    }

    @Test
    void dif() {
        assertEquals(5, calculator.dif(9, 4));
        assertEquals(-4, calculator.dif(3, 7));
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(20, 5));
        assertThrows(ArithmeticException.class, () -> calculator.div(10, 0));
    }

    @Test
    void times() {
        assertEquals(24, calculator.times(6, 4));
        assertEquals(0, calculator.times(15, 0));
    }

    @Test
    void solver() {
        assertEquals(55, calculator.solver());
    }
}