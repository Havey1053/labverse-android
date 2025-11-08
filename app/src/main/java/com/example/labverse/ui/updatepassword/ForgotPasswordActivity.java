package com.example.labverse.ui.updatepassword;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.labverse.R;
import com.example.labverse.ui.login.LoginActivity;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;
import java.util.Locale;

@AndroidEntryPoint
public class ForgotPasswordActivity extends AppCompatActivity {
    @Inject
    FirebaseAuth auth;

    @Inject
    FirebaseFirestore firestore;

    private EditText emailInput;
    private Button sendResetLinkButton;
    private TextView statusMessage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);
        emailInput = findViewById(R.id.email_input);
        sendResetLinkButton = findViewById(R.id.send_reset_link_button);
        statusMessage = findViewById(R.id.reset_status_message);
        ImageView backButton = findViewById(R.id.back_button);
        TextView rememberPasswordText = findViewById(R.id.remember_password_text);
        backButton.setOnClickListener(v -> finish());
        rememberPasswordText.setOnClickListener(v -> navigateToLogin());
        sendResetLinkButton.setOnClickListener(v -> onSendResetLink());
    }

    private void onSendResetLink() {
        String email = emailInput.getText().toString().trim();
        if (email.isEmpty()) {
            emailInput.setError(getString(R.string.email_required));
            emailInput.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailInput.setError(getString(R.string.email_invalid));
            emailInput.requestFocus();
            return;
        }
        String normalizedEmail = email.toLowerCase(Locale.ROOT);
        showStatus(null, 0, false);
        sendResetLinkButton.setEnabled(false);
        firestore.collection("users")
                .whereEqualTo("email", normalizedEmail)
                .limit(1)
                .get()
                .addOnSuccessListener(snapshot -> {
                    if (snapshot.isEmpty()) {
                        showStatus(getString(R.string.forgot_password_email_not_found), R.color.semanticError, true);
                        sendResetLinkButton.setEnabled(true);
                    } else {
                        sendResetEmail(normalizedEmail);
                    }
                })
                .addOnFailureListener(e -> {
                    showStatus(getString(R.string.forgot_password_email_failed), R.color.semanticError, true);
                    sendResetLinkButton.setEnabled(true);
                });
    }

    private void sendResetEmail(String email) {
        ActionCodeSettings settings = ActionCodeSettings.newBuilder()
                .setUrl(buildResetUrl(email))
                .setHandleCodeInApp(true)
                .setAndroidPackageName(getPackageName(), true, null)
                .setDynamicLinkDomain(getString(R.string.firebase_dynamic_link_domain))
                .build();
        auth.sendPasswordResetEmail(email, settings)
                .addOnSuccessListener(unused -> {
                    showStatus(getString(R.string.forgot_password_email_sent), R.color.semanticSuccess, true);
                    sendResetLinkButton.setEnabled(true);
                })
                .addOnFailureListener(e -> {
                    showStatus(getString(R.string.forgot_password_email_failed), R.color.semanticError, true);
                    sendResetLinkButton.setEnabled(true);
                });
    }

    private String buildResetUrl(String email) {
        Uri.Builder builder = new Uri.Builder()
                .scheme("https")
                .authority(getString(R.string.firebase_dynamic_link_domain))
                .appendPath("update-password")
                .appendQueryParameter("email", email);
        return builder.build().toString();
    }

    private void showStatus(String message, int colorRes, boolean visible) {
        if (visible && message != null) {
            statusMessage.setText(message);
            statusMessage.setTextColor(ContextCompat.getColor(this, colorRes));
            statusMessage.setVisibility(View.VISIBLE);
        } else {
            statusMessage.setVisibility(View.GONE);
        }
    }

    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(intent);
        finish();
    }
}
