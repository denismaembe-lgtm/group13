public static void sayHello() {
    System.out.println("\nHello, world!");
}

public static void showYear() {
    System.out.println("\nCurrent Year: 2026"); // Using current date context
}

public static void showMenu() {
    Scanner scanner = new Scanner(System.in);
    int option;

    do {
        System.out.println("\n--- Main Menu ---");
        System.out.println("1. Say Hello");
        System.out.println("2. Show Current Year");
        System.out.println("3. Exit");
        System.out.print("Enter an option: ");
        option = scanner.nextInt();

        switch (option) {
            case 1:
                sayHello();
                break;
            case 2:
                showYear();
                break;
            case 3:
                System.out.println("Exiting program.");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    } while (option != 3);
    // Note: The caller (main) is responsible for managing the main Scanner
    // instance.
}
