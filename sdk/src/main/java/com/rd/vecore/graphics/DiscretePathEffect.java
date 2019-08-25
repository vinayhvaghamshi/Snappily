package com.rd.vecore.graphics;

public class DiscretePathEffect extends PathEffect {
    public DiscretePathEffect(float var1, float var2) {
        this.nativePtr = nativeCreate(var1, var2);
    }

    private static native long nativeCreate(float var0, float var1);
}
