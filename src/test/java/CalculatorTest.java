import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calculator = new Calculator();

    @Test
    void add() {
        assertEquals(10, calculator.add(4, 6));
        assertEquals(-2, calculator.add(-5, 3));

    @Test
    void add() {
        Calculator calc = new Calculator();
        assertEquals(calc.add(1, 1), 2)
    }
    

    @Test
    void dif() {
        assertEquals(5, calculator.dif(9, 4));
        assertEquals(-4, calculator.dif(3, 7));

        Calculator calc = new Calculator();
        expected = 2;
        a = 4;
        b = 2;
        actual = calculator.dif(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест разности. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }

    @Test
    void div() {
        assertEquals(4, calculator.div(20, 5));
        assertThrows(ArithmeticException.class, () -> calculator.div(10, 0));

        Calculator calc = new Calculator();
        expected = 2;
        a = 4;
        b = 2;
        actual = calculator.div(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест деления. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }

    @Test
    void times() {
        assertEquals(24, calculator.times(6, 4));
        assertEquals(0, calculator.times(15, 0));

        Calculator calc = new Calculator();
        assertEquals(calc.times(5, 5), 25)

    }

    @Test
    void solver() {

        assertEquals(55, calculator.solver());

        Calculator calc = new Calculator();
        expected = 7;
        a = 3;
        b = 2;
        actual = calculator.div(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест формулы. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);

    }
}
