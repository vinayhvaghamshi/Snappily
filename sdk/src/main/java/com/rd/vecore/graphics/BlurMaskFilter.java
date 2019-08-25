package com.rd.vecore.graphics;

public class BlurMaskFilter extends MaskFilter {
    public BlurMaskFilter(float var1, BlurMaskFilter.Blur var2) {
        this.nativePtr = nativeConstructor(var1, var2.native_int);
    }

    private static native long nativeConstructor(float var0, int var1);

    public static enum Blur {
        NORMAL(0),
        SOLID(1),
        OUTER(2),
        INNER(3);

        final int native_int;

        private Blur(int var3) {
            this.native_int = var3;
        }
    }
}
