package com.rd.veuisdk.ui;

import android.content.Context;
import android.util.AttributeSet;
import com.rd.veuisdk.R.color;

public class ExpRangeSeekBar extends RangeSeekBar {
    public ExpRangeSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        super.This(10000);
        super.This(0, 10000, var1);
        this.of = this.getResources().getColor(color.main_orange);
        this.thing = this.getResources().getColor(color.progress_n);
        this.darkness = this.getResources().getColor(color.white);
        this.I = this.getResources().getColor(color.borderline_color);
        this.This();
    }
}
