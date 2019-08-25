package com.rd.vecore.graphics.util;

public final class VirtualRefBasePtr {
    private long mNativePtr;

    public VirtualRefBasePtr(long var1) {
        this.mNativePtr = var1;
        nIncStrong(this.mNativePtr);
    }

    public long get() {
        return this.mNativePtr;
    }

    public void release() {
        if (this.mNativePtr != 0L) {
            nDecStrong(this.mNativePtr);
            this.mNativePtr = 0L;
        }

    }

    protected void finalize() throws Throwable {
        try {
            this.release();
        } finally {
            super.finalize();
        }

    }

    private static native void nIncStrong(long var0);

    private static native void nDecStrong(long var0);
}
