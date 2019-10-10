package com.rd.veuisdk.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.lib.utils.CoreUtils;
import com.rd.net.JSONObjectEx;
import com.rd.net.RdHttpClient;
import com.rd.vecore.RdVECore;
import com.rd.veuisdk.model.elsee;
import com.rd.veuisdk.model.iff;
import com.rd.veuisdk.model.importt;
import com.rd.veuisdk.newww.AppConfig;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class superr {
    private static String This = "";

    public static void This(String var0) {
        This = var0;
    }

    public static String This(String var0, String var1) {
        try {
            String post = RdHttpClient.post(var0, new NameValuePair[]{new NameValuePair("type", var1), new NameValuePair("appkey", This), new NameValuePair("os", "android"), new NameValuePair("ver", RdVECore.getVersionCode() + "")});

//            AppConfig.setEFFECT_URL("MyHIDDEN 2", post.toString() + "");
//            throw new RuntimeException("Crash!" + post);
            return post;
        } catch (Exception var3) {
            var3.printStackTrace();
            return "";
        }
    }

    public static List<elsee> This(Context var0, String var1, String var2) {
        String var3 = null;
        File var4 = new File(var0.getCacheDir(), MD5.getMD5(var1 + var2) + ".txt");
        if (CoreUtils.checkNetworkInfo(var0) != 0) {
            var3 = This(var1, var2);
            voidd.writeText2File(var3, var4.getAbsolutePath());
        } else {
            var3 = voidd.readTxtFile(var4.getAbsolutePath());
        }

        ArrayList var5 = null;
        if (!TextUtils.isEmpty(var3)) {
            try {
                JSONObjectEx var6 = new JSONObjectEx(var3);
                if (null != var6 && var6.optInt("code", -1) == 0) {
                    var5 = new ArrayList();
                    JSONArray var7 = var6.getJSONArray("data");
                    int var8 = var7.length();

                    for (int var10 = 0; var10 < var8; ++var10) {
                        JSONObject var9 = var7.getJSONObject(var10);
                        String var11 = var9.optString("name");
                        String var12 = var9.optString("file");
                        String var13 = var9.optString("cover");
                        long var14 = var9.optLong("updatetime");
                        if (var2.equals("specialeffects")) {
                            var5.add(new iff(var11, var12, var13, var14));
                        } else if (var2.equals("mv")) {
                            var5.add(new elsee(var12, var13, var11, var14));
                        } else if (var2.equals("filter")) {
                            var5.add(new importt(var12, var13, var11, "", var14));
                        }
                    }
                }
            } catch (JSONException var16) {
                var16.printStackTrace();
            }
        }

        return var5;
    }
}
