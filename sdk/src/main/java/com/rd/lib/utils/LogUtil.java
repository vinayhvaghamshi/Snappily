package com.rd.lib.utils;

import android.util.Log;

public final class LogUtil {
    private static String This;
    private static boolean thing = false;

    private LogUtil() {
    }

    public static void enableDebug(boolean var0) {
        thing = var0;
    }

    public static void setTag(String var0) {
        This = var0;
    }

    public static void v(String var0, String var1) {
        if (thing) {
            Log.v(var0, var1);
        }

    }

    public static void v(String var0) {
        if (thing) {
            Log.v(This, var0);
        }

    }

    public static void i(String var0, String var1) {
        if (thing) {
            Log.i(var0, var1);
        }

    }

    public static void i(String var0) {
        if (thing) {
            Log.i(This, var0);
        }

    }

    public static void w(String var0, String var1) {
        if (thing) {
            Log.w(var0, var1);
        }

    }

    public static void w(String var0) {
        if (thing) {
            Log.w(This, var0);
        }

    }

    public static void e(String var0, String var1) {
        Log.e(var0, var1);
    }

    public static void e(String var0) {
        Log.e(This, var0);
    }
}
