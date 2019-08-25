package com.rd.vecore.graphics;

public class CornerPathEffect extends PathEffect {
    public CornerPathEffect(float var1) {
        this.nativePtr = nativeCreate(var1);
    }

    private static native long nativeCreate(float var0);
}
