package ua.javarush.java.core.level11.task17;

public class Solution {
    public static void main(String[] args) {
        // Навмисно виконай ділення 10 на 0, щоб спричинити ArithmeticException
        var result = 10 / 0;

        // Цей код не буде виконано, оскільки програма завершиться з помилкою
        System.out.println("Цей код не буде виконано");
    }
}