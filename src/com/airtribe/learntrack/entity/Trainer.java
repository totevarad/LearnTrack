package com.airtribe.learntrack.entity;

import java.util.ArrayList;

public class Trainer extends Person{
    private ArrayList<String> courseTaught;

    void welcome() {
        System.out.println("Hello All I'm " + getFirstName() +" "+ getLastName() +" " + "I'm faculty for "+ courseTaught);
    }

    public Trainer(String firstName, String lastName, String gender, ArrayList<String> courseTaught) {
        super(firstName, lastName, gender);
        this.courseTaught = courseTaught;
    }

    public Trainer(String firstName, String lastName, ArrayList<String> courseTaught) {
        super(firstName, lastName);
        this.courseTaught = courseTaught;
    }
}
