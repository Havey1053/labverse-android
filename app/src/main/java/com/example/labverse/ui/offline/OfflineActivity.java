package com.example.labverse.ui.offline;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.DataBindingUtil;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.labverse.R;
import com.example.labverse.databinding.ActivityOfflineBinding;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class OfflineActivity extends AppCompatActivity {

    private static final String TAG = "OfflineActivity";

    private ActivityOfflineBinding binding;

    private OfflineViewModel offlineViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = DataBindingUtil.setContentView(this, R.layout.activity_offline);
        offlineViewModel = new ViewModelProvider(this).get(OfflineViewModel.class);
        binding.setViewModel(offlineViewModel);
        setContentView(binding.getRoot());

        setupTabs();

        binding.topAppBar.networkStatus.setVisibility(View.VISIBLE);
    }

    private void setupTabs() {
        ViewPager2 viewPager = binding.offlineViewPager;
        TabLayout tabLayout = binding.offlineTabLayout;

        viewPager.setAdapter(new OfflinePagerAdapter(this));
        viewPager.setOffscreenPageLimit(3);

        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText(R.string.my_library);
                    break;
                case 1:
                    tab.setText(R.string.collections_tab);
                    break;
                case 2:
                default:
                    tab.setText(R.string.discover_tab);
                    break;
            }
        }).attach();
    }
}
