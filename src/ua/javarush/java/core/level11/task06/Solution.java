package ua.javarush.java.core.level11.task06;

public class Solution {
    public static void main(String[] args) {
        // Рюкзак героя на 3 слоти: зберігаємо ID предметів
        int[] heroInventory = new int[] {101, 102, 103};

        try {
            // Помилковий доступ до 10-го індексу (поза межами масиву з 3 елементів)
            System.out.println(heroInventory[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
            // Повідомлення для гравця про вихід індексу за межі масиву
            System.out.println("Помилка! Такого слота в рюкзаку не існує. Індекс поза межами масиву.");

        }
    }
}