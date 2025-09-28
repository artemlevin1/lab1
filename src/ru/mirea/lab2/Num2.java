package ru.mirea.lab2;

class Dog {
    private String name;
    private int age;

    public Dog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int toHumanAge() {
        return age * 7;
    }

    @Override
    public String toString() {
        return name + " (" + age + " лет)";
    }
}

public class Num2 {
    public static void main(String[] args) {
        // Создаем и заполняем массив собак
        Dog[] dogs = {
                new Dog("Шарик", 3),
                new Dog("Бобик", 5),
                new Dog("Рекс", 2)
        };

        // Выводим информацию о собаках
        System.out.println("Собаки в питомнике:");
        for (Dog dog : dogs) {
            System.out.println("- " + dog.toString() +
                    " -> человеческий возраст: " + dog.toHumanAge() + " лет");
        }
    }
}