package com.rd.vecore.graphics;

public class Shader {
    private long nativePtr;
    private Matrix This;

    public Shader() {
    }

    protected void This(long var1) {
        this.nativePtr = var1;
    }

    public boolean getLocalMatrix(Matrix var1) {
        if (this.This != null) {
            var1.set(this.This);
            return !this.This.isIdentity();
        } else {
            return false;
        }
    }

    public void setLocalMatrix(Matrix var1) {
        this.This = var1;
        this.nativePtr = nativeSetLocalMatrix(this.nativePtr, var1 == null ? 0L : var1.nativePtr);
    }

    protected void finalize() throws Throwable {
        try {
            super.finalize();
        } finally {
            nativeDestructor(this.nativePtr);
        }

    }

    long This() {
        return this.nativePtr;
    }

    private static native void nativeDestructor(long var0);

    private static native long nativeSetLocalMatrix(long var0, long var2);

    public static enum TileMode {
        CLAMP(0),
        REPEAT(1),
        MIRROR(2);

        final int nativeInt;

        private TileMode(int var3) {
            this.nativeInt = var3;
        }
    }
}
