package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;

@SuppressLint("AppCompatCustomView")
public class RdSeekBar extends SeekBar {
    private Paint This = new Paint();
    private int thing = 8;
    private int[] of;

    public RdSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This.setAntiAlias(true);
        this.This.setStyle(Style.FILL);
        Resources var3 = this.getResources();
        this.This.setColor(var3.getColor(color.trim_point_color));
        this.thing = var3.getDimensionPixelSize(dimen.highlight_width_preview);
    }

    public void This(int[] var1) {
        this.of = var1;
        this.invalidate();
    }

    protected synchronized void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (null != this.of) {
            int var2 = this.of.length;
            int var3 = this.getHeight() / 2;
            int var4 = this.getPaddingLeft();
            int var5 = this.getPaddingRight();
            int var6 = this.getWidth();

            for(int var7 = 0; var7 < var2; ++var7) {
                int var8 = (int)((double)var4 + ((double)this.of[var7] + 0.0D) / (double)this.getMax() * (double)(var6 - var4 - var5));
                var1.drawCircle((float)var8, (float)var3, (float)this.thing, this.This);
                var1.drawCircle((float)var8, (float)var3, (float)this.thing, this.This);
            }
        }

    }
}
