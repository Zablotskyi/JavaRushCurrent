package ua.javarush.java.core.level10.task11;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        // Створюємо об’єкт Scanner для зчитування даних з консолі
        Scanner console = new Scanner(System.in);

        // Запитуємо в користувача номер місяця
        System.out.println("Введи номер місяця (від 1 до 12):");
        int month = console.nextInt();

        // Визначаємо пору року за допомогою оператора switch
        switch (month) {
            case 12:
            case 1:
            case 2:
                System.out.println("Зима");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Весна");
                break;
            case 6:
            case 7:
            case 8:
                System.out.println("Літо");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Осінь");
                break;
            default:
                System.out.println("Некоректний номер місяця");
        }
    }
}