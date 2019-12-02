package com.reload.snappily.adapters;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.reload.snappily.MainActivity;
import com.reload.snappily.fragments.BestWishesFragment;
import com.reload.snappily.fragments.DownloadedFragment;
import com.reload.snappily.fragments.GalleryFragment;
import com.reload.snappily.fragments.MainCameraFragment;
import com.reload.snappily.fragments.MainFragment;

import org.jetbrains.annotations.NotNull;

public class GooglePlusFragmentPageAdapter extends FragmentPagerAdapter {


    public GooglePlusFragmentPageAdapter(FragmentManager fm) {
        super(fm, FragmentPagerAdapter.BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NotNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0:
                return DownloadedFragment.newInstance("", "", MainActivity.ourContext);

            case 1:
                return BestWishesFragment.newInstance("", 11, MainActivity.ourContext);

            case 2:
                return MainFragment.newInstance("", "", MainActivity.ourContext);
//                return MainCameraFragment.newInstance("", "11");

            case 3:
                return GalleryFragment.newInstance("", "", MainActivity.ourContext);
        }
        return null;
    }

    @Override
    public int getCount() {
        return 4;
    }
}
