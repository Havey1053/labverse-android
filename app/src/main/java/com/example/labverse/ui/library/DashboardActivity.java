package com.example.labverse.ui.library;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.labverse.R;
import com.google.android.material.tabs.TabLayout;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class DashboardActivity extends AppCompatActivity {

    private boolean isFabExpanded = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        TabLayout tabLayout = findViewById(R.id.tab_layout);
        if (tabLayout.getTabCount() == 0) {
            tabLayout.addTab(tabLayout.newTab().setText("Recently Added"));
            tabLayout.addTab(tabLayout.newTab().setText("Recently Read"));
            tabLayout.addTab(tabLayout.newTab().setText("Favorites"));
        }

        // Speed-dial wiring
        var scrim = findViewById(R.id.scrim);
        var group = findViewById(R.id.speed_dial_group);
        var fabMain = findViewById(R.id.fab_main);
        var rowUpload = findViewById(R.id.row_upload);
        var rowCollection = findViewById(R.id.row_collection);
        var fabUpload = findViewById(R.id.fab_upload);
        var fabCollection = findViewById(R.id.fab_collection);

        fabMain.setOnClickListener(v -> toggleSpeedDial(true));
        scrim.setOnClickListener(v -> toggleSpeedDial(false));

        getOnBackPressedDispatcher().addCallback(this, new androidx.activity.OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (isFabExpanded) {
                    toggleSpeedDial(false);
                } else {
                    setEnabled(false);
                    onBackPressed();
                }
            }
        });

        fabUpload.setOnClickListener(v -> {
            android.widget.Toast.makeText(this, "Upload Paper", android.widget.Toast.LENGTH_SHORT).show();
            toggleSpeedDial(false);
        });
        fabCollection.setOnClickListener(v -> {
            android.widget.Toast.makeText(this, "Create Collection", android.widget.Toast.LENGTH_SHORT).show();
            toggleSpeedDial(false);
        });
    }

    private void toggleSpeedDial(boolean expandIfCollapsed) {
        var scrim = findViewById(R.id.scrim);
        var group = findViewById(R.id.speed_dial_group);
        var rowUpload = findViewById(R.id.row_upload);
        var rowCollection = findViewById(R.id.row_collection);
        var fabMain = (com.google.android.material.floatingactionbutton.FloatingActionButton) findViewById(R.id.fab_main);

        if (!isFabExpanded && expandIfCollapsed) {
            // Expand
            isFabExpanded = true;
            scrim.setVisibility(android.view.View.VISIBLE);
            group.setVisibility(android.view.View.VISIBLE);
            rowCollection.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_up_in));
            rowUpload.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_up_in));
            fabMain.setImageResource(R.drawable.ic_close);
        } else if (isFabExpanded) {
            // Collapse
            isFabExpanded = false;
            rowUpload.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_down_out));
            rowCollection.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_down_out));
            scrim.postDelayed(() -> {
                scrim.setVisibility(android.view.View.GONE);
                group.setVisibility(android.view.View.GONE);
            }, 150);
            fabMain.setImageResource(R.drawable.ic_add);
        }
    }
}


