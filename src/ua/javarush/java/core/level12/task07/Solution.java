package ua.javarush.java.core.level12.task07;

import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        // Створюємо словник: ключ — Integer (ID користувача), значення — String (ім’я)
        HashMap<Integer, String> userRegistry = new HashMap<>();

        // Додаємо двох користувачів
        userRegistry.put(1, "Іван");
        userRegistry.put(2, "Марія");

        // Видаляємо користувача з ключем 1
        userRegistry.remove(1);

        // Намагаємося отримати значення за ключем 1 після видалення
        String name = userRegistry.get(1);

        // Очікується виведення null (користувача "Іван" видалено)
        System.out.println(name);
    }
}