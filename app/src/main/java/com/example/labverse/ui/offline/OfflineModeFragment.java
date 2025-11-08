package com.example.labverse.ui.offline;

import androidx.lifecycle.ViewModelProvider;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.labverse.R;

public class OfflineModeFragment extends Fragment {

    private OfflineModeViewModel mViewModel;

    public static OfflineModeFragment newInstance() {
        return new OfflineModeFragment();
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_offline_mode, container, false);
    }

}