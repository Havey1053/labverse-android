package com.example.labverse.ui.updatepassword;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.ImageView;
import com.google.android.material.textfield.TextInputEditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class UpdatePasswordActivity extends AppCompatActivity {

    private ImageView backButton;
    private TextInputEditText newPasswordInput;
    private TextInputEditText confirmPasswordInput;
    private Button updateButton;

    private ImageView iconLength;
    private ImageView iconLettersNumbers;
    private ImageView iconSpecial;
    private TextView textLength;
    private TextView textLettersNumbers;
    private TextView textSpecial;
    private TextView passwordMismatchError;

    @Inject
    FirebaseAuth auth;

    @Inject
    FirebaseFirestore firestore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_password);

        initializeViews();
        setupClickListeners();
        setupPasswordValidation();
        updateValidationUI("");
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        newPasswordInput = findViewById(R.id.new_password_input);
        confirmPasswordInput = findViewById(R.id.confirm_password_input);
        updateButton = findViewById(R.id.update_button);

        iconLength = findViewById(R.id.icon_length);
        iconLettersNumbers = findViewById(R.id.icon_letters_numbers);
        iconSpecial = findViewById(R.id.icon_special);
        textLength = findViewById(R.id.text_length);
        textLettersNumbers = findViewById(R.id.text_letters_numbers);
        textSpecial = findViewById(R.id.text_special);
        passwordMismatchError = findViewById(R.id.password_mismatch_error);
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(v -> finish());

        updateButton.setOnClickListener(v -> updatePassword());
    }

    private void setupPasswordValidation() {
        newPasswordInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                updateValidationUI(s.toString());
                hidePasswordMismatchError();
            }
        });

        confirmPasswordInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                hidePasswordMismatchError();
            }
        });
    }

    private void updateValidationUI(String password) {
        boolean isValidLength = password.length() >= 8;
        boolean hasLettersAndNumbers = password.matches(".*[A-Za-z].*") && password.matches(".*[0-9].*");
        boolean hasSpecialChar = password.matches(".*[@#$%^&+=!*()_\\-\\[\\]{}|;:',.<>?/~`].*");

        updateCondition(iconLength, textLength, isValidLength);
        updateCondition(iconLettersNumbers, textLettersNumbers, hasLettersAndNumbers);
        updateCondition(iconSpecial, textSpecial, hasSpecialChar);
    }

    private void updateCondition(ImageView icon, TextView text, boolean isValid) {
        if (isValid) {
            icon.setImageResource(R.drawable.ic_check);
            text.setTextColor(getResources().getColor(R.color.semanticSuccess));
        } else {
            icon.setImageResource(R.drawable.ic_cross);
            text.setTextColor(getResources().getColor(R.color.semanticError));
        }
    }

    private void updatePassword() {
        String newPassword = newPasswordInput.getText().toString().trim();
        String confirmPassword = confirmPasswordInput.getText().toString().trim();

        if (newPassword.isEmpty()) {
            newPasswordInput.setError("Password is required");
            newPasswordInput.requestFocus();
            return;
        }

        boolean hasLength = newPassword.length() >= 8;
        boolean hasAlphanumeric = newPassword.matches(".*[A-Za-z].*") && newPassword.matches(".*[0-9].*");
        boolean hasSpecial = newPassword.matches(".*[@#$%^&+=!*()_\\-\\[\\]{}|;:',.<>?/~`].*");

        if (!hasLength) {
            newPasswordInput.setError("Password must be 8 characters or more");
            newPasswordInput.requestFocus();
            return;
        }

        if (!hasAlphanumeric) {
            newPasswordInput.setError("Password must contain letters and numbers");
            newPasswordInput.requestFocus();
            return;
        }

        if (!hasSpecial) {
            newPasswordInput.setError("Password must have special characters");
            newPasswordInput.requestFocus();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            showPasswordMismatchError();
            return;
        }

        FirebaseUser user = auth.getCurrentUser();
        if (user == null) {
            Toast.makeText(this, "User not authenticated", Toast.LENGTH_SHORT).show();
            return;
        }

        firestore.collection("users").document(user.getUid())
                .update("password", newPassword)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Password updated successfully", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to update password: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }

    private void showPasswordMismatchError() {
        passwordMismatchError.setVisibility(android.view.View.VISIBLE);
    }

    private void hidePasswordMismatchError() {
        passwordMismatchError.setVisibility(android.view.View.GONE);
    }
}


