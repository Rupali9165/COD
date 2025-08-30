package Task1;

import java.util.Scanner;
import java.util.Random;

public class LimitedAttemptsGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int generatedNumber = random.nextInt(100) + 1; // Random number between 1 and 100
        int maxAttempts = 5;
        int attemptCount = 0;
        boolean guessedCorrectly = false;

        System.out.println("Guess the number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " attempts.");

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

        scanner.close();
    }
}
