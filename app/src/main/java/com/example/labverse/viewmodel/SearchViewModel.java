package com.example.labverse.viewmodel;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;


import com.example.labverse.data.model.FilterState;
import com.example.labverse.data.model.Paper;
import com.example.labverse.repository.PaperRepository;

import java.util.List;
import javax.inject.Inject;
import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class SearchViewModel extends ViewModel {

    private final PaperRepository paperRepository;

    private final MutableLiveData<List<Paper>> _filteredPapers = new MutableLiveData<>();
    public LiveData<List<Paper>> filteredPapers = _filteredPapers;

    @Inject
    public SearchViewModel(PaperRepository paperRepository) {
        this.paperRepository = paperRepository;
        applyFilter(FilterState.createDefault(), "");
    }

    public void applyFilter(FilterState state, String query) {
        List<Paper> papers = paperRepository.getFilteredPapers(state, query);
        _filteredPapers.setValue(papers);
    }
}