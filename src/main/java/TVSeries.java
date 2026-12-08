public class TVSeries extends Anime {
    private int episodes;
    private int episodeLength;

    public TVSeries (String title, int year, String synopsis, String genres, int episodes, int episodeLength) {
        super(title, year, synopsis, genres);
        this.episodes = episodes;
        this.episodeLength = episodeLength;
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

    public String getEpisodes () {
        return episodes;
    }

    public String getEpisodeLengths () {
        return episodeLength;
    }
}
