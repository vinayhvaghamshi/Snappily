package com.rd.veuisdk.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore.Video.Media;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.models.VisualFilterConfig;
import com.rd.veuisdk.R.string;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.Locale;

public class switchh {
    private static Handler thing = new Handler(Looper.getMainLooper());
    private static final StringBuilder of = new StringBuilder();
    private static final Formatter darkness;
    private static boolean I;
    private static boolean acknowledge;
    public static boolean This;

    public static void This(Context var0, String var1) {
        importt.This(var0, TextUtils.isEmpty(var1) ? null : new File(var1));
        CoreUtils.init(var0);
        This(importt.darkness());
        staticc.This(var0);
    }

    @SuppressLint("ResourceType")
    public static View This(Activity var0) {
        return ((ViewGroup) var0.findViewById(16908290)).getChildAt(0);
    }

    public static void thing(Context var0, String var1) {
        returnn.This(var0, (String) null, var1, 0);
    }

    public static void This(Context var0, int var1) {
        thing(var0, var0.getString(var1));
    }

    public static int This() {
        String var0 = String.valueOf(System.currentTimeMillis());
        int var1 = var0.length();
        return Integer.parseInt(var0.substring(var1 - 6, var1));
    }

    public static int thing(Activity var0) {
        int var1 = var0.getWindowManager().getDefaultDisplay().getRotation();
        switch (var1) {
            case 0:
                return 0;
            case 1:
                return 90;
            case 2:
                return 180;
            case 3:
                return 270;
            default:
                return 0;
        }
    }

    public static int This(int var0, int var1) {
        boolean var2 = false;
        if (var1 == -1) {
            var2 = true;
        } else {
            int var3 = Math.abs(var0 - var1);
            var3 = Math.min(var3, 360 - var3);
            var2 = var3 >= 50;
        }

        return var2 ? (var0 + 45) / 90 * 90 % 360 : var1;
    }

    public static void This(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            File var1 = new File(var0);
            if (var1.exists()) {
                var1.delete();
            }
        }

    }

    public static String This(long var0, boolean var2, boolean var3) {
        int var4 = (int) (var0 / 1000L);
        int var5 = (int) (var0 % 1000L);
        var5 /= 100;
        int var6 = var4 % 60;
        int var7 = var4 / 60 % 60;
        int var8 = var4 / 3600;
        of.setLength(0);
        if (var8 <= 0 && !var2) {
            return var3 ? darkness.format("%02d:%02d.%1d", var7, var6, var5).toString() : darkness.format("%02d:%02d", var7, var6).toString();
        } else {
            return var3 ? darkness.format("%02d:%02d:%02d.%1d", var8, var7, var6, var5).toString() : darkness.format("%02d:%02d:%02d", var8, var7, var6).toString();
        }
    }

    public static boolean thing() {
        return acknowledge;
    }

    public static void This(boolean var0) {
        This = var0;
    }

    public static boolean of() {
        return I;
    }

    public static void of(Context var0, String var1) {
        try {
            Uri var2 = Uri.parse("package:" + var1);
            Intent var3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", var2);
            var0.startActivity(var3);
        } catch (Exception var4) {
            var4.printStackTrace();
        }

    }

    public static boolean This(AssetManager var0, String var1, String var2) {
        FileOutputStream var3 = null;
        InputStream var4 = null;

        try {
            boolean var6;
            try {
                if (null == var0 || TextUtils.isEmpty(var2) || TextUtils.isEmpty(var1)) {
                    boolean var28 = false;
                    return var28;
                } else {
                    var4 = var0.open(var1);
                    File var5 = new File(var2);
                    if (var5.exists() && (long) var4.available() == var5.length()) {
                        var6 = true;
                        return var6;
                    } else {
                        var3 = new FileOutputStream(var2);
                        byte[] var29 = new byte[1024];

                        int var7;
                        while ((var7 = var4.read(var29)) != -1) {
                            var3.write(var29, 0, var7);
                        }

                        var3.flush();
                        boolean var8 = true;
                        return var8;
                    }
                }
            } catch (Exception var26) {
                var6 = false;
                return var6;
            }
        } finally {
            if (var4 != null) {
                try {
                    var4.close();
                } catch (IOException var25) {
                }
            }

            try {
                if (var3 != null) {
                    var3.close();
                }
            } catch (IOException var24) {
            }

        }
    }

    public static boolean This(Context var0) {
        return CoreUtils.checkDeviceVirtualBar(var0);
    }

    public static int This(float var0) {
        return (int) (var0 * 1000.0F);
    }

    public static float This(int var0) {
        return (float) var0 / 1000.0F;
    }

    public static float This(long var0) {
        return (float) var0 / 1000.0F;
    }

    public static void This(Context var0, String var1, int var2, int var3, int var4) {
        ContentValues var5 = new ContentValues();
        String var6 = var0.getString(string.app_name);
        var5.put("title", var6);
        var5.put("mime_type", "video/mp4");
        var5.put("_data", var1);
        var5.put("artist", var6);
        var5.put("datetaken", String.valueOf(System.currentTimeMillis()));
        var5.put("description", var6);
        var5.put("duration", var2);
        var5.put("width", var3);
        var5.put("height", var4);
        var0.getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, var5);
    }

    private static VisualFilterConfig This(VisualFilterConfig var0, IMediaParamImp var1) {
        if (null == var0) {
            var0 = new VisualFilterConfig(0);
        }

        var0.setBrightness(var1.darkness());
        var0.setContrast(var1.I());
        var0.setSaturation(var1.acknowledge());
        var0.setSharpen(var1.mine());
        var0.setWhiteBalance(var1.From());
        return var0;
    }

    public static ArrayList<VisualFilterConfig> This(IMediaParamImp var0) {
        ArrayList var1 = new ArrayList();
        if (null != var0) {
            VisualFilterConfig var2 = null;
            if (null != var0.of()) {
                var2 = var0.of();
            } else if (var0.thing() != 0) {
                var2 = new VisualFilterConfig(var0.thing());
            }

            if (var0.Tempest() != -1) {
                if (null == var2) {
                    var2 = new VisualFilterConfig(65553);
                    var2.setDefaultValue(var0.The());
                } else {
                    VisualFilterConfig var3 = new VisualFilterConfig(65553);
                    var3.setDefaultValue(var0.The());
                    var1.add(var3);
                }
            }

            if (var0.V()) {
                var2 = This(var2, var0);
            }

            if (null != var2) {
                var1.add(var2);
            }
        }

        return var1;
    }

    static {
        darkness = new Formatter(of, Locale.getDefault());
        I = false;
        This = false;
    }
}
