package com.example.labverse.data.model;


public enum PaperStatus {
    UNREAD("Unread"),
    READING("Reading"),
    COMPLETED("Completed");

    private final String displayName;

    PaperStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}