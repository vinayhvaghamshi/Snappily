package com.doo.doo;

import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Log;

public class iff {
    public static final float[] This = new float[16];

    public static void This(String var0) {
        int var1 = GLES20.glGetError();
        if (var1 != 0) {
            String var2 = var0 + ": glError 0x" + Integer.toHexString(var1);
            Log.e("GLES", var2);
            throw new RuntimeException(var2);
        }
    }

    static {
        Matrix.setIdentityM(This, 0);
    }
}
