package Task5;

import java.io.Serializable; // Implemented for potential future use with Java's default serialization, though we'll use CSV here.

public class Student {
    private String name;
    private int rollNumber;
    private char grade;
    private int age; // Added for more relevant details
    private String address; // Added for more relevant details

    // Constructor
    public Student(String name, int rollNumber, char grade, int age, String address) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.age = age;
        this.address = address;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public char getGrade() {
        return grade;
    }

    public int getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    // Setters (for editing student details)
    public void setName(String name) {
        this.name = name;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return String.format("Roll No: %-5d | Name: %-20s | Grade: %-5c | Age: %-4d | Address: %s",
                rollNumber, name, grade, age, address);
    }

    // Method to convert Student object to CSV format
    public String toCsvString() {
        // Escape commas in name or address if they exist
        String escapedName = name.contains(",") ? "\"" + name.replace("\"", "\"\"") + "\"" : name;
        String escapedAddress = address.contains(",") ? "\"" + address.replace("\"", "\"\"") + "\"" : address;
        return String.format("%s,%d,%c,%d,%s", escapedName, rollNumber, grade, age, escapedAddress);
    }

    // Static method to create a Student object from a CSV line
    public static Student fromCsvString(String csvLine) {
        String[] parts = csvLine.split(",");
        // Basic parsing, assuming no commas within fields for simplicity
        // For robust CSV parsing, consider a dedicated CSV library or more complex logic
        if (parts.length < 5) {
            System.err.println("Warning: Malformed CSV line (less than 5 parts): " + csvLine);
            return null;
        }

        String name = parts[0];
        int rollNumber = Integer.parseInt(parts[1]);
        char grade = parts[2].charAt(0);
        int age = Integer.parseInt(parts[3]);
        String address = parts[4];

        // Handle quoted fields if present (simple unquoting)
        if (name.startsWith("\"") && name.endsWith("\"") && name.length() > 1) {
            name = name.substring(1, name.length() - 1).replace("\"\"", "\"");
        }
        if (address.startsWith("\"") && address.endsWith("\"") && address.length() > 1) {
            address = address.substring(1, address.length() - 1).replace("\"\"", "\"");
        }


        return new Student(name, rollNumber, grade, age, address);
    }
}