package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;

public class ExtItemView extends View {
    private Paint This;
    private Rect thing;
    private Rect of;
    private boolean darkness;
    private Drawable I;
    private int acknowledge;
    private int[] mine;

    public ExtItemView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public ExtItemView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This = new Paint();
        this.thing = new Rect();
        this.of = new Rect();
        this.darkness = false;
        this.acknowledge = 5;
        this.mine = new int[2];
        this.acknowledge = this.getResources().getDimensionPixelSize(dimen.borderline_width4);
        this.This.setColor(this.getResources().getColor(color.transparent_black80));
        this.This.setAntiAlias(true);
        this.I = this.getResources().getDrawable(drawable.media_item_selected);
        this.mine[0] = this.I.getIntrinsicWidth();
        this.mine[1] = this.I.getIntrinsicHeight();
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (this.darkness) {
            this.I.setBounds(this.of);
            this.I.draw(var1);
        }

    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        this.thing.set(var2 - this.getLeft(), var3 - this.getTop(), var4 - this.getLeft(), var5 - this.getTop());
        this.of.set(var4 - this.mine[0] - 8, 8, var4 - 8, 8 + this.mine[1]);
    }

    public void setSelected(boolean var1) {
        this.darkness = var1;
        this.postDelayed(new Runnable() {
            public void run() {
                ExtItemView.this.invalidate();
            }
        }, 200L);
    }

    public boolean isSelected() {
        return this.darkness;
    }
}
