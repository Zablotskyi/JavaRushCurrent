package ua.javarush.java.core.level10.task10;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        // Створюємо об’єкт Scanner для читання введення користувача з консолі
        Scanner console = new Scanner(System.in);

        // Просимо користувача ввести команду
        System.out.println("Введіть команду (start, stop, exit):");
        String command = console.nextLine().trim(); // Прибираємо зайві пробіли по краях

        // Обробляємо введену команду за допомогою класичного switch
        switch (command) {
            case "start":
                System.out.println("Запуск!");
                break;
            case "stop":
                System.out.println("Зупинка");
                break;
            case "exit":
                System.out.println("Вихід");
                break;
            default:
                System.out.println("Невідома команда");
        }
    }
}