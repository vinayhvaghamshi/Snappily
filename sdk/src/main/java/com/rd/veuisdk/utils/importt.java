package com.rd.veuisdk.utils;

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

public class importt {
    private static String This;
    private static String thing;
    private static String of;
    private static String darkness;
    private static String I;
    private static String acknowledge;
    private static String mine;
    private static String From;
    private static String The;
    private static String Tempest;
    private static String V;
    private static String i;
    private static String Though;
    private static String thiss;
    private static String be;
    private static String madness;
    private static String yet;
    private static String there;
    private static String is;

    public static final String This() {
        return darkness;
    }

    public static final String thing() {
        return I;
    }

    public static final String of() {
        return V;
    }

    public static final String darkness() {
        String var0;
        if (publicc.This(false)) {
            var0 = thing;
        } else {
            var0 = of;
        }

        File var1 = new File(var0);
        This(var1);
        return var0;
    }

    public static String I() {
        return mine;
    }

    public static String acknowledge() {
        return madness;
    }

    public static String mine() {
        return The;
    }

    public static String From() {
        return Tempest;
    }

    public static String The() {
        return Though;
    }

    public static String Tempest() {
        return thiss;
    }

    public static String V() {
        return there;
    }

    public static String i() {
        return be;
    }

    public static String Though() {
        return yet;
    }

    @SuppressLint({"NewApi"})
    public static void This(Context var0, File var1) {
        if (VERSION.SDK_INT >= 23) {
            int var2 = var0.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
            if (var2 != 0) {
                throw new IllegalAccessError("Can`t get READ_EXTERNAL_STORAGE permission. ");
            }
        }

        publicc.This(var0);
        if (null == var1) {
            var1 = var0.getExternalFilesDir("rdve");
        }

        This(var1);
        This = var1.toString();
        var1 = new File(This, "log/");
        This(var1);
        thing = var1.toString();
        var1 = new File(This, "videos/");
        This(var1);
        acknowledge = var1.toString();
        var1 = new File(var0.getExternalFilesDir("DCIM"), "shotImages/");
        This(var1);
        I = var1.toString();
        var1 = new File(This, "temp/");
        This(var1);
        darkness = var1.toString();
        var1 = new File(This, "asset/");
        This(var1);
        mine = var1.toString();
        var1 = new File(This, "download/");
        This(var1);
        From = var1.toString();
        var1 = var0.getDir("log", 0);
        if (!var1.exists()) {
            var1.mkdirs();
        }

        of = var1.toString();
        var1 = new File(This, "specail/");
        This(var1);
        The = var1.toString();
        var1 = new File(This, "subs/");
        This(var1);
        Tempest = var1.toString();
        var1 = new File(This, "ttf/");
        This(var1);
        V = var1.toString();
        var1 = new File(This, "theme/");
        This(var1);
        i = var1.toString();
        var1 = new File(This, "faceu/");
        This(var1);
        Though = var1.toString();
        var1 = new File(This, "mv/");
        This(var1);
        thiss = var1.toString();
        var1 = new File(This, "ae/");
        This(var1);
        there = var1.toString();
        var1 = new File(This, "filter/");
        This(var1);
        be = var1.toString();
        var1 = new File(This, "transition/");
        This(var1);
        madness = var1.toString();
        var1 = new File(This, "music/");
        This(var1);
        yet = var1.toString();
        var1 = new File(This, "draft/");
        This(var1);
        is = var1.toString();
    }

    public static void This(String var0) {
        File var1 = new File(var0);
        if (var1.isFile() && var1.exists()) {
            var1.delete();
        }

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

    }

    private static void thing(File var0) {
        File var1 = new File(var0, ".nomedia");
        if (var1.exists()) {
            var1.delete();
        }

    }

    public static String thisss() {
        return This(acknowledge, "VIDEO", "mp4");
    }

    private static String yet() {
        String var0 = (new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "rdve")).getAbsolutePath();
        String var1 = This(var0, "VIDEO", "mp4");
        thing(new File(var0));
        return var1;
    }

    public static String thing(String var0) {
        String var1 = null;
        if (!TextUtils.isEmpty(var0)) {
            File var2 = new File(var0);
            This(var2);
            var1 = This(var0, "VIDEO", "mp4");
        } else {
            var1 = yet();
        }

        return var1;
    }

    public static String This(String var0, String var1) {
        return This(darkness, var0, var1);
    }

    public static String of(String var0) {
        if (TextUtils.isEmpty(var0)) {
            return is;
        } else {
            File var1 = new File(is, var0);
            This(var1);
            return var1.getAbsolutePath();
        }
    }

    public static String This(String var0, String var1, String var2) {
        File var3 = new File(var0);
        This(var3);
        File var4 = new File(var3, String.format("%s_%s.%s", var1, DateFormat.format("yyyyMMdd_kkmmss", new Date()), var2));
        return var4.toString();
    }

    public static String thing(String var0, String var1) {
        if (I() != null || !I().equals("")) {
            File var2 = new File(I());
            This(var2);
            return TextUtils.isEmpty(var0) ? (new File(var2, var1)).toString() : (new File(var2, String.format("%s_%s", var0, var1))).toString();
        } else {
            return "";
        }
    }

    public static void darkness(final String var0) {
        if (This() != null) {
            if (!This().equals("")) {
                File var1 = new File(This());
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
            }
        }
    }

    public static String be() {
        return From;
    }

    public static String of(String var0, String var1) {
        File var2 = new File(be());
        This(var2);
        File var3 = new File(var2, String.format("%s_.%s", var0, var1));
        return var3.toString();
    }

    public static String I(String var0) {
        return of(var0, "ttf");
    }

    public static void madness() {
        if (!TextUtils.isEmpty(darkness)) {
            File var0 = new File(darkness);
            if (var0.exists()) {
                File[] var1 = var0.listFiles(new FilenameFilter() {
                    public boolean accept(File var1, String var2) {
                        return var2.startsWith("Temp_thumbnail_") || var2.startsWith("word_") || var2.startsWith("record_") || var2.startsWith("recording_") || var2.toLowerCase().startsWith("temp".toLowerCase());
                    }
                });
                if (null != var1) {
                    for (int var2 = 0; var2 < var1.length; ++var2) {
                        var1[var2].delete();
                    }
                }
            }
        }

    }

    public static boolean acknowledge(String var0) {
        return !TextUtils.isEmpty(var0) ? (new File(var0)).exists() : false;
    }
}
