package com.rd.veuisdk.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.rd.veuisdk.ui.tryy;

public class forr extends Fragment {
    protected String This = "baseFragment";
    protected String thing = this.toString();
    protected View of;
    protected Context darkness;
    protected boolean I = false;

    public forr() {
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.darkness = this.getActivity();
        this.I = true;
    }

    @Nullable
    public View onCreateView(LayoutInflater var1, @Nullable ViewGroup var2, Bundle var3) {
        this.I = true;
        return super.onCreateView(var1, var2, var3);
    }

    public void onStart() {
        super.onStart();
        this.I = true;
    }

    public void onResume() {
        this.I = true;
        super.onResume();
    }

    public void onPause() {
        super.onPause();
        this.I = false;
    }

    public void onDestroyView() {
        this.I = false;
        tryy.This();
        super.onDestroyView();
    }

    public void onStop() {
        this.I = false;
        super.onStop();
    }

    public void onDestroy() {
        this.I = false;
        super.onDestroy();
    }

    public View This(int var1) {
        return this.of.findViewById(var1);
    }

    public int From() {
        return 0;
    }
}
