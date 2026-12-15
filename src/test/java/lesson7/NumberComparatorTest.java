package lesson7;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class NumberComparatorTest {

    @DataProvider(name = "pairs")
    public Object[][] pairs() {
        return new Object[][]{
                {5, 3, 1},
                {3, 5, -1},
                {4, 4, 0},
                {-1, -5, 1},
                {-5, -1, -1},
                {0, 0, 0}
        };
    }

    @Test(dataProvider = "pairs", description = "Сравнение двух чисел")
    public void compare(int a, int b, int expected) {
        assertEquals(NumberComparator.compare(a, b), expected);
    }

    @Test(description = "Сравнение на границах int")
    public void compareExtremes() {
        assertEquals(NumberComparator.compare(Integer.MIN_VALUE, Integer.MAX_VALUE), -1);
        assertEquals(NumberComparator.compare(Integer.MAX_VALUE, Integer.MIN_VALUE), 1);
    }

    @Test(description = "Текстовое описание результата")
    public void describe() {
        assertEquals(NumberComparator.describe(5, 3), "5 больше 3");
        assertEquals(NumberComparator.describe(3, 5), "3 меньше 5");
        assertEquals(NumberComparator.describe(4, 4), "4 равно 4");
    }
}