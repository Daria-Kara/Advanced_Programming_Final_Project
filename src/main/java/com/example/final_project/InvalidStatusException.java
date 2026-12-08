package com.example.final_project;

public class InvalidStatusException extends Exception {
    private String status;

    public InvalidStatusException(String message, String status) {
        super(message);
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

}


