package com.rd.lib.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Scanner;

public class CoreStorageUtils {
    private static String This = null;
    private static ArrayList<String> thing;
    private static boolean of;

    public CoreStorageUtils() {
    }

    public static boolean useInternalStorage() {
        return getStorageDirectory().equals(This);
    }

    public static boolean isAvailable(boolean var0) {
        return This(getStorageDirectory(), var0);
    }

    private static boolean This(String var0, boolean var1) {
        if (var0.equals(This)) {
            if (var1) {
                boolean var5 = This(var0);
                return var5;
            } else {
                File var4 = new File(var0);
                return var4.exists() && var4.isDirectory() && var4.canWrite();
            }
        } else {
            String var2 = Environment.getExternalStorageState();
            if ("mounted".equals(var2)) {
                if (var1) {
                    boolean var3 = This(var0);
                    return var3;
                } else {
                    return true;
                }
            } else {
                return !var1 && "mounted_ro".equals(var2);
            }
        }
    }

    private static boolean This(String var0) {
        String var1 = var0.toString() + "/17rd";
        File var2 = new File(var1);
        if (!var2.isDirectory() && !var2.mkdirs()) {
            return false;
        } else {
            File var3 = new File(var1, ".probe");

            try {
                if (var3.exists()) {
                    var3.delete();
                }

                if (!var3.createNewFile()) {
                    return false;
                } else {
                    var3.delete();
                    File[] var4 = var2.listFiles();
                    if (var4 == null || var4.length <= 0) {
                        var2.delete();
                    }

                    return true;
                }
            } catch (IOException var5) {
                return false;
            }
        }
    }

    public static String getStorageDirectory() {
        return TextUtils.isEmpty(This) ? Environment.getExternalStorageDirectory().getPath() + "/" : This;
    }

    public static boolean isSwitching() {
        return of;
    }

    public static void setSwitching(boolean var0) {
        of = var0;
    }

    public static ArrayList<String> getmMounts() {
        return thing;
    }

    public static void getAllStorageLocations(Context var0) {
        boolean var1 = false;
        thing = new ArrayList(10);
        String var2 = System.getenv("EXTERNAL_STORAGE");
        if (!TextUtils.isEmpty(var2)) {
            if ((new File(var2)).getParentFile().equals(Environment.getExternalStorageDirectory().getParentFile())) {
                thing.add(Environment.getExternalStorageDirectory().toString());
            } else {
                thing.add(var2);
            }
        }

        var2 = System.getenv("SECONDARY_STORAGE");
        File var3;
        if (!TextUtils.isEmpty(var2)) {
            var3 = new File(var2, "/Android/data/" + var0.getPackageName() + "/files/");
            if (!var3.exists()) {
                var3.mkdirs();
            }

            var2 = var3.getAbsolutePath();
            thing.add(var2);
        }

        File var4;
        String var15;
        if (thing.size() == 0) {
            ArrayList var12 = new ArrayList(10);
            thing.add("/mnt/sdcard");
            var12.add("/mnt/sdcard");

            Scanner var5;
            String var6;
            String[] var7;
            String var8;
            try {
                var4 = new File("/proc/mounts");
                if (var4.exists()) {
                    var5 = new Scanner(var4);

                    label123:
                    while(true) {
                        do {
                            if (!var5.hasNext()) {
                                var5.close();
                                break label123;
                            }

                            var6 = var5.nextLine();
                        } while(!var6.startsWith("/dev/block/vold/") && !var6.startsWith("/dev/fuse"));

                        var7 = var6.split(" ");
                        var8 = var7[1];
                        if (!var8.equals("/mnt/sdcard")) {
                            thing.add(var8);
                        }
                    }
                }
            } catch (Exception var11) {
                var11.printStackTrace();
            }

            try {
                var4 = new File("/system/etc/vold.fstab");
                if (var4.exists()) {
                    var5 = new Scanner(var4);

                    while(var5.hasNext()) {
                        var6 = var5.nextLine();
                        if (var6.startsWith("dev_mount")) {
                            var7 = var6.split(" ");
                            var8 = var7[2];
                            if (var8.contains(":")) {
                                var8 = var8.substring(0, var8.indexOf(":"));
                            }

                            if (!var8.equals("/mnt/sdcard")) {
                                var12.add(var8);
                            }
                        }
                    }

                    var5.close();
                }
            } catch (Exception var10) {
                var10.printStackTrace();
            }

            for(int var14 = 0; var14 < thing.size(); ++var14) {
                var15 = (String)thing.get(var14);
                if (!var12.contains(var15)) {
                    thing.remove(var14--);
                }
            }

            var12.clear();
            var3 = null;
            var1 = true;
        }

        if (thing.size() > 1) {
            if (var1) {
                thing.remove(0);
            }

            for(int var13 = 0; var13 < thing.size(); ++var13) {
                var4 = new File((String)thing.get(var13));
                if (This(var4)) {
                    var15 = "/sdcard";

                    try {
                        var15 = (new File("/sdcard")).getCanonicalPath();
                    } catch (IOException var9) {
                    }

                    setSwitching(!((String)thing.get(var13)).equals(var15));
                    This = ((String)thing.get(var13)).endsWith("/") ? (String)thing.get(var13) : (String)thing.get(var13) + "/";
                    break;
                }
            }
        }

    }

    private static boolean This(File var0) {
        return var0.exists() && var0.isDirectory() && var0.canWrite();
    }

    public static File getStoragePublicDirectory(String var0) {
        return new File(getStorageDirectory(), var0);
    }

    public static ArrayList<String> getSDPaths(Context var0) {
        ArrayList var1 = new ArrayList();
        @SuppressLint("WrongConstant") StorageManager var2 = (StorageManager)var0.getSystemService("storage");
        String[] var3 = null;

        try {
            var3 = (String[])((String[])var2.getClass().getMethod("getVolumePaths", (Class[])null).invoke(var2, (Object[])null));
        } catch (IllegalArgumentException var13) {
        } catch (IllegalAccessException var14) {
        } catch (InvocationTargetException var15) {
        } catch (NoSuchMethodException var16) {
        } finally {
            if (var3 == null) {
                var3 = new String[]{Environment.getExternalStorageDirectory().getPath()};
            }

        }

        String[] var4 = var3;
        int var5 = var3.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            String var7 = var4[var6];
            if (var7.equals(Environment.getExternalStorageDirectory().getPath()) || "/storage/sdcard1".equals(var7)) {
                var1.add(var7);
            }
        }

        return var1;
    }
}
