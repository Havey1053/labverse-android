package com.example.labverse;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.labverse.ui.collaboration.CollaborationActivity;
import com.example.labverse.ui.login.LoginActivity;
import com.example.labverse.ui.offline.OfflineActivity;
import com.example.labverse.utils.NetworkMonitor;
import com.example.labverse.utils.NetworkUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class MainActivity extends AppCompatActivity {
    private NetworkMonitor networkMonitor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        networkMonitor = new NetworkMonitor(this, isConnected -> {
            runOnUiThread(() -> handleNetworkChange(isConnected));
        });

        networkMonitor.register();

//        EdgeToEdge.enable(this);
//        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

//        var intent = new Intent(this, LoginActivity.class);
//        startActivity(intent);
    }

    private void handleNetworkChange(boolean isConnected) {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        Intent intent;

        if (!isConnected) {
            intent = new Intent(this, OfflineActivity.class);
        } else {
            if (currentUser != null) {
                intent = new Intent(this, CollaborationActivity.class);
            } else {
                intent = new Intent(this, LoginActivity.class);
            }
        }

        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
    }
}