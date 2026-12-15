package lesson7;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class NumberComparatorTest {

    @ParameterizedTest(name = "compare({0}, {1}) = {2}")
    @CsvSource({
            "5, 3, 1",
            "3, 5, -1",
            "4, 4, 0",
            "-1, -5, 1",
            "-5, -1, -1",
            "0, 0, 0"
    })
    @DisplayName("Сравнение двух чисел")
    void compare(int a, int b, int expected) {
        assertEquals(expected, NumberComparator.compare(a, b));
    }

    @Test
    @DisplayName("Сравнение на границах int")
    void compareExtremes() {
        assertEquals(-1, NumberComparator.compare(Integer.MIN_VALUE, Integer.MAX_VALUE));
        assertEquals(1, NumberComparator.compare(Integer.MAX_VALUE, Integer.MIN_VALUE));
    }

    @Test
    @DisplayName("Текстовое описание результата")
    void describe() {
        assertEquals("5 больше 3", NumberComparator.describe(5, 3));
        assertEquals("3 меньше 5", NumberComparator.describe(3, 5));
        assertEquals("4 равно 4", NumberComparator.describe(4, 4));
    }
}