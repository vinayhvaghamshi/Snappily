package com.rd.lib.utils;

import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;

public final class DeviceSupportUtils {
    private static String[][] This = new String[][]{{"HUAWEI", "HUAWEI P6"}, {"HUAWEI", "NEXUS"}, {"HUAWEI", "ALE"}, {"HUAWEI", "EVA"}, {"HUAWEI", "VIE"}, {"HUAWEI", "LON-AL"}, {"HUAWEI", "MHA-AL"}, {"HONOR", "STF"}, {"HONOR", "DUK"}, {"HONOR", "KNT"}, {"HONOR", "H60"}, {"HONOR", "FRD"}, {"HONOR", "PRA"}, {"HUAWEI", "MT"}, {"HUAWEI", "NXT"}};
    private static ArrayList<String> thing;
    private static String[][] of = new String[][]{{"SAMSUNG", "N7100"}};
    private static ArrayList<String> darkness;

    public DeviceSupportUtils() {
    }

    public static void clear() {
        if (null != thing) {
            thing.clear();
            thing = null;
        }

    }

    public static void addUnSupportAllKeyFrameDevice(String var0, String var1) {
        if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
            if (null == thing) {
                thing = new ArrayList();
            }

            thing.add(var0 + "^!___.^" + var1);
        }

    }

    public static boolean checkSupportAllKeyFrame() {
        String var0 = Build.HARDWARE.toUpperCase(Locale.getDefault());
        if (!TextUtils.isEmpty(var0) && var0.contains("HI")) {
            return false;
        } else {
            String var1 = Build.BRAND.toUpperCase(Locale.getDefault());
            String var2 = Build.MODEL.toUpperCase(Locale.getDefault());
            boolean var3 = false;
            int var9;
            if (null != This && (var9 = This.length) > 0) {
                boolean var4 = true;

                for(int var5 = 0; var5 < var9; ++var5) {
                    if (isExists(This[var5], var1, var2)) {
                        var4 = false;
                        break;
                    }
                }

                if (var4 && null != thing && (var9 = thing.size()) > 0) {
                    String[] var10 = null;

                    for(int var6 = 0; var6 < var9; ++var6) {
                        try {
                            var10 = ((String)thing.get(var6)).split("^!___.^");
                        } catch (Exception var8) {
                        }

                        if (isExists(var10, var1, var2)) {
                            var4 = false;
                            break;
                        }
                    }
                }

                return var4;
            } else {
                return true;
            }
        }
    }

    public static boolean isExists(String[] var0, String var1, String var2) {
        if (null == var0) {
            return false;
        } else {
            return var0[0].equals(var1) && var2.contains(var0[1]);
        }
    }

    public static String getDeviceID() {
        return "35" + Build.BOARD.length() % 10 + Build.BRAND.length() % 10 + Build.CPU_ABI.length() % 10 + Build.DEVICE.length() % 10 + Build.DISPLAY.length() % 10 + Build.HOST.length() % 10 + Build.ID.length() % 10 + Build.MANUFACTURER.length() % 10 + Build.MODEL.length() % 10 + Build.PRODUCT.length() % 10 + Build.TAGS.length() % 10 + Build.TYPE.length() % 10 + Build.USER.length() % 10;
    }

    public static void clearUnRgbxList() {
        if (null != darkness) {
            darkness.clear();
            darkness = null;
        }

    }

    public static void addUnSupportRgbxIRDevice(String var0, String var1) {
        if (!TextUtils.isEmpty(var0) && !TextUtils.isEmpty(var1)) {
            if (null == darkness) {
                darkness = new ArrayList();
            }

            darkness.add(var0 + "^!___.^" + var1);
        }

    }

    private static boolean This() {
        String var0 = Build.BRAND.toUpperCase(Locale.getDefault());
        String var1 = Build.MODEL.toUpperCase(Locale.getDefault());
        boolean var2 = false;
        int var8;
        if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var0) && null != of && (var8 = of.length) > 0) {
            boolean var3 = true;

            for(int var4 = 0; var4 < var8; ++var4) {
                if (isExists(of[var4], var0, var1)) {
                    var3 = false;
                    break;
                }
            }

            if (var3 && null != darkness && (var8 = darkness.size()) > 0) {
                String[] var9 = null;

                for(int var5 = 0; var5 < var8; ++var5) {
                    try {
                        var9 = ((String)darkness.get(var5)).split("^!___.^");
                    } catch (Exception var7) {
                    }

                    if (isExists(var9, var0, var1)) {
                        var3 = false;
                        break;
                    }
                }
            }

            return var3;
        } else {
            return true;
        }
    }

    public static int getImageReaderFormat() {
        return This() ? 2 : 1;
    }
}
