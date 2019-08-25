package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

@SuppressLint({"NewApi"})
public class HorizontalListViewEx extends HorizontalScrollView {
    public HorizontalListViewEx(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public void onScreenStateChanged(int var1) {
        super.onScreenStateChanged(var1);
    }

    protected void onScrollChanged(int var1, int var2, int var3, int var4) {
        super.onScrollChanged(var1, var2, var3, var4);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        return super.onTouchEvent(var1);
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return super.onInterceptTouchEvent(var1);
    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        return super.dispatchTouchEvent(var1);
    }

    protected void onMeasure(int var1, int var2) {
        super.onMeasure(var1, var2);
    }
}
