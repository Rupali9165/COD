package Task5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SMSApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();
        int choice;

        System.out.println("Welcome to the Student Management System!");

        do {
            displayMenu();
            try {
                choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline left-over

                switch (choice) {
                    case 1:
                        addStudent(scanner, sms);
                        break;
                    case 2:
                        removeStudent(scanner, sms);
                        break;
                    case 3:
                        searchStudent(scanner, sms);
                        break;
                    case 4:
                        editStudent(scanner, sms);
                        break;
                    case 5:
                        sms.displayAllStudents();
                        break;
                    case 6:
                        sms.saveStudentsToFile();
                        break;
                    case 7:
                        // Load is done at initialization, but adding an option for explicit reload
                        sms = new StudentManagementSystem(); // Re-initialize to reload
                        System.out.println("Student data reloaded.");
                        break;
                    case 8:
                        System.out.println("Exiting Student Management System. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 8.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number for your choice.");
                scanner.nextLine(); // Consume the invalid input
                choice = 0; // Set choice to an invalid value to continue loop
            }
            System.out.println(); // Add a newline for better readability
        } while (choice != 8);

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("--- Student Management Menu ---");
        System.out.println("1. Add New Student");
        System.out.println("2. Remove Student");
        System.out.println("3. Search Student");
        System.out.println("4. Edit Student Information");
        System.out.println("5. Display All Students");
        System.out.println("6. Save Student Data");
        System.out.println("7. Reload Student Data (from file)");
        System.out.println("8. Exit");
        System.out.print("Enter your choice: ");
    }

    // 6. Implement input validation
    private static void addStudent(Scanner scanner, StudentManagementSystem sms) {
        System.out.println("\n--- Add New Student ---");
        String name;
        do {
            System.out.print("Enter student name: ");
            name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Name cannot be empty. Please enter a name.");
            }
        } while (name.isEmpty());

        int rollNumber = -1;
        boolean validRollNumber = false;
        do {
            try {
                System.out.print("Enter student roll number (integer): ");
                rollNumber = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (rollNumber <= 0) {
                    System.out.println("Roll number must be a positive integer.");
                } else {
                    validRollNumber = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer for roll number.");
                scanner.nextLine(); // Consume invalid input
            }
        } while (!validRollNumber || rollNumber <= 0);

        char grade = ' ';
        boolean validGrade = false;
        do {
            System.out.print("Enter student grade (A, B, C, D, E, F): ");
            String gradeInput = scanner.nextLine().trim().toUpperCase();
            if (gradeInput.length() == 1 && gradeInput.matches("[A-F]")) {
                grade = gradeInput.charAt(0);
                validGrade = true;
            } else {
                System.out.println("Invalid grade. Please enter a single character from A to F.");
            }
        } while (!validGrade);

        int age = -1;
        boolean validAge = false;
        do {
            try {
                System.out.print("Enter student age (integer): ");
                age = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (age <= 0 || age > 120) { // Reasonable age range
                    System.out.println("Age must be a positive integer between 1 and 120.");
                } else {
                    validAge = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer for age.");
                scanner.nextLine(); // Consume invalid input
            }
        } while (!validAge || age <= 0 || age > 120);

        String address;
        do {
            System.out.print("Enter student address: ");
            address = scanner.nextLine().trim();
            if (address.isEmpty()) {
                System.out.println("Address cannot be empty. Please enter an address.");
            }
        } while (address.isEmpty());

        Student newStudent = new Student(name, rollNumber, grade, age, address);
        sms.addStudent(newStudent);
    }

    private static void removeStudent(Scanner scanner, StudentManagementSystem sms) {
        System.out.println("\n--- Remove Student ---");
        int rollNumber = getRollNumberInput(scanner);
        if (rollNumber != -1) {
            sms.removeStudent(rollNumber);
        }
    }

    private static void searchStudent(Scanner scanner, StudentManagementSystem sms) {
        System.out.println("\n--- Search Student ---");
        int rollNumber = getRollNumberInput(scanner);
        if (rollNumber != -1) {
            Student foundStudent = sms.searchStudent(rollNumber);
            if (foundStudent != null) {
                System.out.println("Student found:");
                System.out.println(foundStudent);
            } else {
                System.out.println("Student with Roll Number " + rollNumber + " not found.");
            }
        }
    }

    private static void editStudent(Scanner scanner, StudentManagementSystem sms) {
        System.out.println("\n--- Edit Student Information ---");
        int rollNumber = getRollNumberInput(scanner);
        if (rollNumber == -1) {
            return;
        }

        Student studentToEdit = sms.searchStudent(rollNumber);
        if (studentToEdit == null) {
            System.out.println("Student with Roll Number " + rollNumber + " not found.");
            return;
        }

        System.out.println("Editing details for: " + studentToEdit);

        String newName;
        do {
            System.out.print("Enter new name (current: " + studentToEdit.getName() + "): ");
            newName = scanner.nextLine().trim();
            if (newName.isEmpty()) {
                System.out.println("Name cannot be empty. Please enter a name.");
            }
        } while (newName.isEmpty());

        char newGrade = ' ';
        boolean validGrade = false;
        do {
            System.out.print("Enter new grade (current: " + studentToEdit.getGrade() + ", A-F): ");
            String gradeInput = scanner.nextLine().trim().toUpperCase();
            if (gradeInput.length() == 1 && gradeInput.matches("[A-F]")) {
                newGrade = gradeInput.charAt(0);
                validGrade = true;
            } else {
                System.out.println("Invalid grade. Please enter a single character from A to F.");
            }
        } while (!validGrade);

        int newAge = -1;
        boolean validAge = false;
        do {
            try {
                System.out.print("Enter new age (current: " + studentToEdit.getAge() + "): ");
                newAge = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (newAge <= 0 || newAge > 120) {
                    System.out.println("Age must be a positive integer between 1 and 120.");
                } else {
                    validAge = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer for age.");
                scanner.nextLine(); // Consume invalid input
            }
        } while (!validAge || newAge <= 0 || newAge > 120);

        String newAddress;
        do {
            System.out.print("Enter new address (current: " + studentToEdit.getAddress() + "): ");
            newAddress = scanner.nextLine().trim();
            if (newAddress.isEmpty()) {
                System.out.println("Address cannot be empty. Please enter an address.");
            }
        } while (newAddress.isEmpty());

        sms.editStudent(rollNumber, newName, newGrade, newAge, newAddress);
    }

    private static int getRollNumberInput(Scanner scanner) {
        int rollNumber = -1;
        boolean valid = false;
        do {
            try {
                System.out.print("Enter student roll number: ");
                rollNumber = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                if (rollNumber <= 0) {
                    System.out.println("Roll number must be a positive integer.");
                } else {
                    valid = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter an integer for roll number.");
                scanner.nextLine(); // Consume invalid input
            }
        } while (!valid || rollNumber <= 0);
        return rollNumber;
    }
}