package ua.javarush.java.core.level11.task20;

public class Solution {
    public static void main(String[] args) {
        // Початкова точка програми
        processInitialRequest();
    }
    public static void processInitialRequest() {
        handleIntermediateStep();
    }

    public static void handleIntermediateStep() {
        executeFinalAction();
    }

    public static void executeFinalAction() {
        int[] temporaryData = new int[2];
        System.out.println(temporaryData[10]);
    }
}