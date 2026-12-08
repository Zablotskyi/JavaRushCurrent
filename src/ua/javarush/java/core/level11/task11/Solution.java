package ua.javarush.java.core.level11.task11;

public class Solution {
    public static void main(String[] args) {
        // Навмисно спричини арифметичну помилку, поділивши 5 на 0
        try {
            var result = 5 / 0;
        }
        // Блок finally має виконуватися в будь-якому разі, навіть якщо стався виняток
        finally {
            System.out.println("Датчик повідомляє: Роботу finally завершено. Навіть у разі аварії.");
        }
    }
}