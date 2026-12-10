package com.example.final_project;

public class DuplicateAnimeException extends Exception {
    private String title;

    public DuplicateAnimeException(String message, String title) {
        super(message);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
