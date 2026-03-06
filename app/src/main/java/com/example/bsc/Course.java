package com.example.bsc;

public class Course {
    private String title;
    private int imageResource;
    private String description;

    public Course(String title, int imageResource, String description) {
        this.title = title;
        this.imageResource = imageResource;
        this.description = description;
    }

    public String getTitle() { return title; }
    public int getImageResource() { return imageResource; }
    public String getDescription() { return description; }
}
