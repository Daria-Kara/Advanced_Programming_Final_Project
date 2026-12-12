package com.example.final_project;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private WatchList watchList;
    private List<Anime> catalog;
    private FileStorage storage;
    private Scanner scanner;

    public Menu(WatchList watchlist, List<Anime> catalog, FileStorage storage, Scanner scanner) {
        this.scanner = scanner;
        this.storage = storage;
        this.catalog = catalog;
        this.watchList = watchlist;
    }

    public void printMenu() {

    }

    public void addFromCatalog () {

    }

    public void viewList() {

    }

    public void searchByTitle () {

    }

    public void setStatus () {

    }

    public void setScore() {

    }

    public void setEpisodesWatched() {

    }

    public void removeAnime() {

    }

    public void saveAndExit () {

    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            String options = scanner.nextLine();
            switch(options) {
                case "1": addFromCatalog();
                break;
                case "2": viewList();
                break;
                case "3": searchByTitle();
                break;
                case "4": setStatus();
                break;
                case "5": setScore();
                break;
                case "6": setEpisodesWatched();
                break;
                case "7": removeAnime();
                break;
                case "8": saveAndExit();
                running = false;
                break;
                default: System.out.println("Choose a number: 1-8.");
            }
        }
    }
}
