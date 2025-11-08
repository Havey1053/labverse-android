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
import com.example.labverse.utils.NetworkMonitor;
import com.example.labverse.utils.NetworkUtils;

import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class HeaderFragment extends Fragment {

    private ImageButton btnSearch;
    private ImageButton btnNotifications;
    private ImageView avatar;
    private ImageView networkStatus;
    private NetworkMonitor networkMonitor;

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
        setupNetworkMonitoring();
        checkInitialNetworkStatus();
    }

    private void initializeViews(View view) {
        btnSearch = view.findViewById(R.id.btn_search);
        btnNotifications = view.findViewById(R.id.btn_notifications);
        avatar = view.findViewById(R.id.avatar);
        networkStatus = view.findViewById(R.id.network_status);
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

    private void setupNetworkMonitoring() {
        networkMonitor = new NetworkMonitor(requireContext(), isConnected -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> updateNetworkStatus(isConnected));
            }
        });
        networkMonitor.register();
    }

    private void checkInitialNetworkStatus() {
        boolean isConnected = NetworkUtils.isInternetAvailable(requireContext());
        updateNetworkStatus(isConnected);
    }

    private void updateNetworkStatus(boolean isConnected) {
        if (networkStatus != null) {
            if (isConnected) {
                networkStatus.setVisibility(View.GONE);
            } else {
                networkStatus.setVisibility(View.VISIBLE);
            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (networkMonitor != null) {
            networkMonitor.unregister();
        }
    }
}

