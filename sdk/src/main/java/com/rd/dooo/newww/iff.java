package com.rd.dooo.newww;

public class iff {
    private static float This(float var0) {
        return var0 <= 0.0031308F ? var0 * 12.92F : (float) (Math.pow((double) var0, 0.4166666567325592D) * 1.0549999475479126D - 0.054999999701976776D);
    }

    private static float thing(float var0) {
        return var0 <= 0.04045F ? var0 / 12.92F : (float) Math.pow((double) ((var0 + 0.055F) / 1.055F), 2.4000000953674316D);
    }

    public static int This(float var0, int var1, int var2) {
        float var3 = (float) (var1 >> 24 & 255) / 255.0F;
        float var4 = (float) (var1 >> 16 & 255) / 255.0F;
        float var5 = (float) (var1 >> 8 & 255) / 255.0F;
        float var6 = (float) (var1 & 255) / 255.0F;
        float var7 = (float) (var2 >> 24 & 255) / 255.0F;
        float var8 = (float) (var2 >> 16 & 255) / 255.0F;
        float var9 = (float) (var2 >> 8 & 255) / 255.0F;
        float var10 = (float) (var2 & 255) / 255.0F;
        var4 = thing(var4);
        var5 = thing(var5);
        var6 = thing(var6);
        var8 = thing(var8);
        var9 = thing(var9);
        var10 = thing(var10);
        float var11 = var3 + var0 * (var7 - var3);
        float var12 = var4 + var0 * (var8 - var4);
        float var13 = var5 + var0 * (var9 - var5);
        float var14 = var6 + var0 * (var10 - var6);
        var11 *= 255.0F;
        var12 = This(var12) * 255.0F;
        var13 = This(var13) * 255.0F;
        var14 = This(var14) * 255.0F;
        return Math.round(var11) << 24 | Math.round(var12) << 16 | Math.round(var13) << 8 | Math.round(var14);
    }
}
