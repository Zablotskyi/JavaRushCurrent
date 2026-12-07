package ua.javarush.java.core.level10.task15;

// Перелічення днів тижня: кожне значення — окремий день.
enum DayOfWeek {MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY}

public class Solution {
    public static void main(String[] args) {
        // Використовуємо цикл for-each для перебору усіх значень перелічення DayOfWeek
        for (DayOfWeek day : DayOfWeek.values()) {
            System.out.println(day);
        }
    }
}