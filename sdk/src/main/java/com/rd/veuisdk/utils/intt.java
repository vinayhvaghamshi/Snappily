package com.rd.veuisdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.text.TextUtils;
import android.util.DisplayMetrics;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.VirtualVideo.Size;

import java.io.File;
import java.io.FilenameFilter;

import org.json.JSONException;
import org.json.JSONObject;

public class intt {
    public static float This = 1.1F;
    private static SharedPreferences thing;
    private static boolean of = false;

    public static void This(Context var0) {
        thing = var0.getSharedPreferences("xpk_data", 0);
    }

    public static boolean This() {
        return of;
    }

    public static boolean This(String var0) {
        String var1 = thing.getString("ttf_icon_version", (String) null);
        return TextUtils.isEmpty(var1) ? false : This(var1, var0);
    }

    private static boolean This(String var0, String var1) {
        String[] var2 = darkness(var0);
        boolean var3 = false;
        if (null != var2) {
            var3 = var2[0].equals(var1);
            if (var3) {
                File var4 = new File(var2[1]);
                var3 = var4.isDirectory() && var4.exists();
                if (var3) {
                    String[] var5 = var4.list(new FilenameFilter() {
                        public boolean accept(File var1, String var2) {
                            return var2.endsWith(".png");
                        }
                    });
                    var3 = null != var5 && var2[2].equals(Integer.toString(var5.length));
                }
            }
        }
        return var3;
    }

    private static String darkness(String var0, String var1, int var2) {
        JSONObject var3 = new JSONObject();
        try {
            var3.put("timeunix", var0);
            var3.put("DirPath", var1);
            var3.put("count", var2);
            return var3.toString();
        } catch (JSONException var5) {
            var5.printStackTrace();
            return null;
        }
    }

    private static String[] darkness(String var0) {
        try {
            JSONObject var1 = new JSONObject(var0);
            String[] var2 = new String[]{var1.optString("timeunix", "0"), var1.optString("DirPath", ""), var1.optString("count", "")};
            return var2;
        } catch (JSONException var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public static void This(String var0, String var1, int var2) {
        Editor var3 = thing.edit();
        var3.putString("ttf_icon_version", darkness(var0, var1, var2));
        var3.commit();
    }

    public static boolean thing(String var0) {
        String var1 = thing.getString("sub_icon_version", (String) null);
        return TextUtils.isEmpty(var1) ? false : This(var1, var0);
    }

    public static void thing(String var0, String var1, int var2) {
        Editor var3 = thing.edit();
        var3.putString("sub_icon_version", darkness(var0, var1, var2));
        var3.commit();
    }

    public static boolean of(String var0) {
        String var1 = thing.getString("special_icon_version", (String) null);
        return TextUtils.isEmpty(var1) ? false : This(var1, var0);
    }

    public static void of(String var0, String var1, int var2) {
        Editor var3 = thing.edit();
        var3.putString("special_icon_version", darkness(var0, var1, var2));
        var3.commit();
    }

    public static void This(boolean var0) {
        Editor var1 = thing.edit();
        var1.putBoolean("camera_enable_beauty", var0);
        var1.commit();
    }

    public static boolean thing() {
        return thing.getBoolean("camera_enable_beauty", true);
    }

    public static void thing(Context var0) {
        DisplayMetrics var1 = null;
        if (!switchh.This(var0) || null != (var1 = CoreUtils.getMetrics()) && (float) var1.widthPixels / (float) var1.heightPixels < 0.5625F) {
            This = 1.0F;
        }
    }

    public static boolean of() {
        if (thing != null) {
            return thing.getBoolean("isfirstshow_audio", true);
        } else {
            return true;
        }
    }

    public static void darkness() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_audio", false);
        var0.commit();
    }

    public static boolean I() {
        return thing.getBoolean("isfirstshow_insert_sub", true);
    }

    public static void acknowledge() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_insert_sub", false);
        var0.commit();
    }

    public static boolean mine() {
        return thing.getBoolean("isfirstshow_insert_sp", true);
    }

    public static void From() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_insert_sp", false);
        var0.commit();
    }

    public static boolean The() {
        return thing.getBoolean("isfirstshow_drag_sp", true);
    }

    public static void Tempest() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_drag_sp", false);
        var0.commit();
    }

    public static boolean V() {
        return thing.getBoolean("isfirstshow_drag_sub", true);
    }

    public static void i() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_drag_sub", false);
        var0.commit();
    }

    public static boolean Though() {
        return thing.getBoolean("isfirstshow_dialog_split", true);
    }

    public static void thisss() {
        Editor var0 = thing.edit();
        var0.putBoolean("isfirstshow_dialog_split", false);
        var0.commit();
    }

    public static boolean be() {
        return thing.getBoolean("TrainingCaptureVideo", true);
    }

    public static void thing(boolean var0) {
        Editor var1 = thing.edit();
        var1.putBoolean("TrainingCaptureVideo", var0);
        var1.commit();
    }

    public static SharedPreferences madness() {
        return thing;
    }

    public static void This(int var0, int var1) {
        Editor var2 = thing.edit();
        var2.putInt("recorder_bitrate", var0);
        var2.putInt("RECORDER_SIZE", var1);
        var2.commit();
    }

    public static int yet() {
        return Math.max(400, thing.getInt("recorder_bitrate", 1800));
    }

    public static int there() {
        return thing.getInt("RECORDER_SIZE", 2);
    }

    public static Size of(boolean var0) {
        int var1 = there();
        Size var2 = new Size(0, 0);
        if (var1 == 0) {
            if (var0) {
                var2.set(368, 368);
            } else {
                var2.set(368, 640);
            }
        } else if (var1 == 1) {
            if (var0) {
                var2.set(480, 480);
            } else {
                var2.set(480, 854);
            }
        } else if (var1 == 3) {
            if (var0) {
                var2.set(1088, 1088);
            } else {
                var2.set(1080, 1920);
            }
        } else if (var0) {
            var2.set(720, 720);
        } else {
            var2.set(720, 1280);
        }

        return var2;
    }
}
