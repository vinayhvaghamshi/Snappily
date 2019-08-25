package com.rd.veuisdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

public class DraggedTrashLayout extends FrameLayout {
    public DraggedTrashLayout(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    public DraggedTrashLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        View var2 = this.getChildAt(0);
        if (var2 instanceof DraggedView) {
            ((DraggedView)var2).onTouchEvent(var1);
        }

        return super.onTouchEvent(var1);
    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        return super.dispatchTouchEvent(var1);
    }
}
