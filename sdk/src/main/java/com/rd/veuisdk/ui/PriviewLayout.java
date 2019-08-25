package com.rd.veuisdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

public class PriviewLayout extends FrameLayout {
    private boolean This;

    public PriviewLayout(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This = false;
    }

    public PriviewLayout(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public PriviewLayout(Context var1) {
        this(var1, (AttributeSet)null, 0);
    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        if (this.This) {
            View var2 = this.getChildAt(1);
            if (var2 instanceof DraggedTrashLayout) {
                return ((DraggedTrashLayout)var2).dispatchTouchEvent(var1);
            }
        }

        return super.dispatchTouchEvent(var1);
    }

    public void This(boolean var1) {
        this.This = var1;
    }
}
