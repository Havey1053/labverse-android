package com.example.labverse.ui.offline;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.OfflineSyncItem;
import com.example.labverse.data.model.OfflineDocument;
import com.example.labverse.domain.entities.CollectionEntity;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OfflineViewModel extends ViewModel {

    private final MutableLiveData<List<CollectionEntity>> myLibraryDocuments = new MutableLiveData<>();
    private final MutableLiveData<List<CollectionEntity>> collectionDocuments = new MutableLiveData<>();
    private final MutableLiveData<List<CollectionEntity>> discoverDocuments = new MutableLiveData<>();

    private final MutableLiveData<List<OfflineSyncItem>> pendingSyncItems = new MutableLiveData<>();

    private final MutableLiveData<List<OfflineDocument>> unAvailableDocuments = new MutableLiveData<>();

    public LiveData<List<CollectionEntity>> getMyLibraryDocuments() {
        return myLibraryDocuments;
    }

    public LiveData<List<CollectionEntity>> getCollectionDocuments() {
        return collectionDocuments;
    }

    public LiveData<List<CollectionEntity>> getDiscoverDocuments() {
        return discoverDocuments;
    }

    public LiveData<List<OfflineSyncItem>> getPendingSyncItems() {
        return pendingSyncItems;
    }

    public LiveData<List<OfflineDocument>> getUnavailableDocuments() {
        return unAvailableDocuments;
    }

    public void fetchMyLibraryCollections(String ownerId) {
        var firestore = FirebaseFirestore.getInstance();
        var query = firestore.collection("collections").whereEqualTo("ownerId", ownerId);

        query.get().continueWith(task -> {
            if (!task.isSuccessful()) {
                throw task.getException();
            }

            List<CollectionEntity> collections = task.getResult().toObjects(CollectionEntity.class);
            myLibraryDocuments.setValue(collections);
            return collections;
        });
    }
}
