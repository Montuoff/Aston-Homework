package lesson7;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class FactorialTest {

    @ParameterizedTest(name = "{0}! = {1}")
    @CsvSource({
            "0, 1",
            "1, 1",
            "2, 2",
            "5, 120",
            "10, 3628800",
            "20, 2432902008176640000"
    })
    @DisplayName("Факториал корректных чисел")
    void factorialOfValidNumbers(int n, long expected) {
        assertEquals(expected, Factorial.factorial(n));
    }

    @Test
    @DisplayName("Отрицательное число вызывает исключение")
    void negativeNumberThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(-1));
    }

    @Test
    @DisplayName("Слишком большое число вызывает исключение (переполнение long)")
    void tooBigNumberThrows() {
        assertThrows(IllegalArgumentException.class, () -> Factorial.factorial(Factorial.MAX_N + 1));
    }
}