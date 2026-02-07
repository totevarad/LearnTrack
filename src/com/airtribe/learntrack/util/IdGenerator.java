package com.airtribe.learntrack.util;

public class IdGenerator {
    private static int currentId = 1000;
    private static int currentcourseId = 1;

    public static int createNewStudentId() {
        return currentId++;
    }

    public static int createNewCourseId() {
        return currentcourseId++;
    }

}
