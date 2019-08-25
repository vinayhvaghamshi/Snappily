package com.rd.vecore.graphics;

public class SweepGradient extends Shader {
    private int This;
    private float thing;
    private float of;
    private int[] darkness;
    private float[] I;
    private int acknowledge;
    private int mine;

    public SweepGradient(float var1, float var2, int[] var3, float[] var4) {
        if (var3.length < 2) {
            throw new IllegalArgumentException("needs >= 2 number of colors");
        } else if (var4 != null && var3.length != var4.length) {
            throw new IllegalArgumentException("color and position arrays must be of equal length");
        } else {
            this.This = 1;
            this.thing = var1;
            this.of = var2;
            this.darkness = var3;
            this.I = var4;
            this.This(nativeCreate1(var1, var2, var3, var4));
        }
    }

    public SweepGradient(float var1, float var2, int var3, int var4) {
        this.This = 2;
        this.thing = var1;
        this.of = var2;
        this.acknowledge = var3;
        this.mine = var4;
        this.This(nativeCreate2(var1, var2, var3, var4));
    }

    private static native long nativeCreate1(float var0, float var1, int[] var2, float[] var3);

    private static native long nativeCreate2(float var0, float var1, int var2, int var3);
}
