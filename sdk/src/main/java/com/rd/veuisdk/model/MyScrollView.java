package com.rd.veuisdk.model;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

public class MyScrollView extends HorizontalScrollView {
    public MyScrollView(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        return false;
    }
}
