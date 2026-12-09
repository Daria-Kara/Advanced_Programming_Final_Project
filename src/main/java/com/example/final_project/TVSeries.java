package com.example.final_project;

public class TVSeries extends Anime {
    private int episodes;
    private int episodeLength;

    public TVSeries (String title, int year, String synopsis, String genres, int episodes, int episodeLength) {
        super(title, year, synopsis, genres);
        this.episodes = episodes;
        this.episodeLength = episodeLength;
    }

    public int getEpisodes () {
        return episodes;
    }

    public int getEpisodeLength () {
        return episodeLength;
    }

    @Override
    public int getTotalDuration () {
        return episodes * episodeLength;
    }

    @Override
    public int getTotalEpisodes () {
        return episodes;
    }
}
