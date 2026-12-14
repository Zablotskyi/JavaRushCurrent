package ua.javarush.java.core.level12.task02;

import java.util.ArrayList;

public class Solution {
    public static void main(String[] args) {
        // Створюємо динамічний список рядків (назви фруктів)
        ArrayList<String> vegetablesList = new ArrayList<>();

        // Додаємо початкові фрукти у заданому порядку
        vegetablesList.add("Яблуко");
        vegetablesList.add("Банан");
        vegetablesList.add("Апельсин");

        // Замінюємо другий елемент ("Банан") на "Груша"
        vegetablesList.set(1, "Груша");

        // Вилучаємо перший елемент ("Яблуко")
        vegetablesList.remove(0);

        // Виводимо решту фруктів, кожен з нового рядка
        for (String item : vegetablesList) {
            System.out.println(item);
        }
    }
}