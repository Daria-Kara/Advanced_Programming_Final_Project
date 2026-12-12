package com.example.final_project;

import java.io.*;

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

    public WatchList load(String filename) throws IOException {
        WatchList list = new WatchList();
        BufferedReader br = new BufferedReader(new FileReader(filename));


        String line;
        while ((line = br.readLine()) != null) {

            try {
                Anime anime = null;
                String[] parts = line.split("\\|");
                if (parts[0].equals("Movie")) {
                    anime = new Movie(parts[1], Integer.parseInt(parts[2]), parts[3],
                            parts[4], Integer.parseInt(parts[5]));
                    list.addAnime(anime);
                    WatchListEntry entry = list.searchByTitle(anime.getTitle());
                    entry.setStatus(parts[6]);
                    if (!parts[7].equals("null")) {
                        entry.setScore(Integer.parseInt(parts[7]));
                    }
                    entry.setEpisodesWatched(Integer.parseInt(parts[8]));

                } else if (parts[0].equals("TVSeries")) {
                    anime = new TVSeries(parts[1], Integer.parseInt(parts[2]), parts[3],
                            parts[4], Integer.parseInt(parts[5]), Integer.parseInt(parts[6]));
                    list.addAnime(anime);
                    WatchListEntry entry = list.searchByTitle(anime.getTitle());
                    entry.setStatus(parts[7]);
                    if (!parts[8].equals("null")) {
                        entry.setScore(Integer.parseInt(parts[8]));
                    }
                    entry.setEpisodesWatched(Integer.parseInt(parts[9]));

                } else if (parts[0].equals("OVA")) {
                    anime = new OVA(parts[1], Integer.parseInt(parts[2]), parts[3],
                            parts[4], Integer.parseInt(parts[5]), Integer.parseInt(parts[6]));
                    list.addAnime(anime);
                    WatchListEntry entry = list.searchByTitle(anime.getTitle());
                    entry.setStatus(parts[7]);
                    if (!parts[8].equals("null")) {
                        entry.setScore(Integer.parseInt(parts[8]));
                    }
                    entry.setEpisodesWatched(Integer.parseInt(parts[9]));
                } else {
                    System.out.println("Could not identify anime type, line skipped.");
                }

            } catch (DuplicateAnimeException | AnimeNotFoundException |
                     InvalidStatusException | InvalidScoreException
                     | InvalidEpisodesException | NumberFormatException |
                     ArrayIndexOutOfBoundsException e) {
                System.out.println("Line skipped: " + line + " (" + e.getMessage() + ").");
            }
        }

        br.close();
        return list;
    }
}