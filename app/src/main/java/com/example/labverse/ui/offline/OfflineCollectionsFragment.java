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

import com.example.labverse.databinding.FragmentOfflineCollectionsBinding;

public class OfflineCollectionsFragment extends Fragment {

    private FragmentOfflineCollectionsBinding binding;
    private OfflineDocumentAdapter adapter;

    public static OfflineCollectionsFragment newInstance() {
        return new OfflineCollectionsFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentOfflineCollectionsBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        OfflineViewModel viewModel = new ViewModelProvider(requireActivity()).get(OfflineViewModel.class);
        adapter = new OfflineDocumentAdapter();
        RecyclerView recyclerView = binding.collectionsRecycler;
        recyclerView.setAdapter(adapter);

        viewModel.getCollectionDocuments().observe(getViewLifecycleOwner(), adapter::submitList);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
