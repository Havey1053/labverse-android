package com.example.labverse.ui.common;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.labverse.R;
import com.example.labverse.ui.profile.ProfileDashboardActivity;
import com.example.labverse.ui.search.SearchPapersActivity;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HeaderFragment extends Fragment {

    private ImageButton btnSearch;
    private ImageButton btnNotifications;
    private ImageView avatar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_header, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        
        initializeViews(view);
        setupClickListeners();
    }

    private void initializeViews(View view) {
        btnSearch = view.findViewById(R.id.btn_search);
        btnNotifications = view.findViewById(R.id.btn_notifications);
        avatar = view.findViewById(R.id.avatar);
    }

    private void setupClickListeners() {
        // Search button click listener
        if (btnSearch != null) {
            btnSearch.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), SearchPapersActivity.class);
                startActivity(intent);
            });
        }

        // Notification button click listener
        if (btnNotifications != null) {
            btnNotifications.setOnClickListener(v -> {
                Toast.makeText(requireContext(), "Notifications clicked", Toast.LENGTH_SHORT).show();
            });
        }

        // Avatar click listener
        if (avatar != null) {
            avatar.setOnClickListener(v -> {
                Intent intent = new Intent(requireContext(), ProfileDashboardActivity.class);
                startActivity(intent);
            });
        }
    }
}

