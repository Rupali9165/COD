package Task1;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int generatedNumber = random.nextInt(100) + 1; // Generates a number between 1 and 100
        int userGuess = 0;

        System.out.println("Guess the number (between 1 and 100):");

        while (userGuess != generatedNumber) {
            System.out.print("Enter your guess: ");
            userGuess = scanner.nextInt();

            if (userGuess < generatedNumber) {
                System.out.println("Too low. Try again.");
            } else if (userGuess > generatedNumber) {
                System.out.println("Too high. Try again.");
            } else {
                System.out.println("Correct! The number was " + generatedNumber + ".");
            }
        }

        scanner.close();
    }
}
