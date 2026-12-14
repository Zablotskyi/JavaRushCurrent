package ua.javarush.java.core.level12.task03;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void main(String[] args) {
        // Створюємо динамічний список для зберігання імен гостей
        ArrayList<String> nameList = new ArrayList<>();

        // Додаємо імена до списку
        nameList.add("Анна");
        nameList.add("Іван");
        nameList.add("Петро");
        nameList.add("Марія");

        // Перевіряємо, чи міститься ім’я "Петро" у списку
        boolean containsPetro = nameList.contains("Петро");
        System.out.println(containsPetro);

        // Перевіряємо, чи міститься ім’я "Сергій" у списку
        boolean containsSergii = nameList.contains("Сергій");
        System.out.println(containsSergii);
    }
}