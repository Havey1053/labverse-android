package com.example.labverse.ui.reading;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;
import com.example.labverse.data.model.ReadingList;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class ReadingListDashboardActivity extends AppCompatActivity {

    @Inject
    FirebaseAuth auth;

    @Inject
    FirebaseFirestore firestore;

    private TextView tabMyLists;
    private TextView tabSharedLists;
    private TextView tabJournalClubs;
    private View tabIndicator;
    private LinearLayout containerReadingLists;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_reading_list_dashboard);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupTabListeners();
        initializeMockData();
        loadReadingListsForTab(0);
    }

    private void initViews() {
        tabMyLists = findViewById(R.id.tab_my_lists);
        tabSharedLists = findViewById(R.id.tab_shared_lists);
        tabJournalClubs = findViewById(R.id.tab_journal_clubs);
        tabIndicator = findViewById(R.id.tab_indicator);
        containerReadingLists = findViewById(R.id.container_reading_lists);

        findViewById(R.id.settings_icon).setOnClickListener(v -> {
        });

        findViewById(R.id.search_icon).setOnClickListener(v -> {
        });
    }

    private void setupTabListeners() {
        tabMyLists.setOnClickListener(v -> selectTab(0));
        tabSharedLists.setOnClickListener(v -> selectTab(1));
        tabJournalClubs.setOnClickListener(v -> selectTab(2));
    }

    private void selectTab(int position) {
        tabMyLists.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabSharedLists.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabJournalClubs.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabMyLists.setTypeface(null, android.graphics.Typeface.NORMAL);
        tabSharedLists.setTypeface(null, android.graphics.Typeface.NORMAL);
        tabJournalClubs.setTypeface(null, android.graphics.Typeface.NORMAL);

        switch (position) {
            case 0:
                tabMyLists.setTextColor(getResources().getColor(R.color.primary_blue));
                tabMyLists.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case 1:
                tabSharedLists.setTextColor(getResources().getColor(R.color.primary_blue));
                tabSharedLists.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case 2:
                tabJournalClubs.setTextColor(getResources().getColor(R.color.primary_blue));
                tabJournalClubs.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
        }

        animateTabIndicator(position);
        loadReadingListsForTab(position);
    }

    private void animateTabIndicator(int position) {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int tabWidth = screenWidth / 3;
        int targetX = position * tabWidth;

        android.view.ViewGroup.LayoutParams params = tabIndicator.getLayoutParams();
        params.width = tabWidth;
        tabIndicator.setLayoutParams(params);

        tabIndicator.animate()
                .translationX(targetX)
                .setDuration(200)
                .start();
    }

    private void initializeMockData() {
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        firestore.collection("reading_lists")
                .limit(1)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        createMockReadingListData(userId);
                    }
                });
    }

    private void createMockReadingListData(String userId) {
        // Mock data 1: AI Ethics Reading
        ReadingList list1 = new ReadingList(
                "rl1",
                "AI Ethics Reading",
                "A collection of papers on AI ethics and responsible AI development",
                Arrays.asList("AI", "Ethics"),
                "Private",
                Arrays.asList("paper1", "paper2", "paper3", "paper4", "paper5", "paper6", "paper7", "paper8", "paper9", "paper10", "paper11", "paper12"),
                true,
                true,
                false,
                userId,
                "2024-09-01",
                "2024-11-08"
        );
        list1.setProgressPercentage(20);
        saveReadingListToFirestore(list1);

        // Mock data 2: Deep Learning Papers
        ReadingList list2 = new ReadingList(
                "rl2",
                "Deep Learning Papers",
                "Latest research papers on deep learning and neural networks",
                Arrays.asList("MachineLearning", "DeepLearning"),
                "Shared",
                Arrays.asList("paper1", "paper2", "paper3", "paper4", "paper5", "paper6", "paper7", "paper8"),
                true,
                true,
                true,
                userId,
                "2024-10-01",
                "2024-11-08"
        );
        list2.setProgressPercentage(50);
        saveReadingListToFirestore(list2);

        // Mock data 3: NLP Transformers
        ReadingList list3 = new ReadingList(
                "rl3",
                "NLP Transformers",
                "Papers on transformer architectures in natural language processing",
                Arrays.asList("NLP", "Transformers"),
                "Private",
                Arrays.asList("paper1", "paper2", "paper3", "paper4", "paper5"),
                false,
                true,
                false,
                userId,
                "2024-10-15",
                "2024-11-08"
        );
        list3.setProgressPercentage(80);
        saveReadingListToFirestore(list3);

        // Mock data 4: Computer Vision
        ReadingList list4 = new ReadingList(
                "rl4",
                "Computer Vision",
                "Research papers on computer vision and image recognition",
                Arrays.asList("ComputerVision", "ImageRecognition"),
                "Shared",
                Arrays.asList("paper1", "paper2", "paper3", "paper4", "paper5", "paper6", "paper7", "paper8", "paper9", "paper10", "paper11", "paper12", "paper13", "paper14", "paper15"),
                true,
                true,
                false,
                userId,
                "2024-05-01",
                "2024-11-08"
        );
        list4.setProgressPercentage(100);
        saveReadingListToFirestore(list4);

        // Mock data 5: Weekly Journal Club
        ReadingList list5 = new ReadingList(
                "rl5",
                "Weekly Journal Club",
                "Papers for weekly journal club discussions",
                Arrays.asList("Discussion", "Review"),
                "Shared",
                Arrays.asList("paper1", "paper2", "paper3", "paper4", "paper5", "paper6", "paper7", "paper8", "paper9", "paper10"),
                true,
                true,
                true,
                "user2", // Different owner for shared list
                "2024-11-01",
                "2024-11-08"
        );
        list5.setProgressPercentage(30);
        saveReadingListToFirestore(list5);
    }

    private void saveReadingListToFirestore(ReadingList readingList) {
        Map<String, Object> listMap = new HashMap<>();
        listMap.put("listId", readingList.getListId());
        listMap.put("name", readingList.getName());
        listMap.put("description", readingList.getDescription());
        listMap.put("tags", readingList.getTags());
        listMap.put("sharingOption", readingList.getSharingOption());
        listMap.put("selectedPapers", readingList.getSelectedPapers());
        listMap.put("allowComments", readingList.isAllowComments());
        listMap.put("trackReadingProgress", readingList.isTrackReadingProgress());
        listMap.put("setReadingDeadlines", readingList.isSetReadingDeadlines());
        listMap.put("ownerId", readingList.getOwnerId());
        listMap.put("createdAt", readingList.getCreatedAt());
        listMap.put("updatedAt", readingList.getUpdatedAt());
        listMap.put("totalPapers", readingList.getTotalPapers());
        listMap.put("progressPercentage", readingList.getProgressPercentage());

        firestore.collection("reading_lists")
                .document(readingList.getListId())
                .set(listMap);
    }

    private void loadReadingListsForTab(int position) {
        containerReadingLists.removeAllViews();
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        if (position == 0) {
            // My Lists - load lists owned by current user
            firestore.collection("reading_lists")
                    .whereEqualTo("ownerId", userId)
                    .get()
                    .addOnSuccessListener(snapshot -> {
                        if (snapshot.isEmpty()) {
                            showEmptyMessage("No reading lists found. Create your first list!");
                        } else {
                            for (QueryDocumentSnapshot doc : snapshot) {
                                ReadingList readingList = createReadingListFromSnapshot(doc);
                                addReadingListCard(readingList);
                            }
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Failed to load reading lists: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else if (position == 1) {
            // Shared Lists - load lists with sharingOption = "Shared" or "Public"
            firestore.collection("reading_lists")
                    .whereIn("sharingOption", Arrays.asList("Shared", "Public"))
                    .get()
                    .addOnSuccessListener(snapshot -> {
                        if (snapshot.isEmpty()) {
                            showEmptyMessage("No shared reading lists found.");
                        } else {
                            for (QueryDocumentSnapshot doc : snapshot) {
                                ReadingList readingList = createReadingListFromSnapshot(doc);
                                addReadingListCard(readingList);
                            }
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Failed to load shared lists: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        } else {
            // Journal Clubs - load lists with specific tags or type
            firestore.collection("reading_lists")
                    .whereArrayContains("tags", "Discussion")
                    .get()
                    .addOnSuccessListener(snapshot -> {
                        if (snapshot.isEmpty()) {
                            showEmptyMessage("No journal clubs found.");
                        } else {
                            for (QueryDocumentSnapshot doc : snapshot) {
                                ReadingList readingList = createReadingListFromSnapshot(doc);
                                addReadingListCard(readingList);
                            }
                        }
                    })
                    .addOnFailureListener(e -> {
                        Toast.makeText(this, "Failed to load journal clubs: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    });
        }
    }

    private ReadingList createReadingListFromSnapshot(QueryDocumentSnapshot doc) {
        ReadingList readingList = new ReadingList();
        readingList.setListId(doc.getId());
        readingList.setName(doc.getString("name"));
        readingList.setDescription(doc.getString("description"));
        readingList.setTags((List<String>) doc.get("tags"));
        readingList.setSharingOption(doc.getString("sharingOption"));
        readingList.setSelectedPapers((List<String>) doc.get("selectedPapers"));
        readingList.setAllowComments(Boolean.TRUE.equals(doc.getBoolean("allowComments")));
        readingList.setTrackReadingProgress(Boolean.TRUE.equals(doc.getBoolean("trackReadingProgress")));
        readingList.setSetReadingDeadlines(Boolean.TRUE.equals(doc.getBoolean("setReadingDeadlines")));
        readingList.setOwnerId(doc.getString("ownerId"));
        readingList.setCreatedAt(doc.getString("createdAt"));
        readingList.setUpdatedAt(doc.getString("updatedAt"));
        readingList.setTotalPapers(doc.getLong("totalPapers") != null ? doc.getLong("totalPapers").intValue() : 0);
        readingList.setProgressPercentage(doc.getLong("progressPercentage") != null ? doc.getLong("progressPercentage").intValue() : 0);
        return readingList;
    }

    private void showEmptyMessage(String message) {
        TextView emptyMsg = new TextView(this);
        emptyMsg.setText(message);
        emptyMsg.setTextSize(16);
        emptyMsg.setPadding(32, 64, 32, 64);
        emptyMsg.setGravity(android.view.Gravity.CENTER);
        emptyMsg.setTextColor(getResources().getColor(R.color.text_secondary));
        containerReadingLists.addView(emptyMsg);
    }

    private void addReadingListCard(ReadingList readingList) {
        View card = getLayoutInflater().inflate(R.layout.item_reading_list, containerReadingLists, false);

        TextView tvTitle = card.findViewById(R.id.tv_list_title);
        TextView tvMetadata1 = card.findViewById(R.id.tv_metadata_line1);
        TextView tvMetadata2 = card.findViewById(R.id.tv_metadata_line2);
        TextView tvProgress = card.findViewById(R.id.tv_progress_percentage);
        ProgressBar progressBar = card.findViewById(R.id.progress_bar);
        Button btnPrimary = card.findViewById(R.id.btn_primary);
        Button btnSecondary = card.findViewById(R.id.btn_secondary);

        // Set title
        tvTitle.setText(readingList.getName());

        // Build metadata line 1: Sharing option + tags
        StringBuilder metadata1 = new StringBuilder();
        metadata1.append(readingList.getSharingOption());
        if (readingList.getTags() != null && !readingList.getTags().isEmpty()) {
            metadata1.append(" · ");
            for (int i = 0; i < readingList.getTags().size(); i++) {
                if (i > 0) metadata1.append(" ");
                metadata1.append("#").append(readingList.getTags().get(i));
            }
        }
        tvMetadata1.setText(metadata1.toString());

        // Build metadata line 2: Paper count + created date
        String metadata2 = String.format(Locale.getDefault(), "%d papers · Created %s", 
                readingList.getTotalPapers(), formatDate(readingList.getCreatedAt()));
        tvMetadata2.setText(metadata2);

        // Set progress
        int progress = readingList.getProgressPercentage();
        tvProgress.setText(progress + "%");
        progressBar.setProgress(progress);

        // Set button texts based on sharing option and ownership
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";
        if (userId.equals(readingList.getOwnerId())) {
            // Owned by current user
            btnPrimary.setText("Continue");
            btnSecondary.setText("Edit");
        } else if ("Shared".equals(readingList.getSharingOption()) || "Public".equals(readingList.getSharingOption())) {
            // Shared/Public list
            btnPrimary.setText("View");
            btnSecondary.setText("Copy");
        } else {
            // Journal club
            btnPrimary.setText("Join");
            btnSecondary.setText("Details");
        }

        containerReadingLists.addView(card);
    }

    private String formatDate(String dateStr) {
        if (dateStr == null || dateStr.isEmpty()) {
            return "recently";
        }
        // Simple date formatting - can be enhanced later
        // Format: "YYYY-MM-DD" -> "X months ago" or "X weeks ago"
        try {
            String[] parts = dateStr.split("-");
            if (parts.length == 3) {
                int year = Integer.parseInt(parts[0]);
                int month = Integer.parseInt(parts[1]);
                int day = Integer.parseInt(parts[2]);
                
                // Calculate months ago (simplified)
                java.util.Calendar now = java.util.Calendar.getInstance();
                java.util.Calendar then = java.util.Calendar.getInstance();
                then.set(year, month - 1, day);
                
                long diffInMillis = now.getTimeInMillis() - then.getTimeInMillis();
                long diffInDays = diffInMillis / (1000 * 60 * 60 * 24);
                
                if (diffInDays < 7) {
                    return diffInDays + " days ago";
                } else if (diffInDays < 30) {
                    long weeks = diffInDays / 7;
                    return weeks + (weeks == 1 ? " week ago" : " weeks ago");
                } else {
                    long months = diffInDays / 30;
                    return months + (months == 1 ? " month ago" : " months ago");
                }
            }
        } catch (Exception e) {
            // Fallback
        }
        return dateStr;
    }
}