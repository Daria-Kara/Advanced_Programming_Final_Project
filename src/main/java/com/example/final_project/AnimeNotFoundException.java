package com.example.final_project;

public class AnimeNotFoundException extends Exception {
    private String title;

    public AnimeNotFoundException(String message, String title) {
        super(message);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
