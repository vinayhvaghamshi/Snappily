package com.rd.vecore.graphics;

import android.graphics.RectF;

public class Path {
    final long nativePtr;
    boolean This = true;
    Region thing;
    private Path.Direction darkness = null;
    static final Path.FillType[] of;

    public Path() {
        this.nativePtr = init1();
    }

    public Path(Path var1) {
        long var2 = 0L;
        if (var1 != null) {
            var2 = var1.nativePtr;
            this.This = var1.This;
            if (var1.thing != null) {
                this.thing = new Region(var1.thing);
            }
        }

        this.nativePtr = init2(var2);
    }

    public void reset() {
        this.This = true;
        this.darkness = null;
        if (this.thing != null) {
            this.thing.setEmpty();
        }

        Path.FillType var1 = this.getFillType();
        native_reset(this.nativePtr);
        this.setFillType(var1);
    }

    public void rewind() {
        this.This = true;
        this.darkness = null;
        if (this.thing != null) {
            this.thing.setEmpty();
        }

        native_rewind(this.nativePtr);
    }

    public void set(Path var1) {
        if (this != var1) {
            this.This = var1.This;
            native_set(this.nativePtr, var1.nativePtr);
        }

    }

    public boolean op(Path var1, Path.Op var2) {
        return this.op(this, var1, var2);
    }

    public boolean op(Path var1, Path var2, Path.Op var3) {
        if (native_op(var1.nativePtr, var2.nativePtr, var3.ordinal(), this.nativePtr)) {
            this.This = false;
            this.thing = null;
            return true;
        } else {
            return false;
        }
    }

    public boolean isConvex() {
        return native_isConvex(this.nativePtr);
    }

    public Path.FillType getFillType() {
        return of[native_getFillType(this.nativePtr)];
    }

    public void setFillType(Path.FillType var1) {
        native_setFillType(this.nativePtr, var1.nativeInt);
    }

    public boolean isInverseFillType() {
        int var1 = native_getFillType(this.nativePtr);
        return (var1 & Path.FillType.INVERSE_WINDING.nativeInt) != 0;
    }

    public void toggleInverseFillType() {
        int var1 = native_getFillType(this.nativePtr);
        var1 ^= Path.FillType.INVERSE_WINDING.nativeInt;
        native_setFillType(this.nativePtr, var1);
    }

    public boolean isEmpty() {
        return native_isEmpty(this.nativePtr);
    }

    public boolean isRect(RectF var1) {
        return native_isRect(this.nativePtr, var1);
    }

    public void computeBounds(RectF var1, boolean var2) {
        native_computeBounds(this.nativePtr, var1);
    }

    public void incReserve(int var1) {
        native_incReserve(this.nativePtr, var1);
    }

    public void moveTo(float var1, float var2) {
        native_moveTo(this.nativePtr, var1, var2);
    }

    public void rMoveTo(float var1, float var2) {
        native_rMoveTo(this.nativePtr, var1, var2);
    }

    public void lineTo(float var1, float var2) {
        this.This = false;
        native_lineTo(this.nativePtr, var1, var2);
    }

    public void rLineTo(float var1, float var2) {
        this.This = false;
        native_rLineTo(this.nativePtr, var1, var2);
    }

    public void quadTo(float var1, float var2, float var3, float var4) {
        this.This = false;
        native_quadTo(this.nativePtr, var1, var2, var3, var4);
    }

    public void rQuadTo(float var1, float var2, float var3, float var4) {
        this.This = false;
        native_rQuadTo(this.nativePtr, var1, var2, var3, var4);
    }

    public void cubicTo(float var1, float var2, float var3, float var4, float var5, float var6) {
        this.This = false;
        native_cubicTo(this.nativePtr, var1, var2, var3, var4, var5, var6);
    }

    public void rCubicTo(float var1, float var2, float var3, float var4, float var5, float var6) {
        this.This = false;
        native_rCubicTo(this.nativePtr, var1, var2, var3, var4, var5, var6);
    }

    public void arcTo(RectF var1, float var2, float var3, boolean var4) {
        this.arcTo(var1.left, var1.top, var1.right, var1.bottom, var2, var3, var4);
    }

