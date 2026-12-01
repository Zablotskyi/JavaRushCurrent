package ua.javarush.java.core.level09.task10;

public class Solution {
    public static void main(String[] args) {
        // Початковий рядок
        String phrase = "I love programming in Java";

        // Використовуємо метод indexOf() для пошуку позиції слова "Java"
        int position = phrase.indexOf("Java");

        // Виводимо результат на екран
        System.out.println(position);
    }
}