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
        catalog.add(new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115));
        catalog.add(new TVSeries("Ao no Hako", 2024, "Girl playing badminton, boy playing basketball.", "Romance", 24, 20));
        catalog.add(new OVA("Kekkai Sensen: Ousama no Restaurant no Ousama", 2016, "A lot of fights.", "Action", 1, 20));

        Scanner scanner = new Scanner(System.in);

        new Menu(watchList, catalog, storage, scanner).run();

    }

}