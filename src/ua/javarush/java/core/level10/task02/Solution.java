package ua.javarush.java.core.level10.task02;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінну типу char і присвоюємо їй символ '7'
        char ch = '7';

        // Використовуємо клас-обгортку Character для перевірки, чи є символ цифрою
        boolean isNumber = Character.isDigit(ch);

        // Виведення результату перевірки на екран
        System.out.println(isNumber);
    }
}