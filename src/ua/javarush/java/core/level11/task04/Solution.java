package ua.javarush.java.core.level11.task04;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо рядкову змінну й явно присвоюємо їй значення null
        String secretAgentName = null;

        // Намагаємося отримати довжину рядка й вивести її на екран.
        // Тут станеться NullPointerException, оскільки метод викликається у null.
        System.out.println(secretAgentName.length());
    }
}