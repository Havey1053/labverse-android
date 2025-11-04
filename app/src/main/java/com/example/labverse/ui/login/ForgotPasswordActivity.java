package com.example.labverse.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;
import com.google.firebase.auth.FirebaseAuth;
import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class ForgotPasswordActivity extends AppCompatActivity {

    private ImageView backButton;
    private EditText emailInput;
    private Button sendResetLinkButton;
    private TextView rememberPasswordText;

    @Inject
    FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        backButton = findViewById(R.id.back_button);
        emailInput = findViewById(R.id.email_input);
        sendResetLinkButton = findViewById(R.id.send_reset_link_button);
        rememberPasswordText = findViewById(R.id.remember_password_text);
    }

    private void setupClickListeners() {
        backButton.setOnClickListener(v -> finish());

        sendResetLinkButton.setOnClickListener(v -> sendResetLink());

        rememberPasswordText.setOnClickListener(v -> {
            Intent intent = new Intent(this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void sendResetLink() {
        String email = emailInput.getText().toString().trim();

        if (email.isEmpty()) {
            emailInput.setError("Email is required");
            emailInput.requestFocus();
            return;
        }

        auth.sendPasswordResetEmail(email)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Password reset link sent to your email", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Failed to send reset link: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}

