package ua.javarush.java.core.level11.task09;

public class Solution {
    public static void main(String[] args) {

        // Виконуємо ділення 10 на 2 і виводимо результат
        try {
            var cleaningTime = 10 / 2;
            System.out.println(cleaningTime);
        } finally {
            // Повідомлення про завершення роботи робота, яке буде виведено завжди
            System.out.println("Робот завершив свою роботу. Виконання завершено.");
        }
    }
}