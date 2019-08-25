package com.rd.veuisdk.newww;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;

import com.rd.downfile.utils.DownLoadUtils;
import com.rd.downfile.utils.IDownFileListener;
import com.rd.http.MD5;
import com.rd.http.NameValuePair;
import com.rd.net.RdHttpClient;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.doublee;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.intt;
import com.rd.veuisdk.utils.superr;
import com.rd.veuisdk.utils.voidd;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class forr {
    private static HashMap<String, Typeface> This = new HashMap();

    public static Typeface This(String var0) {
        if (!This.containsKey(var0)) {
            if (!TextUtils.isEmpty(var0) && (new File(var0)).exists()) {
                This.put(var0, Typeface.createFromFile(var0));
                return (Typeface) This.get(var0);
            } else {
                return null;
            }
        } else {
            return (Typeface) This.get(var0);
        }
    }

    public static void This() {
        This.clear();
    }

    private static doublee This(ArrayList<doublee> var0, doublee var1) {
        int var2 = var0.size();
        doublee var3 = null;

        for (int var4 = 0; var4 < var2; ++var4) {
            doublee var5 = (doublee) var0.get(var4);
            if (var5.thing.equals(var1.thing)) {
                var3 = var5;
                break;
            }
        }

        return var3;
    }

    public static ArrayList<doublee> thing(String var0) {
        String var1 = superr.This(var0, "font_family");
        if (TextUtils.isEmpty(var1)) {
            return null;
        } else {
            JSONObject var2 = null;

            try {
                var2 = new JSONObject(var1);
            } catch (JSONException var12) {
                var12.printStackTrace();
            }

            if (null != var2) {
                try {
                    if (var2.optInt("code", -1) != 0) {
                        return null;
                    }

                    if (gotoo.This().thing() == null) {
                        return null;
                    }

                    ArrayList var3 = gotoo.This().This(true);
                    JSONArray var4 = var2.getJSONArray("data");
                    int var5 = var4.length();
                    ArrayList var6 = new ArrayList();

                    for (int var9 = 0; var9 < var5; ++var9) {
                        doublee var7 = new doublee();
                        JSONObject var8 = var4.getJSONObject(var9);
                        var7.This = var8.getString("name");
                        var7.thing = var8.getString("file");
                        var7.darkness = var8.getString("cover");
                        var7.I = var7.This.hashCode();
                        var7.mine = var9;
                        var7.acknowledge = var8.getLong("updatetime");
                        doublee var10 = This(var3, var7);
                        var7.of = null;
                        var7.From = true;
                        if (null != var10) {
                            if (gotoo.This().This(var7, var10)) {
                                var7.of = null;
                            } else if (voidd.isExist(var10.of)) {
                                var7.of = var10.of;
                            }
                        } else {
                            String var11 = importt.I(MD5.getMD5(var7.thing));
                            if (voidd.isExist(var11)) {
                                var7.of = var11;
                            }
                        }

                        var6.add(var7);
                    }

                    return var6;
                } catch (JSONException var13) {
                    var13.printStackTrace();
                }
            }

            return null;
        }
    }

    /**
     * @deprecated
     */
    @Deprecated
    public static ArrayList<doublee> This(Context var0) {
        String var1 = thing();
        if (TextUtils.isEmpty(var1)) {
            return null;
        } else {
            JSONObject var2 = null;

            try {
                var2 = new JSONObject(var1);
            } catch (JSONException var14) {
                var14.printStackTrace();
            }

            if (null != var2) {
                try {
                    if (var2.getInt("code") != 200) {
                        return null;
                    }

                    if (gotoo.This().thing() == null) {
                        return null;
                    }

                    ArrayList var3 = gotoo.This().This(false);
                    JSONArray var4 = var2.getJSONArray("data");
                    JSONObject var5 = var2.getJSONObject("icon");
                    final String var6 = var5.getString("timeunix");
                    if (!intt.This(var6)) {
                        String var7 = importt.of() + "/" + var5.optString("name") + ".zipp";
                        DownLoadUtils var8 = new DownLoadUtils(var0, (long) var5.optString("name").hashCode(), var5.optString("caption"), var7);
                        var8.DownFile(new IDownFileListener() {
                            public void onProgress(long var1, int var3) {
                            }

                            public void Canceled(long var1) {
                            }

                            public void Finished(long var1, String var3) {
                                File var4 = new File(var3);
                                if (var4.exists()) {
                                    try {
                                        voidd.deleteAll(new File(importt.of(), "icon"));
                                        String var5 = voidd.unzip(var4.getAbsolutePath(), importt.of());
                                        if (!TextUtils.isEmpty(var5)) {
                                            String[] var6x = (new File(var5)).list(new FilenameFilter() {
                                                public boolean accept(File var1, String var2) {
                                                    return var2.endsWith(".png");
                                                }
                                            });
                                            intt.This(var6, var5, null != var6x ? var6x.length : 0);
                                            var4.delete();
                                        }
                                    } catch (IOException var7) {
                                        var7.printStackTrace();
                                    }
                                }

                            }
                        });
                    }

                    int var16 = var4.length();
                    ArrayList var17 = new ArrayList();

                    for (int var11 = 0; var11 < var16; ++var11) {
                        doublee var9 = new doublee();
                        JSONObject var10 = var4.getJSONObject(var11);
                        var9.This = var10.getString("name");
                        var9.thing = var10.getString("caption");
                        var9.I = var9.This.hashCode();
                        var9.mine = var11;
                        var9.acknowledge = var10.getLong("timeunix");
                        doublee var12 = This(var3, var9);
                        var9.of = null;
                        if (null != var12) {
                            if (gotoo.This().This(var9, var12)) {
                                var9.of = null;
                            } else if (voidd.isExist(var12.of)) {
                                var9.of = var12.of;
                            }
                        } else {
                            String var13 = importt.I(MD5.getMD5(var9.thing));
                            if (voidd.isExist(var13)) {
                                var9.of = var13;
                            }
                        }

                        var17.add(var9);
                    }

                    return var17;
                } catch (JSONException var15) {
                    var15.printStackTrace();
                }
            }

            return null;
        }
    }

    private static String thing() {
        String returnValue = RdHttpClient.post(AppConfig.getFont_Font_Url, new NameValuePair[]{new NameValuePair("os", Integer.toString(2))});
        AppConfig.setGetFont_Font_Url(AppConfig.getFont_Font_Url + "", returnValue + "");

        return returnValue;
    }
}
