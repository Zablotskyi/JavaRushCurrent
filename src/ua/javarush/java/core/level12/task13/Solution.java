package ua.javarush.java.core.level12.task13;

import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        // URL зображення, яке потрібно завантажити
        String imageUrl = "https://httpbin.org/image/png";
        // Ім’я файла, у який буде збережено зображення
        String fileName = "image01.png";

        URL url = new URL(imageUrl);
        Files.copy(url.openStream(), Path.of(fileName));

    }
}