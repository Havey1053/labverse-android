package com.example.labverse.data.model;

import java.util.List;

/**
 * Model cho một bài báo khoa học.
 */
public class Paper {
    private String id;
    private String title;
    private List<String> authors;
    private String journal;
    private int year;
    private List<String> tags;
    private PaperStatus status;

    public Paper(String id, String title, List<String> authors, String journal, int year, List<String> tags, PaperStatus status) {
        this.id = id;
        this.title = title;
        this.authors = authors;
        this.journal = journal;
        this.year = year;
        this.tags = tags;
        this.status = status;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public List<String> getAuthors() { return authors; }
    public String getJournal() { return journal; }
    public int getYear() { return year; }
    public List<String> getTags() { return tags; }
    public PaperStatus getStatus() { return status; }
}