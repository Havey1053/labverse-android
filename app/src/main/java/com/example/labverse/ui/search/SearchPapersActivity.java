package com.example.labverse.ui.search;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.R;
import com.example.labverse.data.model.FilterState;
import com.example.labverse.data.repository.FilterRepository;
import com.example.labverse.viewmodel.SearchViewModel;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import javax.inject.Inject;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class SearchPapersActivity extends AppCompatActivity {

    @Inject
    FilterRepository filterRepository;

    private SearchViewModel viewModel;
    private PaperAdapter paperAdapter;
    private RecyclerView recyclerView;

    private MaterialToolbar toolbar;
    private TextInputEditText searchInputEditText;
    private Chip chipFilters;
    private ChipGroup recentSearchesChipGroup;
    private Chip chipDate;
    private Chip chipAuthor;
    private Chip chipSort;

    private String currentSearchQuery = "";

    private static final String PREFS_NAME = "SearchHistoryPrefs";
    private static final String KEY_SEARCH_HISTORY = "recent_searches";
    private static final int MAX_RECENT_SEARCHES = 5;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search_papers);

        toolbar = findViewById(R.id.toolbar);
        searchInputEditText = findViewById(R.id.search_input_edit_text);
        chipFilters = findViewById(R.id.chip_filters);
        recentSearchesChipGroup = findViewById(R.id.recent_searches_chip_group);
        recyclerView = findViewById(R.id.papers_recycler_view);

        chipDate = findViewById(R.id.chip_date);
        chipAuthor = findViewById(R.id.chip_author);
        chipSort = findViewById(R.id.chip_sort);

        viewModel = new ViewModelProvider(this).get(SearchViewModel.class);

        setupToolbar();
        setupRecyclerView();
        setupSearch();
        setupActionChips();
        setupRecentSearches();

        observeViewModel();
        observeFilterState();
        updateFilterChips(filterRepository.getCurrentFilterState());
    }

    private void setupToolbar() {
        setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());
    }

    private void setupRecyclerView() {
        paperAdapter = new PaperAdapter(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(paperAdapter);
    }

    private void setupSearch() {
        searchInputEditText.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEARCH ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER && event.getAction() == KeyEvent.ACTION_DOWN)) {

                currentSearchQuery = v.getText().toString().trim();
                triggerSearch();

                hideKeyboard(v);
                return true;
            }
            return false;
        });
    }

    private void setupActionChips() {
        chipFilters.setOnClickListener(v -> {
            FilterFragment filterFragment = new FilterFragment();

            filterFragment.show(getSupportFragmentManager(), "FilterFragmentTag");
        });
    }

    private void setupRecentSearches() {
        List<String> recentSearches = loadSearchHistory();

        recentSearchesChipGroup.removeAllViews();
        for (String searchTerm : recentSearches) {
            Chip chip = new Chip(this);
            chip.setText(searchTerm);
            chip.setChipIconResource(R.drawable.ic_history);
            chip.setChipIconVisible(true);

            chip.setOnClickListener(v -> {
                searchInputEditText.setText(searchTerm);
                searchInputEditText.setSelection(searchTerm.length());
                currentSearchQuery = searchTerm;
                triggerSearch();
            });

            recentSearchesChipGroup.addView(chip);
        }
    }

    private void observeViewModel() {
        viewModel.filteredPapers.observe(this, papers -> {
            paperAdapter.setPapers(papers);
        });
    }

    private void observeFilterState() {
        filterRepository.filterState.observe(this, state -> {
            triggerSearch(state);
            updateFilterChips(state);
        });
    }

    private void triggerSearch() {
        FilterState currentState = filterRepository.getCurrentFilterState();
        triggerSearch(currentState);
    }

    private void triggerSearch(FilterState stateToSearch) {
        if (currentSearchQuery != null && !currentSearchQuery.isEmpty()) {
            saveSearchQuery(currentSearchQuery);
            setupRecentSearches();
        }

        viewModel.applyFilter(stateToSearch, currentSearchQuery);
    }

    private void hideKeyboard(View view) {
        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        if (imm != null) {
            imm.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
    private List<String> loadSearchHistory() {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_SEARCH_HISTORY, new LinkedHashSet<>());
        List<String> historyList = new ArrayList<>(historySet);
        Collections.reverse(historyList);
        return historyList;
    }
    private void saveSearchQuery(String query) {
        if (query == null || query.trim().isEmpty()) {
            return;
        }

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> historySet = prefs.getStringSet(KEY_SEARCH_HISTORY, new LinkedHashSet<>());

        List<String> historyList = new ArrayList<>(historySet);

        historyList.remove(query);

        historyList.add(query);

        while (historyList.size() > MAX_RECENT_SEARCHES) {
            historyList.remove(0);
        }

        SharedPreferences.Editor editor = prefs.edit();
        editor.putStringSet(KEY_SEARCH_HISTORY, new LinkedHashSet<>(historyList));
        editor.apply();
    }

    private void updateFilterChips(FilterState state) {
        FilterState defaultState = FilterState.createDefault();
        if (state == null) {
            state = defaultState;
        }

        boolean isDateDefault = state.getMinYear() == defaultState.getMinYear() &&
                state.getMaxYear() == defaultState.getMaxYear();

        if (isDateDefault) {
            chipDate.setText("Date");
        } else {
            String dateRange = String.format(Locale.getDefault(), "%d - %d",
                    state.getMinYear(), state.getMaxYear());
            chipDate.setText(dateRange);
        }

        Set<String> authors = state.getAuthors();
        if (authors == null || authors.isEmpty()) {
            chipAuthor.setText("Author");
        } else {
            String firstAuthor = authors.iterator().next();
            if (authors.size() > 1) {
                chipAuthor.setText(String.format(Locale.getDefault(), "%s +%d",
                        firstAuthor, authors.size() - 1));
            } else {
                chipAuthor.setText(firstAuthor);
            }
        }

        chipSort.setText("Sort");
    }
}