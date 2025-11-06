package com.example.labverse.ui.library;

import com.example.labverse.data.model.Assignment;
import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.ReadingProgress;

public class PaperDisplayItem {
    private final Paper paper;
    private final ReadingProgress readingProgress;
    private final Assignment assignment;

    public PaperDisplayItem(Paper paper, ReadingProgress readingProgress, Assignment assignment) {
        this.paper = paper;
        this.readingProgress = readingProgress;
        this.assignment = assignment;
    }

    public Paper getPaper() {
        return paper;
    }

    public ReadingProgress getReadingProgress() {
        return readingProgress;
    }

    public Assignment getAssignment() {
        return assignment;
    }

    public boolean hasReadingProgress() {
        return readingProgress != null;
    }

    public boolean hasAssignment() {
        return assignment != null;
    }
}

