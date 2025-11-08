package com.example.labverse.ui.offline;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.domain.entities.CollectionEntity;
import com.google.android.gms.tasks.Task;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.List;

import dagger.hilt.android.lifecycle.HiltViewModel;

public class OfflineModeViewModel extends ViewModel {
    private final MutableLiveData<List<CollectionEntity>> _myLibraryCollections = new MutableLiveData<>();

    public final LiveData<List<CollectionEntity>> myLibraryCollections = _myLibraryCollections;


}