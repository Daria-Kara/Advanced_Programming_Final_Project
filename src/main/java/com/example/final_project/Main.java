package com.example.final_project;

import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        FileStorage storage = new FileStorage();
        WatchList watchList = new WatchList();

        try {
            watchList = storage.load("watchlist.txt");
            System.out.println("Loaded the list.");
        } catch (FileNotFoundException e) {
            System.out.println("No saved list found, opening an empty one.");
        } catch (IOException e) {
            System.out.println("File not read: " + e.getMessage());
        }

        List<Anime> catalog = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        new Menu(watchList, catalog, storage, scanner).run();

    }

}