package ua.javarush.java.core.level12.task04;

import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        // Створюємо Scanner для читання рядків із консолі
        Scanner scanner = new Scanner(System.in);

        // Динамічний список для зберігання завдань
        ArrayList<String> taskList = new ArrayList<>();

        // Зчитуємо рядки доти, доки не введено порожній рядок
        String line = new String();
        while (true) {
            // читаємо чергове завдання
            line = scanner.nextLine();
            // порожній рядок — сигнал завершення введення
            if (line.equals("")) {
                break;
            }
            // додаємо завдання до списку
            taskList.add(line);
        }
        // Виводимо завдання у зворотному порядку: від останнього до першого
        for (int i = taskList.size() - 1; i >= 0; i--) {
            System.out.println(taskList.get(i));
        }
    }
}