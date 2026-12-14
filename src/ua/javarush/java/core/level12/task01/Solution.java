package ua.javarush.java.core.level12.task01;

import java.util.ArrayList;

public class Solution {
    public static void main(String[] args) {
        // Створюємо динамічний список для зберігання числових ідентифікаторів артефактів
        ArrayList<Integer> list = new ArrayList<>();

        // Додаємо ідентифікатор 42 до списку
        list.add(42);

        // Отримуємо перший елемент списку за індексом 0
        var item = list.get(0);

        // Виводимо значення першого елемента на екран
        System.out.println(item);
    }
}