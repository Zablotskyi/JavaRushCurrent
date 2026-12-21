package ua.javarush.java.core.level12.task11;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        // 1) Створюємо масив байтів з ASCII-кодами літер H, I, J
        byte[] array = {72, 73, 74};

        // 2) Записуємо масив у бінарний файл "letters.bin"

        Files.write(Path.of("letters.bin"), array);

        // 3) Читаємо вміст файлу знову у новий масив байтів
        byte[] newArray = Files.readAllBytes(Path.of("letters.bin"));

        // 4) Виводимо кожен байт як символ, розділяючи пробілами
        char symbol;
        for (byte item : newArray) {
            if (item != 74) {
                symbol = (char) item;
                System.out.print(symbol + " ");
            } else {
                symbol = (char) item;
                System.out.println(symbol);
            }
        }
    }
}