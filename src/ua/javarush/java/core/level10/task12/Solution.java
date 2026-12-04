package ua.javarush.java.core.level10.task12;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        // Просимо ввести два цілих числа
        System.out.println("Введіть перше ціле число:");
        int a = console.nextInt();

        System.out.println("Введіть друге ціле число:");
        int b = console.nextInt();

        // Просимо ввести символ операції
        System.out.println("Введіть операцію (+, -, *, /):");
        char op = console.next().charAt(0); // Беремо перший символ введеного рядка

        int result = 0; // Тут зберігатимемо результат обчислення

        // Класичний switch за символом операції
        switch (op) {
            case '+':
                result = a + b;
                break;
            case '-':
                result = a - b;
                break;
            case '*':
                result = a * b;
                break;
            case '/':
                result = a / b;
                break;
            default:
                System.out.println("Невідома операція");
        }
        
        // Виводимо результат обчислення
        System.out.println(result);
    }
}