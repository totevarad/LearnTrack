package com.airtribe.learntrack.exception;

public class StudentAlreadyEnrolled extends RuntimeException {
    public StudentAlreadyEnrolled(String message) {
        super(message);
    }
}
