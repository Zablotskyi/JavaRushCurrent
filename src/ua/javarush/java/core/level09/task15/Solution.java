package ua.javarush.java.core.level09.task15;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо дві рядкові змінні з початковими значеннями
        String first = "apple";
        String second = "banana";

        // Порівнюємо рядки лексикографічно:
        int one = first.compareTo(second);
        System.out.println(one);

        // Міняємо значення змінних місцями
        String temp = first;
        first = second;
        second = temp;

        // Повторюємо порівняння після обміну
        int two = first.compareTo(second);
        System.out.println(two);
    }
}