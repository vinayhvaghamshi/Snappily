package com.rd.vecore.graphics;

import android.graphics.Bitmap;
import com.rd.vecore.graphics.Shader.TileMode;

public class BitmapShader extends Shader {
    public final Bitmap mBitmap;
    private TileMode This;
    private TileMode thing;

    public BitmapShader(Bitmap var1, TileMode var2, TileMode var3) {
        this.mBitmap = var1;
        this.This = var2;
        this.thing = var3;
        this.This(nativeCreate(var1, var2.nativeInt, var3.nativeInt));
    }

    private static native long nativeCreate(Bitmap var0, int var1, int var2);
}
