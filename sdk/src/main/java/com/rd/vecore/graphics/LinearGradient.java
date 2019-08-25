package com.rd.vecore.graphics;

import com.rd.vecore.graphics.Shader.TileMode;

public class LinearGradient extends Shader {
    private int This;
    private float thing;
    private float of;
    private float darkness;
    private float I;
    private int[] acknowledge;
    private float[] mine;
    private int From;
    private int The;
    private TileMode Tempest;

    public LinearGradient(float var1, float var2, float var3, float var4, int[] var5, float[] var6, TileMode var7) {
        if (var5.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        } else if (var6 != null && var5.length != var6.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        } else {
            this.This = 1;
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
            this.I = var4;
            this.acknowledge = var5;
            this.mine = var6;
            this.Tempest = var7;
            this.This(this.nativeCreate1(var1, var2, var3, var4, var5, var6, var7.nativeInt));
        }
    }

    public LinearGradient(float var1, float var2, float var3, float var4, int var5, int var6, TileMode var7) {
        this.This = 2;
        this.thing = var1;
        this.of = var2;
        this.darkness = var3;
        this.I = var4;
        this.From = var5;
        this.The = var6;
        this.Tempest = var7;
        this.This(this.nativeCreate2(var1, var2, var3, var4, var5, var6, var7.nativeInt));
    }

    private native long nativeCreate1(float var1, float var2, float var3, float var4, int[] var5, float[] var6, int var7);

    private native long nativeCreate2(float var1, float var2, float var3, float var4, int var5, int var6, int var7);
}
