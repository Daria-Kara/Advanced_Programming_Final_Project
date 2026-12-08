package com.example.final_project;

public class Main {
    public static void main(String[] args) {
        Movie m1 = new Movie("One Piece Film: Red", 2022, "Pirate movie.", "Action", 115);
        System.out.println(m1.getTitle());
        System.out.println(m1.getYear());
        System.out.println(m1.getSynopsis());
        System.out.println(m1.getGenres());
        System.out.println(m1.getruntimeInMinutes());
    }
}