package ua.javarush.java.core.level11.task12;

public class Solution {

    // Метод для перевірки імені користувача
    public static void validateUserName(String userName) {
        // Перевіряємо, чи є ім’я користувача порожнім
        try {
            if (userName.isEmpty()) {
                // Генеруємо виняток IllegalArgumentException із заданим повідомленням
                throw new IllegalArgumentException("Реєстрацію відхилено: ім’я користувача не може бути порожнім.");
            }
        } finally {
            // Повідомлення, яке виводиться завжди, незалежно від результату перевірки
            System.out.println("Перевірку імені користувача завершено.");
        }
    }

    public static void main(String[] args) {
        // Викликаємо метод validateUserName з порожнім рядком
        try {
            validateUserName("");
        }
        // Перехоплюємо виняток і виводимо його повідомлення
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());;
        }
    }
}