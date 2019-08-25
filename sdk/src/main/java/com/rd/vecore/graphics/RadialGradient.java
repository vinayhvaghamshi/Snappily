package com.rd.vecore.graphics;

import com.rd.vecore.graphics.Shader.TileMode;

public class RadialGradient extends Shader {
    private int This;
    private float thing;
    private float of;
    private float darkness;
    private int[] I;
    private float[] acknowledge;
    private int mine;
    private int From;
    private TileMode The;

    public RadialGradient(float var1, float var2, float var3, int[] var4, float[] var5, TileMode var6) {
        if (var3 <= 0.0F) {
            throw new IllegalArgumentException("radius must be > 0");
        } else if (var4.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        } else if (var5 != null && var4.length != var5.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        } else {
            this.This = 1;
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
            this.I = var4;
            this.acknowledge = var5;
            this.The = var6;
            this.This(nativeCreate1(var1, var2, var3, var4, var5, var6.nativeInt));
        }
    }

    public RadialGradient(float var1, float var2, float var3, int var4, int var5, TileMode var6) {
        if (var3 <= 0.0F) {
            throw new IllegalArgumentException("radius must be > 0");
        } else {
            this.This = 2;
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
            this.mine = var4;
            this.From = var5;
            this.The = var6;
            this.This(nativeCreate2(var1, var2, var3, var4, var5, var6.nativeInt));
        }
    }

    private static native long nativeCreate1(float var0, float var1, float var2, int[] var3, float[] var4, int var5);

    private static native long nativeCreate2(float var0, float var1, float var2, int var3, int var4, int var5);
}
