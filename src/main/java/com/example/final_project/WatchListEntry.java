package com.example.final_project;

public class WatchListEntry {
    private Integer score;
    private int episodesWatched;
    private Anime anime;
    private String status;
    private static final String[] validStatus = {"Watching", "Completed", "On-Hold", "Dropped", "Plan to Watch"};


    public WatchListEntry (Anime anime) {
        this.score = null;
        this.episodesWatched = 0;
        this.anime = anime;
        this.status = "Plan to Watch";
    }

    public Integer getScore() {
        return score;
    }

    public int getEpisodesWatched() {
        return episodesWatched;
    }

    public Anime getAnime() {
        return anime;
    }

    public String getStatus() {
        return status;
    }

    public void setScore(Integer score) throws InvalidScoreException{
        if (score != null && (score < 1 || score > 10)) {
            throw new InvalidScoreException("Score needs to either be null or between 1 and 10", score);
        }
        this.score = score;
    }

    public void setStatus(String status) throws InvalidStatusException {
        for (String s : validStatus) {
            if (s.equals(status)) {
                this.status = status;
                if (status.equals("Completed")) {
                    this.episodesWatched = anime.getTotalEpisodes();
                }
                return;
            }
        }
        throw new InvalidStatusException("Status needs to be Watching, Completed, On-Hold, Dropped or Plan to Watch", status);
    }

    public void setEpisodesWatched(int episodesWatched) throws InvalidEpisodesException{
        if (episodesWatched < 0 || episodesWatched > anime.getTotalEpisodes()) {
            throw new InvalidEpisodesException("Episode count needs to be 0 or more, and not more than the total episode count", episodesWatched);
        }
        this.episodesWatched = episodesWatched;
    }
}


