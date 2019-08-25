package com.rd.vecore.utils;

import com.rd.xpk.editor.utils.iff;

public class Log {
    public Log() {
    }

    public static void d(String var0, String var1) {
        iff.d(var0, var1);
    }

    public static void d(String var0, String var1, Throwable var2) {
        iff.d(var0, var1, var2);
    }

    public static void i(String var0, String var1) {
        iff.i(var0, var1);
    }

    public static void i(String var0, String var1, Throwable var2) {
        iff.i(var0, var1, var2);
    }

    public static void w(String var0, String var1) {
        iff.w(var0, var1);
    }

    public static void w(String var0, String var1, Throwable var2) {
        iff.w(var0, var1, var2);
    }

    public static void e(String var0, String var1) {
        iff.e(var0, var1);
    }

    public static void e(String var0, String var1, Throwable var2) {
        iff.e(var0, var1, var2);
    }
}
