package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Checkable;

import com.facebook.drawee.view.SimpleDraweeView;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.styleable;
import com.rd.veuisdk.utils.breakk;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.tryy;

public class ExtCircleSimpleDraweeView extends SimpleDraweeView implements Checkable {
    private int This = 4;
    private int thing = 0;
    private int of = 0;
    private int darkness = 100;
    private boolean I = false;

    public ExtCircleSimpleDraweeView(Context var1, AttributeSet var2) {
        super(var1, var2);
        TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.ExtCircle);
        this.I = var3.getBoolean(styleable.ExtCircle_circleChecked, false);
        Resources var4 = this.getResources();
        this.of = var3.getInt(styleable.ExtCircle_circleBgColor, var4.getColor(color.transparent));
        this.thing = var3.getInt(styleable.ExtCircle_circleBorderColor, var4.getColor(color.main_orange));
        var3.recycle();
    }

    public void This(int var1) {
        this.darkness = Math.min(100, var1);
        if (var1 > 0 && !this.I) {
            this.I = true;
        }

        this.invalidate();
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
                    tryy.This(var3, importt.This() + "/" + this.hashCode() + ".png");
                    breakk.This(var1, var4, var5, var3, var4 / 2, this.This, this.thing, this.of, this.I, this.darkness);
                    var3.recycle();
                }
            } catch (Exception var6) {
                var6.printStackTrace();
            }

        }
    }

    public void thing(int var1) {
        this.This = var1;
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
