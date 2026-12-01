
package ua.javarush.java.core.level09.task12;

import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        // Створюємо об’єкт Scanner для введення даних з клавіатури
        Scanner console = new Scanner(System.in);

        // Просимо користувача ввести назву продукту
        System.out.println("Введіть назву продукту:");
        String productName = console.nextLine();

        // Перевіряємо, чи починається назва з літери 'E'
        String firstThree = "";
        if (productName.startsWith("E")) {
            // Витягуємо перші три символи рядка
            firstThree = productName.substring(0, 3);

            // Виводимо абревіатуру на екран
            System.out.println(firstThree);
        } else {
            // Виводимо повідомлення, якщо перша літера не 'E'
            System.out.println("Перша літера не E");
        }
    }
}