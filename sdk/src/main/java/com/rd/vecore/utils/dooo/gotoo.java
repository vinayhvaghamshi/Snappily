package com.rd.vecore.utils.dooo;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.text.format.DateFormat;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Date;

public final class gotoo {
    private static String This;
    private static String thing;
    private static String of;
    private static String darkness;
    private static String I;
    private static String acknowledge;
    private static String mine;

    public static final String This() {
        return This;
    }

    public static final String thing() {
        return darkness;
    }

    public static final String of() {
        String var0;
        if (breakk.This(false)) {
            var0 = thing;
        } else {
            var0 = of;
        }

        File var1 = new File(var0);
        This(var1);
        return var0;
    }

    public static String darkness() {
        return I;
    }

    public static String I() {
        return acknowledge;
    }

    public static String acknowledge() {
        return mine;
    }

    private static File This(Context var0, String var1) {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File var2 = var0.getExternalFilesDir(var1);
            if (var2 != null && var2.isDirectory()) {
                return var2;
            }
        }

        return new File(var0.getCacheDir(), var1);
    }

    @SuppressLint({"NewApi"})
    public static void This(Context var0, File var1) throws IllegalAccessException {
        if (VERSION.SDK_INT >= 23) {
            int var2 = var0.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            if (var2 != 0) {
                throw new IllegalAccessException("Can`t get READ_EXTERNAL_STORAGE permission. ");
            }
        }

        breakk.This(var0);
        if (null == var1) {
            var1 = This(var0, "temp");
        }

        This(var1);
        This = var1.toString();
        var1 = new File(This, "log/");
        This(var1);
        thing = var1.toString();
        var1 = new File(This, "temp/");
        This(var1);
        darkness = var1.toString();
        var1 = new File(This, "asset/");
        This(var1);
        I = var1.toString();
        var1 = var0.getDir("corelog", 0);
        if (!var1.exists()) {
            var1.mkdirs();
        }

        of = var1.toString();
        var1 = new File(This, "mv/");
        This(var1);
        acknowledge = var1.toString();
        var1 = new File(This, "ae/");
        This(var1);
        mine = var1.toString();
    }

    public static void This(File var0) {
        if (!var0.exists()) {
            var0.mkdirs();
        }

        File var1 = new File(var0, ".nomedia");
        if (!var1.exists()) {
            try {
                var1.createNewFile();
            } catch (IOException var3) {
            }
        }

        var1 = null;
    }

    public static String This(String var0, String var1) {
        return This(darkness, var0, var1);
    }

    public static String This(String var0, String var1, String var2) {
        File var3 = new File(var0);
        This(var3);
        File var4 = new File(var3, String.format("%s_%s.%s", var1, DateFormat.format("yyyyMMdd_kkmmss", new Date()), var2));
        return var4.toString();
    }

    public static String thing(String var0, String var1) {
        File var2 = new File(darkness());
        This(var2);
        return TextUtils.isEmpty(var0) ? (new File(var2, var1)).toString() : (new File(var2, String.format("%s_%s", var0, var1))).toString();
    }

    public static void This(final String var0) {
        File var1 = new File(thing());
        File[] var2 = var1.listFiles(new FilenameFilter() {
            public boolean accept(File var1, String var2) {
                return var2.startsWith(var0);
            }
        });
        if (var2 != null && var2.length > 0) {
            File[] var3 = var2;
            int var4 = var2.length;

            for (int var5 = 0; var5 < var4; ++var5) {
                File var6 = var3[var5];
                if (var6.exists()) {
                    var6.delete();
                }
            }
        }

        var2 = null;
        var1 = null;
    }
}
