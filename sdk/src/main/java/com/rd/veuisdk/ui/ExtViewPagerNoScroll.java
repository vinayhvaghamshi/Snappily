package com.rd.veuisdk.ui;

import android.content.Context;
import androidx.viewpager.widget.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

public class ExtViewPagerNoScroll extends ViewPager {
    private boolean This = false;
    private int thing = 300;

    public ExtViewPagerNoScroll(Context var1) {
        super(var1);
        this.This(var1);
    }

    public ExtViewPagerNoScroll(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This(var1);
    }

    private void This(Context var1) {
        this.thing = var1.getResources().getDisplayMetrics().heightPixels / 2;
    }

    public void This(boolean var1) {
        this.This = var1;
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return this.This ? super.onInterceptTouchEvent(var1) : false;
    }
}
