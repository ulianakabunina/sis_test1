package org.example;

import java.util.Scanner;

public class Multiply {

    public static int multiplyByAddition(int a, int b) {
        boolean negative = (a < 0) ^ (b < 0);
        int x = Math.abs(a);
        int y = Math.abs(b);

        int result = 0;
        for (int i = 0; i < y; i++) {
            result += x;
        }
        return negative ? -result : result;
    }

    public static int multiplyRecursive(int a, int b) {
        if (b == 0) return 0;
        if (b > 0) return a + multiplyRecursive(a, b - 1);
        return -multiplyRecursive(a, -b);
    }

    public static int multiplyRussianPeasant(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean negative = (a < 0) ^ (b < 0);
        int x = Math.abs(a);
        int y = Math.abs(b);

        int result = 0;
        while (y > 0) {
            // Если y нечетное, добавляем x к результату
            if (y % 2 == 1) {
                result += x;
            }
            // Удваиваем x и делим y пополам
            x = x * 2;
            y = y / 2;
        }
        return negative ? -result : result;
    }

    public static int multiplyByDoubling(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean negative = (a < 0) ^ (b < 0);
        int x = Math.abs(a);
        int y = Math.abs(b);

        int result = 0;
        while (y > 0) {
            // Если y нечетное, добавляем текущее значение к результату
            if (y % 2 == 1) {
                result += x;
            }
            // Удваиваем x
            x += x;
            // Делим y пополам
            y /= 2;
        }
        return negative ? -result : result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите первое число: ");
        int a = scanner.nextInt();
        System.out.print("Введите второе число: ");
        int b = scanner.nextInt();

        System.out.println("\nРезультаты умножения:");
        System.out.println("Через сложение: " + multiplyByAddition(a, b));
        System.out.println("Через рекурсию: " + multiplyRecursive(a, b));
        System.out.println("Русский крестьянин: " + multiplyRussianPeasant(a, b));
        System.out.println("Через удвоение: " + multiplyByDoubling(a, b));

        // Для сравнения
        System.out.println("Стандартное умножение: " + (a * b));
    }
}