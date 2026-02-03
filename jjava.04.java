
}
  public static int playGuessingGame() {
        Random rand = new Random();
        int randomNumber = rand.nextInt(10) + 1; // Generates a number between 1 and 10
        Scanner scanner = new Scanner(System.in);
        int attempts = 0;
        int guess;
        
        System.out.println("\n--- Number Guessing Game (1-10) ---");
        System.out.println("Guess the number!");

        do {
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;
            if (guess < randomNumber) {
                System.out.println("Too low. Try again.");
            } else if (guess > randomNumber) {
                System.out.println("Too high. Try again.");
            }
        } while (guess != randomNumber);

        // Note: Closing the scanner here would close System.in for main(), so we leave it open.
        return attempts;
    }
