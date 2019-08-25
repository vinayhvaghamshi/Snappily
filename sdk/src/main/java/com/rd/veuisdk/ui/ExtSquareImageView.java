package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Checkable;

import com.rd.lib.ui.RotateImageView;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.styleable;
import com.rd.veuisdk.utils.breakk;

public class ExtSquareImageView extends RotateImageView implements Checkable {
    private int This = 3;
    private int thing = -16777216;
    private int of = -16711936;
    private int darkness = 0;
    private boolean I = false;
    private int acknowledge = 20;
    private final int mine = 100;
    private int From = 0;

    public ExtSquareImageView(Context var1, AttributeSet var2) {
        super(var1, var2);
        TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.ExtSquare);
        this.I = var3.getBoolean(styleable.ExtSquare_squareChecked, false);
        Resources var4 = this.getResources();
        this.darkness = var3.getInt(styleable.ExtSquare_squareBgColor, 0);
        this.of = var3.getInt(styleable.ExtSquare_squareBorderColorP, -16711936);
        this.thing = var3.getInt(styleable.ExtSquare_squareBorderColorN, -16777216);
        this.This = (int) var3.getDimension(styleable.ExtSquare_squareBorderWidth, (float) CoreUtils.dip2px(var1, 2.0F));
        this.acknowledge = (int) var3.getDimension(styleable.ExtSquare_squareCornersRadius, (float) CoreUtils.dip2px(var1, 10.0F));
        var3.recycle();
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
                    breakk.This(var1, var4, var5, var3, this.This, this.isChecked() ? this.of : this.thing, this.darkness, this.acknowledge);
                    var3.recycle();
                }
            } catch (Exception var6) {
            }

        }
    }

    public boolean isChecked() {
        return this.I;
    }

    public void toggle() {
    }

    public void setChecked(boolean var1) {
        this.I = var1;
        this.invalidate();
    }
}
