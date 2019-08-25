package com.rd.vecore.graphics;

public class LightingColorFilter extends ColorFilter {
    private int This;
    private int thing;

    public LightingColorFilter(int var1, int var2) {
        this.This = var1;
        this.thing = var2;
        this.This();
    }

    public int getColorMultiply() {
        return this.This;
    }

    public void setColorMultiply(int var1) {
        this.This = var1;
        this.This();
    }

    public int getColorAdd() {
        return this.thing;
    }

    public void setColorAdd(int var1) {
        this.thing = var1;
        this.This();
    }

    private void This() {
        destroyFilter(this.nativePtr);
        this.nativePtr = native_CreateLightingFilter(this.This, this.thing);
    }

    private static native long native_CreateLightingFilter(int var0, int var1);
}
