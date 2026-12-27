package lesson7;

import java.util.Scanner;

public class NumberComparator {

    public static int compare(int a, int b) {
        return Integer.compare(a, b);
    }

    public static String describe(int a, int b) {
        int result = compare(a, b);
        if (result > 0) {
            return a + " больше " + b;
        }
        if (result < 0) {
            return a + " меньше " + b;
        }
        return a + " равно " + b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(describe(a, b));
    }
}
