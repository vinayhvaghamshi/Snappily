package com.rd.vecore.graphics;

public class DashPathEffect extends PathEffect {
    public DashPathEffect(float[] var1, float var2) {
        if (var1.length < 2) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            this.nativePtr = nativeCreate(var1, var2);
        }
    }

    private static native long nativeCreate(float[] var0, float var1);
}
