package com.rd.veuisdk.ui.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout;

public final class AspectRatioFrameLayout extends FrameLayout {
    private float This;
    private int thing;

    public AspectRatioFrameLayout(Context var1) {
        this(var1, (AttributeSet)null);
    }

    public AspectRatioFrameLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.thing = 0;
    }

    public void This(float var1) {
        if (this.This != var1) {
            this.This = var1;
            this.requestLayout();
        }

    }

    public void This(int var1) {
        if (this.thing != var1) {
            this.thing = var1;
            this.requestLayout();
        }

    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        super.onMeasure(var1, var2);
        if (this.thing != 3 && this.This > 0.0F) {
            int var3 = this.getMeasuredWidth();
            int var4 = this.getMeasuredHeight();
            float var5 = (float)var3 / (float)var4;
            float var6 = this.This / var5 - 1.0F;
            if (Math.abs(var6) > 0.01F) {
                switch(this.thing) {
                    case 1:
                        var4 = (int)((float)var3 / this.This);
                        break;
                    case 2:
                        var3 = (int)((float)var4 * this.This);
                        break;
                    default:
                        if (var6 > 0.0F) {
                            var4 = (int)((float)var3 / this.This);
                        } else {
                            var3 = (int)((float)var4 * this.This);
                        }
                }

                super.onMeasure(MeasureSpec.makeMeasureSpec(var3, 1073741824), MeasureSpec.makeMeasureSpec(var4, 1073741824));
            }
        }
    }
}
