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
import com.example.labverse.ui.login.LoginActivity;
import com.example.labverse.ui.updatepassword.UpdatePasswordActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;

import java.io.InputStream;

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
    private TextView roleView;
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
        roleView = findViewById(R.id.profile_role);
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
                if (auth != null) {
                    auth.signOut();
                }
                Intent intent = new Intent(ProfileDashboardActivity.this, LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finishAffinity();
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
        if (!doc.exists()) {
            nameView.setText("");
            roleView.setText("");
            emailView.setText("");
            affiliationView.setText("");
            return;
        }

        String name = doc.getString("name");
        String email = doc.getString("email");
        String institution = doc.getString("institution");
        String bio = doc.getString("bio");
        String avatarUri = doc.getString("avatarUri");

        if (name != null && !name.isEmpty()) {
            nameView.setText(name);
        } else {
            nameView.setText("");
        }

        if (bio != null && !bio.isEmpty()) {
            roleView.setText(bio);
        } else {
            roleView.setText("");
        }

        if (email != null && !email.isEmpty()) {
            emailView.setText(email);
        } else {
            String firebaseEmail = auth.getCurrentUser() != null ? auth.getCurrentUser().getEmail() : null;
            if (firebaseEmail != null) {
                emailView.setText(firebaseEmail);
            } else {
                emailView.setText("");
            }
        }

        if (institution != null && !institution.isEmpty()) {
            affiliationView.setText(institution);
        } else {
            affiliationView.setText("");
        }

        if (avatarUri != null && avatarView != null) {
            loadImageFromUri(Uri.parse(avatarUri));
        }
    }

    private void loadImageFromUri(Uri uri) {
        try {
            ContentResolver resolver = getContentResolver();
            InputStream inputStream = resolver.openInputStream(uri);
            if (inputStream != null) {
                Bitmap originalBitmap = BitmapFactory.decodeStream(inputStream);
                if (originalBitmap != null) {
                    Bitmap roundedBitmap = getRoundedBitmap(originalBitmap);
                    avatarView.setImageBitmap(roundedBitmap);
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

    private Bitmap getRoundedBitmap(Bitmap bitmap) {
        int size = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Bitmap output = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        android.graphics.Canvas canvas = new android.graphics.Canvas(output);
        android.graphics.Paint paint = new android.graphics.Paint();
        android.graphics.Rect rect = new android.graphics.Rect(0, 0, size, size);
        float radius = size / 2f;
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(0xFFFFFFFF);
        canvas.drawCircle(radius, radius, radius, paint);
        paint.setXfermode(new android.graphics.PorterDuffXfermode(android.graphics.PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return output;
    }
}