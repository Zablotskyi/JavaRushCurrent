package ua.javarush.java.core.level12.task06;

import java.util.HashMap;

public class Solution {
    public static void main(String[] args) {
        // Створюємо асоціативний масив: ключ — ім’я студента, значення — його оцінка
        HashMap<String, Integer> studentGrades = new HashMap<>();

        // Додаємо запис: "Анна" -> 5
        studentGrades.put("Анна", 5);

        // Перевіряємо, чи є в словнику оцінка для "Анни"
        boolean isContains = studentGrades.containsKey("Анна");
        // Отримуємо оцінку та виводимо повідомлення
        if (isContains) {
            System.out.println("Оцінка Анни: " + studentGrades.get("Анна"));
        }
    }
}