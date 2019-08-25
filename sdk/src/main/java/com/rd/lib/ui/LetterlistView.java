package com.rd.lib.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class LetterlistView extends View {
    LetterlistView.OnTouchingLetterChangedListener This;
    String[] thing;
    int of;
    Paint darkness;
    boolean I;
    private float acknowledge;

    public LetterlistView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public LetterlistView(Context var1) {
        this(var1, (AttributeSet)null);
    }

    public LetterlistView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.thing = new String[]{"*", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};
        this.of = -1;
        this.darkness = new Paint();
        this.I = false;
        this.acknowledge = 13.0F * this.getResources().getDisplayMetrics().density;
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (this.I) {
            var1.drawColor(Color.parseColor("#EDEDED"));
        }

        int var2 = this.getHeight() - (this.getPaddingTop() - this.getPaddingBottom());
        int var3 = this.getWidth() - (this.getPaddingLeft() - this.getPaddingRight());
        int var4 = var2 / this.thing.length;

        for(int var5 = 0; var5 < this.thing.length; ++var5) {
            this.darkness.setTextSize(this.acknowledge);
            this.darkness.setColor(-16777216);
            this.darkness.setTypeface(Typeface.DEFAULT_BOLD);
            this.darkness.setAntiAlias(true);
            if (var5 == this.of) {
                this.darkness.setColor(Color.rgb(0, 190, 190));
                this.darkness.setFakeBoldText(true);
            }

            float var6 = (float)(var3 / 2) - this.darkness.measureText(this.thing[var5]) / 2.0F + (float)this.getPaddingLeft();
            float var7 = (float)(var4 * var5 + var4 + this.getPaddingTop());
            var1.drawText(this.thing[var5], var6, var7, this.darkness);
            this.darkness.reset();
        }

    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        int var2 = var1.getAction();
        float var3 = var1.getY();
        int var4 = this.of;
        LetterlistView.OnTouchingLetterChangedListener var5 = this.This;
        int var6 = (int)(var3 / (float)this.getHeight() * (float)this.thing.length);
        switch(var2) {
            case 0:
                this.I = true;
                if (var4 != var6 && var5 != null && var6 >= 0 && var6 < this.thing.length) {
                    var5.onTouchingLetterChanged(this.thing[var6]);
                    this.of = var6;
                    this.invalidate();
                }
                break;
            case 1:
                this.I = false;
                if (var4 != var6 && var5 != null && var6 >= 0 && var6 < this.thing.length) {
                    var5.onTouchingLetterChanged(this.thing[var6]);
                }

                var5.onActionUp();
                this.of = -1;
                this.invalidate();
                break;
            case 2:
                if (var4 != var6 && var5 != null && var6 >= 0 && var6 < this.thing.length) {
                    var5.onTouchingLetterChanged(this.thing[var6]);
                    this.of = var6;
                    this.invalidate();
                }
        }

        return true;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        return super.onTouchEvent(var1);
    }

    public void setOnTouchingLetterChangedListener(LetterlistView.OnTouchingLetterChangedListener var1) {
        this.This = var1;
    }

    public interface OnTouchingLetterChangedListener {
        void onTouchingLetterChanged(String var1);

        void onActionUp();
    }
}
