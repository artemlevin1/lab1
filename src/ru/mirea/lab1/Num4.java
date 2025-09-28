package ru.mirea.lab1;

public class Num4 {
    public static void main(String[] args) {
        System.out.println("Первые 10 чисел гармонического ряда:");

        for (int i = 1; i <= 10; i++) {
            double harmonic = 1.0 / i;
            // Форматирование: 4 знака после запятой
            System.out.printf("1/%-2d = %-8.4f", i, harmonic);

            // Переход на новую строку каждые 3 элемента для красоты
            if (i % 3 == 0) {
                System.out.println();
            }
        }

        // Вычисление общей суммы
        double sum = 0;
        for (int i = 1; i <= 10; i++) {
            sum += 1.0 / i;
        }
        System.out.printf("%nОбщая сумма: %.6f%n", sum);
    }
}