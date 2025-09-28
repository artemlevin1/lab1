package ru.mirea.lab1;

import java.util.Scanner;

public class Num2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод размера массива
        System.out.print("Введите количество элементов массива: ");
        int size = scanner.nextInt();

        // Проверка на корректность размера
        if (size <= 0) {
            System.out.println("Размер массива должен быть положительным числом!");
            scanner.close();
            return;
        }

        // Создание массива
        int[] numbers = new int[size];

        // Ввод элементов массива с помощью цикла while
        System.out.println("Введите элементы массива:");
        int i = 0;
        while (i < size) {
            System.out.print("Элемент " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            i++;
        }

        // Вывод введенного массива
        System.out.print("Введенный массив: ");
        i = 0;
        while (i < numbers.length) {
            System.out.print(numbers[i] + " ");
            i++;
        }
        System.out.println();

        // Вычисление суммы элементов с помощью цикла do while
        int sum = 0;
        i = 0;
        do {
            sum += numbers[i];
            i++;
        } while (i < numbers.length);

        // Поиск максимального элемента с помощью цикла while
        int max = numbers[0]; // Предполагаем, что первый элемент - максимальный
        i = 1; // Начинаем сравнение со второго элемента
        while (i < numbers.length) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
            i++;
        }

        // Поиск минимального элемента с помощью цикла do while
        int min = numbers[0]; // Предполагаем, что первый элемент - минимальный
        i = 1;
        do {
            if (numbers[i] < min) {
                min = numbers[i];
            }
            i++;
        } while (i < numbers.length);

        // Вывод результатов
        System.out.println("\n=== РЕЗУЛЬТАТЫ ===");
        System.out.println("Сумма элементов массива: " + sum);
        System.out.println("Максимальный элемент: " + max);
        System.out.println("Минимальный элемент: " + min);
        System.out.println("Среднее арифметическое: " + (double)sum / numbers.length);

        scanner.close();
    }
}