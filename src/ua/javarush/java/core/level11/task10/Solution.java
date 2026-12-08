package ua.javarush.java.core.level11.task10;

public class Solution {
    // Метод виводить додатний рахунок або генерує виняток для недодатних значень
    public static void displayPositiveScore(int currentScore) {
        if (currentScore > 0) {
            System.out.println(currentScore);
        } else {
            // Генеруємо IllegalArgumentException з потрібним повідомленням
            throw new IllegalArgumentException("Неможливо відобразити від’ємний рахунок! Число від’ємне.");
        }
    }

    public static void main(String[] args) {
        // Коректний виклик: додатне значення
        displayPositiveScore(50);

        // Некоректний виклик: від’ємне значення, перехоплюємо виняток
        try {
            displayPositiveScore(-5);
        } catch (IllegalArgumentException e) {
            // Виводимо повідомлення перехопленого винятку
            System.out.println(e.getMessage());
        }
    }
}