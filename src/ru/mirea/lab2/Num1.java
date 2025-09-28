package ru.mirea.lab2;

import java.util.Scanner;

public class Num1 {
    public static void main(String[] args) {
        // Создаем Scanner для чтения ввода
        Scanner scanner = new Scanner(System.in);

        // Запрашиваем ввод
        System.out.print("Введите текст: ");
        String text = scanner.nextLine();

        // Закрываем Scanner
        scanner.close();

        // Проверяем пустую строку
        if (text.trim().isEmpty()) {
            System.out.println("Вы не ввели ни одного слова!");
            return;
        }

        // Разбиваем на слова и подсчитываем
        String[] words = text.trim().split("\\s+");
        int count = words.length;

        // Выводим результат
        System.out.println("Количество слов: " + count);
    }
}