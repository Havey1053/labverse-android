package com.example.labverse.ui.discovery;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class DiscoveryFeedActivity extends AppCompatActivity {

    private TextView tabForYou;
    private TextView tabTrending;
    private TextView tabFollowing;
    private View tabIndicator;
    private LinearLayout containerContent;
    private int selectedTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_discovery_feed);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initializeViews();
        setupTabListeners();
        setupHeaderListeners();
        selectTab(0); // Initialize tab selection and indicator
        loadContentForTab(0);
    }

    private void initializeViews() {
        tabForYou = findViewById(R.id.tab_for_you);
        tabTrending = findViewById(R.id.tab_trending);
        tabFollowing = findViewById(R.id.tab_following);
        tabIndicator = findViewById(R.id.tab_indicator);
        containerContent = findViewById(R.id.container_content);
    }

    private void setupTabListeners() {
        tabForYou.setOnClickListener(v -> {
            selectTab(0);
            loadContentForTab(0);
        });

        tabTrending.setOnClickListener(v -> {
            selectTab(1);
            loadContentForTab(1);
        });

        tabFollowing.setOnClickListener(v -> {
            selectTab(2);
            loadContentForTab(2);
        });
    }

    private void setupHeaderListeners() {
        ImageView btnNotifications = findViewById(R.id.btn_notifications);
        ImageView btnSettings = findViewById(R.id.btn_settings);

        if (btnNotifications != null) {
            btnNotifications.setOnClickListener(v -> {
                Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show();
            });
        }

        if (btnSettings != null) {
            btnSettings.setOnClickListener(v -> {
                Toast.makeText(this, "Settings clicked", Toast.LENGTH_SHORT).show();
            });
        }
    }

    private void selectTab(int position) {
        selectedTab = position;

        // Reset all tabs
        tabForYou.setTextColor(getResources().getColor(R.color.text_secondary));
        tabForYou.setTypeface(null, android.graphics.Typeface.NORMAL);
        tabTrending.setTextColor(getResources().getColor(R.color.text_secondary));
        tabTrending.setTypeface(null, android.graphics.Typeface.NORMAL);
        tabFollowing.setTextColor(getResources().getColor(R.color.text_secondary));
        tabFollowing.setTypeface(null, android.graphics.Typeface.NORMAL);

        // Set selected tab
        switch (position) {
            case 0: // For You
                tabForYou.setTextColor(getResources().getColor(R.color.colorPrimary));
                tabForYou.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case 1: // Trending
                tabTrending.setTextColor(getResources().getColor(R.color.colorPrimary));
                tabTrending.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case 2: // Following
                tabFollowing.setTextColor(getResources().getColor(R.color.colorPrimary));
                tabFollowing.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
        }

        updateTabIndicator(position);
    }

    private void updateTabIndicator(int position) {
        tabIndicator.post(() -> {
            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int tabWidth = (screenWidth - 32) / 3; // Minus padding (16dp on each side)
            int targetX = position * tabWidth;

            android.widget.FrameLayout.LayoutParams params =
                (android.widget.FrameLayout.LayoutParams) tabIndicator.getLayoutParams();
            params.width = tabWidth;
            params.leftMargin = targetX;
            tabIndicator.setLayoutParams(params);
        });
    }

    private void loadContentForTab(int position) {
        containerContent.removeAllViews();

        if (position == 0) {
            // For You tab
            addSection("Recommended for you", getRecommendedPapers());
            addSection("Based on your reading history", getHistoryBasedPapers());
            addSection("Your colleagues are reading", getColleaguesPapers());
        } else if (position == 1) {
            // Trending tab
            addSection("Trending Now", getTrendingPapers());
        } else {
            // Following tab
            addSection("From people you follow", getFollowingPapers());
        }
    }

    private void addSection(String sectionTitle, List<PaperItem> papers) {
        // Section Title
        TextView sectionTitleView = new TextView(this);
        sectionTitleView.setText(sectionTitle);
        sectionTitleView.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 18);
        sectionTitleView.setTypeface(null, android.graphics.Typeface.BOLD);
        sectionTitleView.setTextColor(getResources().getColor(R.color.text_primary));
        sectionTitleView.setPadding(0, 24, 0, 16);
        containerContent.addView(sectionTitleView);

        // Add papers
        for (PaperItem paper : papers) {
            View card = createPaperCard(paper);
            containerContent.addView(card);
        }
    }

    private View createPaperCard(PaperItem paper) {
        View card = LayoutInflater.from(this).inflate(R.layout.item_discovery_paper, containerContent, false);

        TextView matchPercentage = card.findViewById(R.id.match_percentage);
        TextView subject = card.findViewById(R.id.subject);
        TextView paperTitle = card.findViewById(R.id.paper_title);
        TextView paperAuthors = card.findViewById(R.id.paper_authors);
        TextView paperPublication = card.findViewById(R.id.paper_publication);
        ImageView paperImage = card.findViewById(R.id.paper_image);

        matchPercentage.setText(paper.matchPercentage + "% Match");
        subject.setText(paper.subject);
        paperTitle.setText(paper.title);
        paperAuthors.setText(paper.authors);
        paperPublication.setText(paper.publication);

        // Show/hide image based on hasImage flag
        if (paper.hasImage) {
            paperImage.setVisibility(View.VISIBLE);
        } else {
            paperImage.setVisibility(View.GONE);
        }

        return card;
    }

    private List<PaperItem> getRecommendedPapers() {
        List<PaperItem> papers = new ArrayList<>();
        papers.add(new PaperItem(92, "Neuroscience", 
                "Neural Mechanisms of Decision-Making Under Uncertainty",
                "Dr. Evelyn Reed, Dr. Samuel Carter",
                "Journal of Neuroscience, 2023",
                false));
        papers.add(new PaperItem(88, "Psychology",
                "The Impact of Social Media on Adolescent Mental Health",
                "Dr. Olivia Bennett, Dr. Ethan Walker",
                "Journal of Psychology, 2023",
                true));
        return papers;
    }

    private List<PaperItem> getHistoryBasedPapers() {
        List<PaperItem> papers = new ArrayList<>();
        papers.add(new PaperItem(95, "Genetics",
                "Advancements in CRISPR Gene Editing Technology",
                "Dr. Noah Thompson, Dr. Sophia Hayes",
                "Published in Nature, 2022",
                false));
        papers.add(new PaperItem(90, "AI",
                "The Role of Artificial Intelligence in Healthcare",
                "Dr. Isabella Foster, Dr. Liam Hughes",
                "AI in Medicine Journal, 2023",
                true));
        return papers;
    }

    private List<PaperItem> getColleaguesPapers() {
        List<PaperItem> papers = new ArrayList<>();
        papers.add(new PaperItem(85, "Epidemiology",
                "Global Trends in Infectious Disease Outbreaks",
                "Dr. Ava Mitchell, Dr. Owen Turner",
                "Published in The Lancet, 2023",
                false));
        papers.add(new PaperItem(80, "Environmental Science",
                "The Future of Renewable Energy Sources",
                "Dr. Mia Collins, Dr. Caleb Parker",
                "Environmental Research, 2023",
                true));
        return papers;
    }

    private List<PaperItem> getTrendingPapers() {
        List<PaperItem> papers = new ArrayList<>();
        papers.add(new PaperItem(98, "Machine Learning",
                "Large Language Models: A Comprehensive Survey",
                "Dr. Alex Johnson, Dr. Sarah Williams",
                "Nature Machine Intelligence, 2024",
                false));
        papers.add(new PaperItem(95, "Quantum Computing",
                "Quantum Algorithms for Optimization Problems",
                "Dr. Michael Chen, Dr. Emily Davis",
                "Physical Review, 2024",
                true));
        return papers;
    }

    private List<PaperItem> getFollowingPapers() {
        List<PaperItem> papers = new ArrayList<>();
        papers.add(new PaperItem(87, "Biotechnology",
                "Recent Advances in Synthetic Biology",
                "Dr. James Wilson, Dr. Lisa Anderson",
                "Cell, 2024",
                false));
        papers.add(new PaperItem(82, "Climate Science",
                "Climate Change Impact on Ocean Currents",
                "Dr. Robert Taylor, Dr. Jennifer Brown",
                "Science, 2024",
                true));
        return papers;
    }

    // Inner class for paper items
    private static class PaperItem {
        int matchPercentage;
        String subject;
        String title;
        String authors;
        String publication;
        boolean hasImage;

        PaperItem(int matchPercentage, String subject, String title, String authors, String publication, boolean hasImage) {
            this.matchPercentage = matchPercentage;
            this.subject = subject;
            this.title = title;
            this.authors = authors;
            this.publication = publication;
            this.hasImage = hasImage;
        }
    }
}