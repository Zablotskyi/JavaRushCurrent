package ua.javarush.java.core.level12.task05;

import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        // Створюємо асоціативний масив (HashMap) для зберігання перекладів слів
        HashMap<String, String> travelPhrasebook = new HashMap<>();

        // Додаємо до словника переклад: ключ "дім", значення "house"
        travelPhrasebook.put("дім", "house");

        // Отримуємо переклад слова "дім" зі словника
        String translate = travelPhrasebook.get("дім");

        // Виводимо переклад на екран
        System.out.println(translate);
    }
}