package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.SeekBar;

@SuppressLint("AppCompatCustomView")
public class VerticalSeekBar extends SeekBar {
    private VerticalSeekBar.doo This;

    public VerticalSeekBar(Context var1) {
        super(var1);
    }

    public VerticalSeekBar(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    public VerticalSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var2, var1, var4, var3);
    }

    protected synchronized void onMeasure(int var1, int var2) {
        super.onMeasure(var2, var1);
        this.setMeasuredDimension(this.getMeasuredHeight(), this.getMeasuredWidth());
    }

    protected void onDraw(Canvas var1) {
        var1.rotate(-90.0F);
        var1.translate((float) (-this.getHeight()), 0.0F);
        Rect var2 = this.getProgressDrawable().getBounds();
        Drawable var3 = this.getThumb();
        Rect var4 = var3.getBounds();
        float var5 = (float) ((var2.right - var2.left) * this.getProgress() / this.getMax());
        var3.setBounds((int) var5, var4.top, (int) var5 + var3.getIntrinsicWidth(), var4.bottom);
        super.onDraw(var1);
    }

    public synchronized void setProgress(int var1) {
        super.setProgress(var1);
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (!this.isEnabled()) {
            return false;
        } else {
            switch (var1.getAction()) {
                case 0:
                    if (this.This != null) {
                        this.This.This();
                    }
                    break;
                case 1:
                    if (this.This != null) {
                        this.This.thing();
                    }
                    break;
                case 2:
                    boolean var2 = false;
                    int var3 = this.getMax() - (int) ((float) this.getMax() * var1.getY() / (float) this.getHeight());
                    if (var3 >= 100) {
                        var3 = 100;
                    }

                    if (var3 <= 0) {
                        var3 = 0;
                    }

                    this.This(var3);
                case 3:
            }

            return true;
        }
    }

    public void This(int var1) {
        this.setProgress(var1);
        if (this.This != null) {
            this.This.This(var1);
        }

        this.onSizeChanged(this.getWidth(), this.getHeight(), 0, 0);
    }

    public void This(VerticalSeekBar.doo var1) {
        this.This = var1;
    }

    public interface doo {
        void This(int var1);

        void This();

        void thing();
    }
}
