package com.example.labverse.ui.collaboration;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.example.labverse.R;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class ProgressDashboardActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private TextView tabMyProgress;
    private TextView tabTeamProgress;
    private View tabIndicator;
    private int selectedTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_dashboard);

        // Check if we should open Team Progress tab
        Intent intent = getIntent();
        if (intent != null && intent.getBooleanExtra("open_team_progress", false)) {
            selectedTab = 1;
        }

        initializeViews();
        setupViewPager();
        setupTabListeners();
    }

    private void initializeViews() {
        viewPager = findViewById(R.id.view_pager);
        tabMyProgress = findViewById(R.id.tab_my_progress);
        tabTeamProgress = findViewById(R.id.tab_team_progress);
        tabIndicator = findViewById(R.id.tab_indicator);
    }

    private void setupViewPager() {
        ProgressTabsAdapter adapter = new ProgressTabsAdapter(this);
        viewPager.setAdapter(adapter);
        viewPager.setCurrentItem(selectedTab, false);

        // Update tab indicator position
        viewPager.post(() -> updateTabIndicator(selectedTab));

        // Listen to page changes
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                selectTab(position);
            }
        });
    }

    private void setupTabListeners() {
        tabMyProgress.setOnClickListener(v -> {
            viewPager.setCurrentItem(0, true);
            selectTab(0);
        });

        tabTeamProgress.setOnClickListener(v -> {
            viewPager.setCurrentItem(1, true);
            selectTab(1);
        });
    }

    private void selectTab(int position) {
        selectedTab = position;

        // Reset all tabs
        tabMyProgress.setTextColor(getResources().getColor(R.color.text_secondary));
        tabMyProgress.setTypeface(null, android.graphics.Typeface.NORMAL);
        tabTeamProgress.setTextColor(getResources().getColor(R.color.text_secondary));
        tabTeamProgress.setTypeface(null, android.graphics.Typeface.NORMAL);

        // Set selected tab
        switch (position) {
            case 0: // My Progress
                tabMyProgress.setTextColor(getResources().getColor(R.color.colorPrimary));
                tabMyProgress.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
            case 1: // Team Progress
                tabTeamProgress.setTextColor(getResources().getColor(R.color.colorPrimary));
                tabTeamProgress.setTypeface(null, android.graphics.Typeface.BOLD);
                break;
        }

        updateTabIndicator(position);
    }

    private void updateTabIndicator(int position) {
        tabIndicator.post(() -> {
            int screenWidth = getResources().getDisplayMetrics().widthPixels;
            int tabWidth = screenWidth / 2; // Each tab takes 1/2 of the screen width
            int targetX = position * tabWidth;

            android.widget.LinearLayout.LayoutParams params =
                (android.widget.LinearLayout.LayoutParams) tabIndicator.getLayoutParams();
            params.width = tabWidth;
            params.leftMargin = targetX;
            tabIndicator.setLayoutParams(params);
        });
    }
}




























