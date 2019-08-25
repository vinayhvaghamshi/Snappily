package com.rd.http;

import android.text.TextUtils;

import com.rd.veuisdk.newww.AppConfig;

import java.util.ArrayList;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Request.Builder;

public class RdRequstHttp {
    public RdRequstHttp() {
    }

    public static String doMake(Call var0, OkHttpClient var1, ArrayList<NameValuePair> var2, RdUriRequest var3, Callback var4) throws Exception {
        try {
            Builder var5 = new Builder();


            if (var2 != null) {
                int var6 = var2.size();

                for (int var7 = 0; var7 < var6; ++var7) {
                    NameValuePair var8 = (NameValuePair) var2.get(var7);
                    var5.addHeader(var8.getKey(), var8.getValue());
                }
            }

            var5.addHeader("Connection", "Keep-Alive");
            var5.addHeader("Charset", "UTF-8");
            if (var3 != null) {
                var5.url(var3.getUrl());
                ArrayList var12 = var3.getParams();
                okhttp3.FormBody.Builder var14 = new okhttp3.FormBody.Builder();
                if (var12 != null) {
                    int var16 = var12.size();
                    if (var16 > 0) {
                        for (int var9 = 0; var9 < var16; ++var9) {
                            NameValuePair var10 = (NameValuePair) var12.get(var9);
                            var14.add(var10.getKey(), var10.getValue());
                        }
                    }

                    var5.post(var14.build());
                }

                String var17 = var3.getParamStr();
                if (!TextUtils.isEmpty(var17)) {
                    if (var17.contains("{") && var17.contains("}")) {
                        var5.post(RequestBody.create(iff.This, var17.trim()));
                    } else {
                        var5.post(RequestBody.create(iff.thing, var17.trim()));
                    }
                }
            }

            boolean var13 = var4 != null;
            var0 = var1.newCall(var5.build());
            if (var13) {
                var0.enqueue(var4);
                return "";
            } else {
                try {
                    Response var15 = var0.execute();
                    if (null != var15 && var15.isSuccessful()) {
                        ResponseBody var18 = var15.body();
                        return null != var18 ? var18.string() : "";
                    } else {
                        return "";
                    }
                } catch (Exception ex) {
                    return "";
                }
            }
        } catch (Exception var11) {
            throw var11;
        }
    }
}
