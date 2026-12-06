import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void add() {
        expected = 6;
        a = 4;
        b = 2;
        actual = calculator.subtraction(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест сложения. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }
    

    @Test
    void dif() {
        expected = 2;
        a = 4;
        b = 2;
        actual = calculator.subtraction(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест разности. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }

    @Test
    void div() {
        expected = 2;
        a = 4;
        b = 2;
        actual = calculator.division(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест деления. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }

    @Test
    void times() {
        expected = 4;
        a = 2;
        b = 2;
        actual = calculator.multiplication(a, b);
        assertEquals(expected,actual);
        System.out.println("Тест произведения. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);
    }

    @Test
    void solver() {
        expected = 7;
        a = 3;
        b = 2;
        actual = calculator.division(a, b);
        assertEquals(expected, actual);
        System.out.println("Тест формулы. Ожидаемое значение " + expected + " при a = " + a + " и b = " + b + ". Реальное значение: " + actual);

    }
}
