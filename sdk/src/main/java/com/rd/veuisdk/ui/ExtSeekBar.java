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
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.PaintUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;

@SuppressLint("AppCompatCustomView")
public class ExtSeekBar extends SeekBar {
    private Paint This = null;
    private Drawable thing;
    private Drawable of;
    private int darkness = 0;
    private int I = 0;
    private int acknowledge = 0;
    private int mine = 0;
    private int From = 0;
    private Paint The;
    private Paint Tempest;
    private int V = 400;

    public void This(int var1) {
        this.V = var1;
    }

    public ExtSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This = new Paint();
        this.This.setAntiAlias(true);
        int var3 = this.getResources().getColor(color.main_orange);
        this.This.setColor(var3);
        this.This.setTextSize((float)CoreUtils.dpToPixel(14.0F));
        this.thing = this.getResources().getDrawable(drawable.config_sbar_text_bg);
        this.of = this.getResources().getDrawable(drawable.config_sbar_thumb_p);
        this.darkness = this.thing.getIntrinsicWidth();
        this.I = this.thing.getIntrinsicHeight();
        this.acknowledge = this.of.getIntrinsicWidth();
        this.mine = this.of.getIntrinsicHeight();
        this.From = CoreUtils.dpToPixel(40.0F);
        this.The = new Paint();
        this.The.setAntiAlias(true);
        this.The.setColor(var3);
        this.Tempest = new Paint();
        this.Tempest.setAntiAlias(true);
        this.Tempest.setColor(this.getResources().getColor(color.config_titlebar_bg));
    }

    protected synchronized void onDraw(Canvas var1) {
        int var2 = this.getProgress();
        int var3 = (this.getWidth() - this.From) * var2 / this.getMax() + this.From / 2;
        byte var4 = 10;
        Rect var5 = new Rect(var3 - this.darkness / 2, var4, var3 + this.darkness / 2, var4 + this.I);
        int var6 = var5.bottom + 25;
        RectF var7 = new RectF((float)(this.From / 2), (float)var6, (float)var3, (float)(var6 + 10));
        var1.drawRoundRect(new RectF((float)(this.From / 2), var7.top, (float)(this.getWidth() - this.From / 2), var7.bottom), 5.0F, 5.0F, this.Tempest);
        var1.drawRoundRect(var7, 5.0F, 5.0F, this.The);
        this.thing.setBounds(var5);
        this.thing.draw(var1);
        int var8 = (int)var7.centerY();
        Rect var9 = new Rect(var3 - this.acknowledge / 2, var8 - this.mine / 2, var3 + this.acknowledge / 2, var8 + this.mine / 2);
        this.of.setBounds(var9);
        this.of.draw(var1);
        String var10 = Integer.toString(this.V + this.getProgress());
        var3 -= PaintUtils.getWidth(this.This, var10) / 2;
        int[] var11 = PaintUtils.getHeight(this.This);
        var1.drawText(var10, (float)var3, (float)(var4 + (this.I - 6) / 2 + var11[1]), this.This);
        var1.drawText(var10, (float)var3, (float)(var4 + (this.I - 6) / 2 + var11[1]), this.This);
    }
}
