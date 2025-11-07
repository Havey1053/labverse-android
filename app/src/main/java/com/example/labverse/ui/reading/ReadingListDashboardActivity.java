package com.example.labverse.ui.reading;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;

public class ReadingListDashboardActivity extends AppCompatActivity {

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

    private void loadReadingListsForTab(int position) {
        containerReadingLists.removeAllViews();

        if (position == 0) {
            addReadingListCard("AI Ethics Reading", "Private · #AI #Ethics", "12 papers · Created 2 months ago", 20, "Continue", "Edit");
            addReadingListCard("Deep Learning Papers", "Shared · #MachineLearning #DeepLearning", "8 papers · Created 1 month ago", 50, "Share", "Review");
            addReadingListCard("NLP Transformers", "Private · #NLP #Transformers", "5 papers · Created 3 weeks ago", 80, "Manage", "Stats");
            addReadingListCard("Computer Vision", "Shared · #ComputerVision #ImageRecognition", "15 papers · Created 6 months ago", 100, "View", "Copy");
        } else if (position == 1) {
            addReadingListCard("Deep Learning Papers", "Shared · #MachineLearning #DeepLearning", "8 papers · Created 1 month ago", 50, "Share", "Review");
            addReadingListCard("Computer Vision", "Shared · #ComputerVision #ImageRecognition", "15 papers · Created 6 months ago", 100, "View", "Copy");
        } else {
            addReadingListCard("Weekly Journal Club", "Shared · #Discussion #Review", "10 papers · Created 1 week ago", 30, "Join", "Details");
        }
    }

    private void addReadingListCard(String title, String metadata1, String metadata2, int progress, String primaryBtn, String secondaryBtn) {
        View card = getLayoutInflater().inflate(R.layout.item_reading_list, containerReadingLists, false);

        TextView tvTitle = card.findViewById(R.id.tv_list_title);
        TextView tvMetadata1 = card.findViewById(R.id.tv_metadata_line1);
        TextView tvMetadata2 = card.findViewById(R.id.tv_metadata_line2);
        TextView tvProgress = card.findViewById(R.id.tv_progress_percentage);
        ProgressBar progressBar = card.findViewById(R.id.progress_bar);
        Button btnPrimary = card.findViewById(R.id.btn_primary);
        Button btnSecondary = card.findViewById(R.id.btn_secondary);

        tvTitle.setText(title);
        tvMetadata1.setText(metadata1);
        tvMetadata2.setText(metadata2);
        tvProgress.setText(progress + "%");
        progressBar.setProgress(progress);
        btnPrimary.setText(primaryBtn);
        btnSecondary.setText(secondaryBtn);

        containerReadingLists.addView(card);
    }
}