package com.rd.vecore.graphics;

import android.graphics.ColorMatrix;

public class ColorMatrixColorFilter extends ColorFilter {
    private final ColorMatrix This = new ColorMatrix();

    public ColorMatrixColorFilter(ColorMatrix var1) {
        this.This.set(var1);
        this.This();
    }

    public ColorMatrixColorFilter(float[] var1) {
        if (var1.length < 20) {
            throw new ArrayIndexOutOfBoundsException();
        } else {
            this.This.set(var1);
            this.This();
        }
    }

    public ColorMatrix getColorMatrix() {
        return this.This;
    }

    public void setColorMatrix(ColorMatrix var1) {
        if (var1 == null) {
            this.This.reset();
        } else if (var1 != this.This) {
            this.This.set(var1);
        }

        this.This();
    }

    public void setColorMatrix(float[] var1) {
        if (var1 == null) {
            this.This.reset();
        } else {
            if (var1.length < 20) {
                throw new ArrayIndexOutOfBoundsException();
            }

            this.This.set(var1);
        }

        this.This();
    }

    private void This() {
        float[] var1 = this.This.getArray();
        destroyFilter(this.nativePtr);
        this.nativePtr = nativeColorMatrixFilter(var1);
    }

    private static native long nativeColorMatrixFilter(float[] var0);
}
