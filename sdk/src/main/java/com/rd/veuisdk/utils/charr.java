package com.rd.veuisdk.utils;

import java.util.Formatter;
import java.util.Locale;

public class charr {
    private static final StringBuilder This = new StringBuilder();
    private static final Formatter thing;

    public static String This(long var0) {
        return This(var0, false);
    }

    public static String This(float var0) {
        return This((long) (var0 * 1000.0F), false);
    }

    public static String This(long var0, boolean var2) {
        boolean var3 = var0 < 0L;
        if (var3) {
            var0 = -var0;
        }

        int var4 = (int) (var0 / 1000L);
        int var5 = var4 % 60;
        int var6 = var4 / 60 % 60;
        int var7 = var4 / 3600;
        This.setLength(0);

        try {
            return var7 <= 0 && !var2 ? thing.format("%s%02d:%02d", var3 ? "- " : "", var6, var5).toString() : thing.format("%s%02d:%02d:%02d", var3 ? "-" : "", var7, var6, var5).toString();
        } catch (Exception var9) {
            return "";
        }
    }

    public static String This(long var0, boolean var2, boolean var3) {
        return This(var0, false, true, var2, var3);
    }

    public static String thing(long var0) {
        return This(var0, false, false, true, true);
    }

    public static String This(long var0, boolean var2, boolean var3, boolean var4, boolean var5) {
        boolean var6 = var0 < 0L;
        if (var6) {
            var0 = -var0;
        }

        int var7 = (int) (var0 / 1000L);
        int var8 = (int) (var0 % 1000L) / 100;
        int var9 = var7 % 60;
        int var10 = var7 / 60 % 60;
        int var11 = var7 / 3600;
        This.setLength(0);

        try {
            if (var11 <= 0 && !var2) {
                if (var4) {
                    if (var3) {
                        return var10 <= 0 && !var5 ? thing.format(var5 ? "%s%02d.%d" : "%s%d.%d", var6 ? "- " : "", var9, var8).toString() : thing.format(var5 ? "%s%02d:%02d.%d" : "%s%d:%d.%d", var6 ? "- " : "", var10, var9, var8).toString();
                    } else {
                        int var12 = var11 * 60 * 60 + var10 * 60 + var9;
                        return thing.format("%d.%d", var12, var8).toString();
                    }
                } else {
                    return thing.format(var5 ? "%s%02d:%02d" : "%s%d:%d", var6 ? "- " : "", var10, var9).toString();
                }
            } else {
                return thing.format(var5 ? "%s%02d:%02d:%02d" : "%s%d:%d:%d", var6 ? "-" : "", var11, var10, var9).toString();
            }
        } catch (Exception var13) {
            return "";
        }
    }

    static {
        thing = new Formatter(This, Locale.getDefault());
    }
}
