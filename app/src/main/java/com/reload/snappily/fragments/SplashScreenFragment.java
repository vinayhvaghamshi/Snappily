package com.reload.snappily.fragments;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.reload.snappily.MainActivity;
import com.reload.snappily.R;

public class SplashScreenFragment extends Fragment {

    public SplashScreenFragment() {
        // Required empty public constructor
    }

    @SuppressLint("ValidFragment")
    public SplashScreenFragment(String contactsName, String contactsNumber, MainActivity ourContext) {

    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param contactsName   Parameter 1.
     * @param contactsNumber Parameter 2.
     * @param ourContext     Parameter 3.
     * @return A new instance of fragment ContactUsFragment.
     */

    public static SplashScreenFragment newInstance(String contactsName, String contactsNumber, MainActivity ourContext) {
        return new SplashScreenFragment(contactsName, contactsNumber, ourContext);


    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.activity_splash_screen, container, false);
    }
}
