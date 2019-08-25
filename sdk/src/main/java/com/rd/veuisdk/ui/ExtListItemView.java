package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;

public class ExtListItemView extends View {
    private Paint thing = new Paint();
    private Paint of = new Paint();
    private Paint darkness = new Paint();
    private Rect I = new Rect();
    private Rect acknowledge = new Rect();
    public boolean This = false;
    private int mine = 2;
    private Bitmap From;

    public ExtListItemView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.mine = this.getResources().getDimensionPixelSize(dimen.borderline_width2);
        this.thing.setColor(this.getResources().getColor(color.white));
        this.thing.setAntiAlias(true);
        this.thing.setStyle(Style.STROKE);
        this.thing.setStrokeWidth((float)this.mine);
        this.of.setColor(this.getResources().getColor(color.border_no_checked));
        this.of.setAntiAlias(true);
        this.of.setStyle(Style.STROKE);
        this.of.setStrokeWidth((float)this.mine);
        this.darkness.setColor(this.getResources().getColor(color.transparent_orange));
        this.darkness.setAntiAlias(true);
        this.darkness.setStyle(Style.FILL);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (null != this.From && !this.From.isRecycled()) {
            var1.drawBitmap(this.From, (Rect)null, this.acknowledge, (Paint)null);
        }

        if (this.This) {
            var1.drawRect(this.acknowledge, this.darkness);
        }

    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        this.I.set(var2, var3, this.getWidth() - var2, this.getHeight() - var3);
        int var6 = this.mine - 2;
        this.acknowledge.set(this.I.left + var6, this.I.top + var6, this.I.right - var6, this.I.bottom - var6);
    }

    public void setSelected(boolean var1) {
        this.This = var1;
        this.postDelayed(new Runnable() {
            public void run() {
                ExtListItemView.this.invalidate();
            }
        }, 100L);
    }

    public boolean isSelected() {
        return this.This;
    }

    public void This(Bitmap var1) {
        this.From = var1;
        this.invalidate();
    }

    public Bitmap This() {
        this.buildDrawingCache();
        return super.getDrawingCache();
    }
}
