package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;

@SuppressLint("AppCompatCustomView")
public class ExtFilterSeekBar extends SeekBar {
    private Drawable This;
    private Drawable thing;
    private int of;
    private int darkness;
    private int I = 0;
    private Paint acknowledge = new Paint();
    private Paint mine;
    private boolean From = false;
    private final int The = 4;
    private int Tempest = 0;

    public void This(boolean var1) {
        this.From = var1;
        this.invalidate();
    }

    public ExtFilterSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.acknowledge.setAntiAlias(true);
        this.acknowledge.setColor(this.getResources().getColor(color.config_titlebar_bg));
        this.This = this.getResources().getDrawable(drawable.config_sbar_thumb_n);
        this.thing = this.getResources().getDrawable(drawable.config_sbar_thumb_p);
        this.of = this.This.getIntrinsicWidth();
        this.darkness = this.This.getIntrinsicHeight();
        this.mine = new Paint();
        this.mine.setAntiAlias(true);
        this.mine.setColor(this.getResources().getColor(color.main_orange));
        this.I = (int)((double)this.of * 1.05D);
    }

    public void This(int var1) {
        this.Tempest = var1;
    }

    protected synchronized void onDraw(Canvas var1) {
        int var2 = this.getProgress();
        int var3 = this.getWidth();
        int var4 = this.I / 2;
        int var5 = (var3 - this.I) * var2 / this.getMax() + var4;
        int var6 = this.getHeight() / 2 - 4;
        RectF var7 = new RectF((float)var4, (float)var6, (float)(var3 - var4), (float)(var6 + 8));
        var1.drawRoundRect(var7, 4.0F, 4.0F, this.acknowledge);
        int var9 = (var3 - this.I) * this.Tempest / this.getMax() + var4;
        RectF var8 = new RectF((float)var9, var7.top, (float)var5, var7.bottom);
        var1.drawRoundRect(var8, 4.0F, 4.0F, this.mine);
        int var10 = (int)var7.centerY();
        Rect var11 = new Rect(var5 - this.of / 2, var10 - this.darkness / 2, var5 + this.of / 2, var10 + this.darkness / 2);
        if (this.From) {
            this.thing.setBounds(var11);
            this.thing.draw(var1);
        } else {
            this.This.setBounds(var11);
            this.This.draw(var1);
        }

    }
}
