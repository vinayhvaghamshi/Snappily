package com.rd.xpk.editor.utils;

import android.util.Log;

public final class iff {
    public iff() {
    }

    public static int d(String var0, String var1) {
        return EditorUtils.This() ? Log.d(var0 + " vinay", var1) : 0;
    }

    public static int d(String var0, String var1, Throwable var2) {
        return EditorUtils.This() ? Log.d(var0 + " vinay", var1, var2) : 0;
    }

    public static int i(String var0, String var1) {
        return EditorUtils.This() ? Log.i(var0 + " vinay", var1) : 0;
    }

    public static int i(String var0, String var1, Throwable var2) {
        return EditorUtils.This() ? Log.i(var0 + " vinay", var1, var2) : 0;
    }

    public static int w(String var0, String var1) {
        return Log.w(var0 + " vinay", var1);
    }

    public static int w(String var0, String var1, Throwable var2) {
        return Log.w(var0 + " vinay", var1, var2);
    }

    public static int e(String var0, String var1) {
        return Log.e(var0 + " vinay", var1);
    }

    public static int e(String var0, String var1, Throwable var2) {
        return Log.e(var0 + " vinay", var1, var2);
    }
}
