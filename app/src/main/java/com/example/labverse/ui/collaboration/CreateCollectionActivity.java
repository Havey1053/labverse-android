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
    private CheckBox checkBoxAddPapers;
    private CheckBox checkBoxComment;
    private CheckBox checkBoxAutoAssign;
    private Button buttonCreate;
    private AppCompatButton buttonCancel;
    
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
        checkBoxAddPapers = findViewById(R.id.checkBoxAddPapers);
        checkBoxComment = findViewById(R.id.checkBoxComment);
        checkBoxAutoAssign = findViewById(R.id.checkBoxAutoAssign);
        buttonCreate = findViewById(R.id.buttonCreate);
        buttonCancel = findViewById(R.id.buttonCancel);
    }
    
    private void setupClickListeners() {
        imageViewBack.setOnClickListener(v -> finish());
        
        buttonCreate.setOnClickListener(v -> {
            // TODO: Implement create collection functionality
            finish();
        });
        
        buttonCancel.setOnClickListener(v -> finish());
        
        layoutAddAnother.setOnClickListener(v -> {
            // TODO: Implement add another member functionality
        });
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
}
