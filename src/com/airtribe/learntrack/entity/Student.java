package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

public class Student extends Person {
    private final int id;
    private String email;
    private String batch;
    boolean isActive;


    // default constructor with all parameters
    public Student(String firstName, String lastName, String email, String batch, boolean isActive) {
        super(firstName, lastName);
        this.id = IdGenerator.createNewStudentId();
        this.email = email;
        this.batch = batch;
        this.isActive = isActive;
        welcome();
    }

    // constructor without email
    public Student(int id, String firstName, String lastName, String batch, boolean isActive) {
        super(firstName, lastName);
        this.id = IdGenerator.createNewStudentId();
        this.batch = batch;
        this.isActive = isActive;
        welcome();
    }

    void welcome() {
        System.out.println("New Student Enrolled " + getFirstName() + " " +getLastName());
    }



    // id can only be read
    public int getId() {
        return id;
    }


    // email - read and write
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // batch - read and write
    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    // isActive - read and write
    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", " + super.toString() +
                ", email='" + email + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + isActive +
                '}';
    }
}
