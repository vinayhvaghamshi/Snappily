package com.rd.veuisdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;

public class HorizontalScrollViewEx extends HorizontalScrollView {
    private boolean thing = true;
    String This = "HorizontalScrollViewEx";

    public HorizontalScrollViewEx(Context var1) {
        super(var1);
    }

    public HorizontalScrollViewEx(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public HorizontalScrollViewEx(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        return this.thing ? super.onInterceptTouchEvent(var1) : false;
    }

    public void This(boolean var1) {
        this.thing = var1;
    }
}