    public void arcTo(RectF var1, float var2, float var3) {
        this.arcTo(var1.left, var1.top, var1.right, var1.bottom, var2, var3, false);
    }

    public void arcTo(float var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
        this.This = false;
        native_arcTo(this.nativePtr, var1, var2, var3, var4, var5, var6, var7);
    }

    public void close() {
        this.This = false;
        native_close(this.nativePtr);
    }

    private void This(float var1, float var2, float var3, float var4, Path.Direction var5) {
        if (this.darkness == null) {
            this.darkness = var5;
        }

        if (this.darkness != var5) {
            this.This = false;
        } else {
            if (this.thing == null) {
                this.thing = new Region();
            }

            this.thing.op((int)var1, (int)var2, (int)var3, (int)var4, com.rd.vecore.graphics.Region.Op.UNION);
        }

    }

    public void addRect(RectF var1, Path.Direction var2) {
        this.addRect(var1.left, var1.top, var1.right, var1.bottom, var2);
    }

    public void addRect(float var1, float var2, float var3, float var4, Path.Direction var5) {
        this.This(var1, var2, var3, var4, var5);
        native_addRect(this.nativePtr, var1, var2, var3, var4, var5.nativeInt);
    }

    public void addOval(RectF var1, Path.Direction var2) {
        this.addOval(var1.left, var1.top, var1.right, var1.bottom, var2);
    }

    public void addOval(float var1, float var2, float var3, float var4, Path.Direction var5) {
        this.This = false;
        native_addOval(this.nativePtr, var1, var2, var3, var4, var5.nativeInt);
    }

    public void addCircle(float var1, float var2, float var3, Path.Direction var4) {
        this.This = false;
        native_addCircle(this.nativePtr, var1, var2, var3, var4.nativeInt);
    }

    public void addArc(RectF var1, float var2, float var3) {
        this.addArc(var1.left, var1.top, var1.right, var1.bottom, var2, var3);
    }

    public void addArc(float var1, float var2, float var3, float var4, float var5, float var6) {
        this.This = false;
        native_addArc(this.nativePtr, var1, var2, var3, var4, var5, var6);
    }

    public void addRoundRect(RectF var1, float var2, float var3, Path.Direction var4) {
        this.addRoundRect(var1.left, var1.top, var1.right, var1.bottom, var2, var3, var4);
    }

    public void addRoundRect(float var1, float var2, float var3, float var4, float var5, float var6, Path.Direction var7) {
        this.This = false;
        native_addRoundRect(this.nativePtr, var1, var2, var3, var4, var5, var6, var7.nativeInt);
    }

    public void addRoundRect(RectF var1, float[] var2, Path.Direction var3) {
        if (var1 == null) {
            throw new NullPointerException("need rect parameter");
        } else {
            this.addRoundRect(var1.left, var1.top, var1.right, var1.bottom, var2, var3);
        }
    }

    public void addRoundRect(float var1, float var2, float var3, float var4, float[] var5, Path.Direction var6) {
        if (var5.length < 8) {
            throw new ArrayIndexOutOfBoundsException("radii[] needs 8 values");
        } else {
            this.This = false;
            native_addRoundRect(this.nativePtr, var1, var2, var3, var4, var5, var6.nativeInt);
        }
    }

    public void addPath(Path var1, float var2, float var3) {
        this.This = false;
        native_addPath(this.nativePtr, var1.nativePtr, var2, var3);
    }

    public void addPath(Path var1) {
        this.This = false;
        native_addPath(this.nativePtr, var1.nativePtr);
    }

    public void addPath(Path var1, Matrix var2) {
        if (!var1.This) {
            this.This = false;
        }

        native_addPath(this.nativePtr, var1.nativePtr, var2.nativePtr);
    }

    public void offset(float var1, float var2, Path var3) {
        long var4 = 0L;
        if (var3 != null) {
            var4 = var3.nativePtr;
            var3.This = false;
        }

        native_offset(this.nativePtr, var1, var2, var4);
    }

    public void offset(float var1, float var2) {
        this.This = false;
        native_offset(this.nativePtr, var1, var2);
    }

