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
    }
}