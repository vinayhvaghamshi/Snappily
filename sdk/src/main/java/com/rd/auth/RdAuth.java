package com.rd.auth;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;

import com.rd.net.SHA1;

import org.json.JSONException;
import org.json.JSONObject;

public final class RdAuth {
    private static boolean This = false;
    private static String thing;
    private static String of;
    private static String darkness;
    @SuppressLint({"StaticFieldLeak"})
    private static Context I;
    private static boolean acknowledge = true;
    private static String mine = null;
    public static final int AUTH_OK = 0;
    public static final int AUTH_NONACTIVATED = -1;
    public static final int AUTH_EXPIRED = 1;
    public static final String AUTH_NONACTIVATED_STR = "This feature is not yet available!";
    public static final String AUTH_EXPIRED_STR = "This feature has expired, please contact us!";

    public RdAuth() {
    }

    public static void init(Context var0, String var1, String var2) {
        init(var0, var1, var2, (String) null);
    }

    public static void init(Context var0, String var1, String var2, String var3) {
        if (null == var0) {
            Log.e("RdAuth", "context invalid.");
            This = false;
        } else {
            I = var0.getApplicationContext();
            if (!TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
                This = true;
                thing = var1;
                of = var2;
                darkness = var3;
                String var4 = thing();
                if (TextUtils.isEmpty(var4)) {
                    var4 = var2;
                    of = var2;
                }

                if (var2.length() > 32) {
                    var2 = var2.substring(0, 32);
                }

                checkAppkey(I, var1, var2, This(var1, var2), var4, var3);
            } else {
//                Log.e("RdAuth", "AppKey or AppSecret invalid.");
                checkAppkey((Context) null, (String) null, (String) null, (String) null, (String) null, (String) null);
                This = false;
            }
        }
    }

    private static void This() {
        init(I, thing, of, darkness);
    }

    private static String This(String var0, String var1) {
        String var2 = Long.toString(System.currentTimeMillis() / 1000L);
        String var3 = "1234566";
        String var4 = var1 + var3 + var2;
        String var5 = SHA1.toSHA1(var4);
        return "Appkey:" + var0 + "_Nonce:" + var3 + "_Timestamp:" + var2 + "_Signature:" + var5;
    }

    private static void saveData(String var0) {
        of = var0;
        SharedPreferences var1 = I.getSharedPreferences("data", 0);
        Editor var2 = var1.edit();
        var2.putString("appSecret", var0);
        var2.apply();
        var2 = null;
        var1 = null;
    }

    private static String thing() {
        SharedPreferences var0 = I.getSharedPreferences("data", 0);
        String var1 = var0.getString("appSecret", "");
        var0 = null;
        return var1;
    }

    private static String of() {
        SharedPreferences var0 = I.getSharedPreferences("data", 0);
        String var1 = var0.getString("lastLiveId", "");
        var0 = null;
        return var1;
    }

    private static void thing(String var0) {
        if (null != I) {
            SharedPreferences var1 = I.getSharedPreferences("data", 0);
            Editor var2 = var1.edit();
            var2.putString("lastLiveId", var0);
            var2.apply();
            var2 = null;
            var1 = null;
        }

    }

    private static native void checkAppkey(Context var0, String var1, String var2, String var3, String var4, String var5);

    private static native int enableItem(int var0);

    private static native void checkExport(Context var0, String var1);

    public static void checkExport() {
        acknowledge = true;
        mine = null;
        if (null != I && !TextUtils.isEmpty(thing) && !TextUtils.isEmpty(of) && !thing.contains("-")) {
            String var0;
            if (of.length() > 32) {
                var0 = of.substring(0, 32);
            } else {
                var0 = of;
            }

            checkExport(I, This(thing, var0));
        }

    }

    private static void getExportJson(String var0) {
        acknowledge = true;
        if (!TextUtils.isEmpty(var0)) {
            try {
                JSONObject var1 = new JSONObject(var0);
                if (null != var1) {
                    int var2 = var1.optInt("code", 200);
                    if (var2 == 2002) {
                        acknowledge = false;
                        mine = var1.optString("message", "==2002");
                    } else if (var2 != 200) {
                        Log.i("checkExport", "msg:" + var1.optString("message", "未知错误"));
                    }
                }
            } catch (JSONException var3) {
                var3.printStackTrace();
            }
        }

    }

    public static boolean exportEnable() {
        return acknowledge;
    }

    public static String exportFailedMsg() {
        return mine;
    }

    public static native boolean inited();

    private static int This(int var0) {
        if (This) {
            int var1 = enableItem(var0);
            return var1;
        } else {
            Log.e("RdAuth", "尚未授权init failed _context or appkey is null");
            return 1;
        }
    }

    public static int enableLiveBase() {
        int var0 = This(0);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableLiveYun() {
        int var0 = This(1);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableYunYun() {
        int var0 = This(2);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableEditorBase() {
        int var0 = This(3);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableEditorAdv() {
        int var0 = This(4);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableEditorLite() {
        int var0 = This(7);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableScreenBase() {
        int var0 = This(5);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static int enableScreenAdv() {
        int var0 = This(6);
        if (var0 != 0) {
            This();
        }

        return var0;
    }

    public static void getUidRtmp(final String var0) {
        String var1 = of();
        if (!TextUtils.isEmpty(var1)) {
            LiveUtils.setLiveEnd(var1);
            (new Handler()).postDelayed(new Runnable() {
                public void run() {
                    RdAuth.getLiveRtmp(var0);
                }
            }, 500L);
        } else {
            getLiveRtmp(var0);
        }

    }

    private static native void getLiveRtmp(String var0);

    private static void getJniRtmp(String var0) {
        if (!TextUtils.isEmpty(var0)) {
            try {
                JSONObject var1 = new JSONObject(var0);
                int var2 = var1.getInt("code");
                if (var2 == 200) {
                    JSONObject var3 = var1.getJSONObject("data");
                    thing(var3.optString("liveid", ""));
                } else {
                    String var5 = of();
                    if (!TextUtils.isEmpty(var5)) {
                        LiveUtils.setLiveEnd(var5);
                        thing("");
                    }
                }
            } catch (JSONException var4) {
                var4.printStackTrace();
            }
        }

    }

    public static void clear() {
        thing("");
    }
}
