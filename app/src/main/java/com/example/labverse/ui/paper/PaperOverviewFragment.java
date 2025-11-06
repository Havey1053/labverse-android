package com.example.labverse.ui.paper;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.ReadingProgress;
import com.example.labverse.databinding.FragmentPaperOverviewBinding;
import com.example.labverse.repository.ReadingProgressRepository;
import com.google.android.material.chip.Chip;

import javax.inject.Inject;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PaperOverviewFragment extends Fragment {

    private FragmentPaperOverviewBinding binding;
    private PaperDetailViewModel viewModel;
    
    @Inject
    ReadingProgressRepository readingProgressRepository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentPaperOverviewBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PaperDetailViewModel.class);
        viewModel.getPaper().observe(getViewLifecycleOwner(), this::updateUi);

        // Open PDF button -> launch PdfViewerActivity (picker inside)
        binding.openPdfButton.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(requireContext(), com.example.labverse.ui.paper.PdfViewerActivity.class);
            startActivity(intent);
        });
    }

    private void updateUi(Paper paper) {
        if (paper == null) return;

        binding.paperTitle.setText(paper.getTitle());
        binding.authors.setText(String.join(", ", paper.getAuthors()));
        binding.journal.setText(paper.getJournal());
        binding.doi.setText(paper.getDoi());

        binding.chipGroup.removeAllViews();
        for (String tag : paper.getTags()) {
            Chip chip = new Chip(getContext());
            chip.setText(tag);
            binding.chipGroup.addView(chip);
        }

        ReadingProgress progress = readingProgressRepository.getProgressForPaper(paper.getId());
        if (progress != null) {
            int progressPercentage = progress.getProgressPercentage();
            binding.readingStatusProgressText.setText(progressPercentage + "% complete");
            binding.readingProgressBar.setProgress(progressPercentage);
        } else {
            binding.readingStatusProgressText.setText("0% complete");
            binding.readingProgressBar.setProgress(0);
        }

        binding.priority.setText("N/A");
        binding.dueDate.setText("N/A");
        
        binding.abstractText.setText(paper.getAbstractText());
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
