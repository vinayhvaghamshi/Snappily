package com.rd.veuisdk.crop;

import android.graphics.RectF;

public class forr {
    public static float[] This(RectF var0) {
        float[] var1 = new float[]{var0.left, var0.top, var0.right, var0.top, var0.right, var0.bottom, var0.left, var0.bottom};
        return var1;
    }

    public static boolean This(RectF var0, float var1, float var2) {
        return var1 <= var0.right && var1 >= var0.left && var2 <= var0.bottom && var2 >= var0.top;
    }

    public static RectF This(float[] var0) {
        RectF var1 = new RectF(1.0F / 0.0F, 1.0F / 0.0F, -1.0F / 0.0F, -1.0F / 0.0F);

        for (int var2 = 1; var2 < var0.length; var2 += 2) {
            float var3 = var0[var2 - 1];
            float var4 = var0[var2];
            var1.left = var3 < var1.left ? var3 : var1.left;
            var1.top = var4 < var1.top ? var4 : var1.top;
            var1.right = var3 > var1.right ? var3 : var1.right;
            var1.bottom = var4 > var1.bottom ? var4 : var1.bottom;
        }

        var1.sort();
        return var1;
    }

    public static void This(RectF var0, float[] var1) {
        if (var1.length >= 2) {
            for (int var2 = 0; var2 < var1.length; var2 += 2) {
                var1[var2] = neww.This(var1[var2], var0.left, var0.right);
                var1[var2 + 1] = neww.This(var1[var2 + 1], var0.top, var0.bottom);
            }

        }
    }

    public static float[] This(float[] var0, float[] var1) {
        int var2 = var1.length;
        float var3 = 1.0F / 0.0F;
        float[] var4 = null;

        for (int var5 = 0; var5 < var2; var5 += 2) {
            float[] var6 = new float[]{var1[var5], var1[(var5 + 1) % var2], var1[(var5 + 2) % var2], var1[(var5 + 3) % var2]};
            float var7 = neww.This(neww.This(var0, var6));
            if (var7 < var3) {
                var3 = var7;
                var4 = var6;
            }
        }

        return var4;
    }

    public static void thing(RectF var0, float var1, float var2) {
        float var3 = var0.width();
        float var4 = var0.height();
        float var5 = var3 / var4;
        float var6 = var1 / var2;
        if (var5 < var6) {
            float var8 = var3 / var6;
            var0.top = var0.centerY() - var8 / 2.0F;
            var0.bottom = var0.top + var8;
        } else {
            float var7 = var4 * var6;
            var0.left = var0.centerX() - var7 / 2.0F;
            var0.right = var0.left + var7;
        }

    }

    public static int This(float var0) {
        int var1 = (int) (var0 % 360.0F / 90.0F);
        var1 = var1 < 0 ? var1 + 4 : var1;
        return var1 * 90;
    }
}
