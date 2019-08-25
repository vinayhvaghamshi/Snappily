package com.rd.vecore.graphics;

public class MaskFilter {
    long nativePtr;

    public MaskFilter() {
    }

    protected void finalize() throws Throwable {
        nativeDestructor(this.nativePtr);
    }

    private static native void nativeDestructor(long var0);
}
