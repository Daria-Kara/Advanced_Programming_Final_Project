package com.example.final_project;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;


public class FileStorage {
    public void save(WatchList list, String filename) throws IOException {
        BufferedWriter bw = new BufferedWriter(new FileWriter(filename));

        for (WatchListEntry entry : list.getEntries()) {
            Anime anime = entry.getAnime();
            String line = "";

            if (anime instanceof Movie) {
                Movie movie = (Movie) anime;
                line = "Movie|" + movie.getTitle() + "|" + movie.getYear() + "|"
                        + movie.getSynopsis() + "|" + movie.getGenres() + "|"
                        + movie.getRuntimeInMinutes() + "|" + entry.getStatus() + "|"
                        + entry.getScore() + "|" + entry.getEpisodesWatched();
                bw.write(line);
                bw.newLine();
            } else if (anime instanceof TVSeries) {
                TVSeries tvseries = (TVSeries) anime;
                line = "TVSeries|" + tvseries.getTitle() + "|" + tvseries.getYear() + "|"
                        + tvseries.getSynopsis() + "|" + tvseries.getGenres() + "|"
                        + tvseries.getEpisodes() + "|" + tvseries.getEpisodeLength() + "|"
                        + entry.getStatus() + "|" + entry.getScore() + "|"
                        + entry.getEpisodesWatched();
                bw.write(line);
                bw.newLine();
            } else if (anime instanceof OVA) {
                OVA ova = (OVA) anime;
                line = "OVA|" + ova.getTitle() + "|" + ova.getYear() + "|"
                        + ova.getSynopsis() + "|" + ova.getGenres() + "|"
                        + ova.getEpisodes() + "|" + ova.getEpisodeLength() + "|"
                        + entry.getStatus() + "|" + entry.getScore() + "|"
                        + entry.getEpisodesWatched();
                bw.write(line);
                bw.newLine();
            }
        }

        bw.close();
    }
}
