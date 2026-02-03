import java.util.Scanner;

public class manuprogram {
    public static void main(string[] args) {
        Scanner scanner = new scanner(system.in);
        int choise;
        do {
            system.out.println("\n--- Main Mune--");
            System.out.println("1. option A");
            System.out.print("2. option B");
            System.out.print("3 Exists");
            System.out.print(" Enter your choice");
            switch (choise) {
                case 1:
                    System.out.print("you select program");
                    break;
                case 2:
                    System.out.print("you select program");
                    break;
                case 3:
                    System.out.print("Exiting program");
                    break;
                default:
                    System.out.print("Invalid choise");
            }
        } while (choise != 3);

        scanner.close();
    }
}
