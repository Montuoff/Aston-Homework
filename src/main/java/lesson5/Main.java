package lesson5;

class MyArraySizeException extends Exception {
    public MyArraySizeException(String message) {
        super(message);
    }
}

class MyArrayDataException extends Exception {
    private final int row;
    private final int col;

    public MyArrayDataException(int row, int col, String value, Throwable cause) {
        super("Неверные данные в ячейке [" + row + "][" + col + "]: \"" + value + "\"", cause);
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}

public class Main {
    private static final int SIZE = 4;

    // пункт 1 2
    public static int sumArray(String[][] array)
            throws MyArraySizeException, MyArrayDataException {

        if (array == null || array.length != SIZE) {
            throw new MyArraySizeException("Массив должен содержать " + SIZE + " строки");
        }
        // Сначала проверяем все строки, и только потом считаем
        for (int i = 0; i < SIZE; i++) {
            if (array[i] == null || array[i].length != SIZE) {
                throw new MyArraySizeException(
                        "Строка " + i + " должна содержать " + SIZE + " элемента");
            }
        }

        int sum = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(i, j, array[i][j], e);
                }
            }
        }
        return sum;
    }

    // пункт 3
    private static void test(String[][] array) {
        try {
            System.out.println("Сумма элементов: " + sumArray(array));
        } catch (MyArraySizeException e) {
            System.out.println("Ошибка размера: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        }
    }

    // пунтк 4
    private static void arrayIndexDemo() {
        int[] numbers = {1, 2, 3};
        try {
            System.out.println(numbers[3]); // допустимые индексы: 0..2
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        String[][] correct = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        String[][] wrongSize = {
                {"1", "2", "3"},
                {"4", "5", "6"}
        };
        String[][] wrongData = {
                {"1", "2", "3", "4"},
                {"5", "6", "abc", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        test(correct);
        test(wrongSize);
        test(wrongData);
        arrayIndexDemo();
    }
}