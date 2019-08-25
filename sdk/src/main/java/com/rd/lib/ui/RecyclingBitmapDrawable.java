package com.rd.lib.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

public class RecyclingBitmapDrawable extends BitmapDrawable {
    private int This = 0;
    private int thing = 0;
    private boolean of;

    public RecyclingBitmapDrawable(Resources var1, Bitmap var2) {
        super(var1, var2);
    }

    public void setIsDisplayed(boolean var1) {
        synchronized(this) {
            if (var1) {
                ++this.thing;
                this.of = true;
            } else {
                --this.thing;
            }
        }

        this.This();
    }

    public void setIsCached(boolean var1) {
        synchronized(this) {
            if (var1) {
                ++this.This;
            } else {
                --this.This;
            }
        }

        this.This();
    }

    private synchronized void This() {
        if (this.This <= 0 && this.thing <= 0 && this.of && this.thing()) {
            this.getBitmap().recycle();
        }

    }

    private synchronized boolean thing() {
        Bitmap var1 = this.getBitmap();
        return var1 != null && !var1.isRecycled();
    }
}
