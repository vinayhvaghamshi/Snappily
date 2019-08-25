package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;

public class CircleProgressBarView extends View {
    private int This = 100;
    private int thing = 1;
    private Paint of = null;
    private Paint darkness = null;
    private Paint I = null;

    public CircleProgressBarView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.of = new Paint();
        this.darkness = new Paint();
        this.I = new Paint();
        this.of.setAntiAlias(true);
        this.of.setColor(-16711936);
        this.of.setStyle(Style.FILL);
        this.darkness.setAntiAlias(true);
        this.darkness.setColor(0);
        this.darkness.setStyle(Style.FILL);
        this.I.setAntiAlias(true);
        this.I.setColor(-1);
        this.I.setStyle(Style.STROKE);
        this.I.setStrokeWidth(2.0F);
    }

    public void This(int var1) {
        if (var1 >= 1) {
            this.thing = var1;
            this.invalidate();
        }

    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        var1.drawCircle((float)(this.getWidth() / 2), (float)(this.getHeight() / 2), (float)(this.getWidth() / 2 - 2), this.I);
        int var2 = 360 * this.thing / this.This;
        RectF var3 = new RectF(5.0F, 5.0F, (float)(this.getWidth() - 5), (float)(this.getHeight() - 5));
        var1.drawArc(var3, 270.0F, 360.0F, true, this.darkness);
        var1.drawArc(var3, 270.0F, (float)var2, true, this.of);
    }
}
