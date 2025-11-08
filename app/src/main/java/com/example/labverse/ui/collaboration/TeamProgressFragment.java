package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.labverse.R;
import com.example.labverse.data.model.ReadingProgress;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class TeamProgressFragment extends Fragment {

    @Inject
    FirebaseAuth auth;

    @Inject
    FirebaseFirestore firestore;

    private TextView activeMembersCount;
    private TextView papersCompletedCount;
    private TextView currentlyReadingCount;
    private TextView papersOverdueCount;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_team_progress, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initializeViews(view);
        setupClickListeners(view);
        initializeMockData();
        loadTeamProgressData();
    }

    private void initializeViews(View view) {
        activeMembersCount = view.findViewById(R.id.active_members_count);
        papersCompletedCount = view.findViewById(R.id.papers_completed_count);
        currentlyReadingCount = view.findViewById(R.id.currently_reading_count);
        papersOverdueCount = view.findViewById(R.id.papers_overdue_count);
    }

    private void initializeMockData() {
        firestore.collection("reading_progress")
                .limit(1)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        createMockTeamProgressData();
                    }
                });
    }

    private void createMockTeamProgressData() {
        String[] userIds = {"user1", "user2", "user3", "user4"};

        for (String userId : userIds) {
            List<ReadingProgress> mockData = new ArrayList<>();
            mockData.add(new ReadingProgress("rp_" + userId + "_1", userId, "p1", "completed", 100, 100, 100, "2024-01-15", "2024-11-05", "2024-11-05"));
            mockData.add(new ReadingProgress("rp_" + userId + "_2", userId, "p2", "reading", 45, 85, 52, "2024-02-10", null, "2024-11-04"));
            mockData.add(new ReadingProgress("rp_" + userId + "_3", userId, "p3", "completed", 50, 50, 100, "2024-03-01", "2024-11-03", "2024-11-03"));
            mockData.add(new ReadingProgress("rp_" + userId + "_4", userId, "p4", "reading", 20, 75, 26, "2024-01-20", null, "2024-11-06"));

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
    }

    private void loadTeamProgressData() {
        firestore.collection("reading_progress")
                .get()
                .addOnSuccessListener(snapshot -> {
                    int activeMembers = 0;
                    int papersCompleted = 0;
                    int currentlyReading = 0;
                    int papersOverdue = 0;
                    Map<String, Boolean> userMap = new HashMap<>();

                    for (QueryDocumentSnapshot doc : snapshot) {
                        String userId = doc.getString("userId");
                        String status = doc.getString("status");

                        if (userId != null && !userMap.containsKey(userId)) {
                            userMap.put(userId, true);
                            activeMembers++;
                        }

                        if ("completed".equals(status)) {
                            papersCompleted++;
                        } else if ("reading".equals(status)) {
                            currentlyReading++;
                        } else if ("on_hold".equals(status)) {
                            papersOverdue++;
                        }
                    }

                    if (activeMembersCount != null) {
                        activeMembersCount.setText(String.valueOf(activeMembers));
                    }
                    if (papersCompletedCount != null) {
                        papersCompletedCount.setText(String.valueOf(papersCompleted));
                    }
                    if (currentlyReadingCount != null) {
                        currentlyReadingCount.setText(String.valueOf(currentlyReading));
                    }
                    if (papersOverdueCount != null) {
                        papersOverdueCount.setText(String.valueOf(papersOverdue));
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(requireContext(), "Failed to load team progress data", Toast.LENGTH_SHORT).show();
                });
    }

    private void setupClickListeners(View view) {
        Button sendRemindersButton = view.findViewById(R.id.send_reminders_button);
        if (sendRemindersButton != null) {
            sendRemindersButton.setOnClickListener(v -> {
                Toast.makeText(requireContext(), "Send Reminders clicked", Toast.LENGTH_SHORT).show();
            });
        }

        Button exportButton = view.findViewById(R.id.export_button);
        if (exportButton != null) {
            exportButton.setOnClickListener(v -> {
                Toast.makeText(requireContext(), "Export clicked", Toast.LENGTH_SHORT).show();
            });
        }
    }
}

