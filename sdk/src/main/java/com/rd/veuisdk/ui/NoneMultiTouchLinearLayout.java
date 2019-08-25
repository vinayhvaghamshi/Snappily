package com.rd.veuisdk.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.rd.lib.utils.CoreUtils;

public class NoneMultiTouchLinearLayout extends LinearLayout {
    @TargetApi(11)
    public NoneMultiTouchLinearLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
        if (!this.isInEditMode() && CoreUtils.hasHoneycomb()) {
            this.setMotionEventSplittingEnabled(false);
        }

    }

    protected void onFinishInflate() {
        super.onFinishInflate();
        if (CoreUtils.hasHoneycomb()) {
            for(int var1 = 0; var1 < this.getChildCount(); ++var1) {
                View var2 = this.getChildAt(var1);
                if (var2 instanceof ViewGroup) {
                    this.This((ViewGroup)var2);
                }
            }
        }

    }

    @TargetApi(11)
    private void This(ViewGroup var1) {
        var1.setMotionEventSplittingEnabled(this.isMotionEventSplittingEnabled());

        for(int var2 = 0; var2 < var1.getChildCount(); ++var2) {
            View var3 = var1.getChildAt(var2);
            if (var3 instanceof ViewGroup) {
                this.This((ViewGroup)var3);
            }
        }

    }
}
