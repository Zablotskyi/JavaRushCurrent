package ua.javarush.java.core.level12.task17;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Solution {
    public static void main(String[] args) throws Exception {
        // Створюємо HTTP-клієнт (сучасний API з java.net.http)
        String url = "https://api.open-meteo.com/v1/forecast?latitude=50.45&longitude=30.52&current_weather=true";
        HttpClient client = HttpClient.newHttpClient();

        // Формуємо GET-запит до заданої адреси
        HttpRequest request = HttpRequest.newBuilder(URI.create(url)).GET().build();


        // Надсилаємо запит і отримуємо відповідь як рядок (повний JSON)
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());


        // Виводимо повну JSON-відповідь на екран
        System.out.println(response.body());
    }
}