package com.rd.veuisdk.crop;

public class neww {
    public static float This(float var0, float var1, float var2) {
        return Math.max(Math.min(var0, var2), var1);
    }

    public static float This(float[] var0) {
        return (float) Math.sqrt((double) (var0[0] * var0[0] + var0[1] * var0[1]));
    }

    public static float[] This(float[] var0, float[] var1) {
        float var2 = var1[0];
        float var3 = var1[2];
        float var4 = var1[1];
        float var5 = var1[3];
        float var6 = var3 - var2;
        float var7 = var5 - var4;
        if (var6 == 0.0F && var7 == 0.0F) {
            return null;
        } else {
            float var8 = ((var0[0] - var2) * var6 + (var0[1] - var4) * var7) / (var6 * var6 + var7 * var7);
            float[] var9 = new float[]{var2 + var8 * (var3 - var2), var4 + var8 * (var5 - var4)};
            float[] var10 = new float[]{var9[0] - var0[0], var9[1] - var0[1]};
            return var10;
        }
    }

    public static float[] thing(float[] var0, float[] var1) {
        float var2 = var0[0];
        float var3 = var0[1];
        float var4 = var0[2];
        float var5 = var0[3];
        float var6 = var1[0];
        float var7 = var1[1];
        float var8 = var1[2];
        float var9 = var1[3];
        float var10 = var2 - var4;
        float var11 = var3 - var5;
        float var12 = var4 - var8;
        float var13 = var9 - var5;
        float var14 = var6 - var8;
        float var15 = var7 - var9;
        float var16 = var11 * var14 - var10 * var15;
        if (var16 == 0.0F) {
            return null;
        } else {
            float var17 = (var13 * var14 + var15 * var12) / var16;
            float[] var18 = new float[]{var4 + var17 * var10, var5 + var17 * var11};
            return var18;
        }
    }

    public static float of(float[] var0, float[] var1) {
        return var0[0] * var1[0] + var0[1] * var1[1];
    }

    public static float[] thing(float[] var0) {
        float var1 = (float) Math.sqrt((double) (var0[0] * var0[0] + var0[1] * var0[1]));
        float[] var2 = new float[]{var0[0] / var1, var0[1] / var1};
        return var2;
    }

    public static float darkness(float[] var0, float[] var1) {
        float var2 = (float) Math.sqrt((double) (var1[0] * var1[0] + var1[1] * var1[1]));
        return of(var0, var1) / var2;
    }
}
