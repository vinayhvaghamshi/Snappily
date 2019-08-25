package com.rd.recorder.ifff;

import android.text.TextUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class doo {
    public static final SimpleDateFormat thing = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final SimpleDateFormat This = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private static String of;

    public static void This(String var0) {
        This(false, var0);
    }

    public static void This(boolean var0, String var1) {
        This(var0, var1, (Throwable) null);
    }

    private static synchronized void This(boolean var0, String var1, Throwable var2) {
        PrintWriter var3 = null;
        String var4 = String.format("%s.log", thing.format(new Date()));

        try {
            if (TextUtils.isEmpty(of)) {
                return;
            }

            File var5 = new File(of, var4);
            if (!var5.exists()) {
                var5.createNewFile();
            }

            var3 = new PrintWriter(new FileOutputStream(var5, true));
            if (var2 != null) {
                if (!var0) {
                    var3.append(String.format("[%s]:\r\n", This.format(new Date())));
                }

                var2.printStackTrace(var3);
            } else if (var2 == null) {
                if (var0) {
                    var3.append(var1 + "\r\n");
                } else {
                    var3.append(String.format("[%s]%s\r\n", This.format(new Date()), var1));
                }
            }
        } catch (IOException var9) {
            var9.printStackTrace();
        } finally {
            if (null != var3) {
                var3.flush();
                var3.close();
                var3 = null;
            }

        }

    }

    public static void This(Throwable var0) {
        This(false, (String) null, var0);
    }
}
