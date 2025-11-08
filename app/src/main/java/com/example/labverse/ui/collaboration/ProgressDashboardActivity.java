package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

public class ProgressDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress_dashboard);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // Initialize views
        ImageView searchButton = findViewById(R.id.search_button);
        ImageView notificationButton = findViewById(R.id.notification_button);
        ImageView profileButton = findViewById(R.id.profile_button);
    }

    private void setupClickListeners() {
        // Search button click listener
        ImageView searchButton = findViewById(R.id.search_button);
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProgressDashboardActivity.this, "Search clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Notification button click listener
        ImageView notificationButton = findViewById(R.id.notification_button);
        notificationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProgressDashboardActivity.this, "Notifications clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Profile button click listener
        ImageView profileButton = findViewById(R.id.profile_button);
        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProgressDashboardActivity.this, "Profile clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Continue Reading buttons click listeners
        findViewById(R.id.continue_reading_1).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProgressDashboardActivity.this, "Continue Reading: AI in Healthcare", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.continue_reading_2).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProgressDashboardActivity.this, "Continue Reading: Machine Learning Ethics", Toast.LENGTH_SHORT).show();
            }
        });
    }
}




























