package com.bibleapp.model;

public class Verse {
    private int id;
    private String text;
    private boolean learned;

    public Verse(int id, String text) {
        this.id = id;
        this.text = text;
        this.learned = false;
    }

    public int getId() { return id; }
    public String getText() { return text; }
    public boolean isLearned() { return learned; }
    public void setLearned(boolean learned) { this.learned = learned; }
}