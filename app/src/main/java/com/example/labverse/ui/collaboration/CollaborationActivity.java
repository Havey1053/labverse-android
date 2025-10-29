package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CollaborationActivity extends AppCompatActivity {

    // Tab views
    private TextView tabMyCollection;
    private TextView tabShared;
    private TextView tabInvited;
    private View tabIndicator;

    // Bottom navigation views
    private LinearLayout navHome;
    private LinearLayout navLibrary;
    private LinearLayout navProjects;
    private LinearLayout navProfile;
    private FloatingActionButton fabAdd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_collaboration_dashboard);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupTabListeners();
        setupBottomNavigationListeners();
        setupFabListener();
    }

    private void initViews() {
        // Initialize tab views
        tabMyCollection = findViewById(R.id.tab_my_collection);
        tabShared = findViewById(R.id.tab_shared);
        tabInvited = findViewById(R.id.tab_invited);
        tabIndicator = findViewById(R.id.tab_indicator);

        // Initialize bottom navigation views
        navHome = findViewById(R.id.nav_home);
        navLibrary = findViewById(R.id.nav_library);
        navProjects = findViewById(R.id.nav_projects);
        navProfile = findViewById(R.id.nav_profile);
        fabAdd = findViewById(R.id.fab_add);
    }

    private void setupTabListeners() {
        tabMyCollection.setOnClickListener(v -> selectTab(0));
        tabShared.setOnClickListener(v -> selectTab(1));
        tabInvited.setOnClickListener(v -> selectTab(2));
    }

    private void setupBottomNavigationListeners() {
        navHome.setOnClickListener(v -> selectBottomNav(0));
        navLibrary.setOnClickListener(v -> selectBottomNav(1));
        navProjects.setOnClickListener(v -> selectBottomNav(2));
        navProfile.setOnClickListener(v -> selectBottomNav(3));
    }

    private void setupFabListener() {
        fabAdd.setOnClickListener(v -> {
            // Handle add new project/collection
            // TODO: Implement add functionality
        });
    }

    private void selectTab(int position) {
        // Reset all tab colors
        tabMyCollection.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabShared.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabInvited.setTextColor(getResources().getColor(R.color.tab_unselected));

        // Set selected tab color
        switch (position) {
            case 0:
                tabMyCollection.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 1:
                tabShared.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 2:
                tabInvited.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
        }

        // Animate tab indicator
        animateTabIndicator(position);
        
        // Handle content change based on selected tab
        handleTabContentChange(position);
    }

    private void animateTabIndicator(int position) {
        // Calculate indicator position based on tab position
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int tabWidth = screenWidth / 3; // Each tab takes 1/3 of the screen width
        int targetX = position * tabWidth;

        // Animate the indicator to the target position
        tabIndicator.animate()
                .translationX(targetX)
                .setDuration(200)
                .start();
    }

    private void selectBottomNav(int position) {
        // Reset all bottom nav colors
        resetBottomNavColors();

        // Set selected bottom nav color
        switch (position) {
            case 0: // Home
                TextView homeText = navHome.findViewById(R.id.text1);
                if (homeText != null) homeText.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 1: // Library
                TextView libraryText = navLibrary.findViewById(R.id.text1);
                if (libraryText != null) libraryText.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 2: // Projects
                TextView projectsText = navProjects.findViewById(R.id.text1);
                if (projectsText != null) projectsText.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 3: // Profile
                TextView profileText = navProfile.findViewById(R.id.text1);
                if (profileText != null) profileText.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
        }
    }

    private void resetBottomNavColors() {
        // Reset all bottom navigation text colors to unselected
        TextView homeText = navHome.findViewById(R.id.text1);
        TextView libraryText = navLibrary.findViewById(R.id.text1);
        TextView projectsText = navProjects.findViewById(R.id.text1);
        TextView profileText = navProfile.findViewById(R.id.text1);

        if (homeText != null) homeText.setTextColor(getResources().getColor(R.color.tab_unselected));
        if (libraryText != null) libraryText.setTextColor(getResources().getColor(R.color.tab_unselected));
        if (projectsText != null) projectsText.setTextColor(getResources().getColor(R.color.tab_unselected));
        if (profileText != null) profileText.setTextColor(getResources().getColor(R.color.tab_unselected));
    }

    private void handleTabContentChange(int position) {
        // TODO: Implement content filtering based on selected tab
        // For now, all tabs show the same content
        // In the future, you can filter project cards based on:
        // - My Collection: Show user's own projects
        // - Shared: Show shared projects
        // - Invited: Show projects user is invited to
    }
}
