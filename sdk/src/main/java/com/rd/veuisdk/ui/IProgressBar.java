package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PaintFlagsDrawFilter;
import androidx.annotation.Nullable;
import android.util.AttributeSet;
import android.view.View;

public class IProgressBar extends View {
    protected int This = 1000;
    protected int thing = 0;
    protected int of = 0;
    protected int darkness;
    private PaintFlagsDrawFilter I;

    public IProgressBar(Context var1, @Nullable AttributeSet var2) {
        super(var1, var2);
        this.darkness = this.This;
        this.I = new PaintFlagsDrawFilter(0, 3);
    }

    protected int This(int var1) {
        return (int)((float)this.getWidth() * (((float)var1 + 0.0F) / (float)this.darkness));
    }

    protected void onDraw(Canvas var1) {
        var1.setDrawFilter(this.I);
    }
}
