package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

public class Mood {
    private int id;
    private String mood;
    private String note;

    public Mood() {}
    public Mood(int id, String mood, String note){
        this.id = id;
        this.mood = mood;
        this.note = note;
    }

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public String getMood(){
        return mood;
    }
    public void setMood(String mood){
        this.mood = mood;
    }
    public String getNote() {
        return note;
    }
    public void setNote(String note) {
        this.note = note;
    }
}
