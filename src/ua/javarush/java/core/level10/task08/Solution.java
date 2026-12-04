package ua.javarush.java.core.level10.task08;

public class Solution {
    public static void main(String[] args) {
        // Оголосити константу з модифікатором final і надати їй значення 100
        final int MAX_PLAYERS_ON_SERVER = 100;

        // Спробувати змінити значення константи
        /*MAX_PLAYERS_ON_SERVER = 200;*/

        // Вивести значення константи на екран
        System.out.println(MAX_PLAYERS_ON_SERVER);
    }
}