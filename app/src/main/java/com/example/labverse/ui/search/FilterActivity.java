package com.example.labverse.ui.search;


import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.CheckBox;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.labverse.R;
import com.example.labverse.data.model.PaperStatus;
import com.example.labverse.data.model.FilterState;
import com.example.labverse.data.repository.FilterRepository;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class FilterActivity extends AppCompatActivity {

    @Inject
    FilterRepository filterRepository;

    // UI Components
    private RangeSlider yearSlider;
    private TextInputEditText authorsInput;
    private TextInputEditText keywordsInput;
    private CheckBox checkNature, checkScience, checkCell, checkPNAS;
    private CheckBox checkUnread, checkReading, checkCompleted;
    private Button applyButton, resetButton;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_filter);

        FilterState currentFilterState = filterRepository.getCurrentFilterState();
        if (currentFilterState == null) {
            currentFilterState = FilterState.createDefault();
        }

        bindViews();
        populateUiFromState(currentFilterState);
        setupListeners();
    }

    private void bindViews() {
        yearSlider = findViewById(R.id.year_slider);
        authorsInput = findViewById(R.id.input_authors);
        keywordsInput = findViewById(R.id.input_keywords);

        checkNature = findViewById(R.id.check_nature);
        checkScience = findViewById(R.id.check_science);
        checkCell = findViewById(R.id.check_cell);
        checkPNAS = findViewById(R.id.check_pnas);

        checkUnread = findViewById(R.id.check_unread);
        checkReading = findViewById(R.id.check_reading);
        checkCompleted = findViewById(R.id.check_completed);

        applyButton = findViewById(R.id.btn_apply_filters);
        resetButton = findViewById(R.id.btn_reset);
    }

    private void setupListeners() {
        applyButton.setOnClickListener(v -> {
            FilterState newState = buildStateFromUi();

            filterRepository.applyFilter(newState);

            finish();
        });

        resetButton.setOnClickListener(v -> {
            populateUiFromState(FilterState.createDefault());
        });
    }

    private void populateUiFromState(FilterState state) {
        // Year Slider
        yearSlider.setValues((float) state.getMinYear(), (float) state.getMaxYear());

        // Authors & Keywords
        authorsInput.setText(TextUtils.join(", ", state.getAuthors()));
        keywordsInput.setText(TextUtils.join(", ", state.getKeywords()));

        // Journals
        checkNature.setChecked(state.getJournals().contains("Nature"));
        checkScience.setChecked(state.getJournals().contains("Science"));
        checkCell.setChecked(state.getJournals().contains("Cell"));
        checkPNAS.setChecked(state.getJournals().contains("PNAS"));

        // Status
        checkUnread.setChecked(state.getStatuses().contains(PaperStatus.UNREAD));
        checkReading.setChecked(state.getStatuses().contains(PaperStatus.READING));
        checkCompleted.setChecked(state.getStatuses().contains(PaperStatus.COMPLETED));
    }

    private FilterState buildStateFromUi() {
        List<Float> yearValues = yearSlider.getValues();
        int minYear = yearValues.get(0).intValue();
        int maxYear = yearValues.get(1).intValue();

        Set<String> authors = splitStringIntoSet(authorsInput.getText().toString());
        Set<String> keywords = splitStringIntoSet(keywordsInput.getText().toString());

        Set<String> journals = new HashSet<>();
        if (checkNature.isChecked()) journals.add("Nature");
        if (checkScience.isChecked()) journals.add("Science");
        if (checkCell.isChecked()) journals.add("Cell");
        if (checkPNAS.isChecked()) journals.add("PNAS");

        Set<PaperStatus> statuses = new HashSet<>();
        if (checkUnread.isChecked()) statuses.add(PaperStatus.UNREAD);
        if (checkReading.isChecked()) statuses.add(PaperStatus.READING);
        if (checkCompleted.isChecked()) statuses.add(PaperStatus.COMPLETED);

        return new FilterState(minYear, maxYear, authors, journals, keywords, statuses);
    }

    private Set<String> splitStringIntoSet(String input) {
        if (input == null || input.trim().isEmpty()) {
            return new HashSet<>();
        }
        return Arrays.stream(input.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());
    }
}
