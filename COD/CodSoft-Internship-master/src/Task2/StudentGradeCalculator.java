package Task2;

import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- STUDENT GRADE CALCULATOR ---");

        // Step 1: Get Input - Number of subjects
        System.out.print("Enter the number of subjects: ");
        int numberOfSubjects = scanner.nextInt();

        // Input validation: Ensure at least one subject
        if (numberOfSubjects <= 0) {
            System.out.println("Number of subjects must be greater than 0.");
            scanner.close();
            return;
        }

        int totalMarks = 0;
        int[] marks = new int[numberOfSubjects]; // Optional: to store individual subject marks if needed later

        // Step 1: Get Input - Marks for each subject
        for (int i = 0; i < numberOfSubjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + " (out of 100): ");
            int subjectMark = scanner.nextInt();

            // Input validation: Marks should be between 0 and 100
            if (subjectMark < 0 || subjectMark > 100) {
                System.out.println("Invalid marks. Marks should be between 0 and 100. Please re-enter.");
                i--; // Decrement i to re-enter marks for the current subject
                continue;
            }
            marks[i] = subjectMark;
            totalMarks += subjectMark; // Step 2: Calculate Total Marks
        }

        // Step 3: Calculate Average Percentage
        double averagePercentage = (double) totalMarks / numberOfSubjects;

        // Step 4: Grade Calculation
        char grade;
        if (averagePercentage >= 90) {
            grade = 'A';
        } else if (averagePercentage >= 80) {
            grade = 'B';
        } else if (averagePercentage >= 70) {
            grade = 'C';
        } else if (averagePercentage >= 60) {
            grade = 'D';
        } else if (averagePercentage >= 50) {
            grade = 'E';
        } else {
            grade = 'F';
        }

        // Step 5: Display Results
        System.out.println("\n--- RESULTS ---");
        System.out.println("Total Marks: " + totalMarks + " / " + (numberOfSubjects * 100));
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage); // Format to 2 decimal places
        System.out.println("Grade: " + grade);

        scanner.close(); // Close the scanner to prevent resource leaks
    }
}