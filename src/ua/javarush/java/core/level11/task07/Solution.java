package ua.javarush.java.core.level11.task07;

public class Solution {
    public static void main(String[] args) {
        try {
            // Пробуємо поділити 50 на 0 — це спричинить ArithmeticException
            int averageScore = 50 / 0;

        } catch (ArithmeticException e) {
            // Виводимо текстовий опис помилки, згенерований JVM
            System.out.println(e.getMessage());

        }
    }
}