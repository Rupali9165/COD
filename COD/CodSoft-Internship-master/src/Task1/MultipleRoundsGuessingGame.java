package Task1;

import java.util.Scanner;
import java.util.Random;

public class MultipleRoundsGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        final int maxAttempts = 5;
        boolean playAgain;

        System.out.println("=== Welcome to the Number Guessing Game ===");

        do {
            int generatedNumber = random.nextInt(100) + 1; // Number between 1 and 100
            int attemptCount = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI'm thinking of a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attemptCount < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attemptCount++;

                if (userGuess == generatedNumber) {
                    System.out.println("Correct! You guessed the number in " + attemptCount + " attempt(s).");
                    guessedCorrectly = true;
                    break;
                } else if (userGuess < generatedNumber) {
                    System.out.println("Too low.");
                } else {
                    System.out.println("Too high.");
                }

                System.out.println("Attempts remaining: " + (maxAttempts - attemptCount));
            }

            if (!guessedCorrectly) {
                System.out.println("Out of attempts! The correct number was: " + generatedNumber);
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            scanner.nextLine(); // Clear the newline
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");

        } while (playAgain);

        System.out.println("Thanks for playing! Goodbye.");
        scanner.close();
    }
}
