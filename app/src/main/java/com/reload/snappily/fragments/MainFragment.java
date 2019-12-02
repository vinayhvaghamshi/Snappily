package com.reload.snappily.fragments;


import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;

import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.reload.snappily.MainActivity;
import com.reload.snappily.R;
import com.reload.snappily.adapters.MainBoardViewPagerAdapter;
import com.reload.snappily.configs.AppConfig;
import com.reload.snappily.models.AppMessageSuggestion;

public class MainFragment extends Fragment {

    private static MainFragment ourInstance = null;
    private String hashTag = MainFragment.class.getSimpleName();

    public MainFragment() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    private MainFragment(String param1, String param2, MainActivity ourContext) {

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1     Parameter 1.
     * @param param2     Parameter 2.
     * @param ourContext Parameter 3.
     * @return A new instance of fragment MainFragment.
     */

    public static MainFragment newInstance(String param1, String param2, MainActivity ourContext) {
        if (ourInstance == null) {
            synchronized (MainFragment.class) {
                if (ourInstance == null) {
                    ourInstance = new MainFragment(param1, param2, ourContext);
                }
            }
        }
        return ourInstance;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_main, container, false);
        // Inflate the layout for this fragment
        view.setOnClickListener(null);
        view.setOnTouchListener(null);
        view.setEnabled(false);
        view.setVisibility(View.GONE);
        view.setClickable(false);
        view.setFocusable(false);
        return view;
    }

}