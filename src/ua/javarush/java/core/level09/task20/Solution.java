package ua.javarush.java.core.level09.task20;

public class Solution {
    public static void main(String[] args) {
        // Ініціалізація стартової фрази в StringBuilder
        StringBuilder stringBuilder = new StringBuilder("Я люблю Java!");

        // Видалення слова "люблю" із збереженням пробілів
        stringBuilder.delete(2, 8);

        // Заміна слова "Java" на "програмування"
        stringBuilder.replace(2, 6, "програмування");

        // Виведення оновленої фрази на екран
        System.out.println(stringBuilder);
    }
}