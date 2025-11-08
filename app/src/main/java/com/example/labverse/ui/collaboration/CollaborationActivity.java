package com.example.labverse.ui.collaboration;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.labverse.R;
import com.example.labverse.ui.search.SearchPapersActivity;
import com.example.labverse.utils.NetworkUtils;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.example.labverse.ui.profile.ProfileDashboardActivity;
import android.widget.Toast;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CollaborationActivity extends AppCompatActivity {

    // Tab views
    private TextView tabMyCollection;
    private TextView tabShared;
    private TextView tabInvited;
    private View tabIndicator;

    // Floating Action Button
    private FloatingActionButton fabAdd;

    private View searchIcon;

    // Data container
    private LinearLayout containerCollections;

    // Firebase
    private FirebaseAuth auth;
    private FirebaseFirestore firestore;
    private boolean isFirstLoad = true;
    private boolean isLoading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_collaboration_dashboard);
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(android.R.id.content), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();
        setupTabListeners();
        setupFabListener();
        setupSearchListener();

        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();

        // Default: load My Collection
        loadCollectionsForTab(0);
        isFirstLoad = false;
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Reload data when returning from CreateCollectionActivity
        // Only reload if not the first load (to avoid double loading on initial creation)
        if (!isFirstLoad) {
            int currentTab = getCurrentTabPosition();
            loadCollectionsForTab(currentTab);
        } else {
            // Mark first load as complete after onCreate finishes
            isFirstLoad = false;
        }
    }

    private int getCurrentTabPosition() {
        // Determine current tab based on text color
        int myCollectionColor = tabMyCollection.getCurrentTextColor();
        int sharedColor = tabShared.getCurrentTextColor();
        int selectedColor = getResources().getColor(R.color.tab_selected);
        
        if (myCollectionColor == selectedColor) return 0;
        if (sharedColor == selectedColor) return 1;
        return 2;
    }

    private void initViews() {
        // Initialize tab views
        tabMyCollection = findViewById(R.id.tab_my_collection);
        tabShared = findViewById(R.id.tab_shared);
        tabInvited = findViewById(R.id.tab_invited);
        tabIndicator = findViewById(R.id.tab_indicator);

        // Initialize FAB
        fabAdd = findViewById(R.id.fab_main);
        searchIcon = findViewById(R.id.btn_search);
        containerCollections = findViewById(R.id.container_collections);
        ImageView avatar = findViewById(R.id.avatar);
        if (avatar != null) {
            avatar.setOnClickListener(v -> {
                Intent intent = new Intent(this, ProfileDashboardActivity.class);
                startActivity(intent);
            });
        }
    }

    private void setupTabListeners() {
        tabMyCollection.setOnClickListener(v -> selectTab(0));
        tabShared.setOnClickListener(v -> selectTab(1));
        tabInvited.setOnClickListener(v -> selectTab(2));
    }

    private void setupFabListener() {
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, CreateCollectionActivity.class);
            startActivity(intent);
        });
    }

    private void setupSearchListener(){
        searchIcon.setOnClickListener(v -> {
            Intent intent = new Intent(this, SearchPapersActivity.class);
            startActivity(intent);
        });
    }

    private void selectTab(int position) {
        // Reset all tab colors
        tabMyCollection.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabShared.setTextColor(getResources().getColor(R.color.tab_unselected));
        tabInvited.setTextColor(getResources().getColor(R.color.tab_unselected));

        // Set selected tab color
        switch (position) {
            case 0:
                tabMyCollection.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 1:
                tabShared.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
            case 2:
                tabInvited.setTextColor(getResources().getColor(R.color.tab_selected));
                break;
        }

        // Animate tab indicator
        animateTabIndicator(position);
        
        // Handle content change based on selected tab
        handleTabContentChange(position);
    }

    private void animateTabIndicator(int position) {
        // Calculate indicator position based on tab position
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int tabWidth = screenWidth / 3; // Each tab takes 1/3 of the screen width
        int targetX = position * tabWidth;

        // Animate the indicator to the target position
        tabIndicator.animate()
                .translationX(targetX)
                .setDuration(200)
                .start();
    }

    private void handleTabContentChange(int position) {
        loadCollectionsForTab(position);
    }

    private void loadCollectionsForTab(int position) {
        if (containerCollections == null) return;
        
        // Prevent multiple simultaneous loads
        if (isLoading) {
            return;
        }
        
        // Check network connectivity
        if (!NetworkUtils.isInternetAvailable(this)) {
            showNetworkError();
            return;
        }
        
        isLoading = true;
        containerCollections.removeAllViews();

        // Temporarily use test user ID since login is not implemented yet
        String currentUid = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        try {
            firestore.collection("collections").get()
                    .addOnSuccessListener(snap -> {
                        isLoading = false;
                        // Show message if no collections
                        if (snap.isEmpty()) {
                            showEmptyMessage("No collections found");
                            return;
                        }

                        for (QueryDocumentSnapshot doc : snap) {
                            String ownerId = doc.getString("ownerId");

                            // Simple filtering rules by tab
                            boolean include = true;
                            if (position == 0) { // My Collection
                                include = currentUid.equals(ownerId);
                            } else if (position == 1) { // Shared
                                include = !currentUid.equals(ownerId);
                            } else if (position == 2) { // Invited (approx: not owner)
                                include = !currentUid.equals(ownerId);
                            }

                            if (!include) continue;

                            View card = getLayoutInflater().inflate(R.layout.item_collaboration_dashboard, containerCollections, false);

                            TextView title = card.findViewById(R.id.tv_project_title);
                            TextView owner = card.findViewById(R.id.tv_project_owner);
                            TextView members = card.findViewById(R.id.tv_members);
                            TextView papers = card.findViewById(R.id.tv_papers);
                            android.widget.ProgressBar progressBar = card.findViewById(R.id.progress_bar);
                            TextView tvProgress = card.findViewById(R.id.tv_progress_percentage);

                            String name = doc.getString("name");
                            String type = doc.getString("type");
                            String collectionId = doc.getId();
                            
                            title.setText(name != null ? name : "Untitled");
                            owner.setText(type != null ? type : "");
                            members.setText("Members: —");
                            papers.setText("Papers: —");
                            
                            // Set progress to 0% for new collections
                            progressBar.setProgress(0);
                            tvProgress.setText("0%");

                            firestore.collection("collections").document(collectionId)
                                    .collection("members").get()
                                    .addOnSuccessListener(membersSnap -> {
                                        int memberCount = membersSnap.size();
                                        members.setText("Members: " + memberCount);
                                    })
                                    .addOnFailureListener(e -> {
                                        // Silently handle member count error
                                    });

                            firestore.collection("collections").document(collectionId)
                                    .collection("papers").get()
                                    .addOnSuccessListener(papersSnap -> {
                                        int paperCount = papersSnap.size();
                                        papers.setText("Papers: " + paperCount);
                                    })
                                    .addOnFailureListener(e -> {
                                        // Silently handle paper count error
                                    });

                            // Add click listener to open collection detail
                            card.setOnClickListener(v -> {
                                Intent intent = new Intent(CollaborationActivity.this, CollectionDetailActivity.class);
                                intent.putExtra("collection_id", collectionId);
                                intent.putExtra("collection_name", name);
                                intent.putExtra("collection_type", type);
                                startActivity(intent);
                            });

                            containerCollections.addView(card);
                        }
                    })
                    .addOnFailureListener(e -> {
                        isLoading = false;
                        showError("Failed to load collections: " + e.getMessage());
                        android.util.Log.e("CollaborationActivity", "Error loading collections", e);
                    });
        } catch (Exception e) {
            isLoading = false;
            showError("An error occurred: " + e.getMessage());
            android.util.Log.e("CollaborationActivity", "Exception loading collections", e);
        }
    }

    private void showNetworkError() {
        containerCollections.removeAllViews();
        TextView errorMsg = new TextView(this);
        errorMsg.setText("No internet connection. Please check your network and try again.");
        errorMsg.setTextSize(16);
        errorMsg.setPadding(32, 64, 32, 64);
        errorMsg.setGravity(android.view.Gravity.CENTER);
        errorMsg.setTextColor(getResources().getColor(R.color.semanticError));
        containerCollections.addView(errorMsg);
    }

    private void showError(String message) {
        containerCollections.removeAllViews();
        TextView errorMsg = new TextView(this);
        errorMsg.setText(message);
        errorMsg.setTextSize(16);
        errorMsg.setPadding(32, 32, 32, 32);
        errorMsg.setGravity(android.view.Gravity.CENTER);
        errorMsg.setTextColor(getResources().getColor(R.color.semanticError));
        containerCollections.addView(errorMsg);
    }

    private void showEmptyMessage(String message) {
        containerCollections.removeAllViews();
        TextView emptyMsg = new TextView(this);
        emptyMsg.setText(message);
        emptyMsg.setTextSize(16);
        emptyMsg.setPadding(32, 32, 32, 32);
        emptyMsg.setGravity(android.view.Gravity.CENTER);
        emptyMsg.setTextColor(getResources().getColor(R.color.text_secondary));
        containerCollections.addView(emptyMsg);
    }
}
