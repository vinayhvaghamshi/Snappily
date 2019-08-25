package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.RelativeLayout;

public class PreviewFrameLayout extends RelativeLayout {
    private static double This = 0.75D;
    private double thing;
    private PreviewFrameLayout.OnSizeChangedListener of;
    private boolean darkness;

    public static void setDefaultAspectRatio(double var0) {
        This = var0;
    }

    public PreviewFrameLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.setAspectRatio(This);
    }

    public boolean setAspectRatio(double var1) {
        if (var1 >= 0.0D) {
            if (this.thing != var1) {
                this.thing = var1;
                this.requestLayout();
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public void setParentLimit(boolean var1) {
        if (var1 != this.darkness) {
            this.darkness = var1;
            this.requestLayout();
        }

    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        if (this.thing <= 0.0D) {
            super.onMeasure(var1, var2);
        } else {
            int var3 = MeasureSpec.getSize(var1);
            int var4 = MeasureSpec.getSize(var2);
            int var5 = 0;
            if (this.getParent() != null) {
                var5 = ((View)this.getParent()).getHeight();
            }

            int var6 = this.getPaddingLeft() + this.getPaddingRight();
            int var7 = this.getPaddingTop() + this.getPaddingBottom();
            var3 -= var6;
            var4 -= var7;
            if (var4 <= 0) {
                var4 = (int)((double)var3 / this.thing);
            } else if (var3 > (int)((double)var4 * this.thing + 0.5D)) {
                var3 = (int)((double)var4 * this.thing + 0.5D);
                if (this.darkness) {
                    if (this.thing >= 1.0D && var3 < MeasureSpec.getSize(var1)) {
                        var3 = MeasureSpec.getSize(var1);
                        var4 = (int)((double)var3 / this.thing);
                    } else if (this.thing < 1.0D && var3 <= MeasureSpec.getSize(var1) && var4 < var5) {
                        var4 = var5;
                        var3 = (int)((double)var5 * this.thing + 0.5D);
                    }
                }
            } else {
                var4 = (int)((double)var3 / this.thing + 0.5D);
            }

            var3 += var6;
            var4 += var7;
            super.onMeasure(MeasureSpec.makeMeasureSpec(var3, 1073741824), MeasureSpec.makeMeasureSpec(var4, 1073741824));
        }

    }

    public void setOnSizeChangedListener(PreviewFrameLayout.OnSizeChangedListener var1) {
        this.of = var1;
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        if (this.of != null) {
            this.of.onSizeChanged(var1, var2);
        }

    }

    public interface OnSizeChangedListener {
        void onSizeChanged(int var1, int var2);
    }
}
