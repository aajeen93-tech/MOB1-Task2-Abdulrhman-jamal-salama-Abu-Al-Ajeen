package com.example.courseslistapp;

public class Course {

    private final int titleResourceId;
    private final int lessonsCount;
    private final int imageResourceId;
    private final int iconResourceId;

    public Course(int titleResourceId, int lessonsCount, int imageResourceId, int iconResourceId) {
        this.titleResourceId = titleResourceId;
        this.lessonsCount = lessonsCount;
        this.imageResourceId = imageResourceId;
        this.iconResourceId = iconResourceId;
    }

    public int getTitleResourceId() {
        return titleResourceId;
    }

    public int getLessonsCount() {
        return lessonsCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public int getIconResourceId() {
        return iconResourceId;
    }
}