package ua.javarush.java.core.level12.task10;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        // Задаємо шлях до файлу "note.txt" за допомогою класу Path
        Path fileName = Path.of("note.txt");

        // Зчитуємо весь текст файлу цілком зручним методом Files.readString
        String content = Files.readString(fileName);

        // Виводимо зчитаний вміст без додавання зайвого нового рядка
        System.out.print(content);
    }
}