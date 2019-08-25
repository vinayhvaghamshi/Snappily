package com.rd.veuisdk.ui;

import android.content.Context;
import androidx.appcompat.widget.AppCompatImageButton;
import android.util.AttributeSet;

public class ExtImageButton extends AppCompatImageButton {
    private int This = 1000;
    private long thing;

    public boolean performClick() {
        long var1 = System.currentTimeMillis();
        long var3 = var1 - this.thing;
        if (0L < var3 && var3 < (long)this.This) {
            return false;
        } else {
            this.thing = var1;
            return super.performClick();
        }
    }

    public ExtImageButton(Context var1, AttributeSet var2) {
        super(var1, var2);
    }
}
