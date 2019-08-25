package com.rd.vecore.graphics;

public class PaintFlagsDrawFilter extends DrawFilter {
    public PaintFlagsDrawFilter(int var1, int var2) {
        this.nativePtr = nativeConstructor(var1, var2);
    }

    private static native long nativeConstructor(int var0, int var1);
}
