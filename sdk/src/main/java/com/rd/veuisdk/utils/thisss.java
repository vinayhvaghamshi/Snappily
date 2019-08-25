package com.rd.veuisdk.utils;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class thisss {
    private static final SimpleDateFormat thing = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    public static final SimpleDateFormat This = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    private static String of;

    public static void This(String var0) {
        of = var0;
    }

    public static void thing(String var0) {
        This(false, var0);
    }

    public static void This(boolean var0, String var1) {
        /*FileWriter var2 = null;
        String var3 = String.format("%s.log", thing.format(new Date()));

        try {
            File var4 = new File(of, var3);
            if (!var4.exists()) {
                var4.createNewFile();
            }

            var2 = new FileWriter(var4, true);
            if (var0) {
                var2.write(var1 + "\r\n");
            } else {
                var2.write(String.format("[%s]%s\r\n", This.format(new Date()), var1));
            }
        } catch (IOException var13) {
            var13.printStackTrace();
        } finally {
            if (null != var2) {
                try {
                    var2.flush();
                    var2.close();
                    var2 = null;
                } catch (IOException var12) {
                    var12.printStackTrace();
                }
            }

        }*/
    }
}
