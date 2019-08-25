package com.rd.veuisdk.fragment;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.View;

public class intt extends Fragment {
    protected String This = "BaseV4Fragment";
    protected View thing;
    protected String of = this.toString();
    protected Context darkness;

    public intt(    ) {
    }

    public void onCreate(Bundle var1) {
        super.onCreate(var1);
        this.darkness = this.getActivity();
    }

    public void onResume() {
        super.onResume();
    }

    public void onPause() {
        super.onPause();
    }

    public View This(int var1) {
        return this.thing.findViewById(var1);
    }
}
