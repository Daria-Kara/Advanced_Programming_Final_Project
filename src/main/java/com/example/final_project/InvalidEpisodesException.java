package com.example.final_project;

public class InvalidEpisodesException extends Exception {
    private int episodesWatched;

    public InvalidEpisodesException(String message, int episodesWatched) {
        super(message);
        this.episodesWatched = episodesWatched;
    }

    public int getEpisodesWatched() {
        return episodesWatched;
    }
}

