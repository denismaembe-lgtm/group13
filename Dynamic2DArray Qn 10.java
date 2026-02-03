import java.util.Scanner;

public class Dynamic2DArray {
    public static void main(String[] args) {
        scanner input = new scanner(system.in);
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = input.nextInt();
        int[][] matrix = new int[rows][cols];
        // nested for loops to input values
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter element at (" + i + "," + j + "): ");
                matrix[i][j] = input.nextInt();
            }

        }
        // enhanced for loop to display matrix
        System.out.println("Matrix");
        for (int[] row : matrix) {
            for (int value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
    }
}