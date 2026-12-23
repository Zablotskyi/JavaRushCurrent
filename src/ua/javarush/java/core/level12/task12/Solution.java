package ua.javarush.java.core.level12.task12;

import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws Exception {
        // Визначаємо шляхи до файлів у поточній робочій папці
        Path fileName = Path.of("letters.bin");
        Path newFileName = Path.of("letters_copy.bin");

        // Зчитуємо всі байти початкового файлу за допомогою Files.readAllBytes
        byte[] array = Files.readAllBytes(fileName);

        // Записуємо байти в новий файл за допомогою Files.write
        // Це створить файл, якщо його немає, і перезапише, якщо він уже існує
        Files.write(newFileName, array);
    }
}