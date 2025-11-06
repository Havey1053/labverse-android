package com.example.labverse.ui.library;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.labverse.R;
import com.example.labverse.ui.paper.PaperDetailActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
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

        androidx.recyclerview.widget.RecyclerView recycler = findViewById(R.id.recycler_papers);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        PaperAdapter adapter = new PaperAdapter(paper -> navigateToPaperDetails());
        recycler.setAdapter(adapter);

        DashboardViewModel vm = new ViewModelProvider(this).get(DashboardViewModel.class);
        vm.getPaperDisplayItems().observe(this, adapter::submitList);

        TabLayout tabLayout = findViewById(R.id.tab_layout);
        if (tabLayout.getTabCount() == 0) {
            tabLayout.addTab(tabLayout.newTab().setText("Recently Added"));
            tabLayout.addTab(tabLayout.newTab().setText("Recently Read"));
            tabLayout.addTab(tabLayout.newTab().setText("Favorites"));
        }

        BottomNavigationView bottomNavLeft = findViewById(R.id.bottom_nav_left);
        BottomNavigationView bottomNavRight = findViewById(R.id.bottom_nav_right);

        bottomNavLeft.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_home || itemId == R.id.navigation_library) {
                if (bottomNavRight.getSelectedItemId() != R.id.navigation_right_none) {
                    bottomNavRight.setSelectedItemId(R.id.navigation_right_none);
                }
                handleNavigation(itemId);
                return true;
            } else if (itemId == R.id.navigation_left_none) {
                return true;
            }
            return false;
        });

        bottomNavRight.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.navigation_projects || itemId == R.id.navigation_profile) {
                if (bottomNavLeft.getSelectedItemId() != R.id.navigation_left_none) {
                    bottomNavLeft.setSelectedItemId(R.id.navigation_left_none);
                }
                handleNavigation(itemId);
                return true;
            } else if (itemId == R.id.navigation_right_none) {
                return true;
            }
            return false;
        });

        bottomNavLeft.setSelectedItemId(R.id.navigation_home);
        bottomNavRight.setSelectedItemId(R.id.navigation_right_none);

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
            startActivity(new android.content.Intent(this, com.example.labverse.ui.paper.ImportPaperActivity.class));
            toggleSpeedDial(false);
        });
        fabCollection.setOnClickListener(v -> {
            android.widget.Toast.makeText(this, "Create Collection", android.widget.Toast.LENGTH_SHORT).show();
            toggleSpeedDial(false);
        });
    }

    private void navigateToPaperDetails() {
        Intent intent = new Intent(DashboardActivity.this, PaperDetailActivity.class);
        startActivity(intent);
    }

    private boolean handleNavigation(int itemId) {
        if (itemId == R.id.navigation_home) {
            // Navigate to Home
            return true;
        } else if (itemId == R.id.navigation_library) {
            // Already on Library (Dashboard)
            return true;
        } else if (itemId == R.id.navigation_projects) {
            // Navigate to Projects
            return true;
        } else if (itemId == R.id.navigation_profile) {
            // Navigate to Profile
            return true;
        }
        return false;
    }

    private void toggleSpeedDial(boolean expandIfCollapsed) {
        var scrim = findViewById(R.id.scrim);
        var group = findViewById(R.id.speed_dial_group);
        var rowUpload = findViewById(R.id.row_upload);
        var rowCollection = findViewById(R.id.row_collection);
        var fabMain = (com.google.android.material.floatingactionbutton.FloatingActionButton) findViewById(R.id.fab_main);

        if (!isFabExpanded && expandIfCollapsed) {
            isFabExpanded = true;
            scrim.setVisibility(android.view.View.VISIBLE);
            group.setVisibility(android.view.View.VISIBLE);
            rowCollection.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_up_in));
            rowUpload.startAnimation(android.view.animation.AnimationUtils.loadAnimation(this, R.anim.item_slide_up_in));
            fabMain.setImageResource(R.drawable.ic_close);
        } else if (isFabExpanded) {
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


