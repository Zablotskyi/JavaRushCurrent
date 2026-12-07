package ua.javarush.java.core.level10.task18;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінну droneCommand і надаємо їй значення "pause"
        String droneCommand = "pause";

        // Використовуємо сучасний switch-вираз для визначення статусу дрона
        String droneStatusMessage = switch (droneCommand) {
            case "start" -> "Запуск!";
            case "stop" -> "Зупинка!";
            case "pause" -> "Пауза...";
            default -> "Невідома команда";
        };

        // Виводимо повідомлення про статус дрона на екран
        System.out.println(droneStatusMessage);
    }
}