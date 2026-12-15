package lesson7;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class FactorialTest {

    @DataProvider(name = "validNumbers")
    public Object[][] validNumbers() {
        return new Object[][]{
                {0, 1L},
                {1, 1L},
                {2, 2L},
                {5, 120L},
                {10, 3628800L},
                {20, 2432902008176640000L}
        };
    }

    @Test(dataProvider = "validNumbers", description = "Факториал корректных чисел")
    public void factorialOfValidNumbers(int n, long expected) {
        assertEquals(Factorial.factorial(n), expected);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            description = "Отрицательное число вызывает исключение")
    public void negativeNumberThrows() {
        Factorial.factorial(-1);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            description = "Слишком большое число вызывает исключение (переполнение long)")
    public void tooBigNumberThrows() {
        Factorial.factorial(Factorial.MAX_N + 1);
    }
}