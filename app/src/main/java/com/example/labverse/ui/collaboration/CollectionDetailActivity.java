package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class CollectionDetailActivity extends AppCompatActivity {
    
    private TextView textViewProjectTitle;
    private ImageView imageViewBack;
    
    // Tab elements
    private TextView tabPapers;
    private TextView tabMembers;
    private TextView tabAnalytics;
    private View tabIndicator;
    
    // Content container (for both papers and members)
    private LinearLayout containerContent;
    
    // Firebase
    private FirebaseFirestore firestore;
    private String collectionId;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_collection_detail);
        
        // Get collection ID from intent
        collectionId = getIntent().getStringExtra("collection_id");
        String collectionName = getIntent().getStringExtra("collection_name");
        
        firestore = FirebaseFirestore.getInstance();
        
        initViews();
        setupClickListeners();
        setupTabIndicator();
        
        // Load collection data
        if (collectionId != null) {
            loadCollectionData();
            if (collectionName != null) {
                textViewProjectTitle.setText(collectionName);
            }
        } else {
            // Fallback if no ID provided
            textViewProjectTitle.setText(getString(R.string.project_alpha_title));
        }
    }
    
    private void initViews() {
        textViewProjectTitle = findViewById(R.id.textViewProjectTitle);
        imageViewBack = findViewById(R.id.imageViewBack);
        
        // Tab views
        tabPapers = findViewById(R.id.tab_papers);
        tabMembers = findViewById(R.id.tab_members);
        tabAnalytics = findViewById(R.id.tab_analytics);
        tabIndicator = findViewById(R.id.tab_indicator);
        
        // Content container
        containerContent = findViewById(R.id.containerContent);
    }
    
    private void loadCollectionData() {
        if (collectionId == null) return;
        
        firestore.collection("collections").document(collectionId).get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        // Update title
                        String name = documentSnapshot.getString("name");
                        if (name != null) {
                            textViewProjectTitle.setText(name);
                        }
                        
                        // Load papers list by default (since Papers tab is selected first)
                        loadPapersList();
                    }
                })
                .addOnFailureListener(e -> {
                    // Handle error
                });
    }
    
    private void loadPapersList() {
        if (collectionId == null) {
            showEmptyMessage("Collection ID not found");
            return;
        }
        
        containerContent.removeAllViews();
        
        // Show loading message
        TextView loadingMsg = new TextView(this);
        loadingMsg.setText("Loading papers...");
        loadingMsg.setTextSize(16);
        loadingMsg.setPadding(32, 32, 32, 32);
        loadingMsg.setGravity(android.view.Gravity.CENTER);
        loadingMsg.setTextColor(getColor(R.color.text_secondary));
        containerContent.addView(loadingMsg);
        
        // Load papers from subcollection "papers"
        firestore.collection("collections").document(collectionId)
                .collection("papers").get()
                .addOnSuccessListener(querySnapshot -> {
                    containerContent.removeAllViews();
                    
                    if (querySnapshot.isEmpty()) {
                        showEmptyMessage("No papers found in this collection.\nYou can add papers later.");
                        return;
                    }
                    
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        String title = doc.getString("title");
                        String authors = doc.getString("authors");
                        String year = doc.getString("year");
                        String journal = doc.getString("journal");
                        
                        View paperView = createPaperView(
                            title != null ? title : "Untitled Paper",
                            authors != null ? authors : "Unknown Authors",
                            year != null ? year : "",
                            journal != null ? journal : ""
                        );
                        containerContent.addView(paperView);
                    }
                })
                .addOnFailureListener(e -> {
                    containerContent.removeAllViews();
                    showErrorMessage("Failed to load papers: " + e.getMessage());
                });
    }
    
    private void showAnalyticsPlaceholder() {
        containerContent.removeAllViews();
        
        TextView placeholderMsg = new TextView(this);
        placeholderMsg.setText("Analytics feature coming soon...\n\nThis section will show:\n- Reading progress\n- Member activity\n- Paper statistics");
        placeholderMsg.setTextSize(16);
        placeholderMsg.setPadding(32, 64, 32, 64);
        placeholderMsg.setGravity(android.view.Gravity.CENTER);
        placeholderMsg.setTextColor(getColor(R.color.text_secondary));
        placeholderMsg.setLineSpacing(8, 1.0f);
        containerContent.addView(placeholderMsg);
    }
    
    private void showEmptyMessage(String message) {
        TextView emptyMsg = new TextView(this);
        emptyMsg.setText(message);
        emptyMsg.setTextSize(16);
        emptyMsg.setPadding(32, 64, 32, 64);
        emptyMsg.setGravity(android.view.Gravity.CENTER);
        emptyMsg.setTextColor(getColor(R.color.text_secondary));
        emptyMsg.setLineSpacing(8, 1.0f);
        containerContent.addView(emptyMsg);
    }
    
    private void showErrorMessage(String message) {
        TextView errorMsg = new TextView(this);
        errorMsg.setText(message);
        errorMsg.setTextSize(14);
        errorMsg.setPadding(32, 32, 32, 32);
        errorMsg.setGravity(android.view.Gravity.CENTER);
        errorMsg.setTextColor(getColor(R.color.text_secondary));
        containerContent.addView(errorMsg);
    }
    
    private View createPaperView(String title, String authors, String year, String journal) {
        // Inflate paper item layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View paperView = inflater.inflate(R.layout.searched_item_paper, containerContent, false);
        
        // Find TextViews by ID
        TextView titleTextView = paperView.findViewById(R.id.tv_paper_title);
        TextView authorsTextView = paperView.findViewById(R.id.tv_paper_authors);
        TextView infoTextView = paperView.findViewById(R.id.tv_paper_info);
        
        if (titleTextView != null) {
            titleTextView.setText(title);
        }
        
        if (authorsTextView != null) {
            authorsTextView.setText(authors);
        }
        
        if (infoTextView != null) {
            String info = "";
            if (!year.isEmpty() && !journal.isEmpty()) {
                info = year + ", " + journal;
            } else if (!year.isEmpty()) {
                info = year;
            } else if (!journal.isEmpty()) {
                info = journal;
            } else {
                info = "No additional information";
            }
            infoTextView.setText(info);
        }
        
        return paperView;
    }
    
    private void loadMembersList() {
        if (collectionId == null) {
            showEmptyMessage("Collection ID not found");
            return;
        }
        
        containerContent.removeAllViews();
        
        firestore.collection("collections").document(collectionId)
                .collection("members").get()
                .addOnSuccessListener(querySnapshot -> {
                    if (querySnapshot.isEmpty()) {
                        showEmptyMessage("No members found in this collection.");
                        return;
                    }
                    
                    for (QueryDocumentSnapshot doc : querySnapshot) {
                        String email = doc.getString("email");
                        String role = doc.getString("role");
                        
                        if (email != null) {
                            View memberView = createMemberView(email, role != null ? role : "member");
                            containerContent.addView(memberView);
                        }
                    }
                })
                .addOnFailureListener(e -> {
                    showErrorMessage("Failed to load members: " + e.getMessage());
                });
    }
    
    private View createMemberView(String email, String role) {
        // Inflate member item layout
        LayoutInflater inflater = LayoutInflater.from(this);
        View memberView = inflater.inflate(R.layout.item_member, containerContent, false);
        
        // Find TextViews by ID
        TextView nameTextView = memberView.findViewById(R.id.tv_member_name);
        TextView roleTextView = memberView.findViewById(R.id.tv_member_role);
        TextView statusTextView = memberView.findViewById(R.id.tv_member_status);
        
        // Set member name from email (extract name part or use email)
        String displayName = email;
        if (email.contains("@")) {
            String namePart = email.substring(0, email.indexOf("@"));
            // Capitalize first letter and format
            if (!namePart.isEmpty()) {
                displayName = namePart.substring(0, 1).toUpperCase() + 
                             (namePart.length() > 1 ? namePart.substring(1).replace(".", " ") : "");
            }
        }
        if (nameTextView != null) {
            nameTextView.setText(displayName);
        }
        
        // Set role (owner, editor, viewer)
        String roleDisplay = role;
        if ("owner".equals(role)) {
            roleDisplay = "Owner";
        } else if ("editor".equals(role)) {
            roleDisplay = "Editor";
        } else if ("viewer".equals(role)) {
            roleDisplay = "Viewer";
        } else {
            roleDisplay = "Member";
        }
        if (roleTextView != null) {
            roleTextView.setText(roleDisplay);
        }
        
        // Set status
        if (statusTextView != null) {
            statusTextView.setText("Active");
        }
        
        return memberView;
    }
    
    private void setupClickListeners() {
        imageViewBack.setOnClickListener(v -> finish());
        
        findViewById(R.id.buttonInviteMembers).setOnClickListener(v -> {
            // TODO: Implement invite members functionality
        });
        
        // Tab click listeners
        tabPapers.setOnClickListener(v -> selectTab(0));
        tabMembers.setOnClickListener(v -> selectTab(1));
        tabAnalytics.setOnClickListener(v -> selectTab(2));
    }
    
    private void setupTabIndicator() {
        // Set initial position for Papers tab (selected by default)
        selectTab(0);
    }
    
    private void selectTab(int position) {
        // Reset all tabs
        tabPapers.setTextColor(getColor(R.color.tab_unselected));
        tabMembers.setTextColor(getColor(R.color.tab_unselected));
        tabAnalytics.setTextColor(getColor(R.color.tab_unselected));
        
        // Set selected tab
        switch (position) {
            case 0: // Papers
                tabPapers.setTextColor(getColor(R.color.tab_selected));
                tabPapers.setTypeface(null, android.graphics.Typeface.BOLD);
                tabMembers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabAnalytics.setTypeface(null, android.graphics.Typeface.NORMAL);
                // Load papers list when tab is selected
                loadPapersList();
                break;
            case 1: // Members
                tabMembers.setTextColor(getColor(R.color.tab_selected));
                tabMembers.setTypeface(null, android.graphics.Typeface.BOLD);
                tabPapers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabAnalytics.setTypeface(null, android.graphics.Typeface.NORMAL);
                // Load members list when tab is selected
                loadMembersList();
                break;
            case 2: // Analytics
                tabAnalytics.setTextColor(getColor(R.color.tab_selected));
                tabAnalytics.setTypeface(null, android.graphics.Typeface.BOLD);
                tabPapers.setTypeface(null, android.graphics.Typeface.NORMAL);
                tabMembers.setTypeface(null, android.graphics.Typeface.NORMAL);
                // Show temporary message for analytics
                showAnalyticsPlaceholder();
                break;
        }
        
        // Move tab indicator
        moveTabIndicator(position);
    }
    
    private void moveTabIndicator(int position) {
        tabIndicator.post(() -> {
            int tabWidth = tabPapers.getWidth();
            int indicatorWidth = tabWidth / 3; // Assuming equal width tabs
            int startMargin = position * tabWidth;
            
            android.widget.LinearLayout.LayoutParams params = 
                (android.widget.LinearLayout.LayoutParams) tabIndicator.getLayoutParams();
            params.width = tabWidth;
            params.leftMargin = startMargin;
            tabIndicator.setLayoutParams(params);
        });
    }
}