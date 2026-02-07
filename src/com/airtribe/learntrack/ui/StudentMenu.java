package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFound;
import com.airtribe.learntrack.service.StudentService;

import java.util.Scanner;

public class StudentMenu {

    private static final Scanner scanner = new Scanner(System.in);

    public static void show() {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search student by ID");
            System.out.println("4. Activate / Deactivate student");
            System.out.println("5. Back");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> StudentService.listStudents()
                        .forEach(System.out::println);
                case 3 -> searchStudent();
                case 4 -> updateStudentStatus();
                case 5 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void addStudent() {
        scanner.nextLine();
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Batch: ");
        String batch = scanner.nextLine();

        Student student = new Student(firstName, lastName, email, batch, true);
        StudentService.addStudent(student);

        System.out.println("Student added successfully!");
    }

    private static void searchStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();

        try {
            Student student = StudentService.getStudentById(id);
            System.out.println(student);
        } catch (EntityNotFound e) {
            System.out.println(e.getMessage());
        }
    }

    private static void updateStudentStatus() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();

        System.out.println("1. Activate");
        System.out.println("2. Deactivate");
        System.out.print("Choose option: ");

        int statusChoice = scanner.nextInt();

        boolean isActive;

        if (statusChoice == 1) {
            isActive = true;
        } else if (statusChoice == 2) {
            isActive = false;
        } else {
            System.out.println("Invalid choice. Please select 1 or 2.");
            return;
        }

        try {
            StudentService.updateStudentStatus(id, isActive);
            System.out.println("Student status updated successfully");
        } catch (EntityNotFound e) {
            System.out.println(e.getMessage());
        }
    }

}
