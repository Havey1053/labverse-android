package com.example.labverse.data.model;

public class ReadingProgress {
    private String progressId;
    private String userId;
    private String paperId;
    private String status; // "unread", "reading", "completed", "on_hold"
    private int currentPage;
    private int totalPages;
    private int progressPercentage; // 0-100
    private String startedAt;
    private String completedAt;
    private String lastReadAt;

    public ReadingProgress(String progressId, String userId, String paperId, String status, 
                          int currentPage, int totalPages, int progressPercentage, 
                          String startedAt, String completedAt, String lastReadAt) {
        this.progressId = progressId;
        this.userId = userId;
        this.paperId = paperId;
        this.status = status;
        this.currentPage = currentPage;
        this.totalPages = totalPages;
        this.progressPercentage = progressPercentage;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.lastReadAt = lastReadAt;
    }

    public String getProgressId() {
        return progressId;
    }

    public void setProgressId(String progressId) {
        this.progressId = progressId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPaperId() {
        return paperId;
    }

    public void setPaperId(String paperId) {
        this.paperId = paperId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getProgressPercentage() {
        return progressPercentage;
    }

    public void setProgressPercentage(int progressPercentage) {
        this.progressPercentage = progressPercentage;
    }

    public String getStartedAt() {
        return startedAt;
    }

    public void setStartedAt(String startedAt) {
        this.startedAt = startedAt;
    }

    public String getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(String completedAt) {
        this.completedAt = completedAt;
    }

    public String getLastReadAt() {
        return lastReadAt;
    }

    public void setLastReadAt(String lastReadAt) {
        this.lastReadAt = lastReadAt;
    }
}

