package com.rd.veuisdk.crop;

import android.graphics.Matrix;
import android.graphics.RectF;

import java.util.Arrays;

public class doo {
    private float This;
    private RectF thing;
    private RectF of;
    private float[] darkness;

    public doo(float var1, RectF var2, RectF var3) {
        this.This = var1;
        this.thing = new RectF(var2);
        this.of = new RectF(var3);
        this.darkness = forr.This(this.of);
        this.I();
        if (!this.of()) {
            this.darkness();
        }

    }

    public void This(float var1, RectF var2, RectF var3) {
        this.This = var1;
        this.thing.set(var2);
        this.of.set(var3);
        this.darkness = forr.This(this.of);
        this.I();
        if (!this.of()) {
            this.darkness();
        }

    }

    public void This(RectF var1) {
        if (!this.of.equals(var1)) {
            this.of = var1;
            this.darkness = forr.This(this.of);
            this.I();
            if (!this.of()) {
                this.darkness();
            }

        }
    }

    public void thing(RectF var1) {
        var1.set(this.of);
    }

    public RectF This() {
        return new RectF(this.of);
    }

    public RectF thing() {
        return new RectF(this.thing);
    }

    public void This(float var1, float var2) {
        Matrix var3 = this.mine();
        RectF var4 = new RectF(this.of);
        var4.offset(var1, var2);
        float[] var5 = forr.This(var4);
        float[] var6 = forr.This(this.thing);
        var3.mapPoints(var5);
        float[] var7 = new float[]{0.0F, 0.0F};

        int var8;
        float var9;
        float var10;
        float[] var11;
        for (var8 = 0; var8 < var5.length; var8 += 2) {
            var9 = var5[var8] + var7[0];
            var10 = var5[var8 + 1] + var7[1];
            if (!forr.This(this.thing, var9, var10)) {
                var11 = new float[]{var9, var10};
                float[] var12 = forr.This(var11, var6);
                float[] var13 = neww.This(var11, var12);
                var7[0] += var13[0];
                var7[1] += var13[1];
            }
        }

        for (var8 = 0; var8 < var5.length; var8 += 2) {
            var9 = var5[var8] + var7[0];
            var10 = var5[var8 + 1] + var7[1];
            if (!forr.This(this.thing, var9, var10)) {
                var11 = new float[]{var9, var10};
                forr.This(this.thing, var11);
                var11[0] -= var9;
                var11[1] -= var10;
                var7[0] += var11[0];
                var7[1] += var11[1];
            }
        }

        for (var8 = 0; var8 < var5.length; var8 += 2) {
            var9 = var5[var8] + var7[0];
            var10 = var5[var8 + 1] + var7[1];
            var5[var8] = var9;
            var5[var8 + 1] = var10;
        }

        this.darkness = var5;
        this.darkness();
    }

    public void of(RectF var1) {
        Matrix var2 = this.acknowledge();
        Matrix var3 = this.mine();
        float[] var4 = forr.This(this.thing);
        var2.mapPoints(var4);
        float[] var5 = forr.This(this.of);
        float[] var6 = forr.This(var1);
        RectF var7 = new RectF(var1);

        for (int var8 = 0; var8 < var6.length; var8 += 2) {
            float[] var9 = new float[]{var6[var8], var6[var8 + 1]};
            float[] var10 = Arrays.copyOf(var9, 2);
            var3.mapPoints(var10);
            if (!forr.This(this.thing, var10[0], var10[1])) {
                float[] var11 = forr.This(var9, var4);
                float[] var12 = new float[]{var6[var8], var6[var8 + 1], var5[var8], var5[var8 + 1]};
                float[] var13 = neww.thing(var12, var11);
                if (var13 == null) {
                    var13 = new float[]{var5[var8], var5[var8 + 1]};
                }

                switch (var8) {
                    case 0:
                    case 1:
                        var7.left = var13[0] > var7.left ? var13[0] : var7.left;
                        var7.top = var13[1] > var7.top ? var13[1] : var7.top;
                        break;
                    case 2:
                    case 3:
                        var7.right = var13[0] < var7.right ? var13[0] : var7.right;
                        var7.top = var13[1] > var7.top ? var13[1] : var7.top;
                        break;
                    case 4:
                    case 5:
                        var7.right = var13[0] < var7.right ? var13[0] : var7.right;
                        var7.bottom = var13[1] < var7.bottom ? var13[1] : var7.bottom;
                        break;
                    case 6:
                    case 7:
                        var7.left = var13[0] > var7.left ? var13[0] : var7.left;
                        var7.bottom = var13[1] < var7.bottom ? var13[1] : var7.bottom;
                }
            }
        }

        float[] var14 = forr.This(var7);
        var3.mapPoints(var14);
        this.darkness = var14;
        this.darkness();
    }

