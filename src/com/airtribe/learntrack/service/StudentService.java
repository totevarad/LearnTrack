package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFound;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private static final ArrayList<Student> studentList = new ArrayList<>();

    public static void addStudent(Student student) {
        studentList.add(student);
    }

    // Search student by ID
    public static Student getStudentById(int studentId) {
        for (Student student : studentList) {
            if (student.getId() == studentId) {
                return student;
            }
        }
        throw new EntityNotFound(
                "Student Not Found with this Id: " + studentId
        );
    }

    // Activate / Deactivate student
    public static void updateStudentStatus(int id, boolean isActive) {
        Student student = getStudentById(id);
        student.setActive(isActive);
    }

    public static ArrayList<Student> listStudents() {
        return new ArrayList<>(studentList);
    }
}
