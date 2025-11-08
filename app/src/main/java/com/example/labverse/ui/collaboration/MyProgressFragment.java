package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.ReadingProgress;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class MyProgressFragment extends Fragment {

    @Inject
    FirebaseAuth auth;

    @Inject
    FirebaseFirestore firestore;

    private TextView papersReadCount;
    private TextView currentlyReadingCount;
    private TextView totalReadingTime;
    private RecyclerView continueReadingRecyclerView;
    private List<ReadingProgress> readingList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_my_progress, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        initializeMockData();
        loadProgressData();
    }

    private void initializeViews(View view) {
        papersReadCount = view.findViewById(R.id.papers_read_count);
        currentlyReadingCount = view.findViewById(R.id.currently_reading_count);
        totalReadingTime = view.findViewById(R.id.total_reading_time);
        continueReadingRecyclerView = view.findViewById(R.id.continue_reading_recycler_view);
    }

    private void initializeMockData() {
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        firestore.collection("reading_progress")
                .whereEqualTo("userId", userId)
                .limit(1)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        createMockProgressData(userId);
                    }
                });
    }

    private void createMockProgressData(String userId) {
        List<ReadingProgress> mockData = new ArrayList<>();
        mockData.add(new ReadingProgress("rp1", userId, "p1", "reading", 45, 120, 37, "2024-01-15", null, "2024-11-05"));
        mockData.add(new ReadingProgress("rp2", userId, "p2", "unread", 0, 85, 0, null, null, null));
        mockData.add(new ReadingProgress("rp3", userId, "p3", "reading", 20, 50, 40, "2024-02-10", null, "2024-11-04"));
        mockData.add(new ReadingProgress("rp4", userId, "p4", "completed", 100, 100, 100, "2024-01-01", "2024-11-01", "2024-11-01"));
        mockData.add(new ReadingProgress("rp5", userId, "p5", "reading", 30, 75, 40, "2024-03-01", null, "2024-11-03"));
        mockData.add(new ReadingProgress("rp6", userId, "p6", "completed", 25, 25, 100, "2024-01-20", "2024-11-06", "2024-11-06"));
        mockData.add(new ReadingProgress("rp7", userId, "p7", "completed", 60, 60, 100, "2024-02-15", "2024-11-05", "2024-11-05"));

        for (ReadingProgress progress : mockData) {
            Map<String, Object> progressMap = new HashMap<>();
            progressMap.put("progressId", progress.getProgressId());
            progressMap.put("userId", progress.getUserId());
            progressMap.put("paperId", progress.getPaperId());
            progressMap.put("status", progress.getStatus());
            progressMap.put("currentPage", progress.getCurrentPage());
            progressMap.put("totalPages", progress.getTotalPages());
            progressMap.put("progressPercentage", progress.getProgressPercentage());
            progressMap.put("startedAt", progress.getStartedAt());
            progressMap.put("completedAt", progress.getCompletedAt());
            progressMap.put("lastReadAt", progress.getLastReadAt());

            firestore.collection("reading_progress")
                    .document(progress.getProgressId())
                    .set(progressMap);
        }
    }

    private void loadProgressData() {
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        firestore.collection("reading_progress")
                .whereEqualTo("userId", userId)
                .get()
                .addOnSuccessListener(snapshot -> {
                    int papersRead = 0;
                    int currentlyReading = 0;
                    double totalHours = 0.0;
                    readingList.clear();

                    for (QueryDocumentSnapshot doc : snapshot) {
                        String status = doc.getString("status");
                        int progressPercentage = doc.getLong("progressPercentage") != null ? doc.getLong("progressPercentage").intValue() : 0;
                        int totalPages = doc.getLong("totalPages") != null ? doc.getLong("totalPages").intValue() : 0;
                        int currentPage = doc.getLong("currentPage") != null ? doc.getLong("currentPage").intValue() : 0;

                        if ("completed".equals(status)) {
                            papersRead++;
                            totalHours += (totalPages * 2.0 / 60.0); // Estimate reading time: 1 page = 2 minutes
                        } else if ("reading".equals(status)) {
                            currentlyReading++;
                            readingList.add(createReadingProgressFromSnapshot(doc));
                        }
                    }

                    if (papersReadCount != null) {
                        papersReadCount.setText(String.valueOf(papersRead));
                    }
                    if (currentlyReadingCount != null) {
                        currentlyReadingCount.setText(String.valueOf(currentlyReading));
                    }
                    if (totalReadingTime != null) {
                        totalReadingTime.setText(String.format(Locale.getDefault(), "%.1fh", totalHours));
                    }
                    updateContinueReadingCards();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(requireContext(), "Failed to load progress data", Toast.LENGTH_SHORT).show();
                });
    }

    private ReadingProgress createReadingProgressFromSnapshot(QueryDocumentSnapshot doc) {
        return new ReadingProgress(
                doc.getId(),
                doc.getString("userId"),
                doc.getString("paperId"),
                doc.getString("status"),
                doc.getLong("currentPage") != null ? doc.getLong("currentPage").intValue() : 0,
                doc.getLong("totalPages") != null ? doc.getLong("totalPages").intValue() : 0,
                doc.getLong("progressPercentage") != null ? doc.getLong("progressPercentage").intValue() : 0,
                doc.getString("startedAt"),
                doc.getString("completedAt"),
                doc.getString("lastReadAt")
        );
    }

    private void updateContinueReadingCards() {
        // TODO: Implement RecyclerView adapter for continue reading cards
        if (continueReadingRecyclerView != null) {
            continueReadingRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            // continueReadingRecyclerView.setAdapter(new ContinueReadingAdapter(readingList));
        }
    }
}

