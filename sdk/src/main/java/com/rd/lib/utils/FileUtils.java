package com.rd.lib.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;

import com.rd.lib.utils.ThreadPoolUtils.ThreadPoolRunnable;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class FileUtils {
    public FileUtils() {
    }

    public static boolean isExist(String var0) {
        return isExist((Context) null, var0);
    }

    public static boolean isExist(Context var0, String var1) {
        if (!TextUtils.isEmpty(var1)) {
            if (var1.startsWith("asset")) {
                var1 = var1.replaceFirst("assets://", "");
                var1 = var1.replaceFirst("asset://", "");
                if (null != var0) {
                    InputStream var2 = null;

                    boolean var3;
                    try {
                        var3 = (var2 = var0.getAssets().open(var1)) != null;
                    } catch (Exception var13) {
                        return false;
                    } finally {
                        if (var2 != null) {
                            try {
                                var2.close();
                            } catch (Exception var12) {
                            }
                        }

                    }

                    return var3;
                }
            } else {
                File var15 = new File(var1);
                if (var15.exists()) {
                    if (var15.length() > 0L) {
                        return true;
                    }

                    var15.delete();
                    return false;
                }
            }
        }

        return false;
    }

    public static String readTxtFile(String var0) {
        return readTxtFile((Context) null, var0);
    }

    public static String readTxtFile(Context var0, String var1) {
        if (TextUtils.isEmpty(var1)) {
            return null;
        } else {
            Object var2 = null;
            if (var1.toLowerCase().startsWith("asset://".toLowerCase()) && null != var0) {
                try {
                    var2 = var0.getAssets().open(var1.replace("asset://", ""));
                } catch (IOException var6) {
                    var6.printStackTrace();
                }
            } else {
                File var3 = new File(var1);
                if (!var3.exists() || var3.length() == 0L) {
                    return null;
                }

                try {
                    var2 = new FileInputStream(var3);
                } catch (FileNotFoundException var5) {
                    var5.printStackTrace();
                }
            }

            return This((InputStream) var2);
        }
    }

    private static String This(InputStream var0) {
        InputStreamReader var1 = null;
        BufferedReader var2 = null;

        StringBuffer var4;
        try {
            var1 = new InputStreamReader(var0, "UTF-8");
            var2 = new BufferedReader(var1);
            var4 = new StringBuffer();

            String var3;
            while ((var3 = var2.readLine()) != null) {
                var4.append(var3);
                var4.append("\n");
            }

            var1.close();
            var2.close();
            String var5 = var4.toString().trim();
            return var5;
        } catch (Exception var15) {
            var15.printStackTrace();
            var4 = null;
        } finally {
            try {
                if (null != var2) {
                    var2.close();
                    var2 = null;
                }

                if (null != var1) {
                    var1.close();
                    var1 = null;
                }

                if (null != var0) {
                    var0.close();
                    var0 = null;
                }
            } catch (IOException var14) {
            }

        }

        return String.valueOf(var4);
    }

    public static File buildFile(String var0, boolean var1) {
        File var2 = new File(var0);
        if (var1) {
            var2.mkdirs();
        } else if (!var2.getParentFile().exists()) {
            var2.getParentFile().mkdirs();
            File var3 = new File(var2.getParentFile(), ".nomedia");
            if (!var3.exists()) {
                try {
                    var3.createNewFile();
                } catch (IOException var5) {
                }
            }

            var3 = null;
            var2 = new File(var2.getAbsolutePath());
        }

        return var2;
    }

    @SuppressLint({"NewApi"})
    public static String unzip(String var0, String var1) throws IOException {
        BufferedOutputStream var2 = null;
        InputStream var3 = null;
        String var4 = null;
        String var5 = "";

        try {
            if (TextUtils.isEmpty(var1)) {
                var5 = var0.substring(0, var0.lastIndexOf("."));
            } else {
                var5 = var1;
            }

            ZipFile var6 = new ZipFile(var0);
            Enumeration var7 = var6.entries();
            if (null != var7) {
                ZipEntry var8 = null;
                ArrayList var9 = new ArrayList();

                int var22;
                for (String var10 = null; var7.hasMoreElements(); var9.add(var10)) {
                    var8 = (ZipEntry) var7.nextElement();
                    if (var8.isDirectory()) {
                        if (var5.endsWith("/")) {
                            var10 = var5 + var8.getName();
                        } else {
                            var10 = var5 + File.separator + var8.getName();
                        }

                        buildFile(var10, true);
                    } else {
                        var10 = var5 + File.separator + var8.getName();
                        File var11 = buildFile(var10, false);
                        var2 = new BufferedOutputStream(new FileOutputStream(var11));
                        var3 = var6.getInputStream(var8);
                        byte[] var12 = new byte[4096];
                        boolean var13 = false;

                        while ((var22 = var3.read(var12, 0, 4096)) >= 0) {
                            var2.write(var12, 0, var22);
                        }

                        var2.flush();
                        var2.close();
                    }
                }

                int var19 = var9.size();
                if (var19 < 2) {
                    if (var19 == 1) {
                        var4 = (new File((String) var9.get(0))).getParent();
                    }
                } else {
                    String var20 = (String) var9.get(0);

                    for (var22 = 1; var22 < var19; ++var22) {
                        var20 = getCommonStr(var20, (String) var9.get(var22));
                    }

                    if (!TextUtils.isEmpty(var20)) {
                        var4 = var20;
                    }
                }

                if (!TextUtils.isEmpty(var4)) {
                    File var21 = new File(var4);
                    if (null != var21 && !var21.isDirectory()) {
                        var4 = var21.getParent();
                    }
                }

                var9.clear();
            }
        } catch (IOException var17) {
            throw var17;
        } finally {
            if (null != var3) {
                var3.close();
            }

            if (null != var2) {
                var2.close();
            }

        }

        return !TextUtils.isEmpty(var4) ? var4 : var5;
    }

    public static String getCommonStr(String var0, String var1) {
        String var2 = var0.length() >= var1.length() ? var0 : var1;
        String var3 = var0.length() >= var1.length() ? var1 : var0;
        int var4 = 0;
        String var5 = "";
        int var6 = var3.length();

        for (int var7 = 0; var7 < var6; ++var7) {
            for (int var8 = var7 + 1; var8 <= var6; ++var8) {
                if (var2.contains(var3.substring(var7, var8)) && var8 - var7 > var4) {
                    var4 = var8 - var7;
                    var5 = var3.substring(var7, var8);
                }
            }
        }

        return var5;
    }

    public static void deleteAll(File var0) {
        if (null != var0 && var0.exists()) {
            try {
                String[] var1 = null;
                if (!var0.isFile() && ((var1 = var0.list()) == null || var1.length != 0)) {
                    File[] var2 = var0.listFiles();
                    if (null != var2 && var0.length() > 0L) {
                        File[] var3 = var2;
                        int var4 = var2.length;

                        for (int var5 = 0; var5 < var4; ++var5) {
                            File var6 = var3[var5];
                            deleteAll(var6);
                        }
                    }

                    var0.delete();
                } else {
                    var0.delete();
                }
            } catch (Exception var7) {
                var7.printStackTrace();
            }
        }

    }

    public static void deleteAll(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            deleteAll(new File(var0));
        }

    }

    public static boolean writeText2File(String var0, String var1) {
        try {
            if (TextUtils.isEmpty(var1)) {
                return false;
            }

            FileOutputStream var2 = new FileOutputStream(new File(var1));
            var2.write(var0.getBytes("UTF-8"));
            var2.close();
            return true;
        } catch (FileNotFoundException var3) {
            var3.printStackTrace();
        } catch (IOException var4) {
            var4.printStackTrace();
        }

        return false;
    }

    public static File getExternalFilesDirEx(Context var0, String var1) {
        if ("mounted".equals(Environment.getExternalStorageState())) {
            File var2 = var0.getExternalFilesDir(var1);
            if (var2 != null && var2.isDirectory()) {
                return var2;
            }
        }

        return new File(Environment.getExternalStorageDirectory(), var1);
    }

    /**
     * @deprecated
     */
    @Deprecated
    public static void copyFile(File var0, File var1, FileUtils.IExport var2) {
        boolean var3 = null != var2;

        try {
            FileInputStream var4 = new FileInputStream(var0);
            FileOutputStream var5 = new FileOutputStream(var1);
            byte[] var6 = new byte[4096];
            boolean var7 = false;
            if (var3) {
                var2.onProgress(0);
            }

            long var8 = (long) var4.available();
            long var10 = 0L;
            int var12 = 0;
            boolean var13 = false;

            int var15;
            while ((var15 = var4.read(var6)) != -1) {
                var5.write(var6, 0, var15);
                if (var3) {
                    var10 += (long) var15;
                    int var16 = (int) (((float) var10 + 0.0F) / (float) var8 * 100.0F);
                    if (var16 > var12 && var16 < 100) {
                        var12 = var16;
                        var2.onProgress(var16);
                    }
                }
            }

            if (var3) {
                var2.onProgress(100);
            }

            var4.close();
            var5.close();
        } catch (IOException var14) {
            var14.printStackTrace();
            if (var3) {
                var2.onError();
            }
        }

    }

    public static void syncCopyFile(File var0, File var1, FileUtils.IExport2 var2) {
        if (null != var0 && null != var1 && var0.exists()) {
            boolean var3 = null != var2;

            try {
                FileInputStream var4 = new FileInputStream(var0);
                FileOutputStream var5 = new FileOutputStream(var1);
                byte[] var6 = new byte[4096];
                boolean var7 = false;
                if (var3) {
                    var2.onProgress(0, 1000);
                }

                long var8 = (long) var4.available();
                long var10 = 0L;
                byte var12 = 0;
                boolean var13 = false;
                boolean var14 = false;

                int var16;
                while ((var16 = var4.read(var6)) != -1) {
                    var5.write(var6, 0, var16);
                    if (var3) {
                        var10 += (long) var16;
                        int var17 = (int) (((float) var10 + 0.0F) / (float) var8 * 1000.0F);
                        if ((double) var17 > (double) var12 + Math.random() * 3.0D && var17 < 1000 && var2.onProgress(var17, 1000)) {
                            var14 = true;
                            break;
                        }
                    }
                }

                if (var14) {
                    deleteAll(var1);
                } else if (var3) {
                    var2.onProgress(1000, 1000);
                }

                var4.close();
                var5.close();
            } catch (IOException var15) {
                var15.printStackTrace();
                if (var3) {
                    var2.onError();
                }
            }
        }

    }

    public static void AsyncCopyFile(final File var0, final File var1, final FileUtils.IExport2 var2) {
        if (null != var0 && null != var1 && var0.exists()) {
            ThreadPoolUtils.executeEx(new ThreadPoolRunnable() {
                boolean This = null != var2;
                int thing = 0;
                boolean of = false;
                boolean darkness = false;

                public void onprogressUpdate(int var1x) {
                    if (this.This && var2.onProgress(var1x, 1000)) {
                        this.of = true;
                    }

                }

                public void onBackground() {
                    try {
                        FileInputStream var1x = new FileInputStream(var0);
                        FileOutputStream var2x = new FileOutputStream(var1);
                        byte[] var3 = new byte[4096];
                        boolean var4 = false;
                        long var5 = (long) var1x.available();
                        long var7 = 0L;
                        int var9 = 0;

                        int var11;
                        while ((var11 = var1x.read(var3)) != -1) {
                            var2x.write(var3, 0, var11);
                            if (this.This) {
                                var7 += (long) var11;
                                this.thing = (int) (((float) var7 + 0.0F) / (float) var5 * 1000.0F);
                                if ((double) this.thing > (double) var9 + Math.random() * 3.0D && this.thing < 1000) {
                                    var9 = this.thing;
                                    this.publishProgress(this.thing);
                                    if (this.of) {
                                        break;
                                    }
                                }
                            }
                        }

                        var1x.close();
                        var2x.close();
                    } catch (IOException var10) {
                        var10.printStackTrace();
                        this.darkness = true;
                    }

                }

                public void onStart() {
                    if (this.This) {
                        var2.onProgress(0, 1000);
                    }

                }

                public void onEnd() {
                    if (this.darkness) {
                        if (this.This) {
                            var2.onError();
                        }
                    } else if (this.of) {
                        FileUtils.deleteAll(var1);
                    } else if (this.This) {
                        var2.onProgress(1000, 1000);
                    }

                }
            });
        }

    }

    public interface IExport2 {
        boolean onProgress(int var1, int var2);

        void onError();
    }

    /**
     * @deprecated
     */
    @Deprecated
    public interface IExport {
        void onProgress(int var1);

        void onError();
    }
}
