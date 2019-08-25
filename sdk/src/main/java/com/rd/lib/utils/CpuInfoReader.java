package com.rd.lib.utils;

import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Hashtable;

public final class CpuInfoReader {
    private static boolean This;
    private static boolean thing;
    private static boolean of;
    private static int darkness;
    private static boolean I;

    public CpuInfoReader() {
    }

    public static boolean isSupportedCPU() {
        return isARMCPU() || isX86CPU();
    }

    public static boolean isARMCPU() {
        return This;
    }

    public static boolean isX86CPU() {
        return I;
    }

    public static int getCPUCoresCount() {
        return darkness;
    }

    public static boolean isARMV7() {
        return thing;
    }

    public static boolean isARMV8() {
        return of;
    }

    public static String getCpuName() {
        try {
            FileReader var0 = new FileReader("/proc/cpuinfo");
            BufferedReader var1 = new BufferedReader(var0);
            String var3 = "";

            String var2;
            while((var2 = var1.readLine()) != null) {
                String[] var4 = var2.split(":");
                if (var4.length > 1) {
                    String var5 = var4[0].trim();
                    if (var5.contains("Hardware")) {
                        var3 = var4[1];
                        break;
                    }
                }
            }

            var1.close();
            var0.close();
            return var3;
        } catch (FileNotFoundException var6) {
            var6.printStackTrace();
        } catch (IOException var7) {
            var7.printStackTrace();
        }

        return null;
    }

    public static void readCpuAllInfo() {
        if (!thing()) {
            File var0 = new File("/proc/cpuinfo");
            Hashtable var2 = new Hashtable();

            try {
                FileInputStream var1 = new FileInputStream(var0);
                InputStreamReader var3 = new InputStreamReader(var1);
                BufferedReader var4 = new BufferedReader(var3);

                String var5;
                while((var5 = var4.readLine()) != null) {
                    String[] var6 = var5.split(":");
                    if (var6.length > 1) {
                        String var7 = var6[0].trim();
                        var7 = var7.replace("\t", "");
                        var2.put(var7, var6[1]);
                    }
                }

                var1.close();
            } catch (FileNotFoundException var9) {
                var9.printStackTrace();
            } catch (IOException var10) {
                var10.printStackTrace();
            }

            String var11;
            if (var2.containsKey("Processor") || var2.containsKey("model name")) {
                var11 = (String)var2.get("Processor");
                var11 = var11 == null ? "" : var11;
                String var12 = (String)var2.get("model name");
                var12 = var12 == null ? "" : var12;
                This = var11.contains("ARM") || var11.contains("AA") || var12.contains("ARM") || var12.contains("AA");
                if (This && var2.containsKey("CPU architecture")) {
                    int var13 = 0;

                    try {
                        var13 = Integer.parseInt(((String)var2.get("CPU architecture")).trim());
                    } catch (Exception var8) {
                        var8.printStackTrace();
                    }

                    if (var13 >= 7) {
                        thing = true;
                        if (var11.contains("(v6l)")) {
                            thing = false;
                        }
                    }
                }
            }

            if (var2.containsKey("flags") || var2.containsKey("vendor_id")) {
                var11 = (String)var2.get("vendor_id");
                if (!TextUtils.isEmpty(var11)) {
                    var11 = var11.toLowerCase();
                    I = var11.contains("intel");
                } else {
                    var11 = (String)var2.get("flags");
                    if (!TextUtils.isEmpty(var11)) {
                        var11 = var11.toLowerCase();
                        I = var11.contains("sse");
                    }
                }
            }

            var2.clear();
        }

        if (VERSION.SDK_INT >= 17) {
            darkness = Runtime.getRuntime().availableProcessors();
        } else {
            darkness = This();
        }

    }

    private static int This() {
        byte var0 = 1;
        File var1 = new File("/sys/devices/system/cpu/");
        File[] var2 = var1.listFiles(new FilenameFilter() {
            public boolean accept(File var1, String var2) {
                return !var2.equals(".") && !var2.equals("..") && var1.isDirectory() && var2.startsWith("cpu") && var2.charAt(3) >= '0' && var2.charAt(3) <= '9';
            }
        });
        int var3 = var2 != null && var2.length > 0 ? var2.length : var0;
        return var3;
    }

    private static boolean thing() {
        try {
            boolean var0 = false;
            Process var1 = Runtime.getRuntime().exec("getprop ro.product.cpu.abilist");
            InputStream var2 = var1.getInputStream();
            InputStreamReader var3 = new InputStreamReader(var2);
            BufferedReader var4 = new BufferedReader(var3);
            String var5 = var4.readLine();
            if (!TextUtils.isEmpty(var5)) {
                var5 = var5.toLowerCase();
                This = var5.contains("arm");
                if (This) {
                    thing = var5.contains("v7");
                    of = var5.contains("v8");
                } else {
                    I = var5.contains("x86");
                }

                var0 = This || I;
            }

            var2.close();
            var4.close();
            var1.destroy();
            return var0;
        } catch (IOException var6) {
            return false;
        }
    }
}
