package lesson7;

import java.util.Scanner;

public class Calculator {

    public static long add(int a, int b) {
        return (long) a + b;
    }

    public static long subtract(int a, int b) {
        return (long) a - b;
    }

    public static long multiply(int a, int b) {
        return (long) a * b;
    }

    public static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return (double) a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите два целых числа: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println(a + " + " + b + " = " + add(a, b));
        System.out.println(a + " - " + b + " = " + subtract(a, b));
        System.out.println(a + " * " + b + " = " + multiply(a, b));
        if (b != 0) {
            System.out.println(a + " / " + b + " = " + divide(a, b));
        } else {
            System.out.println("Деление на ноль невозможно");
        }
    }
}
