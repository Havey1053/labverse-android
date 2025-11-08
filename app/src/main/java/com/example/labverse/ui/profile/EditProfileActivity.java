package com.example.labverse.ui.profile;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import com.example.labverse.R;
import com.example.labverse.data.model.User;
import com.example.labverse.data.repository.UserProfileRepository;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jakarta.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class EditProfileActivity extends AppCompatActivity {

    private ImageView backButton;
    private ImageView editAvatarButton;
    private EditText editFullName;
    private EditText editEmail;
    private EditText editInstitution;
    private EditText editBio;
    private TextView addInterestButton;
    private androidx.appcompat.widget.AppCompatButton cancelButton;
    private Button saveChangesButton;
    private LinearLayout interestsContainer;
    private ImageView profileAvatar;
    private Uri selectedAvatarUri;

    @Inject
    UserProfileRepository profileRepository;

    @Inject
    FirebaseAuth auth;

    private final ActivityResultLauncher<Intent> pickImageLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        try {
                            getContentResolver().takePersistableUriPermission(uri,
                                    Intent.FLAG_GRANT_READ_URI_PERMISSION);
                            selectedAvatarUri = uri;
                            loadImageFromUri(uri);
                        } catch (SecurityException e) {
                            selectedAvatarUri = uri;
                            loadImageFromUri(uri);
                        }
                    }
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        initializeViews();
        setupClickListeners();
        loadExistingProfile();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        editAvatarButton = findViewById(R.id.edit_avatar_button);
        profileAvatar = findViewById(R.id.profile_avatar);
        editFullName = findViewById(R.id.edit_full_name);
        editEmail = findViewById(R.id.edit_email);
        editInstitution = findViewById(R.id.edit_institution);
        editBio = findViewById(R.id.edit_bio);
        addInterestButton = findViewById(R.id.add_interest_button);
        cancelButton = findViewById(R.id.cancel_button);
        saveChangesButton = findViewById(R.id.save_changes_button);
        interestsContainer = findViewById(R.id.interests_container);

    }

    private void setupClickListeners() {
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });

        editAvatarButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_PICK);
                intent.setType("image/*");
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                pickImageLauncher.launch(intent);
            }
        });

        addInterestButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showAddInterestDialog();
            }
        });

        cancelButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        saveChangesButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfileChanges();
            }
        });
    }


    private void showAddInterestDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Add Research Interest");
        
        final EditText input = new EditText(this);
        input.setHint("Enter interest");
        builder.setView(input);

        builder.setPositiveButton("Add", (dialog, which) -> {
            String interest = input.getText().toString().trim();
            if (!interest.isEmpty()) {
                addInterestChip(interest);
            }
        });

        builder.setNegativeButton("Cancel", (dialog, which) -> {
            dialog.cancel();
        });

        builder.show();
    }

    private void addInterestChip(String interest) {
        TextView chip = new TextView(this);
        chip.setText(interest);
        chip.setBackgroundResource(R.drawable.interest_chip_background);
        chip.setTextColor(getResources().getColor(R.color.white));
        chip.setTextSize(14);
        chip.setPadding(12, 8, 32, 8);
        chip.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_close, 0);
        chip.setCompoundDrawablePadding(8);
        chip.setCompoundDrawableTintList(getResources().getColorStateList(R.color.white));

        interestsContainer.post(() -> {
            int containerWidth = interestsContainer.getWidth();
            if (containerWidth == 0) {
                containerWidth = interestsContainer.getMeasuredWidth();
            }
            if (containerWidth == 0) {
                containerWidth = getResources().getDisplayMetrics().widthPixels - 64;
            }

            LinearLayout currentRow = null;
            int rowCount = interestsContainer.getChildCount();
            if (rowCount > 0) {
                currentRow = (LinearLayout) interestsContainer.getChildAt(rowCount - 1);
            }

            if (currentRow == null) {
                currentRow = createNewRow();
                interestsContainer.addView(currentRow);
            }

            chip.measure(View.MeasureSpec.makeMeasureSpec(containerWidth, View.MeasureSpec.AT_MOST),
                        View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED));
            int chipWidth = chip.getMeasuredWidth();
            int currentRowWidth = getCurrentRowWidth(currentRow);

            if (currentRowWidth + chipWidth + 8 > containerWidth && currentRow.getChildCount() > 0) {
                currentRow = createNewRow();
                interestsContainer.addView(currentRow);
            }

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 8, 8);
            chip.setLayoutParams(params);

            chip.setOnClickListener(v -> {
                LinearLayout parentRow = (LinearLayout) chip.getParent();
                parentRow.removeView(chip);
                if (parentRow.getChildCount() == 0) {
                    interestsContainer.removeView(parentRow);
                }
            });

            currentRow.addView(chip);
        });
    }

    private LinearLayout createNewRow() {
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        row.setLayoutParams(params);
        return row;
    }

    private int getCurrentRowWidth(LinearLayout row) {
        if (row == null || row.getChildCount() == 0) return 0;
        int width = 0;
        for (int i = 0; i < row.getChildCount(); i++) {
            View child = row.getChildAt(i);
            width += child.getMeasuredWidth() + 8;
        }
        return width;
    }

    private void saveProfileChanges() {
        String fullName = editFullName.getText().toString().trim();
        String email = editEmail.getText().toString().trim();
        String institution = editInstitution.getText().toString().trim();
        String bio = editBio.getText().toString().trim();

        if (fullName.isEmpty()) {
            editFullName.setError("Full name is required");
            editFullName.requestFocus();
            return;
        }

        if (email.isEmpty()) {
            editEmail.setError("Email is required");
            editEmail.requestFocus();
            return;
        }
        List<String> interests = new ArrayList<>();
        for (int i = 0; i < interestsContainer.getChildCount(); i++) {
            View row = interestsContainer.getChildAt(i);
            if (row instanceof LinearLayout) {
                LinearLayout rowLayout = (LinearLayout) row;
                for (int j = 0; j < rowLayout.getChildCount(); j++) {
                    View chip = rowLayout.getChildAt(j);
                    if (chip instanceof TextView) {
                        interests.add(((TextView) chip).getText().toString());
                    }
                }
            }
        }

        User profile = new User();
        profile.setName(fullName);
        profile.setEmail(email.toLowerCase(Locale.ROOT));
        profile.setInstitution(institution);
        profile.setBio(bio);
        profile.setInterests(interests);
        profile.setAvatarUri(selectedAvatarUri != null ? selectedAvatarUri.toString() : null);

        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";
        profileRepository.saveProfile(userId, profile)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Profile changes saved successfully", Toast.LENGTH_SHORT).show();
                    setResult(Activity.RESULT_OK);
                    finish();
                })
                .addOnFailureListener(e -> Toast.makeText(this, "Failed to save profile", Toast.LENGTH_SHORT).show());
    }

    private void loadExistingProfile() {
        String userId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";
        profileRepository.getProfile(userId)
                .addOnSuccessListener(this::applyProfile);
    }

    private void applyProfile(DocumentSnapshot doc) {
        if (!doc.exists()) return;
        String name = doc.getString("name");
        String email = doc.getString("email");
        String institution = doc.getString("institution");
        String bio = doc.getString("bio");
        List<String> interests = (List<String>) doc.get("interests");
        String avatarUri = doc.getString("avatarUri");

        if (name != null) editFullName.setText(name);
        if (email != null) editEmail.setText(email);
        if (institution != null) editInstitution.setText(institution);
        if (bio != null) editBio.setText(bio);
        if (interests != null) {
            interestsContainer.removeAllViews();
            for (String interest : interests) {
                addInterestChip(interest);
            }
        }
        if (avatarUri != null) {
            selectedAvatarUri = Uri.parse(avatarUri);
            loadImageFromUri(selectedAvatarUri);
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
                    profileAvatar.setImageBitmap(roundedBitmap);
                }
                inputStream.close();
            } else {
                profileAvatar.setImageURI(uri);
            }
        } catch (Exception e) {
            try {
                profileAvatar.setImageURI(uri);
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


