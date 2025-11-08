package com.example.labverse.data.model;

import java.util.List;

public class ReadingList {
    private String listId;
    private String name;
    private String description;
    private List<String> tags;
    private String sharingOption; // "Private", "Shared", "Public"
    private List<String> selectedPapers; // List of paper IDs
    private boolean allowComments;
    private boolean trackReadingProgress;
    private boolean setReadingDeadlines;
    private String ownerId;
    private String createdAt;
    private String updatedAt;
    private int totalPapers;
    private int progressPercentage; // 0-100

    public ReadingList() {
        // Default constructor for Firestore
    }

    public ReadingList(String listId, String name, String description, List<String> tags,
                      String sharingOption, List<String> selectedPapers, boolean allowComments,
                      boolean trackReadingProgress, boolean setReadingDeadlines, String ownerId,
                      String createdAt, String updatedAt) {
        this.listId = listId;
        this.name = name;
        this.description = description;
        this.tags = tags;
        this.sharingOption = sharingOption;
        this.selectedPapers = selectedPapers;
        this.allowComments = allowComments;
        this.trackReadingProgress = trackReadingProgress;
        this.setReadingDeadlines = setReadingDeadlines;
        this.ownerId = ownerId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.totalPapers = selectedPapers != null ? selectedPapers.size() : 0;
        this.progressPercentage = 0;
    }

    public String getListId() {
        return listId;
    }

    public void setListId(String listId) {
        this.listId = listId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public String getSharingOption() {
        return sharingOption;
    }

    public void setSharingOption(String sharingOption) {
        this.sharingOption = sharingOption;
    }

    public List<String> getSelectedPapers() {
        return selectedPapers;
    }

    public void setSelectedPapers(List<String> selectedPapers) {
        this.selectedPapers = selectedPapers;
        this.totalPapers = selectedPapers != null ? selectedPapers.size() : 0;
    }

    public boolean isAllowComments() {
        return allowComments;
    }

    public void setAllowComments(boolean allowComments) {
        this.allowComments = allowComments;
    }

    public boolean isTrackReadingProgress() {
        return trackReadingProgress;
    }

    public void setTrackReadingProgress(boolean trackReadingProgress) {
        this.trackReadingProgress = trackReadingProgress;
    }

    public boolean isSetReadingDeadlines() {
        return setReadingDeadlines;
    }

    public void setSetReadingDeadlines(boolean setReadingDeadlines) {
        this.setReadingDeadlines = setReadingDeadlines;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getTotalPapers() {
        return totalPapers;
    }

    public void setTotalPapers(int totalPapers) {
        this.totalPapers = totalPapers;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(int progressPercentage) {
        this.progressPercentage = progressPercentage;
    }
}

