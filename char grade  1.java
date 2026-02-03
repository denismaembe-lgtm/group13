import java.security.KeyStore.Entry;
import java.util.Scanner;

public class GradeCheck {
    // static method to deteminer the grade check
    public static char Grade(int score) {
        if (Score >= 70 && score <= 100) {
            return 'A';

        } else if (score >= 60 && score <= 69) {
            return 'B';
        } else if (score >= 50 && score <= 59) {
            return 'C';
        } else if (score >= 40 && score <= 49) {
            return 'D';
        } else {
            // below 40
            return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner = new scanner(system.in);
        System.out.print("Enter student score");
        int score = scanner.nextlnt();
        // static method
        char grade = getGrade(score);
        // Print the returned grade
        System.out.println("Student  grade ");
    }
}
