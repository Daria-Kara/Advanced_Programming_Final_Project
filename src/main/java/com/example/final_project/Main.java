package com.example.final_project;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        Movie m1 = new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115);
        TVSeries t1 = new TVSeries("Ao no Hako", 2024, "Girl playing badminton, boy playing basketball.", "Romance", 24, 20);
        OVA o1 = new OVA("Kekkai Sensen: Ousama no Restaurant no Ousama", 2016, "A lot of fights.", "Action", 1, 20);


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


        WatchList myList = new WatchList();

        try {
            myList.addAnime(m1);
            myList.addAnime(t1);
            myList.addAnime(o1);
            System.out.println("Added 3 anime to the list.");
        } catch (DuplicateAnimeException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }

        try {
            myList.addAnime(m1);
            System.out.println("Duplicate anime.");
        } catch (DuplicateAnimeException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }

        try {
            myList.searchByTitle("ao no hako");
            System.out.println("Anime found.");
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }


        try {
            myList.searchByTitle("Aaaaa");
            System.out.println("This anime doesn't exist.");
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }

        try {
            myList.removeAnime("One Piece Film: Red");
            System.out.println("Anime removed.");
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }


        try {
            myList.removeAnime("one piece film: red");
            System.out.println("Anime removed.");
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage() + " (" + e.getTitle() + ").");
        }


        for (WatchListEntry entry : myList.getEntries()) {
            System.out.println(entry.getAnime().getTitle() + " | " + entry.getStatus() + " : " + entry.getAnime().getTotalDuration());
        }


        FileStorage storage = new FileStorage();

        try {
            WatchListEntry e1 = myList.searchByTitle("Ao no Hako");
            e1.setStatus("On-Hold");
            e1.setScore(9);
            e1.setEpisodesWatched(15);
        } catch (AnimeNotFoundException | InvalidStatusException
                | InvalidScoreException | InvalidEpisodesException e) {
            System.out.println(e.getMessage());
        }

        try {
            storage.save(myList, "watchlist.txt");
            System.out.println("List saved.");
        } catch (IOException e) {
            System.out.println("Couldn't save: " + e.getMessage());
        }


        try {
            myList = storage.load("watchlist.txt");
            System.out.println("Loaded the list.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved list found, opening an empty one.");
        } catch (IOException e) {
            System.out.println("File not read: " + e.getMessage());
        }
    }

}