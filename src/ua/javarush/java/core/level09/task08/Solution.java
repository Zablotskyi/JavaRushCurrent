package ua.javarush.java.core.level09.task08;

import java.util.Locale;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні
        String studentName = "Анна"; // Ім'я студента
        int correctAnswers = 45; // Кількість правильних відповідей
        int totalQuestions = 50; // Загальна кількість запитань

        // Обчислюємо відсоток правильних відповідей
        double percent = (double) correctAnswers / totalQuestions * 100;

        // Форматуємо рядок із використанням Locale.GERMANY
        String result = String.format(Locale.GERMANY, "Анна: %.1f%% правильних відповідей", percent);

        // Виводимо результат на екран
        System.out.println(result);
    }
}