package ua.javarush.java.core.level10.task19;

public class Solution {
    public static void main(String[] args) {
        // Числовий код дня тижня
        int dayNumber = 2;

        // Новий switch-вираз (стрілочний синтаксис) повертає рядок
        String dayNameString = switch (dayNumber) {
            case 1 -> "Понеділок";
            case 2 -> "Вівторок";
            case 3 -> "Середа";
            default -> "Невідомий день";
        };

        // Виводимо результат на екран
        System.out.println(dayNameString);
    }
}