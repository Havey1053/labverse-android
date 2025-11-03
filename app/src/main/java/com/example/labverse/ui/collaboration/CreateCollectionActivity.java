package com.example.labverse.ui.collaboration;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatButton;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.labverse.R;
import com.example.labverse.domain.entities.CollectionEntity;
import com.example.labverse.domain.entities.CollectionMember;
import com.example.labverse.data.repository.CollectionRepository;
import com.google.firebase.auth.FirebaseAuth;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

import dagger.hilt.android.AndroidEntryPoint;
import jakarta.inject.Inject;

@AndroidEntryPoint
public class CreateCollectionActivity extends AppCompatActivity {
    
    private ImageView imageViewBack;
    private EditText editTextCollectionName;
    private EditText editTextDescription;
    private RadioGroup radioGroupCollectionType;
    private RadioButton radioPersonal;
    private RadioButton radioCourseSeminar;
    private RadioButton radioLabProject;
    private RadioButton radioJournalClub;
    private EditText editTextAddMembers;
    private LinearLayout layoutAddAnother;
    private LinearLayout containerMemberChips;
    private CheckBox checkBoxAddPapers;
    private CheckBox checkBoxComment;
    private CheckBox checkBoxAutoAssign;
    private Button buttonCreate;
    private AppCompatButton buttonCancel;
    
    private List<String> selectedEmails;

    @Inject
    FirebaseAuth auth;

