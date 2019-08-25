package com.rd.veuisdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

public class PriviewLinearLayout extends LinearLayout {
    private final String This = "控制scroll";
    private boolean thing = true;

    public PriviewLinearLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return this.thing ? super.onInterceptTouchEvent(var1) : true;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        return this.thing ? super.onTouchEvent(var1) : false;
    }

    public void This(boolean var1) {
        this.thing = var1;
    }
}
