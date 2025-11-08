package com.example.labverse.ui.offline;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class OfflinePagerAdapter extends FragmentStateAdapter {

    public OfflinePagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return OfflineMyLibraryFragment.newInstance();
            case 1:
                return OfflineCollectionsFragment.newInstance();
            case 2:
            default:
                return OfflineDiscoverFragment.newInstance();
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
