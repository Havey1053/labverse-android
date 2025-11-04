package com.example.labverse.ui.profile;

import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;
import com.example.labverse.data.repository.UserProfileRepository;
import com.example.labverse.ui.login.UpdatePasswordActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;

import java.io.InputStream;
import java.util.List;

import jakarta.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

@AndroidEntryPoint
public class ProfileDashboardActivity extends AppCompatActivity {

    @Inject
    UserProfileRepository profileRepository;

    @Inject
    FirebaseAuth auth;

    private TextView nameView;
    private TextView emailView;
    private TextView affiliationView;
    private ImageView avatarView;

    private final ActivityResultLauncher<Intent> editLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK) {
                    loadProfile();
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile_dashboard);

        initializeViews();
        setupClickListeners();
        loadProfile();
    }

    private void initializeViews() {
        nameView = findViewById(R.id.profile_name);
        emailView = findViewById(R.id.profile_email);
        affiliationView = findViewById(R.id.profile_affiliation);
        avatarView = findViewById(R.id.profile_avatar);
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
                editLauncher.launch(intent);
            }
        });

        LinearLayout changePasswordItem = findViewById(R.id.change_password_item);
        changePasswordItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileDashboardActivity.this, UpdatePasswordActivity.class);
                startActivity(intent);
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

    private void loadProfile() {
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";
        profileRepository.getProfile(userId)
                .addOnSuccessListener(this::applyProfile)
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to load profile", Toast.LENGTH_SHORT).show());
    }

    private void applyProfile(DocumentSnapshot doc) {
        if (!doc.exists()) return;
        String fullName = doc.getString("fullName");
        String email = doc.getString("email");
        String institution = doc.getString("institution");
        String avatarUri = doc.getString("avatarUri");

        if (fullName != null) nameView.setText(fullName);
        if (email != null) emailView.setText(email);
        if (institution != null) affiliationView.setText(institution);
        if (avatarUri != null && avatarView != null) {
            loadImageFromUri(Uri.parse(avatarUri));
        }
    }

    private void loadImageFromUri(Uri uri) {
        try {
            ContentResolver resolver = getContentResolver();
            InputStream inputStream = resolver.openInputStream(uri);
            if (inputStream != null) {
                Bitmap bitmap = BitmapFactory.decodeStream(inputStream);
                if (bitmap != null) {
                    avatarView.setImageBitmap(bitmap);
                    avatarView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                inputStream.close();
            } else {
                avatarView.setImageURI(uri);
                avatarView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            }
        } catch (Exception e) {
            try {
                avatarView.setImageURI(uri);
                avatarView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } catch (Exception ex) {
            }
        }
    }
}
