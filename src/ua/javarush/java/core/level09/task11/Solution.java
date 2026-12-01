package ua.javarush.java.core.level09.task11;

public class Solution {
    public static void main(String[] args) {
        // Початковий рядок
        String word = "programming";

        // Витягнення підрядка "gram" за допомогою методу substring()
        String result = word.substring(3, 7);

        // Виведення підрядка на екран
        System.out.println(result);
    }
}