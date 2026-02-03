import java.util.Scanner;
import java.util.Random;

public class LabActivityMethods {
    // Task 3 Method
    public static void printTable(int number) {
        System.out.println("--- Multiplication Table for " + number + " ---");
        for (int i = 1; i <= 12; i++) {
            System.out.printf("%d * %d = %d%n", number, i, number * i);
        }
    }
}