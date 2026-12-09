package com.example.final_project;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Movie m1 = new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115);
        TVSeries t1 = new TVSeries("Ao no Hako", 2024, "Girl playing badminton, boy playing basketball.", "Romance", 24, 20);
        OVA o1 = new OVA("Kekkai Sensen: Ousama no Restaurant no Ousama", 2016, "A lot of fights.", "Action", 1, 20);

        List<Anime> database = new ArrayList<>();
        database.add(m1);
        database.add(t1);
        database.add(o1);

        for (Anime a1 : database) {
            System.out.println(a1.getTitle() + ": " + a1.getTotalDuration() + " minutes");
        }


        WatchListEntry entry1 = new WatchListEntry(m1);

        try {
            entry1.setScore(5);
            System.out.println("Score: " + entry1.getScore());
            entry1.setScore(13); // Invalid score here
        } catch (InvalidScoreException e) {
            System.out.println(e.getMessage() + " (entered invalid score " + e.getScore() + ").");
        }

        try {
            entry1.setStatus("On-Hold");
            System.out.println("Status: " + entry1.getStatus());
            entry1.setStatus("An-Hald"); // Typo
        } catch (InvalidStatusException e) {
            System.out.println(e.getMessage() + " (entered invalid status " + e.getStatus() + ").");
        }

        try {
            entry1.setEpisodesWatched(1);
            System.out.println("Episodes watched: " + entry1.getEpisodesWatched());
            entry1.setEpisodesWatched(8);
        } catch (InvalidEpisodesException e) {
            System.out.println(e.getMessage() + " (entered invalid number of episodes " + e.getEpisodesWatched() + ").");
        }


        WatchListEntry entry2 = new WatchListEntry(t1);

        try {
            entry2.setEpisodesWatched(12);
            System.out.println("Episodes watched: " + entry2.getEpisodesWatched());
            entry2.setEpisodesWatched(50);
        } catch (InvalidEpisodesException e) {
            System.out.println(e.getMessage() + " (entered invalid number of episodes " + e.getEpisodesWatched() + ").");
        }
    }
}