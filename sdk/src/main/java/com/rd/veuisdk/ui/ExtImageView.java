package com.rd.veuisdk.ui;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import android.util.AttributeSet;

public class ExtImageView extends AppCompatImageView {
    private int This = 1200;
    private long thing;

    public ExtImageView(Context var1, @Nullable AttributeSet var2) {
        super(var1, var2);
    }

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

    public ExtImageView This(int var1) {
        this.This = var1;
        return this;
    }
}
