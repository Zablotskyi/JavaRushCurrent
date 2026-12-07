package ua.javarush.java.core.level10.task17;

public class Solution {
    public static void main(String[] args) {
        // Числовий код HTTP-статусу
        int httpStatusCode = 200;

        // Новий синтаксис виразу switch:
        String responseMessage = switch (httpStatusCode) {
            case 200 -> "OK";
            case 400, 404 -> "Помилка клієнта";
            case 500 -> "Помилка сервера";
            default -> "Невідомий код";
        };

        // Виведення результату на екран
        System.out.println(responseMessage);
    }
}