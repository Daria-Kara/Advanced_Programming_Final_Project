package com.example.final_project;

import java.util.ArrayList;
import java.util.List;

public class WatchList {
    private List<WatchListEntry> entries;

    public WatchList() {
        this.entries = new ArrayList<>();
    }

    public void addAnime (Anime anime) throws DuplicateAnimeException {
        for (WatchListEntry entry: entries) {
            if (entry.getAnime().getTitle().equalsIgnoreCase(anime.getTitle())) {
                throw new DuplicateAnimeException("This anime is already in your list.", anime.getTitle());
            }
        }
        WatchListEntry newEntry = new WatchListEntry(anime);
        entries.add(newEntry);

    }

    public WatchListEntry searchByTitle (String title) throws AnimeNotFoundException {
        for (WatchListEntry entry : entries) {
            if (entry.getAnime().getTitle().equalsIgnoreCase(title)) {
                return entry;
            }
        }
        throw new AnimeNotFoundException("This anime is not found.", title);
    }

    public void removeAnime (String title) throws AnimeNotFoundException {
        WatchListEntry entry = searchByTitle(title);
        entries.remove(entry);
    }

    public List<WatchListEntry> getEntries() {
        return entries;
    }
}