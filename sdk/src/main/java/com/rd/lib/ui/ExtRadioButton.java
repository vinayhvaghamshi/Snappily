package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.RadioButton;

@SuppressLint("AppCompatCustomView")
public class ExtRadioButton extends RadioButton {
    private int This = 800;
    private static long thing;

    public ExtRadioButton(Context var1) {
        super(var1);
    }

    public ExtRadioButton(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public boolean performClick() {
        long var1 = System.currentTimeMillis();
        long var3 = var1 - thing;
        if (0L < var3 && var3 < (long)this.This) {
            return false;
        } else {
            thing = var1;
            return super.performClick();
        }
    }

    public void setRepeatClickIntervalTime(int var1) {
        this.This = var1;
    }
}
