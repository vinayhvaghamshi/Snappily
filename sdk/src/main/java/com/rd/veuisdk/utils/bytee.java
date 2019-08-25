package com.rd.veuisdk.utils;

import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;

import java.io.File;

public class bytee {
    public static boolean This() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static long This(String var0) {
        if (TextUtils.isEmpty(var0)) {
            File var1 = Environment.getExternalStorageDirectory();
            var0 = var1.getPath();
        }

        if ((new File(var0)).canWrite()) {
            StatFs var6 = new StatFs(var0);
            long var2 = (long) var6.getBlockSize();
            long var4 = (long) var6.getAvailableBlocks();
            return var4 * var2 / 1024L / 1024L;
        } else {
            return 0L;
        }
    }

    public static boolean thing(String var0) {
        return This(var0) > 200L;
    }
}
