package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

public class CollectionDetailActivity extends AppCompatActivity {
    
    private TextView textViewProjectTitle;
    private ImageView imageViewBack;
    
    // Tab elements
    private TextView tabPapers;
    private TextView tabMembers;
    private TextView tabAnalytics;
    private View tabIndicator;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collection_detail);
        
        initViews();
        setupClickListeners();
        setupTabIndicator();
    }
    
    private void initViews() {
        textViewProjectTitle = findViewById(R.id.textViewProjectTitle);
        imageViewBack = findViewById(R.id.imageViewBack);
        
        // Tab views
        tabPapers = findViewById(R.id.tab_papers);
        tabMembers = findViewById(R.id.tab_members);
        tabAnalytics = findViewById(R.id.tab_analytics);
        tabIndicator = findViewById(R.id.tab_indicator);
        
        // Set project title
        textViewProjectTitle.setText(getString(R.string.project_alpha_title));
    }
    
    private void setupClickListeners() {
        imageViewBack.setOnClickListener(v -> finish());
        
        findViewById(R.id.buttonInviteMembers).setOnClickListener(v -> {
            // TODO: Implement invite members functionality
        });
        
        // Tab click listeners
        tabPapers.setOnClickListener(v -> selectTab(0));
        tabMembers.setOnClickListener(v -> selectTab(1));
        tabAnalytics.setOnClickListener(v -> selectTab(2));
    }
    
    private void setupTabIndicator() {
        // Set initial position for Papers tab (selected by default)
        selectTab(0);
    }
    
    private void selectTab(int position) {
        // Reset all tabs
        tabPapers.setTextColor(getColor(R.color.tab_unselected));
        tabMembers.setTextColor(getColor(R.color.tab_unselected));
        tabAnalytics.setTextColor(getColor(R.color.tab_unselected));
        
        // Set selected tab
        switch (position) {
            case 0: // Papers
                tabPapers.setTextColor(getColor(R.color.tab_selected));
                tabPapers.setTypeface(null, android.graphics.Typeface.BOLD);
                tabMembers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabAnalytics.setTypeface(null, android.graphics.Typeface.NORMAL);
                break;
            case 1: // Members
                tabMembers.setTextColor(getColor(R.color.tab_selected));
                tabMembers.setTypeface(null, android.graphics.Typeface.BOLD);
                tabPapers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabAnalytics.setTypeface(null, android.graphics.Typeface.NORMAL);
                break;
            case 2: // Analytics
                tabAnalytics.setTextColor(getColor(R.color.tab_selected));
                tabAnalytics.setTypeface(null, android.graphics.Typeface.BOLD);
                tabPapers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabMembers.setTypeface(null, android.graphics.Typeface.NORMAL);
                break;
        }
        
        // Move tab indicator
        moveTabIndicator(position);
    }
    
    private void moveTabIndicator(int position) {
        tabIndicator.post(() -> {
            int tabWidth = tabPapers.getWidth();
            int indicatorWidth = tabWidth / 3; // Assuming equal width tabs
            int startMargin = position * tabWidth;
            
            android.widget.LinearLayout.LayoutParams params = 
                (android.widget.LinearLayout.LayoutParams) tabIndicator.getLayoutParams();
            params.width = tabWidth;
            params.leftMargin = startMargin;
            tabIndicator.setLayoutParams(params);
        });
    }
}