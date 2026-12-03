package ua.javarush.java.core.level10.task01;

public class Solution {
    public static void main(String[] args) {
        // Рядкове представлення балів гравця (наприклад, зчитано з файлу)
        String playerScoreText = "500";

        // Перетворимо рядок на int, використовуючи клас-обгортку Integer
        int actualPlayerScore = Integer.parseInt(playerScoreText);

        // Виводимо результат, щоб перевірити успішність перетворення
        System.out.println(actualPlayerScore);
    }
}