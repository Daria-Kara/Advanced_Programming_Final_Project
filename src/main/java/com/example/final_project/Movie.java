package com.example.final_project;

public class Movie extends Anime {
    private int runtimeInMinutes;

    public Movie (String title, int year, String synopsis, String genres, int runtimeInMinutes) {
        super(title, year, synopsis, genres);
        this.runtimeInMinutes = runtimeInMinutes;
    }

    public int getRuntimeInMinutes () {
        return runtimeInMinutes;
    }

    @Override
    public int getTotalDuration () {
        return runtimeInMinutes;
    }

    @Override
    public int getTotalEpisodes () {
        return 1;
    }
}
