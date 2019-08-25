package com.rd.vecore.graphics;

import com.rd.vecore.graphics.PorterDuff.Mode;

public class ComposeShader extends Shader {
    private int This;
    private Xfermode thing;
    private Mode of;
    private final Shader darkness;
    private final Shader I;

    public ComposeShader(Shader var1, Shader var2, Xfermode var3) {
        this.This = 1;
        this.darkness = var1;
        this.I = var2;
        this.thing = var3;
        this.This(nativeCreate1(var1.This(), var2.This(), var3 != null ? var3.nativePtr : 0L));
    }

    public ComposeShader(Shader var1, Shader var2, Mode var3) {
        this.This = 2;
        this.darkness = var1;
        this.I = var2;
        this.of = var3;
        this.This(nativeCreate2(var1.This(), var2.This(), var3.nativeInt));
    }

    private static native long nativeCreate1(long var0, long var2, long var4);

    private static native long nativeCreate2(long var0, long var2, int var4);
}
