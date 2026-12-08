public class Movie extends Anime {
    private int runtimeInMinutes;

    public Movie (String title, int year, String synopsis, String genres, int runtimeInMinutes) {
        super(title, year, synopsis, genres);
        this.runtimeInMinutes = runtimeInMinutes;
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

    public String getruntimeInMinutes () {
        return runtimeInMinutes;
    }
}
