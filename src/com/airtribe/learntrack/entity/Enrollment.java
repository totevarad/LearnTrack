package com.airtribe.learntrack.entity;

import java.time.LocalDate;

public class Enrollment {

    private final int studentId;
    private final int courseId;
    private final LocalDate enrollmentDate;
    private EnrollmentStatus enrollmentStatus;

    public Enrollment(int studentId, int courseId, LocalDate enrollmentDate, EnrollmentStatus enrollmentStatus) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.enrollmentStatus = enrollmentStatus;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public EnrollmentStatus getStatus() {
        return enrollmentStatus;
    }

    public void setStatus(EnrollmentStatus enrollmentStatus) {
        this.enrollmentStatus = enrollmentStatus;
    }

    public LocalDate getEnrollmentDate() {
        return enrollmentDate;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "studentId=" + studentId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", status=" + enrollmentStatus +
                '}';
    }


}

