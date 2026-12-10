package com.example.final_project;

import java.util.ArrayList;
import java.util.List;

public class WatchList {
    private List<WatchListEntry> entries;

    public WatchList() {
        this.entries = new ArrayList<>();
    }

    public void addAnime (Anime anime) throws DuplicateAnimeException {
        for (List<WatchListEntry> entry: entries) {
            if ((entries.getAnime().getTitle()).equalsIgnoreCase) {
                throw new DuplicateAnimeException("This anime is already in your list.");
            }
        }
        List<WatchListEntry> anime = new WatchListEntry(anime);
        this.entries = entries;
    }

    public WatchListEntry searchByTitle (String title) throws AnimeNotFoundException {
        for (List<WatchListEntry> entry : entries) {
            if ((entries.getAnime().getTitle()).equalsIgnoreCase) {
                this.entries = entries;
            }
        }
        throw new AnimeNotFoundException("This anime is not found.");
    }

    public void removeAnime (String title) throws AnimeNotFoundException {
        searchByTitle(title);
        entries.remove(title);
        if (//title doesn't exist) {

        throw new AnimeNotFoundException("This anime is not found.");
    }

    public List<WatchListEntry> getEntries() {
        return entries;
    }
}