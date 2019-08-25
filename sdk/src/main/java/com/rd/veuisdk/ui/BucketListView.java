package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View.MeasureSpec;
import android.widget.ListView;

public class BucketListView extends ListView {
    private int This;
    private int thing;

    public BucketListView(Context var1) {
        super(var1);
    }

    public BucketListView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This();
    }

    public BucketListView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    private void This() {
        new DisplayMetrics();
        DisplayMetrics var1 = this.getResources().getDisplayMetrics();
        this.This = var1.widthPixels / 2;
        this.thing = var1.heightPixels / 2;
    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        if (this.thing > -1) {
            var2 = MeasureSpec.makeMeasureSpec(this.thing - 100, -2147483648);
        }

        if (this.This > -1) {
            var1 = MeasureSpec.makeMeasureSpec(this.This - 50, -2147483648);
        }

        super.onMeasure(var1, var2);
    }
}
