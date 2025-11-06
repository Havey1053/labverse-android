package com.example.labverse.data.model;

public class Assignment {
    private String assignmentId;
    private String paperId;
    private String collectionId;
    private String assignedBy; // PI user_id
    private String assignedTo; // user_id
    private String priority; // "low", "medium", "high", "critical"
    private String dueDate;
    private String assignmentNotes;
    private String assignedAt;
    private boolean isCompleted;
    private String completedAt;

    public Assignment(String assignmentId, String paperId, String collectionId, 
                     String assignedBy, String assignedTo, String priority, 
                     String dueDate, String assignmentNotes, String assignedAt, 
                     boolean isCompleted, String completedAt) {
        this.assignmentId = assignmentId;
        this.paperId = paperId;
        this.collectionId = collectionId;
        this.assignedBy = assignedBy;
        this.assignedTo = assignedTo;
        this.priority = priority;
        this.dueDate = dueDate;
        this.assignmentNotes = assignmentNotes;
        this.assignedAt = assignedAt;
        this.isCompleted = isCompleted;
        this.completedAt = completedAt;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getPaperId() {
        return paperId;
    }

    public void setPaperId(String paperId) {
        this.paperId = paperId;
    }

    public String getCollectionId() {
        return collectionId;
    }

    public void setCollectionId(String collectionId) {
        this.collectionId = collectionId;
    }

    public String getAssignedBy() {
        return assignedBy;
    }

    public void setAssignedBy(String assignedBy) {
        this.assignedBy = assignedBy;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getAssignmentNotes() {
        return assignmentNotes;
    }

    public void setAssignmentNotes(String assignmentNotes) {
        this.assignmentNotes = assignmentNotes;
    }

    public String getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(String assignedAt) {
        this.assignedAt = assignedAt;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    public String getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(String completedAt) {
        this.completedAt = completedAt;
    }
}

