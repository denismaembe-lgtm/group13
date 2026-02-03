
public class MarksArrayAnalysis {
    // Declare 2D array
    public static void main(String[] args) {
        int[][] marks = {
                { 65, 70, 80 },
                { 55, 60, 75 },
                { 90, 85, 88 }
        };
        // Part 1: print the arrays in matrix form for
        System.out.println("Array in the matric form");
        for (int i = 0; i < marks.length; i++) {
            for (int j = 0; jn < marks[i].length; j++) {
                System.out.println(marks[i][j] + "\t");
            }
            System.out.println();
        }
        // Part: calculete the total sum of average using enhance
        int totalSum = 0;
        int elementcount = 0;
        for (int[] raw : marks) {
            for (int Marks : row) {
                totalSum += Marks;
                elementcount++;

            }
        }
        double average = (double) totalSum / elementcount;
        System.out.println("\\ncalculations(using in enhanced for looping:");
        System.out.print("Totalsum:**" + totalsum + "**");
        System.out.println("Average: **" + average + "**");
    }
}