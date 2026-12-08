package ua.javarush.java.core.level11.task02;

public class Solution {
    public static void main(String[] args) {
        // Створити масив collectedGems довжиною 3
        int[] collectedGems = new int[] {10, 20, 30};

        // Спробувати вивести елемент за індексом 5.
        // У масиві всього 3 елементи (індекси 0..2), тому нижче виникне виняток
        // ArrayIndexOutOfBoundsException.
        System.out.println(collectedGems[5]);
    }
}