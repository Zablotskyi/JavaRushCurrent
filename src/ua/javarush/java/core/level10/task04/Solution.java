package ua.javarush.java.core.level10.task04;

public class Solution {
    public static void main(String[] args) {
        // Рядкове значення, що надійшло від датчика
        String sensorReadingText = "NaN";

        // Перетворюємо рядок на число типу double за допомогою класу Double
        Double parsedSensorData = Double.parseDouble(sensorReadingText);

        // Перевіряємо, чи є отримане значення «не числом» (NaN)
        boolean isNaN = Double.isNaN(parsedSensorData);

        // Виводимо результат перевірки (true/false)
        System.out.println(isNaN);
    }
}