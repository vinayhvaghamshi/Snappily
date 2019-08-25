package com.rd.vecore.graphics;

public class PathMeasure {
    private Path This;
    public static final int POSITION_MATRIX_FLAG = 1;
    public static final int TANGENT_MATRIX_FLAG = 2;
    private final long mNativePtr;

    public PathMeasure() {
        this.This = null;
        this.mNativePtr = native_create(0L, false);
    }

    public PathMeasure(Path var1, boolean var2) {
        this.This = var1;
        this.mNativePtr = native_create(var1 != null ? var1.This() : 0L, var2);
    }

    public void setPath(Path var1, boolean var2) {
        this.This = var1;
        native_setPath(this.mNativePtr, var1 != null ? var1.This() : 0L, var2);
    }

    public float getLength() {
        return native_getLength(this.mNativePtr);
    }

    public boolean getPosTan(float var1, float[] var2, float[] var3) {
        if ((var2 == null || var2.length >= 2) && (var3 == null || var3.length >= 2)) {
            return native_getPosTan(this.mNativePtr, var1, var2, var3);
        } else {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public boolean getMatrix(float var1, Matrix var2, int var3) {
        return native_getMatrix(this.mNativePtr, var1, var2.nativePtr, var3);
    }

    public boolean getSegment(float var1, float var2, Path var3, boolean var4) {
        var3.This = false;
        return native_getSegment(this.mNativePtr, var1, var2, var3.This(), var4);
    }

    public boolean isClosed() {
        return native_isClosed(this.mNativePtr);
    }

    public boolean nextContour() {
        return native_nextContour(this.mNativePtr);
    }

    protected void finalize() throws Throwable {
        native_destroy(this.mNativePtr);
    }

    private static native long native_create(long var0, boolean var2);

    private static native void native_setPath(long var0, long var2, boolean var4);

    private static native float native_getLength(long var0);

    private static native boolean native_getPosTan(long var0, float var2, float[] var3, float[] var4);

    private static native boolean native_getMatrix(long var0, float var2, long var3, int var5);

    private static native boolean native_getSegment(long var0, float var2, float var3, long var4, boolean var6);

    private static native boolean native_isClosed(long var0);

    private static native boolean native_nextContour(long var0);

    private static native void native_destroy(long var0);
}
