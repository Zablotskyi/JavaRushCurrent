package ua.javarush.java.core.level09.task06;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінну типу double для зберігання ціни товару
        double productPrice = 123.456;

        // Форматуємо рядок із ціною, залишаючи рівно дві цифри після коми
        String result = String.format("Ціна: %.2f євро.", productPrice);

        // Виводимо відформатований рядок на екран
        System.out.println(result);
    }
}