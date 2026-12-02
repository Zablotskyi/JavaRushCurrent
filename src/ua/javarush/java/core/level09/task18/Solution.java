package ua.javarush.java.core.level09.task18;

public class Solution {
    public static void main(String[] args) {
        // Створюємо StringBuilder із початковою фразою
        StringBuilder stringBuilder = new StringBuilder("Привіт, світе!");

        // Знаходимо позицію коми
        int comma = stringBuilder.indexOf(",");

        // У початковому рядку після коми стоїть пробіл,
        // тому вставляємо після коми та пробілу (+2)
        int paste = comma + 2;

        // Вставляємо підрядок "Java " (з пробілом у кінці)
        stringBuilder.insert(paste, "Java ");

        // Виводимо результат
        System.out.println(stringBuilder);
    }
}