    public void darkness(RectF var1) {
        Matrix var2 = this.acknowledge();
        Matrix var3 = this.mine();
        float var4 = this.of.width();
        float var5 = this.of.height();
        float var6 = var4 / var5;
        float[] var7 = forr.This(this.thing);
        var2.mapPoints(var7);
        float[] var8 = forr.This(this.of);
        float[] var9 = forr.This(var1);
        byte var10 = -1;
        if (this.of.top == var1.top) {
            if (this.of.left == var1.left) {
                var10 = 0;
            } else if (this.of.right == var1.right) {
                var10 = 2;
            }
        } else if (this.of.bottom == var1.bottom) {
            if (this.of.right == var1.right) {
                var10 = 4;
            } else if (this.of.left == var1.left) {
                var10 = 6;
            }
        }

        if (var10 != -1) {
            float var11 = var1.width();
            boolean var12 = true;

            float[] var15;
            for (int var13 = 0; var13 < var9.length; var13 += 2) {
                float[] var14 = new float[]{var9[var13], var9[var13 + 1]};
                var15 = Arrays.copyOf(var14, 2);
                var3.mapPoints(var15);
                if (!forr.This(this.thing, var15[0], var15[1]) && var13 != var10) {
                    float[] var16 = forr.This(var14, var7);
                    float[] var17 = new float[]{var9[var13], var9[var13 + 1], var8[var13], var8[var13 + 1]};
                    float[] var18 = neww.thing(var17, var16);
                    if (var18 == null) {
                        var18 = new float[]{var8[var13], var8[var13 + 1]};
                    }

                    float var19 = var8[var10];
                    float var20 = var8[var10 + 1];
                    float var21 = Math.abs(var19 - var18[0]);
                    float var22 = Math.abs(var20 - var18[1]);
                    var21 = Math.max(var21, var6 * var22);
                    if (var21 < var11) {
                        var11 = var21;
                    }
                }
            }

            float var23 = var11 / var6;
            RectF var24 = new RectF(this.of);
            if (var10 == 0) {
                var24.right = var24.left + var11;
                var24.bottom = var24.top + var23;
            } else if (var10 == 2) {
                var24.left = var24.right - var11;
                var24.bottom = var24.top + var23;
            } else if (var10 == 4) {
                var24.left = var24.right - var11;
                var24.top = var24.bottom - var23;
            } else if (var10 == 6) {
                var24.right = var24.left + var11;
                var24.top = var24.bottom - var23;
            }

            var15 = forr.This(var24);
            var3.mapPoints(var15);
            this.darkness = var15;
            this.darkness();
        }
    }

    private boolean of() {
        for (int var1 = 0; var1 < 8; var1 += 2) {
            if (!forr.This(this.thing, this.darkness[var1], this.darkness[var1 + 1])) {
                return false;
            }
        }

        return true;
    }

    private void darkness() {
        forr.This(this.thing, this.darkness);
        Matrix var1 = this.acknowledge();
        float[] var2 = Arrays.copyOf(this.darkness, 8);
        var1.mapPoints(var2);
        this.of = forr.This(var2);
    }

    private void I() {
        Matrix var1 = this.mine();
        var1.mapPoints(this.darkness);
    }

    private Matrix acknowledge() {
        Matrix var1 = new Matrix();
        var1.setRotate(this.This, this.thing.centerX(), this.thing.centerY());
        return var1;
    }

    private Matrix mine() {
        Matrix var1 = new Matrix();
        var1.setRotate(-this.This, this.thing.centerX(), this.thing.centerY());
        return var1;
    }
}
