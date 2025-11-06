package com.example.labverse.repository;

import com.example.labverse.data.model.ReadingProgress;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ReadingProgressRepository {

    private final List<ReadingProgress> MOCK_PROGRESS = new ArrayList<>();
    private final Map<String, ReadingProgress> progressByPaperId = new HashMap<>();

    @Inject
    public ReadingProgressRepository() {
        String userId = "mock_user";
        
        MOCK_PROGRESS.add(new ReadingProgress("rp1", userId, "p1", "reading", 45, 120, 37, "2024-01-15", null, "2024-11-05"));
        MOCK_PROGRESS.add(new ReadingProgress("rp2", userId, "p2", "unread", 0, 85, 0, null, null, null));
        MOCK_PROGRESS.add(new ReadingProgress("rp3", userId, "p3", "reading", 20, 50, 40, "2024-02-10", null, "2024-11-04"));
        MOCK_PROGRESS.add(new ReadingProgress("rp4", userId, "p4", "unread", 0, 100, 0, null, null, null));
        MOCK_PROGRESS.add(new ReadingProgress("rp5", userId, "p5", "reading", 30, 75, 40, "2024-03-01", null, "2024-11-03"));
        MOCK_PROGRESS.add(new ReadingProgress("rp6", userId, "p6", "reading", 15, 25, 60, "2024-01-20", null, "2024-11-06"));
        MOCK_PROGRESS.add(new ReadingProgress("rp7", userId, "p7", "reading", 40, 60, 66, "2024-02-15", null, "2024-11-05"));
        MOCK_PROGRESS.add(new ReadingProgress("rp8", userId, "p8", "unread", 0, 90, 0, null, null, null));
        MOCK_PROGRESS.add(new ReadingProgress("rp9", userId, "p9", "reading", 55, 80, 68, "2024-01-10", null, "2024-11-02"));
        MOCK_PROGRESS.add(new ReadingProgress("rp10", userId, "p10", "unread", 0, 95, 0, null, null, null));
        MOCK_PROGRESS.add(new ReadingProgress("rp11", userId, "p11", "reading", 25, 110, 22, "2024-03-20", null, "2024-11-01"));
        MOCK_PROGRESS.add(new ReadingProgress("rp12", userId, "p12", "reading", 70, 100, 70, "2024-02-01", null, "2024-10-30"));
        MOCK_PROGRESS.add(new ReadingProgress("rp13", userId, "p13", "unread", 0, 120, 0, null, null, null));
        MOCK_PROGRESS.add(new ReadingProgress("rp14", userId, "p14", "reading", 50, 150, 33, "2024-03-15", null, "2024-10-28"));
        MOCK_PROGRESS.add(new ReadingProgress("rp15", userId, "p15", "reading", 35, 70, 50, "2024-01-25", null, "2024-10-25"));
        MOCK_PROGRESS.add(new ReadingProgress("rp16", userId, "p16", "reading", 80, 95, 84, "2024-02-20", null, "2024-10-20"));
        MOCK_PROGRESS.add(new ReadingProgress("rp17", userId, "p17", "unread", 0, 200, 0, null, null, null));

        for (ReadingProgress progress : MOCK_PROGRESS) {
            progressByPaperId.put(progress.getPaperId(), progress);
        }
    }


    public List<ReadingProgress> getAllProgress() {
        return new ArrayList<>(MOCK_PROGRESS);
    }

    public ReadingProgress getProgressForPaper(String paperId) {
        return progressByPaperId.get(paperId);
    }

    public ReadingProgress getProgressForPaperOrDefault(String paperId) {
        ReadingProgress progress = progressByPaperId.get(paperId);
        if (progress == null) {
            // Return default unread progress
            return new ReadingProgress(null, "mock_user", paperId, "unread", 0, 0, 0, null, null, null);
        }
        return progress;
    }

    public List<ReadingProgress> getProgressByStatus(String status) {
        List<ReadingProgress> result = new ArrayList<>();
        for (ReadingProgress progress : MOCK_PROGRESS) {
            if (progress.getStatus().equals(status)) {
                result.add(progress);
            }
        }
        return result;
    }

    public void updateProgress(ReadingProgress progress) {
        for (int i = 0; i < MOCK_PROGRESS.size(); i++) {
            if (MOCK_PROGRESS.get(i).getProgressId().equals(progress.getProgressId())) {
                MOCK_PROGRESS.set(i, progress);
                progressByPaperId.put(progress.getPaperId(), progress);
                break;
            }
        }
    }
}

