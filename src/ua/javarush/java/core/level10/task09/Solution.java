package ua.javarush.java.core.level10.task09;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        // Створюємо Scanner для зчитування числа з клавіатури
        Scanner console = new Scanner(System.in);
        int day = console.nextInt();

        // Використовуємо класичний switch для визначення дня тижня
        switch (day) {
            case 1:
                System.out.println("Понеділок");
                break;
            case 2:
                System.out.println("Вівторок");
                break;
            case 3:
                System.out.println("Середа");
                break;
            default:
                System.out.println("Невідомий день");
                break;
        }
    }
}