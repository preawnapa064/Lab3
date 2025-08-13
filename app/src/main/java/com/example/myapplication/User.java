package com.example.myapplication;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class User {
    private String name;
    private ArrayList<Note> notes;

    public User(String name) {
        this.name = name;
        this.notes = new ArrayList<>();
    }
    public void addNote(Note note) {
        notes.add(note);
    }
    public void showAllNotes() {
        for (Note note : notes) {
            System.out.println("Title: "+ note.getTitle());
            System.out.println("Summary: " + note.getSummary());
            System.out.println("Created: " + note.getCreatedDate());
            System.out.println("--------------");
        }
    }
}
