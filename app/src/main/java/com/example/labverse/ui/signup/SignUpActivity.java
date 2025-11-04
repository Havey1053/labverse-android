package com.example.labverse.ui.signup;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NavUtils;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;

import com.example.labverse.MainActivity;
import com.example.labverse.R;
import com.example.labverse.databinding.ActivitySignUpBinding;
import com.example.labverse.ui.login.LoginActivity;
import com.google.firebase.auth.FirebaseAuth;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SignUpActivity extends AppCompatActivity {
    private static final String TAG = "SignUpActivity";

    private SignUpViewModel signUpViewModel;

    private ActivitySignUpBinding binding;

    private FirebaseAuth auth;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_sign_up);
        signUpViewModel = new ViewModelProvider(this).get(SignUpViewModel.class);
        binding.setViewModel(signUpViewModel);
        binding.setLifecycleOwner(this);
        setContentView(binding.getRoot());
        auth = FirebaseAuth.getInstance();

        setupDropdown();
        setupActionBar();
        binding.navigateLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
        });

        signUpViewModel.getState().observe(this, state -> {
            if (state.getData() != null) {
                Toast.makeText(this, "Sign up successful", Toast.LENGTH_SHORT).show();
                new android.os.Handler(Looper.getMainLooper()).postDelayed(() -> {
                    startActivity(new Intent(this, MainActivity.class));
                    finishAffinity();
                }, 2000);
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (auth.getCurrentUser() != null) {
            startActivity(new Intent(this, MainActivity.class));
            finishAffinity();
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            NavUtils.navigateUpFromSameTask(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void setupDropdown() {
        signUpViewModel.getRole().observe(this, roles -> {
            var adapter = new ArrayAdapter<>(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, roles);
            binding.role.setAdapter(adapter);
        });

        binding.role.setOnItemClickListener((parent, view, position, id) -> {
            Log.d(TAG, parent.toString());
            var selectedRole = parent.getItemAtPosition(position).toString();
            signUpViewModel.onRoleSelected(selectedRole);
        });
    }

    private void setupActionBar() {
        setSupportActionBar(binding.toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
            getSupportActionBar().setHomeButtonEnabled(true);
        }
    }
}