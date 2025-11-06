package com.example.labverse.ui.paper;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.labverse.data.model.Citation;
import com.example.labverse.databinding.FragmentPaperCitationsBinding;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PaperCitationsFragment extends Fragment {

    private FragmentPaperCitationsBinding binding;
    private PaperDetailViewModel viewModel;
    private CitationAdapter adapter;

    private final List<Citation> allCitations = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPaperCitationsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PaperDetailViewModel.class);
        
        setupRecyclerView();
        setupSearch();

        viewModel.getCitations().observe(getViewLifecycleOwner(), citations -> {
            allCitations.clear();
            if (citations != null) {
                allCitations.addAll(citations);
            }
            updateHeaderCount(allCitations.size());
            applyFilter(binding.searchInput.getText() != null ? binding.searchInput.getText().toString() : "");
        });
    }

    private void setupRecyclerView() {
        adapter = new CitationAdapter();
        binding.citationsRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        binding.citationsRecyclerView.setAdapter(adapter);
    }

    private void setupSearch() {
        binding.searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                applyFilter(s != null ? s.toString() : "");
            }
        });
    }

    private void applyFilter(String query) {
        String q = query.trim().toLowerCase(Locale.ROOT);
        List<Citation> filtered = new ArrayList<>();
        for (Citation c : allCitations) {
            if (q.isEmpty() || c.getTitle().toLowerCase(Locale.ROOT).contains(q)) {
                filtered.add(c);
            }
        }
        adapter.submitList(filtered);
        updateEmptyState(filtered.isEmpty());
        updateHeaderCount(filtered.size());
    }

    private void updateHeaderCount(int count) {
        binding.citationCount.setText(String.valueOf(count));
    }

    private void updateEmptyState(boolean show) {
        binding.emptyState.setVisibility(show ? View.VISIBLE : View.GONE);
        binding.citationsRecyclerView.setVisibility(show ? View.GONE : View.VISIBLE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
