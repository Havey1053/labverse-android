package com.example.labverse.ui.offline;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.labverse.data.model.OfflineSyncItem;
import com.example.labverse.data.model.OfflineDocument;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class OfflineViewModel extends ViewModel {

    private final MutableLiveData<List<OfflineDocument>> myLibraryDocuments = new MutableLiveData<>();
    private final MutableLiveData<List<OfflineDocument>> collectionDocuments = new MutableLiveData<>();
    private final MutableLiveData<List<OfflineDocument>> discoverDocuments = new MutableLiveData<>();

    private final MutableLiveData<List<OfflineSyncItem>> pendingSyncItems = new MutableLiveData<>();

    private final MutableLiveData<List<OfflineDocument>> unAvailableDocuments = new MutableLiveData<>();

    public OfflineViewModel() {
        loadMockData();
    }

    public LiveData<List<OfflineDocument>> getMyLibraryDocuments() {
        return myLibraryDocuments;
    }

    public LiveData<List<OfflineDocument>> getCollectionDocuments() {
        return collectionDocuments;
    }

    public LiveData<List<OfflineDocument>> getDiscoverDocuments() {
        return discoverDocuments;
    }

    public LiveData<List<OfflineSyncItem>> getPendingSyncItems() {
        return pendingSyncItems;
    }

    public LiveData<List<OfflineDocument>> getUnavailableDocuments() {
        return unAvailableDocuments;
    }


    private void loadMockData() {
        myLibraryDocuments.setValue(Arrays.asList(
                new OfflineDocument("Neural Radiance Fields", "Synced for offline"),
                new OfflineDocument("Genome Sequencing 2024", "Chapters 1-3 cached"),
                new OfflineDocument("Quantum Annealing Primer", "Downloaded PDF")
        ));

        collectionDocuments.setValue(Arrays.asList(
                new OfflineDocument("My Collections", "6 curated reading lists"),
                new OfflineDocument("Peer Review Queue", "4 drafts awaiting notes"),
                new OfflineDocument("Weekly Papers", "8 articles for discussion")
        ));

        discoverDocuments.setValue(Arrays.asList(
                new OfflineDocument("Trending in AI Ethics", "5 new papers recommended"),
                new OfflineDocument("Grant Opportunities", "Offline summaries available"),
                new OfflineDocument("Conference Highlights", "Top posters from ICML")
        ));

        pendingSyncItems.setValue(Arrays.asList(
                new OfflineSyncItem("Added 'New Research' collection"),
                new OfflineSyncItem("Annotated 'Quantum Computing' paper"),
                new OfflineSyncItem("Downloaded 'Neural Radiance Fields'")
        ));

        unAvailableDocuments.setValue(Arrays.asList(
                new OfflineDocument("New Research", "Synced for offline"),
                new OfflineDocument("Genome Sequencing 2024", "Chapters 1-3 cached"),
                new OfflineDocument("Quantum Annealing Primer", "Downloaded PDF")
        ));
    }

    public void refreshContent() {
        // Placeholder: in a real implementation this would sync offline caches.
        // Keeping the same data to show shared state wiring.
        List<OfflineDocument> currentMyLibrary = myLibraryDocuments.getValue();
        if (currentMyLibrary != null) {
            myLibraryDocuments.setValue(new ArrayList<>(currentMyLibrary));
        }
        List<OfflineDocument> currentCollections = collectionDocuments.getValue();
        if (currentCollections != null) {
            collectionDocuments.setValue(new ArrayList<>(currentCollections));
        }
        List<OfflineDocument> currentDiscover = discoverDocuments.getValue();
        if (currentDiscover != null) {
            discoverDocuments.setValue(new ArrayList<>(currentDiscover));
        }
    }
}
