package ru.mirea.lab1;

public class Num5 {
    /**
     * Вычисляет факториал числа с использованием цикла for
     */
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Факториал не определен для отрицательных чисел");
        }

        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    public static void main(String[] args) {
        // Проверка работы метода
        System.out.println("Факториалы чисел от 0 до 10:");
        System.out.println("----------------------------");

        for (int i = 0; i <= 10; i++) {
            System.out.printf("%2d! = %d%n", i, factorial(i));
        }

        // Демонстрация работы с пользовательским вводом
        if (args.length > 0) {
            try {
                int num = Integer.parseInt(args[0]);
                System.out.printf("\nФакториал %d равен: %,d%n", num, factorial(num));
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: аргумент должен быть числом");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}