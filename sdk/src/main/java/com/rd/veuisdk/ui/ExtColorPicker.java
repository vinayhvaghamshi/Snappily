package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;

public class ExtColorPicker extends ColorPicker {
    public ExtColorPicker(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This[this.This.length - 1] = Color.parseColor("#000000");
        this.thing = true;
    }
}
