package com.airtribe.learntrack.entity;

import static com.airtribe.learntrack.util.IdGenerator.createNewCourseId;

public class Course {
    private final int courseId;
    public String courseName;
    public String description;
    public int durationInWeeks;
    public boolean active;

    public Course(int courseId, String courseName, String description, int durationInWeeks, boolean active) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = active;
    }

    public int getCourseId() {
        return courseId;
    }


    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public boolean setActive(boolean active) {
        return  this.active = active;
    }
}
