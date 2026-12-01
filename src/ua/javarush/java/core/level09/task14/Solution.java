package ua.javarush.java.core.level09.task14;

public class Solution {
    public static void main(String[] args) {
        // Початкова назва файла
        String filename = "document.pdf";

        // Перевіряємо, чи починається рядок з "doc"
        boolean start = filename.startsWith("doc");

        // Перевіряємо, чи закінчується рядок на ".pdf"
        boolean end = filename.endsWith(".pdf");

        // Виводимо результати через пробіл: спочатку startsWith, потім endsWith
        System.out.println(start + " " + end);
    }
}