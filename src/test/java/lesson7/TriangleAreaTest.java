package lesson7;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class TriangleAreaTest {

    private static final double DELTA = 1e-9;

    @Test(description = "Площадь по трём сторонам: прямоугольный треугольник 3-4-5")
    public void byThreeSidesRightTriangle() {
        assertEquals(TriangleArea.byThreeSides(3, 4, 5), 6.0, DELTA);
    }

    @Test(description = "Площадь по трём сторонам: равносторонний треугольник")
    public void byThreeSidesEquilateral() {
        assertEquals(TriangleArea.byThreeSides(5, 5, 5), 25 * Math.sqrt(3) / 4, DELTA);
    }

    @DataProvider(name = "invalidSides")
    public Object[][] invalidSides() {
        return new Object[][]{
                {1.0, 2.0, 3.0},
                {1.0, 1.0, 10.0},
                {0.0, 4.0, 5.0},
                {-3.0, 4.0, 5.0}
        };
    }

    @Test(dataProvider = "invalidSides",
            expectedExceptions = IllegalArgumentException.class,
            description = "Несуществующий треугольник вызывает исключение")
    public void byThreeSidesInvalid(double a, double b, double c) {
        TriangleArea.byThreeSides(a, b, c);
    }
}