package com.rd.vecore.graphics;

public class DrawFilter {
    protected long nativePtr;

    public DrawFilter() {
    }

    protected void finalize() throws Throwable {
        try {
            nativeDestructor(this.nativePtr);
        } finally {
            super.finalize();
        }

    }

    private static native void nativeDestructor(long var0);
}
