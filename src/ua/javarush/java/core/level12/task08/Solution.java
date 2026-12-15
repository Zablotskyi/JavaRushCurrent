package ua.javarush.java.core.level12.task08;

import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        // Початковий текст для аналізу
        String textContent = "java core java map";

        // Створюємо HashMap для зберігання статистики слів
        HashMap<String, Integer> words = new HashMap<>();

        // Розбиваємо текст на слова, використовуючи пробіл як роздільник
        // Отримуємо значення зі словника
        for (String pair : textContent.split(" ")) {
            // Підраховуємо кількість входжень кожного слова
            Integer old = words.get(pair);
            // Якщо слово вже є в HashMap, збільшуємо його лічильник
            words.put(pair, (old == null) ? 1 : old + 1);
        }
        // Виводимо результати підрахунку на екран
        for (var entry : words.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}