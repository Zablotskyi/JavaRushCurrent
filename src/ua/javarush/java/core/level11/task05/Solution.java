package ua.javarush.java.core.level11.task05;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні за умовою
        var stepsPerUnit = 0;
        var totalDistance = 100;

        try {
            // Намагаємося виконати ділення, яке спричинить ArithmeticException (ділення на нуль)
            var result = totalDistance / stepsPerUnit;

            // Цей вивід тут для наочності (не буде виконаний при stepsPerUnit = 0)
            System.out.println(result);

        } catch (ArithmeticException e) {
            // Дружнє повідомлення для оператора під час ділення на нуль
            System.out.println("Робот повідомляє: Ділення на нуль неможливе! Будь ласка, перевір датчики.");

        }
    }
}