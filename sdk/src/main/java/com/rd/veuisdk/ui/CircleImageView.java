package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Checkable;

import com.rd.lib.ui.RotateImageView;
import com.rd.veuisdk.utils.breakk;

public class CircleImageView extends RotateImageView implements Checkable {
    private int This = 40;
    private int thing = 3;
    private int of = -7829368;
    private int darkness = 0;
    private int I;
    private int acknowledge;
    private boolean mine;

    public CircleImageView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.I = this.darkness;
        this.acknowledge = this.of;
        this.mine = false;
    }

    public CircleImageView(Context var1) {
        super(var1);
        this.I = this.darkness;
        this.acknowledge = this.of;
        this.mine = false;
    }

    protected void onDraw(Canvas var1) {
        Drawable var2 = this.getDrawable();
        if (var2 == null) {
            super.onDraw(var1);
        } else {
            try {
                Bitmap var3 = breakk.This(var2);
                if (null != var3) {
                    int var4 = this.getWidth();
                    int var5 = this.getHeight();
                    breakk.This(var1, var4, var5, var3, var4 / 2, this.thing, this.I, this.acknowledge, this.isChecked(), 100);
                    var3.recycle();
                }
            } catch (Exception var6) {
            }

        }
    }

    public void This(int var1) {
        this.thing = var1;
    }

    public void thing(int var1) {
        this.darkness = var1;
        this.I = var1;
    }

    public void setChecked(boolean var1) {
        this.mine = var1;
        this.invalidate();
    }

    public boolean isChecked() {
        return this.mine;
    }

    public void toggle() {
    }
}
