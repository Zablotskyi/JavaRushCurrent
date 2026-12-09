package ua.javarush.java.core.level11.task19;

public class Solution {

    public static void main(String[] args) {
        // Виклик методу calculateReportData з main
        calculateReportData();
    }

    public static void calculateReportData() {
        processRawNumbers();
    }

    public static void processRawNumbers() {
        var result = 100 / 0;
    }
}