package com.rd.veuisdk;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import android.util.Log;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.utils.thisss;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread.UncaughtExceptionHandler;

public class MyCrashHandler implements UncaughtExceptionHandler {
    private static MyCrashHandler This;
    private Context thing;
    private String of;
    private UncaughtExceptionHandler darkness;

    private MyCrashHandler() {
    }

    public static synchronized MyCrashHandler getInstance() {
        if (This != null) {
            return This;
        } else {
            This = new MyCrashHandler();
            return This;
        }
    }

    public void init(Context var1) {
        this.thing = var1;
        this.darkness = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public void uncaughtException(Thread var1, Throwable var2) {
        try {
            String var3 = this.This(var2);
            String var4 = "";
            boolean var5 = true;
            String var6;
            int var9;
            if ((var9 = var3.indexOf("Caused by:")) >= 0) {
                var6 = var3.substring(var9);
                String[] var7 = var6.split("\n\t");
                var4 = var7[0] + "\n\t" + var7[1] + "\n\t" + var7[2] + "\n\t";
            }

            this.of = getOsVersion(this.thing) + "\nversion:" + CoreUtils.getVersionName(this.thing);
            var6 = "Crached:\r\nos_version:" + this.of + "\r\n";
            var6 = var6 + "deviceid:" + Build.MANUFACTURER + Build.PRODUCT + "\r\n";
            var6 = var6 + var4 + var3;
            Log.w("CrashHandler", var6);
            thisss.thing(var6.toString());
        } catch (Exception var8) {
            var8.printStackTrace();
        }

        if (null != this.darkness) {
            this.darkness.uncaughtException(var1, var2);
        }

    }

    private String This(Throwable var1) {
        StringWriter var2 = new StringWriter();
        PrintWriter var3 = new PrintWriter(var2);
        var1.printStackTrace(var3);
        var3.close();
        String var4 = var2.toString();
        return var4;
    }

    public static String getOsVersion(Context var0) {
        String var1 = VERSION.RELEASE;
        return var1;
    }
}
