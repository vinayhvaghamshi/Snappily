package com.rd.vecore.graphics;

import android.graphics.Rect;
import com.rd.vecore.graphics.Pools.SynchronizedPool;

public class Region {
    private static final SynchronizedPool<Region> This = new SynchronizedPool(10);
    public final long nativePtr;

    public Region() {
        this(nativeConstructor());
    }

    public Region(Region var1) {
        this(nativeConstructor());
        nativeSetRegion(this.nativePtr, var1.nativePtr);
    }

    public Region(Rect var1) {
        this.nativePtr = nativeConstructor();
        nativeSetRect(this.nativePtr, var1.left, var1.top, var1.right, var1.bottom);
    }

    public Region(int var1, int var2, int var3, int var4) {
        this.nativePtr = nativeConstructor();
        nativeSetRect(this.nativePtr, var1, var2, var3, var4);
    }

    public void setEmpty() {
        nativeSetRect(this.nativePtr, 0, 0, 0, 0);
    }

    public boolean set(Region var1) {
        nativeSetRegion(this.nativePtr, var1.nativePtr);
        return true;
    }

    public boolean set(Rect var1) {
        return nativeSetRect(this.nativePtr, var1.left, var1.top, var1.right, var1.bottom);
    }

    public boolean set(int var1, int var2, int var3, int var4) {
        return nativeSetRect(this.nativePtr, var1, var2, var3, var4);
    }

    public boolean setPath(Path var1, Region var2) {
        return nativeSetPath(this.nativePtr, var1.This(), var2.nativePtr);
    }

    public native boolean isEmpty();

    public native boolean isRect();

    public native boolean isComplex();

    public Rect getBounds() {
        Rect var1 = new Rect();
        nativeGetBounds(this.nativePtr, var1);
        return var1;
    }

    public boolean getBounds(Rect var1) {
        if (var1 == null) {
            throw new NullPointerException();
        } else {
            return nativeGetBounds(this.nativePtr, var1);
        }
    }

    public Path getBoundaryPath() {
        Path var1 = new Path();
        nativeGetBoundaryPath(this.nativePtr, var1.This());
        return var1;
    }

    public boolean getBoundaryPath(Path var1) {
        return nativeGetBoundaryPath(this.nativePtr, var1.This());
    }

    public native boolean contains(int var1, int var2);

    public boolean quickContains(Rect var1) {
        return this.quickContains(var1.left, var1.top, var1.right, var1.bottom);
    }

    public native boolean quickContains(int var1, int var2, int var3, int var4);

    public boolean quickReject(Rect var1) {
        return this.quickReject(var1.left, var1.top, var1.right, var1.bottom);
    }

    public native boolean quickReject(int var1, int var2, int var3, int var4);

    public native boolean quickReject(Region var1);

    public void translate(int var1, int var2) {
        this.translate(var1, var2, (Region)null);
    }

    public native void translate(int var1, int var2, Region var3);

    public void scale(float var1) {
        this.scale(var1, (Region)null);
    }

    public native void scale(float var1, Region var2);

    public final boolean union(Rect var1) {
        return this.op(var1, Region.Op.UNION);
    }

    public boolean op(Rect var1, Region.Op var2) {
        return nativeOp(this.nativePtr, var1.left, var1.top, var1.right, var1.bottom, var2.nativeInt);
    }

    public boolean op(int var1, int var2, int var3, int var4, Region.Op var5) {
        return nativeOp(this.nativePtr, var1, var2, var3, var4, var5.nativeInt);
    }

    public boolean op(Region var1, Region.Op var2) {
        return this.op(this, var1, var2);
    }

    public boolean op(Rect var1, Region var2, Region.Op var3) {
        return nativeOp(this.nativePtr, var1, var2.nativePtr, var3.nativeInt);
    }

    public boolean op(Region var1, Region var2, Region.Op var3) {
        return nativeOp(this.nativePtr, var1.nativePtr, var2.nativePtr, var3.nativeInt);
    }

    public String toString() {
        return nativeToString(this.nativePtr);
    }

    public static Region obtain() {
        Region var0 = (Region)This.acquire();
        return var0 != null ? var0 : new Region();
    }

    public static Region obtain(Region var0) {
        Region var1 = obtain();
        var1.set(var0);
        return var1;
    }

    public void recycle() {
        this.setEmpty();
        This.release(this);
    }

    public boolean equals(Object var1) {
        if (var1 != null && var1 instanceof Region) {
            Region var2 = (Region)var1;
            return nativeEquals(this.nativePtr, var2.nativePtr);
        } else {
            return false;
        }
    }

    protected void finalize() throws Throwable {
        try {
            nativeDestructor(this.nativePtr);
        } finally {
            super.finalize();
        }

    }

    Region(long var1) {
        if (var1 == 0L) {
            throw new RuntimeException();
        } else {
            this.nativePtr = var1;
        }
    }

    final long This() {
        return this.nativePtr;
    }

    private static native boolean nativeEquals(long var0, long var2);

    private static native long nativeConstructor();

    private static native void nativeDestructor(long var0);

    private static native void nativeSetRegion(long var0, long var2);

    private static native boolean nativeSetRect(long var0, int var2, int var3, int var4, int var5);

    private static native boolean nativeSetPath(long var0, long var2, long var4);

    private static native boolean nativeGetBounds(long var0, Rect var2);

    private static native boolean nativeGetBoundaryPath(long var0, long var2);

    private static native boolean nativeOp(long var0, int var2, int var3, int var4, int var5, int var6);

    private static native boolean nativeOp(long var0, Rect var2, long var3, int var5);

    private static native boolean nativeOp(long var0, long var2, long var4, int var6);

    private static native String nativeToString(long var0);

    public static enum Op {
        DIFFERENCE(0),
        INTERSECT(1),
        UNION(2),
        XOR(3),
        REVERSE_DIFFERENCE(4),
        REPLACE(5);

        public final int nativeInt;

        private Op(int var3) {
            this.nativeInt = var3;
        }
    }
}
