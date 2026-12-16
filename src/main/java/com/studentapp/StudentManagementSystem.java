package com.studentapp;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Console application for maintaining student records.
 */
public class StudentManagementSystem {
    private static final Path DATA_FILE = Paths.get("students.csv");
    private static final Scanner INPUT = new Scanner(System.in);
    private static final List<Student> STUDENTS = new ArrayList<>();

    public static void main(String[] args) {
        loadStudents();

        System.out.println("========================================");
        System.out.println("          STUDENT RECORD MANAGER");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1: addStudent(); break;
                case 2: displayStudents(); break;
                case 3: searchStudent(); break;
                case 4: updateStudent(); break;
                case 5: deleteStudent(); break;
                case 6:
                    saveStudents();
                    System.out.println("Records saved. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Please choose a number from 1 to 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--------------- MENU ----------------");
        System.out.println("1. Add a student");
        System.out.println("2. View all students");
        System.out.println("3. Find a student");
        System.out.println("4. Update student details");
        System.out.println("5. Remove a student");
        System.out.println("6. Save and exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent() {
        int id = readInt("Student ID: ");
        if (findStudent(id) != null) {
            System.out.println("That ID is already in use.");
            return;
        }

        String name = readRequiredText("Student name: ");
        String course = readRequiredText("Course: ");
        String email = readRequiredText("Email: ");

        STUDENTS.add(new Student(id, name, course, email));
        saveStudents();
        System.out.println("Student record added.");
    }

    private static void displayStudents() {
        if (STUDENTS.isEmpty()) {
            System.out.println("There are no student records yet.");
            return;
        }

        printTableHeading();
        for (Student student : STUDENTS) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter the student ID: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        printTableHeading();
        System.out.println(student);
    }

    private static void updateStudent() {
        int id = readInt("Enter the ID to update: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student record not found.");
            return;
        }

        System.out.println("Enter the updated information.");
        String name = readRequiredText("Name: ");
        String course = readRequiredText("Course: ");
        String email = readRequiredText("Email: ");

        student.updateDetails(name, course, email);
        saveStudents();
        System.out.println("Student record updated.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter the ID to remove: ");
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student record not found.");
            return;
        }

        STUDENTS.remove(student);
        saveStudents();
        System.out.println("Student record removed.");
    }

    private static Student findStudent(int id) {
        for (Student student : STUDENTS) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static void printTableHeading() {
        System.out.printf("%-8s %-24s %-20s %s%n",
                "ID", "NAME", "COURSE", "EMAIL");
        System.out.println("---------------------------------------------------------------------");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();

            try {
                int number = Integer.parseInt(value);
                if (number > 0) return number;
                System.out.println("ID and menu choices must be positive numbers.");
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readRequiredText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();

            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be blank.");
        }
    }

    private static void loadStudents() {
        if (!Files.exists(DATA_FILE)) return;

        try (BufferedReader reader = Files.newBufferedReader(DATA_FILE)) {
            String line;
            while ((line = reader.readLine()) != null) {
                Student student = Student.fromCsv(line);
                if (student != null && findStudent(student.getId()) == null) {
                    STUDENTS.add(student);
                }
            }
        } catch (IOException exception) {
            System.out.println("Could not read saved records: " + exception.getMessage());
        }
    }

    private static void saveStudents() {
        try (BufferedWriter writer = Files.newBufferedWriter(
                DATA_FILE,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (Student student : STUDENTS) {
                writer.write(student.toCsv());
                writer.newLine();
            }
        } catch (IOException exception) {
            System.out.println("Could not save records: " + exception.getMessage());
        }
    }
}
