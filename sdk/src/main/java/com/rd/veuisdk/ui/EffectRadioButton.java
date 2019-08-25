package com.rd.veuisdk.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatRadioButton;
import android.util.AttributeSet;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.styleable;

public class EffectRadioButton extends AppCompatRadioButton {
    Drawable This;
    Drawable thing;
    private float of;

    public EffectRadioButton(Context var1, @Nullable AttributeSet var2) {
        super(var1, var2);
        TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.EffectRadioButton);
        this.of = var3.getFloat(styleable.EffectRadioButton_rbUncheckedAlpha, 0.5F);
        this.This();
    }

    private void This() {
        this.This = this.getCompoundDrawables()[1];
        this.thing = this.getResources().getDrawable(drawable.effect_time_selected);
    }

    public void setChecked(boolean var1) {
        super.setChecked(var1);
        this.invalidate();
    }

    protected void onDraw(Canvas var1) {
        int var2 = this.This.getIntrinsicWidth() + this.getPaddingLeft() - this.thing.getIntrinsicWidth();
        int var3 = this.This.getIntrinsicHeight() + this.getPaddingTop() - this.thing.getIntrinsicHeight();
        if (this.isChecked()) {
            this.setAlpha(1.0F);
        } else {
            this.setAlpha(this.of);
        }

        super.onDraw(var1);
        if (this.isChecked()) {
            this.thing.setBounds(var2, var3, var2 + this.thing.getIntrinsicWidth(), var3 + this.thing.getIntrinsicHeight());
            this.thing.draw(var1);
        }

    }
}
