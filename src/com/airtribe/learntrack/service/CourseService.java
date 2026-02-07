package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFound;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private static final ArrayList<Course> courseArrayList = new ArrayList<>();

    // Add new course
    public static void addNewCourse(Course course) {
        courseArrayList.add(course);
    }

    // View all courses
    public static List<Course> listAllCourses() {
        return courseArrayList;
    }

    // Find course by ID
    public static Course getCourseById(int courseId) {
        for (Course course : courseArrayList) {
            if (course.getCourseId() == courseId) {
                return course;
            }
        }
        throw new EntityNotFound(
                "Course not found with id: " + courseId
        );
    }

    // Activate / Deactivate course
    public static void toggleCourseStatus(int courseId) {
        Course course = getCourseById(courseId);
        course.setActive(!course.isActive());
    }
}
