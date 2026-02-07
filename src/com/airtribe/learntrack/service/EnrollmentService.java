package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.EnrollmentStatus;
import com.airtribe.learntrack.exception.EnrollmentNotFound;
import com.airtribe.learntrack.exception.StudentAlreadyEnrolled;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentService {

    private static final List<Enrollment> enrollments = new ArrayList<>();

    public static void enrollCourse(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId &&
                    enrollment.getCourseId() == courseId &&
                    enrollment.getStatus() == EnrollmentStatus.ACTIVE) {

                throw new StudentAlreadyEnrolled(
                        "Student " + studentId + " is already enrolled in course " + courseId
                );
            }
        }

        enrollments.add(
                new Enrollment(
                        studentId,
                        courseId,
                        LocalDate.now(),
                        EnrollmentStatus.ACTIVE
                )
        );
    }

    public static List<Enrollment> courseEnrollmentsForStudent(int studentId) {
        List<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }

        return result;
    }

    public static void setEnrollmentStatus(
            int studentId,
            int courseId,
            EnrollmentStatus status
    ) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId &&
                    enrollment.getCourseId() == courseId) {

                enrollment.setStatus(status);
                return;
            }
        }

        throw new EnrollmentNotFound(
                "No enrollment found for student " + studentId +
                        " and course " + courseId
        );
    }
}
