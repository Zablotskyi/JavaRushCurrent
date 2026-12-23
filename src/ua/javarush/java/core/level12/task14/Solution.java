package ua.javarush.java.core.level12.task14;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws IOException {
        // Створюємо об’єкт URL для зазначення адреси зображення
        URL url = new URL("https://httpbin.org/image/jpeg");

        // Відкриваємо InputStream із URL (відкриття з’єднання та отримання даних)
        InputStream in = new URL("https://httpbin.org/image/jpeg").openStream();

        // Створюємо OutputStream для запису даних у файл image02.jpg
        in.transferTo(Files.newOutputStream(Path.of("image02.jpg")));

        // Метод transferTo безпосередньо передасть усі байти з input у output

    }
}