    @Inject
    CollectionRepository collectionRepository;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_collection);
        
        initViews();
        setupClickListeners();
        setupDefaultValues();
    }
    
    private void initViews() {
        imageViewBack = findViewById(R.id.imageViewBack);
        editTextCollectionName = findViewById(R.id.editTextCollectionName);
        editTextDescription = findViewById(R.id.editTextDescription);
        radioGroupCollectionType = findViewById(R.id.radioGroupCollectionType);
        radioPersonal = findViewById(R.id.radioPersonal);
        radioCourseSeminar = findViewById(R.id.radioCourseSeminar);
        radioLabProject = findViewById(R.id.radioLabProject);
        radioJournalClub = findViewById(R.id.radioJournalClub);
        editTextAddMembers = findViewById(R.id.editTextAddMembers);
        layoutAddAnother = findViewById(R.id.textViewAddAnother);
        containerMemberChips = findViewById(R.id.containerMemberChips);
        checkBoxAddPapers = findViewById(R.id.checkBoxAddPapers);
        checkBoxComment = findViewById(R.id.checkBoxComment);
        checkBoxAutoAssign = findViewById(R.id.checkBoxAutoAssign);
        buttonCreate = findViewById(R.id.buttonCreate);
        buttonCancel = findViewById(R.id.buttonCancel);
        
        selectedEmails = new ArrayList<>();
    }
    
    private void setupClickListeners() {
        imageViewBack.setOnClickListener(v -> finish());
        
        buttonCreate.setOnClickListener(v -> onCreateCollectionClicked());
        
        buttonCancel.setOnClickListener(v -> finish());
        
        layoutAddAnother.setOnClickListener(v -> addMemberEmail());
    }
    
    private void setupDefaultValues() {
        // Set default values as shown in the image
        editTextCollectionName.setText("Neuro-Cognitive Study");
        editTextDescription.setText("A collection of papers for the upcoming seminar on advanced neuro-cognitive models and their applications in human-computer interaction.");
        
        // Set Course/Seminar as selected by default
        radioCourseSeminar.setChecked(true);
        
        // Set default permissions
        checkBoxAddPapers.setChecked(true);
        checkBoxComment.setChecked(true);
        checkBoxAutoAssign.setChecked(false);
    }

    private void onCreateCollectionClicked() {
        String name = editTextCollectionName.getText().toString().trim();
        String description = editTextDescription.getText().toString().trim();

        // Validate collection name
        if (name.isEmpty()) {
            Toast.makeText(this, "Collection name cannot be empty", Toast.LENGTH_SHORT).show();
            return;
        }

        int checkedId = radioGroupCollectionType.getCheckedRadioButtonId();
        String type = "personal";
        if (checkedId == R.id.radioCourseSeminar) type = "course_seminar";
        else if (checkedId == R.id.radioLabProject) type = "lab_project";
        else if (checkedId == R.id.radioJournalClub) type = "journal_club";

        // Temporarily use a test ownerId since login is not implemented yet
        String ownerId = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : "test_user_id";

        boolean canAdd = checkBoxAddPapers.isChecked();
        boolean canComment = checkBoxComment.isChecked();
        boolean autoAssign = checkBoxAutoAssign.isChecked();

        CollectionEntity entity = new CollectionEntity(
                name,
                description,
                type,
                ownerId,
                canAdd,
                canComment,
                autoAssign
        );

        // Use selected emails from chips
        List<CollectionMember> members = new ArrayList<>();
        for (String email : selectedEmails) {
            members.add(new CollectionMember(email, "editor"));
        }

        // Ensure owner is recorded as a member too (if logged in, otherwise add test member)
        if (auth.getCurrentUser() != null && auth.getCurrentUser().getEmail() != null) {
            members.add(0, new CollectionMember(auth.getCurrentUser().getEmail(), "owner"));
        } else {
            members.add(0, new CollectionMember("owner@test.com", "owner"));
        }

        buttonCreate.setEnabled(false);
        collectionRepository.createCollection(entity, members)
                .addOnSuccessListener(doc -> {
                    Toast.makeText(this, "Collection created successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    buttonCreate.setEnabled(true);
                    Toast.makeText(this, "Failed to create collection: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
    
    private void addMemberEmail() {
        String email = editTextAddMembers.getText().toString().trim();
        
        if (email.isEmpty()) {
            Toast.makeText(this, "Please enter an email address", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Validate email domain
        if (!isValidEmailDomain(email)) {
            Toast.makeText(this, "Invalid email domain. Only @fpt.edu.vn and @gmail.com are allowed", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Check if email already exists
        if (selectedEmails.contains(email)) {
            Toast.makeText(this, "This email is already added", Toast.LENGTH_SHORT).show();
            return;
        }
        
        // Add email to list and create chip
        selectedEmails.add(email);
        createEmailChip(email);
        editTextAddMembers.setText("");
    }
    
    private void createEmailChip(String email) {
        // Create chip layout similar to the original design
        LinearLayout chip = new LinearLayout(this);
        chip.setOrientation(LinearLayout.HORIZONTAL);
        chip.setBackgroundResource(R.drawable.member_chip_background);
        chip.setPadding(
            (int) getResources().getDimension(R.dimen.spacing_small),
            (int) getResources().getDimension(R.dimen.spacing_small),
            (int) getResources().getDimension(R.dimen.spacing_small),
            (int) getResources().getDimension(R.dimen.spacing_small)
        );
        
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.bottomMargin = (int) getResources().getDimension(R.dimen.spacing_small);
        chip.setLayoutParams(params);
        
        // Email text
        TextView emailText = new TextView(this);
        emailText.setText(email);
        emailText.setTextSize(14);
        emailText.setTextColor(getResources().getColor(R.color.text_primary));
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        textParams.setMarginEnd((int) getResources().getDimension(R.dimen.spacing_small));
        emailText.setLayoutParams(textParams);
        chip.addView(emailText);
        
        // Close button
        ImageView closeIcon = new ImageView(this);
        closeIcon.setImageResource(R.drawable.ic_close);
        closeIcon.setColorFilter(getResources().getColor(R.color.text_secondary));
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(
            (int) getResources().getDimension(R.dimen.icon_small),
            (int) getResources().getDimension(R.dimen.icon_small)
        );
        closeIcon.setLayoutParams(iconParams);
        closeIcon.setOnClickListener(v -> {
            selectedEmails.remove(email);
            containerMemberChips.removeView(chip);
        });
        chip.addView(closeIcon);
        
        containerMemberChips.addView(chip);
    }
    
    private boolean isValidEmailDomain(String email) {
        // Email must end with @fpt.edu.vn or @gmail.com
        return email.endsWith("@fpt.edu.vn") || email.endsWith("@gmail.com");
    }
}
