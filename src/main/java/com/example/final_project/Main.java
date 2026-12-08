package com.example.final_project;

public class Main {
    public static void main(String[] args) {
        Movie m1 = new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115);
        TVSeries t1 = new TVSeries("Ao no Hako", 2024, "Girl playing badminton, boy playing basketball.", "Romance", 24, 20);
        OVA o1 = new OVA("Kekkai Sensen: Ousama no Restaurant no Ousama", 2016, "A lot of fights.", "Action", 1, 20);

        System.out.println(m1.getTitle());
        System.out.println(m1.getYear());
        System.out.println(m1.getSynopsis());
        System.out.println(m1.getGenres());
        System.out.println(m1.getRuntimeInMinutes());
        System.out.println(m1.getTotalDuration());

        System.out.println(t1.getTitle());
        System.out.println(t1.getYear());
        System.out.println(t1.getSynopsis());
        System.out.println(t1.getGenres());
        System.out.println(t1.getEpisodes());
        System.out.println(t1.getEpisodeLength());
        System.out.println(t1.getTotalDuration());

        System.out.println(o1.getTitle());
        System.out.println(o1.getYear());
        System.out.println(o1.getSynopsis());
        System.out.println(o1.getGenres());
        System.out.println(o1.getEpisodes());
        System.out.println(o1.getEpisodeLength());
        System.out.println(o1.getTotalDuration());
    }
}