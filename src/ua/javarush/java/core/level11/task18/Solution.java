package ua.javarush.java.core.level11.task18;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо масив playerInventory розміром 3 елементи
        int[] playerInventory = new int[] {1, 2, 3};

        // Намагаємося вивести елемент масиву з індексом 5
        // Це спричинить виняток ArrayIndexOutOfBoundsException
        System.out.println(playerInventory[5]);
    }
}