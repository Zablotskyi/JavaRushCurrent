package ua.javarush.java.core.level11.task05;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні за умовою


        try {
            // Намагаємося виконати ділення, яке спричинить ArithmeticException (ділення на нуль)


            // Цей вивід тут для наочності (не буде виконаний при stepsPerUnit = 0)


        } catch (ArithmeticException e) {
            // Дружнє повідомлення для оператора під час ділення на нуль


        }
    }
}