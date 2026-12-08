package ua.javarush.java.core.level11.task03;

public class Solution {
    public static void main(String[] args) {
        // Оголосіть рядкову змінну playerAgeInput і присвойте їй некоректне число
        String playerAgeInput = "abc";
        
        // Спробуйте перетворити рядок на ціле число й вивести результат.
        // Під час виконання Integer.parseInt буде кинуто виняток NumberFormatException,
        // оскільки "abc" не є коректним поданням цілого числа.
        System.out.println(Integer.parseInt(playerAgeInput));
    }
}