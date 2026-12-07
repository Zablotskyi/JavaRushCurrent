package ua.javarush.java.core.level10.task16;

// Перелічення космічних тіл із фіксованими значеннями
enum CelestialBody {EARTH, MARS, JUPITER}

public class Solution {
    public static void main(String[] args) {
        // 1) Створюємо змінну типу CelestialBody і присвоюємо їй MARS
        CelestialBody planet = CelestialBody.MARS;

        // 2) Виводимо офіційне ім’я поточної планети через спеціальний метод name()
        System.out.println(planet.name());

        // 3) Отримуємо "порядковий номер" поточної планети методом ordinal() і виводимо його
        int initialNumber = planet.ordinal();
        System.out.println(initialNumber);

        // 4) Перетворюємо рядок "JUPITER" на значення перелічення через valueOf()
        String incoming = "JUPITER";
        planet = CelestialBody.valueOf(incoming);

        // Виводимо нове значення enum для підтвердження перемикання
        System.out.println(planet);
    }
}