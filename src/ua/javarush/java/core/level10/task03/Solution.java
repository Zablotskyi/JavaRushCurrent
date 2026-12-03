package ua.javarush.java.core.level10.task03;

public class Solution {
    public static void main(String[] args) {
        // Початкова ціна товару (примітивний тип double)
        double productPrice = 3.14;

        // Автоматичне загортання (autoboxing) в об’єкт типу-обгортки Double
        Double wrappedPrice = productPrice;

        // Автоматичне розгортання (unboxing) назад у примітивний тип double
        double finalCalculatedPrice = wrappedPrice;

        // Виведення фінального «розгорнутого» значення на екран
        System.out.println(finalCalculatedPrice);
    }
}