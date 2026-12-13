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
        catalog.add(new TVSeries("Ao no Hako", 2024, "Girl playing badminton, boy playing basketball.", "Romance", 24, 20));
        catalog.add(new TVSeries("Black Clover", 2017, "Boy with no magic gets very strong.", "Action, Fantasy",170, 23));
        catalog.add(new TVSeries("Charlotte", 2015, "A group of students with powers.", "Drama", 13, 24));
        catalog.add(new TVSeries("Dr. Stone", 2019, "Rebuilding civilization from scratch.", "Adventure, Comedy", 24, 24));

        catalog.add(new OVA("Kekkai Sensen: Ousama no Restaurant no Ousama", 2016, "A lot of fights.", "Action", 1, 20));
        catalog.add(new OVA("Nisekoi OVA", 2014, "Magical girls with fruit powers.", "Comedy, Romance", 3, 26));
        catalog.add(new OVA("New Game! OVA", 2017, "Graphic design team takes a vacation to the mountains.", "Comedy", 1, 22));
        catalog.add(new OVA("Noragami OVA", 2016, "Supernaturals cause a lot of issues.", "Supernatural", 2, 24));


        catalog.add(new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115));
        catalog.add(new Movie("Wolf Children", 2012, "A mother taking care of her unusual children.", "Slice of Life, Supernatural", 117));
        catalog.add(new Movie("Spirited Away", 2001, "A girl gets 'spirited away' into another world.", "Adventure, Fantasy", 124));
        catalog.add(new Movie("Weathering with You", 2019, "One day weird weather phenomenon strikes Tokyo.", "Drama, Supernatural", 112));

        Scanner scanner = new Scanner(System.in);

        new Menu(watchList, catalog, storage, scanner).run();

    }

}