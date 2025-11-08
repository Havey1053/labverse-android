package com.example.labverse.ui.collaboration;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class TeamProgressViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_team_progress_view);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // Views initialized - header is now handled by HeaderFragment
        TextView myProgressTab = findViewById(R.id.my_progress_tab);
        TextView teamProgressTab = findViewById(R.id.team_progress_tab);
    }

    private void setupClickListeners() {
        // Header navigation is now handled by HeaderFragment

        // My Progress tab click listener - navigate to ProgressDashboardActivity with My Progress tab
        TextView myProgressTab = findViewById(R.id.my_progress_tab);
        if (myProgressTab != null) {
            myProgressTab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(TeamProgressViewActivity.this, ProgressDashboardActivity.class);
                    intent.putExtra("open_team_progress", false);
                    startActivity(intent);
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                    finish();
                }
            });
        }

        // Team Progress tab click listener - navigate to ProgressDashboardActivity with Team Progress tab
        TextView teamProgressTab = findViewById(R.id.team_progress_tab);
        if (teamProgressTab != null) {
            teamProgressTab.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(TeamProgressViewActivity.this, ProgressDashboardActivity.class);
                    intent.putExtra("open_team_progress", true);
                    startActivity(intent);
                    overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
                    finish();
                }
            });
        }

        // Send reminders button click listener
        View sendRemindersButton = findViewById(R.id.send_reminders_button);
        if (sendRemindersButton != null) {
            sendRemindersButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(TeamProgressViewActivity.this, "Send Reminders clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Export button click listener
        View exportButton = findViewById(R.id.export_button);
        if (exportButton != null) {
            exportButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(TeamProgressViewActivity.this, "Export clicked", Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}



























