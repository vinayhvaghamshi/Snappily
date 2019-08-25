package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.styleable;

@SuppressLint("AppCompatCustomView")
public class ExtListItemStyle extends ImageView {
    private Paint thing;
    private Rect of;
    private Rect darkness;
    public boolean This;
    private int I;
    private int acknowledge;
    private Bitmap mine;
    private Drawable From;

    public ExtListItemStyle(Context var1) {
        this(var1, (AttributeSet)null, 0);
    }

    public ExtListItemStyle(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public ExtListItemStyle(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.thing = new Paint();
        this.of = new Rect();
        this.darkness = new Rect();
        this.This = false;
        this.I = 2;
        this.acknowledge = 6;
        TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.ExtImage);
        if (null != var4) {
            this.From = var4.getDrawable(styleable.ExtImage_extSrc);
            this.I = var4.getDimensionPixelSize(styleable.ExtImage_extBorderLineWidth, 2);
            this.acknowledge = var4.getDimensionPixelSize(styleable.ExtImage_extBorderRoundRadius, 6);
            var4.recycle();
        } else {
            this.I = this.getResources().getDimensionPixelSize(dimen.borderline_width2);
        }

        this.thing.setColor(this.getResources().getColor(color.main_orange));
        this.thing.setAntiAlias(true);
        this.thing.setStyle(Style.STROKE);
        this.thing.setStrokeWidth((float)this.I);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (this.This) {
            var1.drawRoundRect(new RectF(this.of), (float)this.acknowledge, (float)this.acknowledge, this.thing);
        }

        if (null != this.mine && !this.mine.isRecycled()) {
            var1.drawBitmap(this.mine, (Rect)null, this.darkness, (Paint)null);
        } else if (null != this.From) {
            this.From.setBounds(this.darkness);
            this.From.draw(var1);
        }

    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        this.of.set(this.I, this.I, this.getWidth() - this.I, this.getHeight() - this.I);
        this.darkness.set(this.of.left + this.I, this.of.top + this.I, this.of.right - this.I, this.of.bottom - this.I);
    }

    public void setSelected(boolean var1) {
        this.This = var1;
        this.invalidate();
    }

    public boolean isSelected() {
        return this.This;
    }
}
