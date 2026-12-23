package ua.javarush.java.core.level12.task16;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws Exception {
        // Створюємо HttpClient зі стандартної бібліотеки Java
        HttpClient client = HttpClient.newHttpClient();

        // Готуємо GET-запит на вказаний URL
        URI uri = URI.create("https://httpbin.org/image/png");
        HttpRequest request = HttpRequest.newBuilder(uri).build();

        // Надсилаємо запит і одразу отримуємо тіло як масив байтів
        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());


        // Витягуємо тип вмісту із заголовка Content-Type
        String type = response.headers().firstValue("Content-Type").orElse("невідомо");

        // Визначаємо розмір файлу за довжиною масиву байтів відповіді
        int length = response.body().length;

        // Спочатку виводимо інформацію про тип і розмір
        System.out.println("Тип: " + type + ", Розмір: " + length + " байт");

        // Лише після виведення зберігаємо зображення на диск
        InputStream in = new URI("https://httpbin.org/image/png").toURL().openStream();
        BufferedImage img = ImageIO.read(in);
    }
}