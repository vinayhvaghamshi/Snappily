package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.Checkable;
import android.widget.ImageView;

@SuppressLint("AppCompatCustomView")
public class ExtImageView extends ImageView implements Checkable {
    private boolean This;

    public ExtImageView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
    }

    public ExtImageView(Context var1) {
        super(var1);
    }

    public ExtImageView(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public void setChecked(boolean var1) {
        if (this.This != var1) {
            this.This = var1;
            this.refreshDrawableState();
        }

    }

    public boolean isChecked() {
        return this.This;
    }

    public void toggle() {
        this.setChecked(!this.This);
    }
}
