package ua.javarush.java.core.level10.task13;

// Перелічення станів світлофора.
// Містить рівно три значення: RED, YELLOW і GREEN.
enum TrafficSignalState {RED, YELLOW, GREEN}


public class Solution {
    public static void main(String[] args) {
        // Створюємо змінну типу TrafficSignalState і задаємо початкове значення RED
        TrafficSignalState trafficSignal = TrafficSignalState.RED;

        // Виводимо поточний стан світлофора на екран
        System.out.println(trafficSignal);
    }
}