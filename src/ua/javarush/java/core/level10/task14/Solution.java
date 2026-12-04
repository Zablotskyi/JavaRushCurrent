package ua.javarush.java.core.level10.task14;

// Перелічення з чотирма порами року
enum Season {WINTER, SPRING, SUMMER, AUTUMN}

public class Solution {
    public static void main(String[] args) {
        // Створюємо змінну типу Season і присвоюємо їй значення SUMMER
        Season season = Season.SUMMER;

        // Для кожної пори року виводимо своє життєрадісне повідомлення
        switch (season) {
            case WINTER -> {
                System.out.println("Пора кататися на лижах!");
            }
            case SPRING -> {
                System.out.println("Все розквітає");
            }
            case SUMMER -> {
                System.out.println("Літо — час відпусток!");
            }
            case AUTUMN -> {
                System.out.println("Пожовкле листя осипається");
            }
        }
    }
}