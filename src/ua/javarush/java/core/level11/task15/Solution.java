package ua.javarush.java.core.level11.task15;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Solution {

    public static void extractFirstLineFromData(String dataFile) throws FileNotFoundException, IOException {
        // Створюємо FileReader для читання файлу
        FileReader fileReader = new FileReader(dataFile);
        
        // Обгортаємо FileReader у BufferedReader для построкового читання
        BufferedReader bufferedReader = new BufferedReader(fileReader);
        
        // Читаємо перший рядок з файлу
        String line = bufferedReader.readLine();
        
        // Закриваємо BufferedReader (він автоматично закриє і FileReader)
        bufferedReader.close();
        
        // Виводимо перший рядок на екран (опційно, якщо потрібно)
        System.out.println(line);
    }

    public static void main(String[] args) {
        
    }
}