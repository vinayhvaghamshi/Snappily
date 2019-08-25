package com.rd.dooo.newww;

import android.graphics.PointF;

import com.rd.dooo.forrr.doo;
import com.rd.dooo.forrr.ifff.longg;
import com.rd.vecore.graphics.Path;

public class neww {
    public static PointF This(PointF var0, PointF var1) {
        return new PointF(var0.x + var1.x, var0.y + var1.y);
    }

    public static void This(longg var0, Path var1) {
        var1.reset();
        PointF var2 = var0.This();
        var1.moveTo(var2.x, var2.y);
        PointF var3 = new PointF(var2.x, var2.y);

        for (int var4 = 0; var4 < var0.of().size(); ++var4) {
            doo var5 = (doo) var0.of().get(var4);
            PointF var6 = var5.This();
            PointF var7 = var5.thing();
            PointF var8 = var5.of();
            if (var6.equals(var3) && var7.equals(var8)) {
                var1.lineTo(var8.x, var8.y);
            } else {
                var1.cubicTo(var6.x, var6.y, var7.x, var7.y, var8.x, var8.y);
            }

            var3.set(var8.x, var8.y);
        }

        if (var0.thing()) {
            var1.close();
        }

    }

    public static float This(float var0, float var1, float var2) {
        return var0 + var2 * (var1 - var0);
    }

    public static double This(double var0, double var2, double var4) {
        return var0 + var4 * (var2 - var0);
    }

    public static int This(int var0, int var1, float var2) {
        return (int) ((float) var0 + var2 * (float) (var1 - var0));
    }

    static int This(float var0, float var1) {
        return This((int) var0, (int) var1);
    }

    private static int This(int var0, int var1) {
        return var0 - var1 * thing(var0, var1);
    }

    private static int thing(int var0, int var1) {
        int var2 = var0 / var1;
        boolean var3 = (var0 ^ var1) >= 0;
        int var4 = var0 % var1;
        if (!var3 && var4 != 0) {
            --var2;
        }

        return var2;
    }

    public static int This(int var0, int var1, int var2) {
        return Math.max(var1, Math.min(var2, var0));
    }

    public static float thing(float var0, float var1, float var2) {
        return Math.max(var1, Math.min(var2, var0));
    }

    public static boolean of(float var0, float var1, float var2) {
        return var0 >= var1 && var0 <= var2;
    }
}
