package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

public class StatusOverviewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_status_overview);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // Initialize views
        ImageView backButton = findViewById(R.id.back_button);
        ImageView menuButton = findViewById(R.id.menu_button);
    }

    private void setupClickListeners() {
        // Back button click listener
        ImageView backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed(); // Go back to the previous activity
            }
        });

        // Menu button click listener
        ImageView menuButton = findViewById(R.id.menu_button);
        menuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(StatusOverviewActivity.this, "Menu clicked", Toast.LENGTH_SHORT).show();
            }
        });

        // Send reminders button click listener
        findViewById(R.id.send_reminders_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(StatusOverviewActivity.this, "Send Reminders clicked", Toast.LENGTH_SHORT).show();
            }
        });
    }
}




























