package com.rd.vecore.graphics;

public class PathDashPathEffect extends PathEffect {
    public PathDashPathEffect(Path var1, float var2, float var3, PathDashPathEffect.Style var4) {
        this.nativePtr = nativeCreate(var1.This(), var2, var3, var4.native_style);
    }

    private static native long nativeCreate(long var0, float var2, float var3, int var4);

    public static enum Style {
        TRANSLATE(0),
        ROTATE(1),
        MORPH(2);

        int native_style;

        private Style(int var3) {
            this.native_style = var3;
        }
    }
}
