package com.example.labverse.data.model;

import java.util.List;

public class Citation {
    private List<String> authors;
    private String title;
    private String journal;
    private String venueShort;
    private String volume;
    private int year;
    private String doi;

    public Citation(List<String> authors, String title, String journal, String venueShort, String volume, int year, String doi) {
        this.authors = authors;
        this.title = title;
        this.journal = journal;
        this.venueShort = venueShort;
        this.volume = volume;
        this.year = year;
        this.doi = doi;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getTitle() {
        return title;
    }

    public String getJournal() {
        return journal;
    }

    public String getVenueShort() {
        return venueShort;
    }

    public String getVolume() {
        return volume;
    }

    public int getYear() {
        return year;
    }

    public String getDoi() {
        return doi;
    }
}
