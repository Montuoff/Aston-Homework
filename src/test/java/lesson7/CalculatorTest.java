package lesson7;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Сложение")
    void add() {
        assertEquals(5L, Calculator.add(2, 3));
        assertEquals(-1L, Calculator.add(2, -3));
        assertEquals(0L, Calculator.add(0, 0));
    }

    @Test
    @DisplayName("Сложение не переполняется на границе int")
    void addNoOverflow() {
        assertEquals(2147483648L, Calculator.add(Integer.MAX_VALUE, 1));
    }

    @Test
    @DisplayName("Вычитание")
    void subtract() {
        assertEquals(-3L, Calculator.subtract(2, 5));
        assertEquals(7L, Calculator.subtract(2, -5));
        assertEquals(0L, Calculator.subtract(4, 4));
    }

    @Test
    @DisplayName("Умножение")
    void multiply() {
        assertEquals(-24L, Calculator.multiply(-4, 6));
        assertEquals(0L, Calculator.multiply(0, 12345));
        assertEquals(4294967294L, Calculator.multiply(Integer.MAX_VALUE, 2));
    }

    @Test
    @DisplayName("Деление")
    void divide() {
        assertEquals(3.5, Calculator.divide(7, 2), DELTA);
        assertEquals(-4.0, Calculator.divide(-8, 2), DELTA);
        assertEquals(0.0, Calculator.divide(0, 5), DELTA);
    }

    @Test
    @DisplayName("Деление на ноль вызывает ArithmeticException")
    void divideByZero() {
        assertThrows(ArithmeticException.class, () -> Calculator.divide(1, 0));
    }
}