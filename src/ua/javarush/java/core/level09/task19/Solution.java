package ua.javarush.java.core.level09.task19;

public class Solution {
    public static void main(String[] args) {
        // Створюємо StringBuilder з початковим рядком
        StringBuilder stringBuilder = new StringBuilder("abcdef");
        
        // Розгортаємо рядок за допомогою стандартного методу reverse()
        stringBuilder.reverse();

        // Виводимо результат на екран: має вийти "fedcba"
        System.out.println(stringBuilder);
    }
}