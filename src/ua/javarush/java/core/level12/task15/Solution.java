package ua.javarush.java.core.level12.task15;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Files;
import java.nio.file.Path;

public class Solution {
    public static void main(String[] args) throws Exception {
        // Адреса зображення
        String url = "https://httpbin.org/image/webp";

        // Створюємо клієнт HTTP (стандартна конфігурація)
        HttpClient client = HttpClient.newHttpClient();

        // Готуємо GET-запит до потрібного URL
        URI uri = URI.create(url);
        HttpRequest request = HttpRequest.newBuilder(uri).build();

        // Надсилаємо запит і отримуємо відповідь як масив байтів (тіло — бінарні дані зображення)
        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

        int status = response.statusCode(); // Перевіряємо HTTP-статус
        if (status == 200) {
            // Зберігаємо файл лише у разі успішної відповіді 200
            Path target = Path.of("image03.webp");
            Files.write(target, response.body()); // Записуємо байти на диск
        } else {
            // Якщо сервер повернув неуспішний код — виводимо повідомлення про помилку
            System.out.println("Помилка завантаження: код відповіді " + status);
        }
    }
}