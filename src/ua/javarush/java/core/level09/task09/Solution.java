package ua.javarush.java.core.level09.task09;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо рядок із секретним словом
        String secret = "Java";

        // Витягуємо символ з індексом 1 (другий символ, оскільки індексація з нуля) методом charAt()
        char symbol = secret.charAt(1);

        // Виводимо витягнутий символ на екран
        System.out.println(symbol);
    }
}