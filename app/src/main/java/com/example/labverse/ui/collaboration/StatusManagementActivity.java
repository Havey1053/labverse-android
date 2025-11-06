package com.example.labverse.ui.collaboration;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.labverse.R;


public class StatusManagementActivity extends AppCompatActivity {

    private RadioGroup readingStatusGroup;
    private RadioGroup priorityLevelGroup;
    private CheckBox drArmaniCheckbox;
    private CheckBox drChenCheckbox;
    private CheckBox drBakerCheckbox;
    private EditText notesEditText;
    private TextView dueDateText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_status_management);

        initializeViews();
        setupClickListeners();
        setDefaultValues();
    }

    private void initializeViews() {
        // Initialize all views
        readingStatusGroup = findViewById(R.id.reading_status_group);
        priorityLevelGroup = findViewById(R.id.priority_level_group);
        drArmaniCheckbox = findViewById(R.id.checkbox_dr_armani);
        drChenCheckbox = findViewById(R.id.checkbox_dr_chen);
        drBakerCheckbox = findViewById(R.id.checkbox_dr_baker);
        notesEditText = findViewById(R.id.notes_edit_text);
        dueDateText = findViewById(R.id.due_date_text);

        // Back button
        ImageView backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish());
    }

    private void setupClickListeners() {
        // Reading status change listener
        readingStatusGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedButton = findViewById(checkedId);
            if (selectedButton != null) {
                Toast.makeText(this, "Reading status: " + selectedButton.getText(), Toast.LENGTH_SHORT).show();
            }
        });

        // Priority level change listener
        priorityLevelGroup.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedButton = findViewById(checkedId);
            if (selectedButton != null) {
                Toast.makeText(this, "Priority level: " + selectedButton.getText(), Toast.LENGTH_SHORT).show();
            }
        });

        // Due date click listener
        dueDateText.setOnClickListener(v -> {
            // TODO: Implement date picker dialog
            Toast.makeText(this, "Date picker will be implemented", Toast.LENGTH_SHORT).show();
        });

        // Checkbox change listeners
        drArmaniCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Dr. Armani: " + (isChecked ? "Assigned" : "Unassigned"), Toast.LENGTH_SHORT).show();
        });

        drChenCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Dr. Chen: " + (isChecked ? "Assigned" : "Unassigned"), Toast.LENGTH_SHORT).show();
        });

        drBakerCheckbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            Toast.makeText(this, "Dr. Baker: " + (isChecked ? "Assigned" : "Unassigned"), Toast.LENGTH_SHORT).show();
        });
    }

    private void setDefaultValues() {
        // Set default reading status to "In Progress"
        RadioButton inProgressRadio = findViewById(R.id.radio_in_progress);
        if (inProgressRadio != null) {
            inProgressRadio.setChecked(true);
        }

        // Set default priority level to "Medium"
        RadioButton mediumPriorityRadio = findViewById(R.id.radio_medium);
        if (mediumPriorityRadio != null) {
            mediumPriorityRadio.setChecked(true);
        }

        // Set default assigned members
        drArmaniCheckbox.setChecked(true);
        drChenCheckbox.setChecked(true);
        drBakerCheckbox.setChecked(false);
    }

    // Method to get current status data (can be used for saving)
    public StatusData getCurrentStatusData() {
        StatusData statusData = new StatusData();
        
        // Get reading status
        int readingStatusId = readingStatusGroup.getCheckedRadioButtonId();
        RadioButton readingStatusRadio = findViewById(readingStatusId);
        if (readingStatusRadio != null) {
            statusData.readingStatus = readingStatusRadio.getText().toString();
        }

        // Get priority level
        int priorityLevelId = priorityLevelGroup.getCheckedRadioButtonId();
        RadioButton priorityLevelRadio = findViewById(priorityLevelId);
        if (priorityLevelRadio != null) {
            statusData.priorityLevel = priorityLevelRadio.getText().toString();
        }

        // Get assigned members
        statusData.drArmaniAssigned = drArmaniCheckbox.isChecked();
        statusData.drChenAssigned = drChenCheckbox.isChecked();
        statusData.drBakerAssigned = drBakerCheckbox.isChecked();

        // Get notes
        statusData.notes = notesEditText.getText().toString();

        return statusData;
    }

    // Simple data class to hold status information
    public static class StatusData {
        public String readingStatus = "";
        public String priorityLevel = "";
        public boolean drArmaniAssigned = false;
        public boolean drChenAssigned = false;
        public boolean drBakerAssigned = false;
        public String notes = "";
    }
}
