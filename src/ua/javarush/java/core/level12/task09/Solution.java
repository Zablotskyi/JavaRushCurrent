package ua.javarush.java.core.level12.task09;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        // Створюємо об’єкт Path для файлу "note.txt" у поточному каталозі
        Path path = Path.of("note.txt");

        // Рядок, який потрібно записати у файл
        String line = "Сьогодні чудовий день!";

        // Записуємо рядок у файл із використанням кодування UTF-8
        Files.writeString(path, line);
    }
}