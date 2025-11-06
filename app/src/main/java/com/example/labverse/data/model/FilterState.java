package com.example.labverse.data.model;

import java.util.HashSet;
import java.util.Set;

public class FilterState {

    public static final int DEFAULT_MIN_YEAR = 2008;
    public static final int DEFAULT_MAX_YEAR = 2024;

    private int minYear;
    private int maxYear;
    private Set<String> authors;
    private Set<String> journals;
    private Set<String> keywords;
    private Set<String> statuses; // "unread", "reading", "completed", "on_hold"

    public FilterState(int minYear, int maxYear, Set<String> authors, Set<String> journals, Set<String> keywords, Set<String> statuses) {
        this.minYear = minYear;
        this.maxYear = maxYear;
        this.authors = authors;
        this.journals = journals;
        this.keywords = keywords;
        this.statuses = statuses;
    }

    public static FilterState createDefault() {
        return new FilterState(
                DEFAULT_MIN_YEAR,
                DEFAULT_MAX_YEAR,
                new HashSet<>(),
                new HashSet<>(),
                new HashSet<>(),
                new HashSet<>()
        );
    }

    public boolean isDefault() {
        return minYear == DEFAULT_MIN_YEAR &&
                maxYear == DEFAULT_MAX_YEAR &&
                authors.isEmpty() &&
                journals.isEmpty() &&
                keywords.isEmpty() &&
                statuses.isEmpty();
    }

    public int getMinYear() { return minYear; }
    public int getMaxYear() { return maxYear; }
    public Set<String> getAuthors() { return authors; }
    public Set<String> getJournals() { return journals; }
    public Set<String> getKeywords() { return keywords; }
    public Set<String> getStatuses() { return statuses; }
}