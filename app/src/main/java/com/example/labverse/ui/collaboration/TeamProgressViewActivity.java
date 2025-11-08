package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

public class TeamProgressViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_progress_view);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // Initialize views
        ImageView searchButton = findViewById(R.id.search_button);
        ImageView notificationButton = findViewById(R.id.notification_button);
        ImageView profileButton = findViewById(R.id.profile_button);
        TextView myProgressTab = findViewById(R.id.my_progress_tab);
        TextView teamProgressTab = findViewById(R.id.team_progress_tab);
    }

    private void setupClickListeners() {
        // Search button click listener
        ImageView searchButton = findViewById(R.id.search_button);
        searchButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Search clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Notification button click listener
        ImageView notificationButton = findViewById(R.id.notification_button);
        notificationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Notifications clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Profile button click listener
        ImageView profileButton = findViewById(R.id.profile_button);
        profileButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Profile clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // My Progress tab click listener
        TextView myProgressTab = findViewById(R.id.my_progress_tab);
        myProgressTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Switch to My Progress", Toast.LENGTH_SHORT).show();
                // TODO: Navigate to My Progress view
            }
        });

        // Team Progress tab click listener
        TextView teamProgressTab = findViewById(R.id.team_progress_tab);
        teamProgressTab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Already on Team Progress", Toast.LENGTH_SHORT).show();
            }
        });

        // Send reminders button click listener
        findViewById(R.id.send_reminders_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Send Reminders clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Export button click listener
        findViewById(R.id.export_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(TeamProgressViewActivity.this, "Export clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}



























