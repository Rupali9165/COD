package Task5;

import java.io.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentManagementSystem {
    private List<Student> students;
    private final String DATA_FILE = "students.csv"; // File to store student data

    public StudentManagementSystem() {
        this.students = new ArrayList<>();
        loadStudentsFromFile(); // Load data when system initializes
    }

    // 2. Implement methods to add a student
    public boolean addStudent(Student student) {
        // 6. Implement input validation - Check for unique roll number
        for (Student s : students) {
            if (s.getRollNumber() == student.getRollNumber()) {
                System.out.println("Error: Student with Roll Number " + student.getRollNumber() + " already exists.");
                return false;
            }
        }
        students.add(student);
        System.out.println("Student added successfully!");
        return true;
    }

    // 2. Implement methods to remove a student
    public boolean removeStudent(int rollNumber) {
        Iterator<Student> iterator = students.iterator();
        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getRollNumber() == rollNumber) {
                iterator.remove();
                System.out.println("Student with Roll Number " + rollNumber + " removed successfully.");
                return true;
            }
        }
        System.out.println("Error: Student with Roll Number " + rollNumber + " not found.");
        return false;
    }

    // 2. Implement methods to search for a student
    public Student searchStudent(int rollNumber) {
        for (Student student : students) {
            if (student.getRollNumber() == rollNumber) {
                return student;
            }
        }
        return null; // Student not found
    }

    // 2. Implement methods to display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }
        System.out.println("\n--- All Students ---");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println("--------------------");
    }

    // 5. Allow users to interact - editing an existing student's information
    public boolean editStudent(int rollNumber, String newName, char newGrade, int newAge, String newAddress) {
        Student studentToEdit = searchStudent(rollNumber);
        if (studentToEdit != null) {
            studentToEdit.setName(newName);
            studentToEdit.setGrade(newGrade);
            studentToEdit.setAge(newAge);
            studentToEdit.setAddress(newAddress);
            System.out.println("Student information updated successfully for Roll No: " + rollNumber);
            return true;
        } else {
            System.out.println("Error: Student with Roll Number " + rollNumber + " not found for editing.");
            return false;
        }
    }

    // 4. Implement methods to read and write student data to a storage medium (CSV File)
    public void saveStudentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Student student : students) {
                writer.write(student.toCsvString());
                writer.newLine();
            }
            System.out.println("Student data saved to " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error saving student data: " + e.getMessage());
        }
    }

    public void loadStudentsFromFile() {
        File file = new File(DATA_FILE);
        if (!file.exists()) {
            System.out.println("No existing student data file found. Starting with an empty list.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Student student = Student.fromCsvString(line);
                if (student != null) {
                    students.add(student);
                }
            }
            System.out.println("Student data loaded from " + DATA_FILE);
        } catch (IOException e) {
            System.err.println("Error loading student data: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing student data from file (invalid number format): " + e.getMessage());
            System.err.println("Consider clearing " + DATA_FILE + " if it's corrupted.");
        }
    }
}