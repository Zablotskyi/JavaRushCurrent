package ua.javarush.java.core.level11.task08;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні primaryValue і secondaryValue
        int primaryValue = 10;
        int secondaryValue = 0;

        try {
            // Намагаємося виконати ділення primaryValue на secondaryValue
            var result = primaryValue / secondaryValue;
            System.out.println(result);

        } catch (ArithmeticException e) {
            // Обробляємо виняток ділення на нуль
            System.out.println("Помилка ділення. Продовжуємо роботу системи.");

        }

        // Виводимо фінальне повідомлення, що підтверджує завершення програми
        System.out.println("Місія завершена. Програма завершена.");
    }
}