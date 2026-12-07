package ua.javarush.java.core.level10.task20;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо бал студента
        int studentScore = 9;

        // Новий вираз switch: повертає значення, а не просто виконує блок коду.
        String finalGrade = switch (studentScore) {
            case 5, 6, 7 -> "Добре";
            case 8, 9, 10 -> "Відмінно";
            default -> "Потрібно постаратися";
        };

        // Виводимо підсумкову оцінку на екран
        System.out.println(finalGrade);
    }
}