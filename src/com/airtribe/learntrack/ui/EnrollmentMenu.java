package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.exception.EnrollmentNotFound;
import com.airtribe.learntrack.exception.StudentAlreadyEnrolled;
import com.airtribe.learntrack.service.EnrollmentService;

import java.util.Scanner;

public class EnrollmentMenu {

    private static final Scanner scanner = new Scanner(System.in);

    public static void show() {
        while (true) {
            System.out.println("\n--- Enrollment Management ---");
            System.out.println("1. Enroll student in course");
            System.out.println("2. View enrollments for student");
            System.out.println("3. Update enrollment status");
            System.out.println("4. Back");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> enrollStudent();
                case 2 -> viewEnrollments();
                case 3 -> updateStatus();
                case 4 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void enrollStudent() {
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Course ID: ");
        int courseId = scanner.nextInt();

        try {
            EnrollmentService.enrollCourse(studentId, courseId);
            System.out.println("Enrollment successful");
        } catch (StudentAlreadyEnrolled e) {
            System.out.println(e.getMessage());
        }
    }

    private static void viewEnrollments() {
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();

        var enrollments = EnrollmentService.courseEnrollmentsForStudent(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student");
        } else {
            enrollments.forEach(System.out::println);
        }
    }

    private static void updateStatus() {
        System.out.print("Student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Course ID: ");
        int courseId = scanner.nextInt();

        System.out.println("1. COMPLETED");
        System.out.println("2. CANCELLED");
        System.out.print("Choose option: ");

        int statusChoice = scanner.nextInt();

        EnrollmentStatus status =
                statusChoice == 1
                        ? EnrollmentStatus.COMPLETED
                        : EnrollmentStatus.CANCELLED;

        try {
            EnrollmentService.setEnrollmentStatus(studentId, courseId, status);
            System.out.println("Enrollment updated successfully");
        } catch (EnrollmentNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}
