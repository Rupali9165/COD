package Task1;

import java.util.Scanner;
import java.util.Random;

public class NumberGuessFeedback {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int generatedNumber = random.nextInt(100) + 1; // Number between 1 and 100

        System.out.print("Enter your guess (1-100): ");
        int userGuess = scanner.nextInt();

        if (userGuess == generatedNumber) {
            System.out.println("Correct! You guessed the number.");
        } else if (userGuess < generatedNumber) {
            System.out.println("Too low. Try a higher number.");
        } else {
            System.out.println("Too high. Try a lower number.");
        }

        scanner.close();
    }
}
