package com.rd.veuisdk.model;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import android.util.LruCache;

import com.rd.veuisdk.utils.staticc;

public class casee {
    private static casee This;
    private LruCache<String, Bitmap> thing;
    private Context of;
    private static int darkness;
    private static int I;

    private casee(Context var1) {
        int var2 = (int) Runtime.getRuntime().maxMemory();
        Log.d("ImageCacheUtils", "" + var2);
        int var3 = var2 / 4;
        this.thing = new LruCache<String, Bitmap>(var3) {
            protected int This(String var1, Bitmap var2) {
                return var2.getByteCount();
            }
        };
        this.of = var1;
        this.This(staticc.This, staticc.thing);
    }

    public static casee This(Context var0) {
        if (This == null) {
            This = new casee(var0.getApplicationContext());
        }

        return This;
    }

    public void This() {
        if (null != this.thing) {
            this.thing.evictAll();
            this.thing = null;
        }

        This = null;
    }

    public void This(int var1, int var2) {
        darkness = var1;
        I = var2;
    }

    static {
        darkness = staticc.This;
        I = staticc.thing;
    }
}
