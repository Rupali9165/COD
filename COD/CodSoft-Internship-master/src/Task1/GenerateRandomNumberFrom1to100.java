package Task1;

import java.util.Scanner;
import java.util.Random;

public class GenerateRandomNumberFrom1to100 {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            // Ask user for range
            System.out.print("Enter minimum value: ");
            int min = scanner.nextInt();

            System.out.print("Enter maximum value: ");
            int max = scanner.nextInt();

            // Check if the range is valid
            if (min > max) {
                System.out.println("Invalid range! Minimum should be less than or equal to maximum.");
            } else {
                Random random = new Random();
                int randomNumber = random.nextInt(max - min + 1) + min;

                System.out.println("Random number between " + min + " and " + max + ": " + randomNumber);
            }

            scanner.close();
//            Q.1:-Generate a random number within a specified range, such as 1 to 100.

        }
    }
