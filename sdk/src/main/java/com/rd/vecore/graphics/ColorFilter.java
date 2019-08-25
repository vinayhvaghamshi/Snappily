package com.rd.vecore.graphics;

public class ColorFilter {
    protected long nativePtr;

    public ColorFilter() {
    }

    protected void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            destroyFilter(this.nativePtr);
        }

    }

    static native void destroyFilter(long var0);
}
