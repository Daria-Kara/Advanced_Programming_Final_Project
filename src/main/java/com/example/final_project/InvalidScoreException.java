package com.example.final_project;

public class InvalidScoreException extends Exception {
    private Integer score;

    public InvalidScoreException(String message, Integer score) {
        super(message);
        this.score = score;
    }

    public Integer getScore() {
        return score;
    }
}
