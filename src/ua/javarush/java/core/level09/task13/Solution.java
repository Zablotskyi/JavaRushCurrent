package ua.javarush.java.core.level09.task13;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо два рядки в різному регістрі
        String s1 = "Hello";
        String s2 = "HELLO";

        // Порівнюємо рядки без урахування регістру за допомогою equalsIgnoreCase()
        boolean result = s1.equalsIgnoreCase(s2);

        // Виводимо результат порівняння (true або false)
        System.out.println(result);
    }
}