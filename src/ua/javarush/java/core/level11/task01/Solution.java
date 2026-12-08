package ua.javarush.java.core.level11.task01;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо змінні згідно з умовою
        int totalEnergy = 100;
        int divisor = 0;

        // Спроба виконати ділення на нуль.
        // У момент обчислення цього рядка станеться ArithmeticException: / by zero
        int resul = totalEnergy / divisor;

        // Спроба вивести результат ділення (до цього рядка виконання не дійде через виняток вище)
        System.out.println(resul);
    }
}