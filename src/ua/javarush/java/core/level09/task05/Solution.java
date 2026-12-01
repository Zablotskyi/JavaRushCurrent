package ua.javarush.java.core.level09.task05;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо дві змінні й присвоюємо їм довільні значення
        String userName = "Анна";
        int userAge = 25;

        // Формуємо підсумковий рядок через String.format
        // %s — підстановка рядка, %d — підстановка цілого числа
        String result = String.format("Ім'я: %s, вік: %d років.", userName, userAge);

        // Виводимо результат на екран
        System.out.println(result);
    }
}