package Task1;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGameWithScore {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        final int maxAttempts = 5;

        int roundsPlayed = 0;
        int roundsWon = 0;
        int totalAttempts = 0;
        boolean playAgain;

        System.out.println("=== Welcome to the Number Guessing Game ===");

        do {
            int generatedNumber = random.nextInt(100) + 1; // Random number between 1 and 100
            int attemptCount = 0;
            boolean guessedCorrectly = false;
            roundsPlayed++;

            System.out.println("\nI'm thinking of a number between 1 and 100.");
            System.out.println("You have " + maxAttempts + " attempts to guess it.");

            while (attemptCount < maxAttempts) {
                System.out.print("Enter your guess: ");
                int userGuess = scanner.nextInt();
                attemptCount++;
                totalAttempts++;

                if (userGuess == generatedNumber) {
                    System.out.println("Correct! You guessed the number in " + attemptCount + " attempt(s).");
                    guessedCorrectly = true;
                    roundsWon++;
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

            // Display current score
            System.out.println("\n=== Round Summary ===");
            System.out.println("Rounds played: " + roundsPlayed);
            System.out.println("Rounds won: " + roundsWon);
            System.out.println("Total attempts: " + totalAttempts);

            System.out.print("\nDo you want to play again? (yes/no): ");
            scanner.nextLine(); // Clear newline
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");

        } while (playAgain);

        System.out.println("\n=== Final Score ===");
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Rounds won: " + roundsWon);
        System.out.println("Total attempts: " + totalAttempts);
        System.out.println("Thanks for playing!");
        scanner.close();
    }
}
