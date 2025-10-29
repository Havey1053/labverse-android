package com.example.labverse.ui.profile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import com.example.labverse.R;
import com.google.android.material.textfield.TextInputEditText;

public class EditProfileActivity extends AppCompatActivity {

    private ImageView backButton;
    private ImageView editAvatarButton;
    private EditText editFullName;
    private EditText editEmail;
    private EditText editInstitution;
    private EditText editBio;
    private TextView addInterestButton;
    private Button cancelButton;
    private Button saveChangesButton;
    private LinearLayout interestsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        editAvatarButton = findViewById(R.id.edit_avatar_button);
        editFullName = findViewById(R.id.edit_full_name);
        editEmail = findViewById(R.id.edit_email);
        editInstitution = findViewById(R.id.edit_institution);
        editBio = findViewById(R.id.edit_bio);
        addInterestButton = findViewById(R.id.add_interest_button);
        cancelButton = findViewById(R.id.cancel_button);
        saveChangesButton = findViewById(R.id.save_changes_button);
        interestsContainer = findViewById(R.id.interests_container);

        setupInterestClickListeners();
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
                // TODO: Open image picker or camera
                Toast.makeText(EditProfileActivity.this, "Select profile picture", Toast.LENGTH_SHORT).show();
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

    private void setupInterestClickListeners() {
        // Setup click listeners for interest chips
        for (int i = 1; i <= 3; i++) {
            String resourceName = "interest_" + i;
            int resId = getResources().getIdentifier(resourceName, "id", getPackageName());
            if (resId != 0) {
                TextView interestChip = findViewById(resId);
                if (interestChip != null) {
                    interestChip.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            // Remove the interest chip
                            interestsContainer.removeView(v);
                            Toast.makeText(EditProfileActivity.this, "Interest removed", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        }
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
        chip.setBackgroundResource(R.drawable.member_chip_background);
        chip.setTextColor(getResources().getColor(R.color.white));
        chip.setTextSize(14);
        chip.setPadding(
            (int) getResources().getDimension(R.dimen.spacing_medium),
            (int) getResources().getDimension(R.dimen.spacing_small),
            (int) getResources().getDimension(R.dimen.spacing_medium),
            (int) getResources().getDimension(R.dimen.spacing_small)
        );

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        int margin = (int) getResources().getDimension(R.dimen.spacing_small);
        params.setMargins(0, 0, margin, margin);
        chip.setLayoutParams(params);

        // Add icon programmatically
        chip.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_close, 0);
        chip.setCompoundDrawablePadding((int) getResources().getDimension(R.dimen.spacing_small));
        chip.setCompoundDrawableTintList(getResources().getColorStateList(R.color.white));

        chip.setOnClickListener(v -> {
            interestsContainer.removeView(chip);
            Toast.makeText(this, "Interest removed", Toast.LENGTH_SHORT).show();
        });

        interestsContainer.addView(chip);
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

        // TODO: Implement actual save logic to Firebase or backend
        Toast.makeText(this, "Profile changes saved successfully", Toast.LENGTH_SHORT).show();
        
        // Return to previous screen
        finish();
    }
}


