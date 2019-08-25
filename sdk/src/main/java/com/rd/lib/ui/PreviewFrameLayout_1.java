package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.RelativeLayout;

public class PreviewFrameLayout_1 extends RelativeLayout {
    private static double This = 0.75D;
    private double thing;
    private PreviewFrameLayout_1.OnSizeChangedListener of;
    private boolean darkness;

    public static void setDefaultAspectRatio(double var0) {
        This = var0;
    }

    public PreviewFrameLayout_1(Context var1, AttributeSet var2) {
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

    public void setOnSizeChangedListener(PreviewFrameLayout_1.OnSizeChangedListener var1) {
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
