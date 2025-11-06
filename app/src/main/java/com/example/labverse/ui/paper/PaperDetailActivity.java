package com.example.labverse.ui.paper;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.labverse.databinding.ActivityPaperDetailBinding;
import com.google.android.material.tabs.TabLayoutMediator;
import dagger.hilt.android.AndroidEntryPoint;

@AndroidEntryPoint
public class PaperDetailActivity extends AppCompatActivity {

    private ActivityPaperDetailBinding binding;
    private PaperDetailViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPaperDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        viewModel = new ViewModelProvider(this).get(PaperDetailViewModel.class);

        setupToolbar();
        setupViewPagerAndTabs();
    }

    private void setupToolbar() {
        androidx.appcompat.widget.Toolbar tb = (androidx.appcompat.widget.Toolbar) binding.topAppBar.getRoot();
        setSupportActionBar(tb);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }
        binding.topAppBar.toolbarTitle.setText("Paper Details");
    }

    private void setupViewPagerAndTabs() {
        PaperDetailTabsAdapter adapter = new PaperDetailTabsAdapter(this);
        binding.viewPager.setAdapter(adapter);

        com.google.android.material.tabs.TabLayout tabLayout = (com.google.android.material.tabs.TabLayout) binding.tabs.getRoot();
        new TabLayoutMediator(tabLayout, binding.viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Overview");
                    break;
                case 1:
                    tab.setText("Citations");
                    break;
            }
        }).attach();
    }

    @Override
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }
}
