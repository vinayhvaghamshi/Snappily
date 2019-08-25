package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.rd.lib.ui.RotateRelativeLayout;
import com.rd.lib.utils.CoreUtils;

public class InterceptRelative extends RotateRelativeLayout {
    private int This;
    private View thing;
    private Rect of = new Rect();

    public InterceptRelative(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This = CoreUtils.getMetrics().heightPixels;
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        super.onInterceptTouchEvent(var1);
        return false;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        super.onTouchEvent(var1);
        this.thing = this.getChildAt(0);
        if (null != this.thing) {
            this.thing.getLocalVisibleRect(this.of);
        }

        return var1.getY() > (float)(this.This - this.of.height());
    }
}
