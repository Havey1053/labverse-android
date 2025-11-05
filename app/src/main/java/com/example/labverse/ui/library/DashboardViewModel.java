package com.example.labverse.ui.library;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.Paper;
import com.example.labverse.data.repository.PaperRepository;

import java.util.List;

public class DashboardViewModel extends ViewModel {

    private final MutableLiveData<List<Paper>> papers = new MutableLiveData<>();
    private final PaperRepository repository = new PaperRepository();

    public DashboardViewModel() {
        loadPapers();
    }

    public LiveData<List<Paper>> getPapers() {
        return papers;
    }

    private void loadPapers() {
        papers.setValue(repository.getPapers());
    }
}


