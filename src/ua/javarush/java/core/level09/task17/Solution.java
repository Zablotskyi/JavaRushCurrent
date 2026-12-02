package ua.javarush.java.core.level09.task17;

public class Solution {
    public static void main(String[] args) {
        // Створюємо StringBuilder з початковим вмістом "Java"
        StringBuilder stringBuilder = new StringBuilder("Java");

        // Додаємо до рядка потрібну фразу за допомогою методу append()
        stringBuilder.append(" - це круто!");

        // Виводимо підсумковий рядок на екран
        System.out.println(stringBuilder);
    }
}