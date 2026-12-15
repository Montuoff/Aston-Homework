package lesson7;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CalculatorTest {

    private static final double DELTA = 1e-9;

    @Test(description = "Сложение")
    public void add() {
        assertEquals(Calculator.add(2, 3), 5L);
        assertEquals(Calculator.add(2, -3), -1L);
        assertEquals(Calculator.add(0, 0), 0L);
    }

    @Test(description = "Сложение не переполняется на границе int")
    public void addNoOverflow() {
        assertEquals(Calculator.add(Integer.MAX_VALUE, 1), 2147483648L);
    }

    @Test(description = "Вычитание")
    public void subtract() {
        assertEquals(Calculator.subtract(2, 5), -3L);
        assertEquals(Calculator.subtract(2, -5), 7L);
        assertEquals(Calculator.subtract(4, 4), 0L);
    }

    @Test(description = "Умножение")
    public void multiply() {
        assertEquals(Calculator.multiply(-4, 6), -24L);
        assertEquals(Calculator.multiply(0, 12345), 0L);
        assertEquals(Calculator.multiply(Integer.MAX_VALUE, 2), 4294967294L);
    }

    @Test(description = "Деление")
    public void divide() {
        assertEquals(Calculator.divide(7, 2), 3.5, DELTA);
        assertEquals(Calculator.divide(-8, 2), -4.0, DELTA);
        assertEquals(Calculator.divide(0, 5), 0.0, DELTA);
    }

    @Test(expectedExceptions = ArithmeticException.class,
            description = "Деление на ноль вызывает ArithmeticException")
    public void divideByZero() {
        Calculator.divide(1, 0);
    }
}