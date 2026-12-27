package lesson7;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TriangleAreaTest {

    private static final double DELTA = 1e-9;

    @Test
    @DisplayName("Площадь по трём сторонам: прямоугольный треугольник 3-4-5")
    void byThreeSidesRightTriangle() {
        assertEquals(6.0, TriangleArea.byThreeSides(3, 4, 5), DELTA);
    }

    @Test
    @DisplayName("Площадь по трём сторонам: равносторонний треугольник")
    void byThreeSidesEquilateral() {
        assertEquals(25 * Math.sqrt(3) / 4, TriangleArea.byThreeSides(5, 5, 5), DELTA);
    }

    @ParameterizedTest(name = "стороны {0}, {1}, {2}")
    @CsvSource({
            "1, 2, 3",
            "1, 1, 10",
            "0, 4, 5",
            "-3, 4, 5"
    })
    @DisplayName("Несуществующий треугольник вызывает исключение")
    void byThreeSidesInvalid(double a, double b, double c) {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.byThreeSides(a, b, c));
    }
}