package com.rd.vecore.graphics;

import com.rd.vecore.graphics.PorterDuff.Mode;

public class PorterDuffXfermode extends Xfermode {
    public final Mode mode;

    public PorterDuffXfermode(Mode var1) {
        this.mode = var1;
        this.nativePtr = nativeCreateXfermode(var1.nativeInt);
    }

    private static native long nativeCreateXfermode(int var0);
}
