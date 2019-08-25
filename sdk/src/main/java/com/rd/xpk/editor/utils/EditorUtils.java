package com.rd.xpk.editor.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.graphics.BitmapFactory.Options;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;

public class EditorUtils {
    private static EditorUtils.doo This;
    private static boolean thing;
    private static long of;

    public EditorUtils() {
    }

    public static void initialize(Context var0, boolean var1, EditorUtils.doo var2) {
        This = var2;
        thing = var1;
    }

    public static boolean getDebuggable() {
        return thing;
    }

    static boolean This() {
        return thing;
    }

    public static String getTempFileNameForSdcard(String var0, String var1) {
        return This != null ? This.getTempFileNameForSdcard(var0, var1) : null;
    }

    public static void checkPath(File var0) {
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

    public static String getAssetsFileName(String var0, String var1) {
        if (This != null) {
            File var2 = new File(This.getAssetsPath());
            checkPath(var2);
            return String.format("%s/%s.%s", var2.getAbsolutePath(), var0, var1);
        } else {
            return null;
        }
    }

    public static String getFileLogPath() {
        return This != null ? This.getFileLogPath() : null;
    }

    public static boolean hasIceCreamSandwich() {
        return VERSION.SDK_INT >= 14;
    }

    public static boolean hasJellyBeanMR2() {
        return VERSION.SDK_INT >= 18;
    }

    public static boolean hasKITKAT() {
        return VERSION.SDK_INT >= 19;
    }

    public static boolean hasLollipop() {
        return VERSION.SDK_INT >= 21;
    }

    public static boolean hasMarshmallow() {
        return VERSION.SDK_INT >= 23;
    }

    public static boolean hasNougat() {
        return VERSION.SDK_INT >= 24;
    }

    public static boolean hasJellyBean() {
        return VERSION.SDK_INT >= 16;
    }

    private static String This(String var0) {
        int var1 = var0.lastIndexOf(".");
        return var1 != -1 ? var0.substring(var1 + 1).toLowerCase(Locale.US) : null;
    }

    private static String This(File var0) {
        if (var0 != null && var0.exists() && !var0.isDirectory()) {
            String var1 = var0.getName();
            if (!var1.equals("") && !var1.endsWith(".")) {
                int var2 = var1.lastIndexOf(".");
                return var2 != -1 ? var1.substring(var2 + 1).toLowerCase(Locale.US) : null;
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    public static String getMimeType(String var0) {
        String var1;
        if (var0.startsWith("asset://")) {
            var1 = This(var0);
        } else {
            File var2 = new File(var0);
            var1 = This(var2);
        }

        if (var1 == null) {
            return "file/*";
        } else {
            String var3 = forr.guessMimeTypeFromExtension(var1);
            return !TextUtils.isEmpty(var3) ? var3 : "file/*";
        }
    }

    public static int getStringHashCode(String var0) {
        int var1 = 0;
        if (var0.length() == 0) {
            return 0;
        } else {
            try {
                byte[] var2 = var0.getBytes("utf-8");

                for(int var3 = 0; var3 < var2.length; ++var3) {
                    var1 = 31 * var1 + (var2[var3] & 127);
                }
            } catch (UnsupportedEncodingException var4) {
            }

            return var1;
        }
    }

    public static void checkUseTimeBegin() {
        of = SystemClock.uptimeMillis();
    }

    public static void checkUseTimeEnd(String var0, String var1) {
        iff.d(var0, String.format("%s use time:%dms*******************************", var1, SystemClock.uptimeMillis() - of));
    }

    public static void cleanTempFilesByPrefix(final String var0) {
        File var1 = new File(This.getTempPath());
        File[] var2 = var1.listFiles(new FilenameFilter() {
            public boolean accept(File var1, String var2) {
                return var2.startsWith(var0);
            }
        });
        if (var2 != null && var2.length > 0) {
            File[] var3 = var2;
            int var4 = var2.length;

            for(int var5 = 0; var5 < var4; ++var5) {
                File var6 = var3[var5];
                if (var6.exists()) {
                    var6.delete();
                }
            }
        }

        var2 = null;
        var1 = null;
    }

    public static boolean assetRes2File(AssetManager var0, String var1, String var2) throws IOException {
        FileOutputStream var3 = null;

        boolean var4;
        try {
            if (!(new File(var2)).exists()) {
                var3 = new FileOutputStream(var2);
                byte[] var19 = new byte[1024];
                if (null == var0) {
                    boolean var20 = false;
                    return var20;
                }

                InputStream var6 = var0.open(var1);

                int var5;
                while((var5 = var6.read(var19)) != -1) {
                    var3.write(var19, 0, var5);
                }

                var3.flush();
                var3.close();
                var6.close();
                return true;
            }

            var4 = true;
        } catch (Exception var17) {
            throw new IOException(var17);
        } finally {
            try {
                if (var3 != null) {
                    var3.close();
                }
            } catch (IOException var16) {
            }

        }

        return var4;
    }

    public static int calculateInSampleSize(Options var0, int var1, int var2) {
        int var3 = var0.outHeight;
        int var4 = var0.outWidth;
        int var5 = 1;
        if (var3 > var2 || var4 > var1) {
            int var6 = Math.round((float)var3 / (float)var2);
            int var7 = Math.round((float)var4 / (float)var1);
            var5 = var6 < var7 ? var6 : var7;
            float var8 = (float)(var4 * var3);

            for(float var9 = (float)(var1 * var2 * 2); var8 / (float)(var5 * var5) > var9; ++var5) {
            }
        }

        return var5;
    }

    public static String getFormatPackageSizeInfo(Context var0) {
        try {
            ApplicationInfo var1 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 0);
            String var2 = (new File(var1.publicSourceDir)).length() + "";
            return var2;
        } catch (Exception var6) {
            return "0";
        } finally {
            ;
        }
    }

    public static String getFileMD5(File var0) {
        if (!var0.isFile()) {
            return null;
        } else {
            MessageDigest var1 = null;
            FileInputStream var2 = null;
            byte[] var3 = new byte[1024];

            try {
                var1 = MessageDigest.getInstance("MD5");
                var2 = new FileInputStream(var0);

                while(true) {
                    int var4;
                    if ((var4 = var2.read(var3, 0, 1024)) == -1) {
                        var2.close();
                        break;
                    }

                    var1.update(var3, 0, var4);
                }
            } catch (Exception var6) {
                var6.printStackTrace();
                return null;
            }

            BigInteger var5 = new BigInteger(1, var1.digest());
            return var5.toString(16);
        }
    }

    public interface doo {
        String getTempFileNameForSdcard(String var1, String var2);

        String getTempPath();

        String getFileLogPath();

        String getAssetsPath();
    }
}
