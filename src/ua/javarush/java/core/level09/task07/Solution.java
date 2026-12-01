package ua.javarush.java.core.level09.task07;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні із заданими значеннями
        String itemName = "Яблука"; // Назва товару
        int itemCount = 7; // Кількість товару
        double itemWeight = 1.234; // Вага товару

        // Форматуємо рядок звіту за допомогою String.format
        String row = String.format("%-10s | %4s | %5.2f", itemName, itemCount, itemWeight);

        // Виводимо форматований рядок на консоль
        System.out.println(row);
    }
}