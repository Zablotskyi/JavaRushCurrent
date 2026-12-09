package ua.javarush.java.core.level11.task16;

public class Solution {

    // Метод для перетворення рядка на число з прокиданням винятку NumberFormatException
    public static int convertToGoldAmount(String playerInput) throws NumberFormatException {
        // Використовуємо Integer.parseInt для перетворення рядка на число
        return Integer.parseInt(playerInput);
    }

    public static void main(String[] args) {
        // Намагаємося перетворити некоректний рядок на число
        try {
            convertToGoldAmount("десять золота");

        }

        // Обробляємо виняток і виводимо повідомлення про помилку
        catch (NumberFormatException e) {
            System.out.println("Гравець ввів некоректне значення. Помилка перетворення числа.");
        }
    }
}