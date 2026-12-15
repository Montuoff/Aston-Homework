package lesson7;

import java.util.Scanner;

public class Factorial {

    public static final int MAX_N = 20;

    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал определён только для неотрицательных чисел");
        }
        if (n > MAX_N) {
            throw new IllegalArgumentException("Результат не помещается в long при n > " + MAX_N);
        }
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое неотрицательное число: ");
        int n = scanner.nextInt();
        System.out.println(n + "! = " + factorial(n));
    }
}
