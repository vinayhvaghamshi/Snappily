package com.rd.vecore.graphics;

public class PathEffect {
    long nativePtr;

    public PathEffect() {
    }

    protected void finalize() throws Throwable {
        nativeDestructor(this.nativePtr);
    }

    private static native void nativeDestructor(long var0);
}
