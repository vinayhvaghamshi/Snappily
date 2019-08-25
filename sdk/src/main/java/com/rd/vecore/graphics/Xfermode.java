package com.rd.vecore.graphics;

public class Xfermode {
    long nativePtr;

    public Xfermode() {
    }

    protected void finalize() throws Throwable {
        try {
            finalizer(this.nativePtr);
        } finally {
            super.finalize();
        }

    }

    private static native void finalizer(long var0);
}
