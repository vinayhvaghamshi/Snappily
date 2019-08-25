package com.rd.veuisdk.model;

import android.graphics.Bitmap;
import android.graphics.Rect;

public class shortt extends finall {
    public Bitmap acknowledge;

    public shortt(int var1, Rect var2, Rect var3, boolean var4, boolean var5) {
        super(var1, var2, var3, var4, var5);
    }

    public void This() {
        if (null != this.acknowledge && !this.acknowledge.isRecycled()) {
            this.acknowledge.recycle();
        }

        this.acknowledge = null;
    }
}
