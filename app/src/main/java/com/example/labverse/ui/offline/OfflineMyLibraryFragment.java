package com.example.labverse.ui.offline;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.example.labverse.databinding.FragmentOfflineMyLibraryBinding;
import com.google.firebase.auth.FirebaseAuth;

public class OfflineMyLibraryFragment extends Fragment {

    private FragmentOfflineMyLibraryBinding binding;
    private OfflineDocumentAdapter adapter;
    private OfflineSyncAdapter syncAdapter;
    private OfflineUnavailableAdapter unavailableAdapter;
    private OfflineViewModel viewModel;

    public static OfflineMyLibraryFragment newInstance() {
        return new OfflineMyLibraryFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentOfflineMyLibraryBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(OfflineViewModel.class);
        adapter = new OfflineDocumentAdapter();
        syncAdapter = new OfflineSyncAdapter();
        unavailableAdapter = new OfflineUnavailableAdapter();
        var currentUser = FirebaseAuth.getInstance().getCurrentUser();
        assert currentUser != null;
        viewModel.fetchMyLibraryCollections(currentUser.getUid());

        setupRecyclerView();

        viewModel.getMyLibraryDocuments().observe(getViewLifecycleOwner(), adapter::submitList);
        viewModel.getPendingSyncItems().observe(getViewLifecycleOwner(), syncAdapter::submitList);
        viewModel.getUnavailableDocuments().observe(getViewLifecycleOwner(), unavailableAdapter::submitList);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

    private void setupRecyclerView() {
        var availableRecyclerView = binding.availableRecycler;
        availableRecyclerView.setAdapter(adapter);

        var pendingRecyclerView = binding.pendingRecycler;
        pendingRecyclerView.setAdapter(syncAdapter);

        var unavailableRecyclerView = binding.unavailableRecycler;
        unavailableRecyclerView.setAdapter(unavailableAdapter);
    }
}
