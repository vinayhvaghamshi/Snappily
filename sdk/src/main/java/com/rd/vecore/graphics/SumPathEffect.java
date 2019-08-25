package com.rd.vecore.graphics;

public class SumPathEffect extends PathEffect {
    public SumPathEffect(PathEffect var1, PathEffect var2) {
        this.nativePtr = nativeCreate(var1.nativePtr, var2.nativePtr);
    }

    private static native long nativeCreate(long var0, long var2);
}
