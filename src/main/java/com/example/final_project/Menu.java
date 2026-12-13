package com.example.final_project;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Menu {
    private WatchList watchList;
    private List<Anime> catalog;
    private FileStorage storage;
    private Scanner scanner;

    public Menu(WatchList watchList, List<Anime> catalog, FileStorage storage, Scanner scanner) {
        this.scanner = scanner;
        this.storage = storage;
        this.catalog = catalog;
        this.watchList = watchList;
    }


    private void printMenu() {
        System.out.println();
        System.out.println("The Anime List");
        System.out.println("Choose an option: ");
        System.out.println("Option 1: Add the anime");
        System.out.println("Option 2: View the list (catalog)");
        System.out.println("Option 3: Search my list by title");
        System.out.println("Option 4: Set the status");
        System.out.println("Option 5: Set the score");
        System.out.println("Option 6: Set the episodes watched");
        System.out.println("Option 7: Remove the anime");
        System.out.println("Option 8: Save and exit");
    }

    private void addFromCatalog() {
        for (int i = 0; i < catalog.size(); i++) {
            System.out.println((i + 1) + ". " + catalog.get(i).getTitle());
        }

        System.out.print("Write the number for the anime that you want to add: ");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);
            if (number < 1 || number > catalog.size()) {
                System.out.print("Choose a number between 1 and " + catalog.size() + ".");
                return;
            }

            Anime chosen = catalog.get(number - 1);
            watchList.addAnime(chosen);

            System.out.println(chosen.getTitle() + " was added to the list.");

        } catch (NumberFormatException e) {
            System.out.println("Enter a number.");
        } catch (DuplicateAnimeException e) {
            System.out.println(e.getMessage());
        }
    }


    private void viewList() {
        if (watchList.getEntries().isEmpty()) {
            System.out.println("The list is empty.");
        } else {
            for (WatchListEntry entry : watchList.getEntries()) {
                printEntry(entry);
            }
        }
    }

    private void searchByTitle() {
        System.out.print("Write the title to search for: ");
        String title = scanner.nextLine();

        try {
            WatchListEntry entry = watchList.searchByTitle(title);
            printEntry(entry);
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void printEntry(WatchListEntry entry) {
        System.out.println();
        System.out.println("Title: " + entry.getAnime().getTitle());
        System.out.println("Status: " + entry.getStatus());

        if (entry.getScore() == null) {
            System.out.println("Score: N/A");
        } else {
            System.out.println("Score: " + entry.getScore());
        }

        System.out.println("Episodes watched out of total episodes: " + entry.getEpisodesWatched() + "/" + entry.getAnime().getTotalEpisodes());
        System.out.println("Total duration: " + entry.getAnime().getTotalDuration());
    }

    private void setStatus() {
        System.out.print("Write the title to search for: ");
        String title = scanner.nextLine();

        System.out.println("The valid statuses are: Watching, Completed, On-Hold, Dropped, Plan to Watch.");
        System.out.print("Write the new status: ");
        String newStatus = scanner.nextLine();

        try {
            WatchListEntry entry = watchList.searchByTitle(title);
            entry.setStatus(newStatus);
            System.out.println("The status of " + entry.getAnime().getTitle() + " successfully changed to " + newStatus);
        } catch (AnimeNotFoundException | InvalidStatusException e) {
            System.out.println(e.getMessage());
        }
    }

    private void setScore() {
        System.out.print("Write the title to search for: ");
        String title = scanner.nextLine();

        System.out.println("The valid scores are: 1-10 or NA (no score).");
        System.out.print("Write the new score: ");
        String newScore = scanner.nextLine();

        try {
            WatchListEntry entry = watchList.searchByTitle(title);
            Integer score = null;
            if (!newScore.equalsIgnoreCase("NA") && !newScore.isEmpty()) {
                score = Integer.parseInt(newScore);
            }
            entry.setScore(score);

            String scoreTextForm;
            if (score == null) {
                scoreTextForm = "N/A";
            } else {
                scoreTextForm = "" + score;
            }

            System.out.println("The score of " + entry.getAnime().getTitle() + " successfully changed to " + scoreTextForm);
        } catch (AnimeNotFoundException | InvalidScoreException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole number 1-10 or NA.");
        }
    }

    private void setEpisodesWatched() {
        System.out.print("Write the title to search for: ");
        String title = scanner.nextLine();

        System.out.println("The maximum amount of episodes that can be entered is the same as the total episodes.");
        System.out.print("Write the new episodes watched amount: ");
        String newEpisodesWatched = scanner.nextLine();

        try {
            WatchListEntry entry = watchList.searchByTitle(title);
            int episodesWatched = Integer.parseInt(newEpisodesWatched);
            entry.setEpisodesWatched(episodesWatched);

            System.out.println("The episodes watched of " + entry.getAnime().getTitle() + " successfully changed to " + episodesWatched);
        } catch (AnimeNotFoundException | InvalidEpisodesException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Enter a whole number.");
        }
    }

    private void removeAnime() {
        System.out.print("Write the title to search for: ");
        String title = scanner.nextLine();

        try {
            watchList.removeAnime(title);
            System.out.println("Anime removed from your list.");
        } catch (AnimeNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    private void saveAndExit() {
        try {
            storage.save(watchList, "watchlist.txt");
            System.out.println("List saved.");
        } catch (IOException e) {
            System.out.println("Couldn't save the list. (" + e.getMessage() + ").");
        }
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String options = scanner.nextLine();
            switch (options) {
                case "1":
                    addFromCatalog();
                    break;
                case "2":
                    viewList();
                    break;
                case "3":
                    searchByTitle();
                    break;
                case "4":
                    setStatus();
                    break;
                case "5":
                    setScore();
                    break;
                case "6":
                    setEpisodesWatched();
                    break;
                case "7":
                    removeAnime();
                    break;
                case "8":
                    saveAndExit();
                    running = false;
                    break;
                default:
                    System.out.println("Choose a number: 1-8.");
            }
        }
    }
}
