package com.example.final_project;

public abstract class Anime {
    private String title;
    private int year;
    private String synopsis;
    private String genres;

    public Anime(String title, int year, String synopsis, String genres) {
            this.title = title;
            this.year = year;
            this.synopsis = synopsis;
            this.genres = genres;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public String getGenres () {
        return genres;
    }

    public abstract int getTotalDuration();

    public abstract int getTotalEpisodes();
}

