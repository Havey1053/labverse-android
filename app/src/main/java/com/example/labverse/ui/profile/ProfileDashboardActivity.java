package com.example.labverse.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;

public class ProfileDashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_dashboard);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // No complex views to initialize beyond setting up click listeners
    }

    private void setupClickListeners() {
        ImageView backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        ImageView editAvatarButton = findViewById(R.id.edit_avatar_button);
        editAvatarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileDashboardActivity.this, "Edit Avatar clicked", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout editProfileInfoItem = findViewById(R.id.edit_profile_info_item);
        editProfileInfoItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileDashboardActivity.this, EditProfileActivity.class);
                startActivity(intent);
            }
        });

        LinearLayout changePasswordItem = findViewById(R.id.change_password_item);
        changePasswordItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileDashboardActivity.this, "Change Password clicked", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout notificationItem = findViewById(R.id.notification_item);
        notificationItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileDashboardActivity.this, "Notification settings clicked", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout exportDataItem = findViewById(R.id.export_data_item);
        exportDataItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileDashboardActivity.this, "Export Data clicked", Toast.LENGTH_SHORT).show();
            }
        });

        LinearLayout signOutItem = findViewById(R.id.sign_out_item);
        signOutItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileDashboardActivity.this, "Sign Out clicked", Toast.LENGTH_SHORT).show();
                // Implement sign out logic here
            }
        });
    }
}
