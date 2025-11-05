package com.example.labverse.ui.search;

import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.labverse.R;
import com.example.labverse.data.model.FilterState;
import com.example.labverse.data.model.PaperStatus;
import com.example.labverse.data.repository.FilterRepository;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.slider.RangeSlider;
import com.google.android.material.textfield.TextInputEditText;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class FilterFragment extends BottomSheetDialogFragment {

    @Inject
    FilterRepository filterRepository;

    private RangeSlider yearSlider;
    private TextView tvYearValue;

    private ChipGroup chipGroupAuthors;
    private TextInputEditText authorsInput;

    private ChipGroup chipGroupKeywords;
    private TextInputEditText keywordsInput;

    private CheckBox checkNature, checkScience, checkCell, checkPNAS;
    private CheckBox checkUnread, checkReading, checkCompleted;
    private Button applyButton, resetButton;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_filter, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        FilterState currentFilterState = filterRepository.getCurrentFilterState();
        if (currentFilterState == null) {
            currentFilterState = FilterState.createDefault();
        }

        bindViews(view);
        setupListeners();
        populateUiFromState(currentFilterState);
    }

    private void bindViews(View view) {
        yearSlider = view.findViewById(R.id.year_slider);
        tvYearValue = view.findViewById(R.id.tv_year_value);

        chipGroupAuthors = view.findViewById(R.id.chip_group_authors);
        authorsInput = view.findViewById(R.id.input_authors);

        chipGroupKeywords = view.findViewById(R.id.chip_group_keywords);
        keywordsInput = view.findViewById(R.id.input_keywords);

        checkNature = view.findViewById(R.id.check_nature);
        checkScience = view.findViewById(R.id.check_science);
        checkCell = view.findViewById(R.id.check_cell);
        checkPNAS = view.findViewById(R.id.check_pnas);

        checkUnread = view.findViewById(R.id.check_unread);
        checkReading = view.findViewById(R.id.check_reading);
        checkCompleted = view.findViewById(R.id.check_completed);

        applyButton = view.findViewById(R.id.btn_apply_filters);
        resetButton = view.findViewById(R.id.btn_reset);
    }

    private void setupListeners() {
        applyButton.setOnClickListener(v -> {
            FilterState newState = buildStateFromUi();
            filterRepository.applyFilter(newState);
            dismiss();
        });

        resetButton.setOnClickListener(v -> {
            populateUiFromState(FilterState.createDefault());
        });

        yearSlider.addOnChangeListener((slider, value, fromUser) -> {
            List<Float> values = slider.getValues();
            updateYearLabel(values);
        });

        authorsInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                String text = v.getText().toString().trim();
                if (!text.isEmpty()) {
                    addNewChip(text, chipGroupAuthors);
                    v.setText("");
                }
                hideKeyboard(v);
                return true;
            }
            return false;
        });

        keywordsInput.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE || (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER)) {
                String text = v.getText().toString().trim();
                if (!text.isEmpty()) {
                    addNewChip(text, chipGroupKeywords);
                    v.setText("");
                }
                hideKeyboard(v);
                return true;
            }
            return false;
        });
    }

    private void populateUiFromState(FilterState state) {
        yearSlider.setValues((float) state.getMinYear(), (float) state.getMaxYear());
        updateYearLabel(yearSlider.getValues());

        chipGroupAuthors.removeAllViews();
        for (String author : state.getAuthors()) {
            addNewChip(author, chipGroupAuthors);
        }
        authorsInput.setText("");

        chipGroupKeywords.removeAllViews();
        for (String keyword : state.getKeywords()) {
            addNewChip(keyword, chipGroupKeywords);
        }
        keywordsInput.setText("");

        checkNature.setChecked(state.getJournals().contains("Nature"));
        checkScience.setChecked(state.getJournals().contains("Science"));
        checkCell.setChecked(state.getJournals().contains("Cell"));
        checkPNAS.setChecked(state.getJournals().contains("PNAS"));

        checkUnread.setChecked(state.getStatuses().contains(PaperStatus.UNREAD));
        checkReading.setChecked(state.getStatuses().contains(PaperStatus.READING));
        checkCompleted.setChecked(state.getStatuses().contains(PaperStatus.COMPLETED));
    }

    private FilterState buildStateFromUi() {
        List<Float> yearValues = yearSlider.getValues();
        int minYear = yearValues.get(0).intValue();
        int maxYear = yearValues.get(1).intValue();

        Set<String> authors = buildSetFromChipGroup(chipGroupAuthors);
        Set<String> keywords = buildSetFromChipGroup(chipGroupKeywords);

        String pendingAuthor = authorsInput.getText().toString().trim();
        if (!pendingAuthor.isEmpty()) authors.add(pendingAuthor);

        String pendingKeyword = keywordsInput.getText().toString().trim();
        if (!pendingKeyword.isEmpty()) keywords.add(pendingKeyword);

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

    // --- HÀM HỖ TRỢ ---
    private void addNewChip(String text, ChipGroup chipGroup) {
        Chip chip = new Chip(getContext());
        chip.setText(text);
        chip.setCloseIconVisible(true);
        chip.setClickable(false);
        chip.setCheckable(false);

        chip.setOnCloseIconClickListener(v -> {
            chipGroup.removeView(chip);
        });

        chipGroup.addView(chip);
    }

    private Set<String> buildSetFromChipGroup(ChipGroup chipGroup) {
        Set<String> set = new HashSet<>();
        for (int i = 0; i < chipGroup.getChildCount(); i++) {
            Chip chip = (Chip) chipGroup.getChildAt(i);
            set.add(chip.getText().toString());
        }
        return set;
    }

    private void updateYearLabel(List<Float> values) {
        String label = String.format(Locale.getDefault(), "%.0f - %.0f", values.get(0), values.get(1));
        tvYearValue.setText(label);
    }

    private void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) requireContext().getSystemService(Context.INPUT_METHOD_SERVICE);
        imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
    }
}