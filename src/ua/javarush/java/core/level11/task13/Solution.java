package ua.javarush.java.core.level11.task13;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Solution {

    // Метод оголошує викидання винятку: обробка помилки покладається на код, що викликає
    public static void accessSecretDocument(String documentPath) throws FileNotFoundException {
        // Пробуємо відкрити файл за вказаним шляхом.
        FileReader fileReader = new FileReader(documentPath);
        // Якщо файл не знайдено, конструктор FileReader викине FileNotFoundException.
    }



    // Невелика демонстрація використання
    public static void main(String[] args) throws FileNotFoundException {

    }
}