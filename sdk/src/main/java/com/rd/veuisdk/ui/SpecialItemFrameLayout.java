package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;

public class SpecialItemFrameLayout extends FrameLayout {
    public SpecialItemFrameLayout(Context var1) {
        this(var1, (AttributeSet)null, 0);
    }

    public SpecialItemFrameLayout(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public SpecialItemFrameLayout(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        int var3 = MeasureSpec.getSize(var1);
        super.onMeasure(MeasureSpec.makeMeasureSpec(var3, 1073741824), MeasureSpec.makeMeasureSpec(var3, 1073741824));
    }
}
