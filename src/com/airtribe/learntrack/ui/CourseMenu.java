package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFound;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.Scanner;

public class CourseMenu {

    private static final Scanner scanner = new Scanner(System.in);

    public static void show() {
        while (true) {
            System.out.println("\n--- Course Management ---");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Activate / Deactivate course");
            System.out.println("4. Back");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> addCourse();
                case 2 -> viewCourses();
                case 3 -> toggleCourse();
                case 4 -> { return; }
                default -> System.out.println("Invalid option");
            }
        }
    }

    private static void addCourse() {
        scanner.nextLine(); // clear buffer

        System.out.print("Course name: ");
        String name = scanner.nextLine();

        System.out.print("Description: ");
        String description = scanner.nextLine();

        System.out.print("Duration (weeks): ");
        int duration = scanner.nextInt();

        Course course = new Course(
                IdGenerator.createNewCourseId(),
                name,
                description,
                duration,
                true
        );

        CourseService.addNewCourse(course);
        System.out.println("Course added successfully!");
    }

    private static void viewCourses() {
        if (CourseService.listAllCourses().isEmpty()) {
            System.out.println("No courses available");
            return;
        }

        for (Course course : CourseService.listAllCourses()) {
            System.out.println(
                    "ID: " + course.getCourseId() +
                            ", Name: " + course.getCourseName() +
                            ", Duration: " + course.getDurationInWeeks() + " weeks" +
                            ", Active: " + course.isActive()
            );
        }
    }

    private static void toggleCourse() {
        System.out.print("Enter course ID: ");
        int id = scanner.nextInt();

        try {
            CourseService.toggleCourseStatus(id);
            System.out.println("Course status updated");
        } catch (EntityNotFound e) {
            System.out.println(e.getMessage());
        }
    }
}
