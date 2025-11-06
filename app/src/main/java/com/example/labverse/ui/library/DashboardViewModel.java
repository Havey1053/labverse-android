package com.example.labverse.ui.library;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.Paper;
import com.example.labverse.data.model.ReadingProgress;
import com.example.labverse.repository.PaperRepository;
import com.example.labverse.repository.ReadingProgressRepository;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class DashboardViewModel extends ViewModel {

    private final MutableLiveData<List<PaperDisplayItem>> paperDisplayItems = new MutableLiveData<>();
    private final PaperRepository paperRepository;
    private final ReadingProgressRepository readingProgressRepository;

    @Inject
    public DashboardViewModel(PaperRepository paperRepository, ReadingProgressRepository readingProgressRepository) {
        this.paperRepository = paperRepository;
        this.readingProgressRepository = readingProgressRepository;
        loadPapers();
    }

    public LiveData<List<PaperDisplayItem>> getPaperDisplayItems() {
        return paperDisplayItems;
    }

    private void loadPapers() {
        List<Paper> papers = paperRepository.getAllPapers();
        List<PaperDisplayItem> displayItems = new ArrayList<>();
        
        for (Paper paper : papers) {
            ReadingProgress progress = readingProgressRepository.getProgressForPaper(paper.getId());
            displayItems.add(new PaperDisplayItem(paper, progress, null));
        }
        
        paperDisplayItems.setValue(displayItems);
    }
}


