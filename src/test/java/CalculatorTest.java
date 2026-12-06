import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    @Test
    void add() {
        Calculator calc = new Calculator();
        assertEquals(calc.add(1, 1), 2)
    }
    

    @Test
    void dif() {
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
        Calculator calc = new Calculator();
        assertEquals(calc.times(5, 5), 25)
    }

    @Test
    void solver() {
        Calculator calc = new Calculator();
        expected = 7;
        a = 3;
        b = 2;
        actual = calculator.div(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест формулы. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);

    }
}
