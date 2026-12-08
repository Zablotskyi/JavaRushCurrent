package ua.javarush.java.core.level11.task14;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Solution {

    // Метод для аналізу системного лог-файла
    public static void analyzeSystemLog(String logFileName) throws IOException {
        // Спроба створити BufferedReader для читання файлу
        BufferedReader reader = new BufferedReader(new FileReader(logFileName));
        // Закриття ресурсу (try-with-resources не використовується, оскільки метод лише прокидує виняток)
        reader.close();
    }

    public static void main(String[] args) {

        // Виклик методу analyzeSystemLog з неіснуючим файлом
        try {
            analyzeSystemLog("non_existent_log.txt");
        }
        // Обробка винятку та виведення дружнього повідомлення
        catch (IOException e) {
            System.out.println("Сталася помилка під час спроби прочитати файл системних логів. Помилка читання файлу.");
        }



    }
}