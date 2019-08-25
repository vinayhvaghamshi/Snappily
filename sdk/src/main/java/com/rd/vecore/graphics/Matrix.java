package com.rd.vecore.graphics;

import android.graphics.RectF;
import java.io.PrintWriter;

public class Matrix {
    public static final int MSCALE_X = 0;
    public static final int MSKEW_X = 1;
    public static final int MTRANS_X = 2;
    public static final int MSKEW_Y = 3;
    public static final int MSCALE_Y = 4;
    public static final int MTRANS_Y = 5;
    public static final int MPERSP_0 = 6;
    public static final int MPERSP_1 = 7;
    public static final int MPERSP_2 = 8;
    public static final Matrix IDENTITY_MATRIX = new Matrix() {
        void thing() {
            throw new IllegalStateException("Matrix can not be modified");
        }

        public void set(Matrix var1) {
            this.thing();
        }

        public void reset() {
            this.thing();
        }

        public void setTranslate(float var1, float var2) {
            this.thing();
        }

        public void setScale(float var1, float var2, float var3, float var4) {
            this.thing();
        }

        public void setScale(float var1, float var2) {
            this.thing();
        }

        public void setRotate(float var1, float var2, float var3) {
            this.thing();
        }

        public void setRotate(float var1) {
            this.thing();
        }

        public void setSinCos(float var1, float var2, float var3, float var4) {
            this.thing();
        }

        public void setSinCos(float var1, float var2) {
            this.thing();
        }

        public void setSkew(float var1, float var2, float var3, float var4) {
            this.thing();
        }

        public void setSkew(float var1, float var2) {
            this.thing();
        }

        public boolean setConcat(Matrix var1, Matrix var2) {
            this.thing();
            return false;
        }

        public boolean preTranslate(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean preScale(float var1, float var2, float var3, float var4) {
            this.thing();
            return false;
        }

        public boolean preScale(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean preRotate(float var1, float var2, float var3) {
            this.thing();
            return false;
        }

        public boolean preRotate(float var1) {
            this.thing();
            return false;
        }

        public boolean preSkew(float var1, float var2, float var3, float var4) {
            this.thing();
            return false;
        }

        public boolean preSkew(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean preConcat(Matrix var1) {
            this.thing();
            return false;
        }

        public boolean postTranslate(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean postScale(float var1, float var2, float var3, float var4) {
            this.thing();
            return false;
        }

        public boolean postScale(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean postRotate(float var1, float var2, float var3) {
            this.thing();
            return false;
        }

        public boolean postRotate(float var1) {
            this.thing();
            return false;
        }

        public boolean postSkew(float var1, float var2, float var3, float var4) {
            this.thing();
            return false;
        }

        public boolean postSkew(float var1, float var2) {
            this.thing();
            return false;
        }

        public boolean postConcat(Matrix var1) {
            this.thing();
            return false;
        }

        public boolean setRectToRect(RectF var1, RectF var2, Matrix.ScaleToFit var3) {
            this.thing();
            return false;
        }

        public boolean setPolyToPoly(float[] var1, int var2, float[] var3, int var4, int var5) {
            this.thing();
            return false;
        }

        public void setValues(float[] var1) {
            this.thing();
        }
    };
    long nativePtr;

    public Matrix() {
        this.nativePtr = native_create(0L);
    }

    public Matrix(Matrix var1) {
        this.nativePtr = native_create(var1 != null ? var1.nativePtr : 0L);
    }

    public boolean isIdentity() {
        return native_isIdentity(this.nativePtr);
    }

    public boolean isAffine() {
        return native_isAffine(this.nativePtr);
    }

    public boolean rectStaysRect() {
        return native_rectStaysRect(this.nativePtr);
    }

    public void set(Matrix var1) {
        if (var1 == null) {
            this.reset();
        } else {
            native_set(this.nativePtr, var1.nativePtr);
        }

    }

    public boolean equals(Object var1) {
        return !(var1 instanceof Matrix) ? false : native_equals(this.nativePtr, ((Matrix)var1).nativePtr);
    }

    public int hashCode() {
        return 44;
    }

    public void reset() {
        native_reset(this.nativePtr);
    }

    public void setTranslate(float var1, float var2) {
        native_setTranslate(this.nativePtr, var1, var2);
    }

    public void setScale(float var1, float var2, float var3, float var4) {
        native_setScale(this.nativePtr, var1, var2, var3, var4);
    }

    public void setScale(float var1, float var2) {
        native_setScale(this.nativePtr, var1, var2);
    }

    public void setRotate(float var1, float var2, float var3) {
        native_setRotate(this.nativePtr, var1, var2, var3);
    }

    public void setRotate(float var1) {
        native_setRotate(this.nativePtr, var1);
    }

    public void setSinCos(float var1, float var2, float var3, float var4) {
        native_setSinCos(this.nativePtr, var1, var2, var3, var4);
    }

    public void setSinCos(float var1, float var2) {
        native_setSinCos(this.nativePtr, var1, var2);
    }

    public void setSkew(float var1, float var2, float var3, float var4) {
        native_setSkew(this.nativePtr, var1, var2, var3, var4);
    }

    public void setSkew(float var1, float var2) {
        native_setSkew(this.nativePtr, var1, var2);
    }

    public boolean setConcat(Matrix var1, Matrix var2) {
        native_setConcat(this.nativePtr, var1.nativePtr, var2.nativePtr);
        return true;
    }

    public boolean preTranslate(float var1, float var2) {
        native_preTranslate(this.nativePtr, var1, var2);
        return true;
    }

    public boolean preScale(float var1, float var2, float var3, float var4) {
        native_preScale(this.nativePtr, var1, var2, var3, var4);
        return true;
    }

    public boolean preScale(float var1, float var2) {
        native_preScale(this.nativePtr, var1, var2);
        return true;
    }

    public boolean preRotate(float var1, float var2, float var3) {
        native_preRotate(this.nativePtr, var1, var2, var3);
        return true;
    }

    public boolean preRotate(float var1) {
        native_preRotate(this.nativePtr, var1);
        return true;
    }

    public boolean preSkew(float var1, float var2, float var3, float var4) {
        native_preSkew(this.nativePtr, var1, var2, var3, var4);
        return true;
    }

    public boolean preSkew(float var1, float var2) {
        native_preSkew(this.nativePtr, var1, var2);
        return true;
    }

    public boolean preConcat(Matrix var1) {
        native_preConcat(this.nativePtr, var1.nativePtr);
        return true;
    }

    public boolean postTranslate(float var1, float var2) {
        native_postTranslate(this.nativePtr, var1, var2);
        return true;
    }

    public boolean postScale(float var1, float var2, float var3, float var4) {
        native_postScale(this.nativePtr, var1, var2, var3, var4);
        return true;
    }

    public boolean postScale(float var1, float var2) {
        native_postScale(this.nativePtr, var1, var2);
        return true;
    }

    public boolean postRotate(float var1, float var2, float var3) {
        native_postRotate(this.nativePtr, var1, var2, var3);
        return true;
    }

    public boolean postRotate(float var1) {
        native_postRotate(this.nativePtr, var1);
        return true;
    }

    public boolean postSkew(float var1, float var2, float var3, float var4) {
        native_postSkew(this.nativePtr, var1, var2, var3, var4);
        return true;
    }

    public boolean postSkew(float var1, float var2) {
        native_postSkew(this.nativePtr, var1, var2);
        return true;
    }

    public boolean postConcat(Matrix var1) {
        native_postConcat(this.nativePtr, var1.nativePtr);
        return true;
    }

    public boolean setRectToRect(RectF var1, RectF var2, Matrix.ScaleToFit var3) {
        if (var2 != null && var1 != null) {
            return native_setRectToRect(this.nativePtr, var1, var2, var3.nativeInt);
        } else {
            throw new NullPointerException();
        }
    }

    private static void This(float[] var0, int var1, float[] var2, int var3, int var4) {
        int var5 = var1 + (var4 << 1);
        int var6 = var3 + (var4 << 1);
        if ((var4 | var1 | var3 | var5 | var6) < 0 || var5 > var0.length || var6 > var2.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public boolean setPolyToPoly(float[] var1, int var2, float[] var3, int var4, int var5) {
        if (var5 > 4) {
            throw new IllegalArgumentException();
        } else {
            This(var1, var2, var3, var4, var5);
            return native_setPolyToPoly(this.nativePtr, var1, var2, var3, var4, var5);
        }
    }

    public boolean invert(Matrix var1) {
        return native_invert(this.nativePtr, var1.nativePtr);
    }

    public void mapPoints(float[] var1, int var2, float[] var3, int var4, int var5) {
        This(var3, var4, var1, var2, var5);
        native_mapPoints(this.nativePtr, var1, var2, var3, var4, var5, true);
    }

    public void mapVectors(float[] var1, int var2, float[] var3, int var4, int var5) {
        This(var3, var4, var1, var2, var5);
        native_mapPoints(this.nativePtr, var1, var2, var3, var4, var5, false);
    }

    public void mapPoints(float[] var1, float[] var2) {
        if (var1.length != var2.length) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            this.mapPoints(var1, 0, var2, 0, var1.length >> 1);
        }
    }

    public void mapVectors(float[] var1, float[] var2) {
        if (var1.length != var2.length) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            this.mapVectors(var1, 0, var2, 0, var1.length >> 1);
        }
    }

    public void mapPoints(float[] var1) {
        this.mapPoints(var1, 0, var1, 0, var1.length >> 1);
    }

    public void mapVectors(float[] var1) {
        this.mapVectors(var1, 0, var1, 0, var1.length >> 1);
    }

    public boolean mapRect(RectF var1, RectF var2) {
        if (var1 != null && var2 != null) {
            return native_mapRect(this.nativePtr, var1, var2);
        } else {
            throw new NullPointerException();
        }
    }

    public boolean mapRect(RectF var1) {
        return this.mapRect(var1, var1);
    }

    public float mapRadius(float var1) {
        return native_mapRadius(this.nativePtr, var1);
    }

    public void getValues(float[] var1) {
        if (var1.length < 9) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            native_getValues(this.nativePtr, var1);
        }
    }

    public void setValues(float[] var1) {
        if (var1.length < 9) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            native_setValues(this.nativePtr, var1);
        }
    }

    public String toString() {
        StringBuilder var1 = new StringBuilder(64);
        var1.append("Matrix{");
        this.toShortString(var1);
        var1.append('}');
        return var1.toString();
    }

    public String toShortString() {
        StringBuilder var1 = new StringBuilder(64);
        this.toShortString(var1);
        return var1.toString();
    }

    public void toShortString(StringBuilder var1) {
        float[] var2 = new float[9];
        this.getValues(var2);
        var1.append('[');
        var1.append(var2[0]);
        var1.append(", ");
        var1.append(var2[1]);
        var1.append(", ");
        var1.append(var2[2]);
        var1.append("][");
        var1.append(var2[3]);
        var1.append(", ");
        var1.append(var2[4]);
        var1.append(", ");
        var1.append(var2[5]);
        var1.append("][");
        var1.append(var2[6]);
        var1.append(", ");
        var1.append(var2[7]);
        var1.append(", ");
        var1.append(var2[8]);
        var1.append(']');
    }

    public void printShortString(PrintWriter var1) {
        float[] var2 = new float[9];
        this.getValues(var2);
        var1.print('[');
        var1.print(var2[0]);
        var1.print(", ");
        var1.print(var2[1]);
        var1.print(", ");
        var1.print(var2[2]);
        var1.print("][");
        var1.print(var2[3]);
        var1.print(", ");
        var1.print(var2[4]);
        var1.print(", ");
        var1.print(var2[5]);
        var1.print("][");
        var1.print(var2[6]);
        var1.print(", ");
        var1.print(var2[7]);
        var1.print(", ");
        var1.print(var2[8]);
        var1.print(']');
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

    private static native long native_create(long var0);

    private static native boolean native_isIdentity(long var0);

    private static native boolean native_isAffine(long var0);

    private static native boolean native_rectStaysRect(long var0);

    private static native void native_reset(long var0);

    private static native void native_set(long var0, long var2);

    private static native void native_setTranslate(long var0, float var2, float var3);

    private static native void native_setScale(long var0, float var2, float var3, float var4, float var5);

    private static native void native_setScale(long var0, float var2, float var3);

    private static native void native_setRotate(long var0, float var2, float var3, float var4);

    private static native void native_setRotate(long var0, float var2);

    private static native void native_setSinCos(long var0, float var2, float var3, float var4, float var5);

    private static native void native_setSinCos(long var0, float var2, float var3);

    private static native void native_setSkew(long var0, float var2, float var3, float var4, float var5);

    private static native void native_setSkew(long var0, float var2, float var3);

    private static native void native_setConcat(long var0, long var2, long var4);

    private static native void native_preTranslate(long var0, float var2, float var3);

    private static native void native_preScale(long var0, float var2, float var3, float var4, float var5);

    private static native void native_preScale(long var0, float var2, float var3);

    private static native void native_preRotate(long var0, float var2, float var3, float var4);

    private static native void native_preRotate(long var0, float var2);

    private static native void native_preSkew(long var0, float var2, float var3, float var4, float var5);

    private static native void native_preSkew(long var0, float var2, float var3);

    private static native void native_preConcat(long var0, long var2);

    private static native void native_postTranslate(long var0, float var2, float var3);

    private static native void native_postScale(long var0, float var2, float var3, float var4, float var5);

    private static native void native_postScale(long var0, float var2, float var3);

    private static native void native_postRotate(long var0, float var2, float var3, float var4);

    private static native void native_postRotate(long var0, float var2);

    private static native void native_postSkew(long var0, float var2, float var3, float var4, float var5);

    private static native void native_postSkew(long var0, float var2, float var3);

    private static native void native_postConcat(long var0, long var2);

    private static native boolean native_setRectToRect(long var0, RectF var2, RectF var3, int var4);

    private static native boolean native_setPolyToPoly(long var0, float[] var2, int var3, float[] var4, int var5, int var6);

    private static native boolean native_invert(long var0, long var2);

    private static native void native_mapPoints(long var0, float[] var2, int var3, float[] var4, int var5, int var6, boolean var7);

    private static native boolean native_mapRect(long var0, RectF var2, RectF var3);

    private static native float native_mapRadius(long var0, float var2);

    private static native void native_getValues(long var0, float[] var2);

    private static native void native_setValues(long var0, float[] var2);

    private static native boolean native_equals(long var0, long var2);

    private static native void finalizer(long var0);

    public static enum ScaleToFit {
        FILL(0),
        START(1),
        CENTER(2),
        END(3);

        final int nativeInt;

        private ScaleToFit(int var3) {
            this.nativeInt = var3;
        }
    }
}
