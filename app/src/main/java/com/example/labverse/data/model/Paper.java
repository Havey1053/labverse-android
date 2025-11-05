package com.example.labverse.data.model;

import java.util.List;

public class Paper {
    private String title;
    private List<String> authors;
    private String journal;
    private String doi;
    private List<String> tags;
    private int readingStatus;
    private String priority;
    private String dueDate;
    private String abstractText;

    public Paper(String title, List<String> authors, String journal, String doi, List<String> tags, int readingStatus, String priority, String dueDate, String abstractText) {
        this.title = title;
        this.authors = authors;
        this.journal = journal;
        this.doi = doi;
        this.tags = tags;
        this.readingStatus = readingStatus;
        this.priority = priority;
        this.dueDate = dueDate;
        this.abstractText = abstractText;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getAuthors() {
        return authors;
    }

    public String getJournal() {
        return journal;
    }

    public String getDoi() {
        return doi;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getReadingStatus() {
        return readingStatus;
    }

    public String getPriority() {
        return priority;
    }

    public String getDueDate() {
        return dueDate;
    }



    public String getAbstractText() {
        return abstractText;
    }
}
