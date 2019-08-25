package com.rd.recorder.ifff;

import android.os.Environment;
import android.text.TextUtils;
import android.text.format.DateFormat;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class forr {
    private static String This;
    private static String thing;
    private static String of;
    private static SimpleDateFormat darkness;

    public static void This(String var0) {
        if (TextUtils.isEmpty(var0)) {
            var0 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/17rd/recorder";
        }

        File var1 = new File(var0);
        This(var1);
        This = var1.toString();
        var1 = new File(This, "log/");
        This(var1);
        thing = var1.toString();
        var1 = new File(This, "images/");
        This(var1);
        of = var1.toString();
    }

    private static void This(File var0) {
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

    public static String thing(String var0) {
        return This(of, "IMAGE", var0);
    }

    public static String This(String var0, String var1, String var2) {
        File var3 = new File(var0);
        This(var3);
        Date var4 = new Date();
        File var5 = new File(var0 + "/" + DateFormat.format("yyyyMMdd", var4));
        This(var5);
        if (null == darkness) {
            darkness = new SimpleDateFormat("yyyyMMdd_kkmmssSSS");
        }

        File var6 = new File(var5, String.format("%s_%s.%s", var1, darkness.format(var4), var2));
        return var6.toString();
    }
}