    public void setLastPoint(float var1, float var2) {
        this.This = false;
        native_setLastPoint(this.nativePtr, var1, var2);
    }

    public void transform(Matrix var1, Path var2) {
        long var3 = 0L;
        if (var2 != null) {
            var2.This = false;
            var3 = var2.nativePtr;
        }

        native_transform(this.nativePtr, var1.nativePtr, var3);
    }

    public void transform(Matrix var1) {
        this.This = false;
        native_transform(this.nativePtr, var1.nativePtr);
    }

    protected void finalize() throws Throwable {
        try {
            finalizer(this.nativePtr);
        } finally {
            super.finalize();
        }

    }

    final long This() {
        return this.nativePtr;
    }

    public float[] approximate(float var1) {
        return native_approximate(this.nativePtr, var1);
    }

    private static native long init1();

    private static native long init2(long var0);

    private static native void native_reset(long var0);

    private static native void native_rewind(long var0);

    private static native void native_set(long var0, long var2);

    private static native boolean native_isConvex(long var0);

    private static native int native_getFillType(long var0);

    private static native void native_setFillType(long var0, int var2);

    private static native boolean native_isEmpty(long var0);

    private static native boolean native_isRect(long var0, RectF var2);

    private static native void native_computeBounds(long var0, RectF var2);

    private static native void native_incReserve(long var0, int var2);

    private static native void native_moveTo(long var0, float var2, float var3);

    private static native void native_rMoveTo(long var0, float var2, float var3);

    private static native void native_lineTo(long var0, float var2, float var3);

    private static native void native_rLineTo(long var0, float var2, float var3);

    private static native void native_quadTo(long var0, float var2, float var3, float var4, float var5);

    private static native void native_rQuadTo(long var0, float var2, float var3, float var4, float var5);

    private static native void native_cubicTo(long var0, float var2, float var3, float var4, float var5, float var6, float var7);

    private static native void native_rCubicTo(long var0, float var2, float var3, float var4, float var5, float var6, float var7);

    private static native void native_arcTo(long var0, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8);

    private static native void native_close(long var0);

    private static native void native_addRect(long var0, float var2, float var3, float var4, float var5, int var6);

    private static native void native_addOval(long var0, float var2, float var3, float var4, float var5, int var6);

    private static native void native_addCircle(long var0, float var2, float var3, float var4, int var5);

    private static native void native_addArc(long var0, float var2, float var3, float var4, float var5, float var6, float var7);

    private static native void native_addRoundRect(long var0, float var2, float var3, float var4, float var5, float var6, float var7, int var8);

    private static native void native_addRoundRect(long var0, float var2, float var3, float var4, float var5, float[] var6, int var7);

    private static native void native_addPath(long var0, long var2, float var4, float var5);

    private static native void native_addPath(long var0, long var2);

    private static native void native_addPath(long var0, long var2, long var4);

    private static native void native_offset(long var0, float var2, float var3, long var4);

    private static native void native_offset(long var0, float var2, float var3);

    private static native void native_setLastPoint(long var0, float var2, float var3);

    private static native void native_transform(long var0, long var2, long var4);

    private static native void native_transform(long var0, long var2);

    private static native boolean native_op(long var0, long var2, int var4, long var5);

    private static native void finalizer(long var0);

    private static native float[] native_approximate(long var0, float var2);

    static {
        of = new Path.FillType[]{Path.FillType.WINDING, Path.FillType.EVEN_ODD, Path.FillType.INVERSE_WINDING, Path.FillType.INVERSE_EVEN_ODD};
    }

    public static enum Direction {
        CW(1),
        CCW(2);

        final int nativeInt;

        private Direction(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum FillType {
        WINDING(0),
        EVEN_ODD(1),
        INVERSE_WINDING(2),
        INVERSE_EVEN_ODD(3);

        final int nativeInt;

        private FillType(int var3) {
            this.nativeInt = var3;
        }
    }

    public static enum Op {
        DIFFERENCE,
        INTERSECT,
        UNION,
        XOR,
        REVERSE_DIFFERENCE;

        private Op() {
        }
    }
}
