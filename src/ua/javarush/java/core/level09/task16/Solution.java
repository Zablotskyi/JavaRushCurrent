package ua.javarush.java.core.level09.task16;

public class Solution {
    public static void main(String[] args) {
        // Оголошуємо дві змінні з email-адресами
        String emailOne = "User@Example.com";
        String emailTwo = "user@example.com";

        // Порівнюємо email-адреси без урахування регістру
        boolean compareEmail = emailOne.equalsIgnoreCase(emailTwo);

        // Створюємо повідомлення про реєстрацію користувача
        String registrationMessage = "user@example.com is registered";

        // Перевіряємо, чи містить повідомлення підрядок "example"
        boolean containsString = registrationMessage.contains("example");

        // Виводимо обидва результати в одному рядку через пробіл
        System.out.println(compareEmail + " " + containsString);
    }
}