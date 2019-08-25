package com.rd.veuisdk.ae;

import android.graphics.RectF;
import android.text.TextUtils;

import com.rd.lib.utils.FileUtils;
import com.rd.vecore.Music;
import com.rd.vecore.VirtualVideo;
import com.rd.vecore.models.AECustomTextInfo;
import com.rd.vecore.models.BlendEffectObject;
import com.rd.vecore.models.BlendEffectObject.EffectObjectType;
import com.rd.vecore.utils.MiscUtils;
import com.rd.veuisdk.ae.model.AETemplateInfo;
import com.rd.veuisdk.ae.model.AETextLayerInfo;
import com.rd.veuisdk.ae.model.BackgroundMedia;
import com.rd.veuisdk.ae.model.DefaultMedia;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class doo {
    public static AETemplateInfo This(String var0) throws JSONException, IOException {
        if (TextUtils.isEmpty(var0)) {
            return null;
        } else {
            boolean var1 = false;
            String var2 = Integer.toString(var0.hashCode());
            File var3 = new File(MiscUtils.getAEPath(), var2);
            String var4 = null;
            if (var3.isDirectory()) {
                var1 = MiscUtils.enableMVDir(var2, var3.lastModified());
                if (var1) {
                    File[] var5 = var3.listFiles();
                    if (null != var5) {
                        var4 = var5[0].getAbsolutePath();
                        var1 = MiscUtils.enableMVDir(var2, var5[0].lastModified());
                    }
                }
            }

            if (var1) {
                if (!TextUtils.isEmpty(var4)) {
                    return thing(var4);
                }
            } else {
                FileUtils.deleteAll(var3);
                String var12 = FileUtils.unzip(var0, var3.getAbsolutePath());
                if (!TextUtils.isEmpty(var12)) {
                    File var6 = new File(var12);
                    if (var6.isDirectory() && (new File(var6, "config.json")).exists()) {
                        MiscUtils.setMVDirModifi(var2);
                        return thing(var6.getAbsolutePath());
                    }

                    File[] var7 = var3.listFiles();
                    File[] var8 = var7;
                    int var9 = var7.length;

                    for (int var10 = 0; var10 < var9; ++var10) {
                        File var11 = var8[var10];
                        if (var11.isDirectory()) {
                            MiscUtils.setMVDirModifi(var2);
                            return thing(var11.getAbsolutePath());
                        }
                    }
                }
            }

            return null;
        }
    }

    public static AETemplateInfo thing(String var0) throws JSONException {
        File var1 = new File(var0, "config.json");
        String var2 = FileUtils.readTxtFile(var1.getAbsolutePath());
        if (TextUtils.isEmpty(var2)) {
            return null;
        } else {
            JSONObject var3 = new JSONObject(var2);
            return This(var1, var3, var0, false);
        }
    }

    private static AETemplateInfo This(File var0, JSONObject var1, String var2, boolean var3) throws JSONException {
        int var4 = var1.optInt("ver", 0);
        AETemplateInfo var5 = new AETemplateInfo();
        var5.of(var0.getAbsolutePath());
        This(var5, var2, var1.optJSONArray("assets"));
        JSONObject var6 = var1.optJSONObject("textimg");
        int var10;
        if (null != var6) {
            JSONArray var7 = var6.optJSONArray("text");
            ArrayList var8 = new ArrayList();
            int var9 = var7.length();

            for (var10 = 0; var10 < var9; ++var10) {
                AETextLayerInfo var11 = new AETextLayerInfo(var7.getJSONObject(var10), var3);
                if (var0.getAbsolutePath().toLowerCase().contains("Boxed".toLowerCase())) {
                    if (!var11.This().equals("ReplaceableText1.png") && !var11.This().equals("ReplaceableText11.png")) {
                        if (!var11.This().equals("ReplaceableText2.png") && !var11.This().equals("ReplaceableText12.png")) {
                            var11.This("");
                        } else {
                            var11.This("因为有你而与众不同");
                        }
                    } else {
                        var11.This("世界那么大");
                    }
                }

                if (!TextUtils.isEmpty(var11.I())) {
                    var11.thing(var0.getParent() + "/" + var11.I());
                }

                var8.add(var11);
            }

            var5.darkness(var8);
        }

        JSONObject var16 = var1.optJSONObject("rdsetting");
        if (var16 != null) {
            var5.acknowledge(var16.optString("theme"));
            var5.mine(var16.optString("icon"));
            var5.This(var16.optInt("w"));
            var5.thing(var16.optInt("h"));
            JSONArray var18 = var16.optJSONArray(var4 >= 1 ? "aeNoneEdit" : "aene");
            if (var18 != null) {
                ArrayList<String> var20 = new ArrayList();

                for (var10 = 0; var10 < var18.length(); ++var10) {
                    var20.add((new File(var2, var18.optString(var10))).getAbsolutePath());
                }

                var5.of(var20);
            }

            This(var5, var2, var16.optJSONObject("music"), var4);
            thing(var5, var2, var16.optJSONArray(var4 >= 1 ? "background" : "bg"), var4);
            This(var5, var2, var16.optJSONArray("effects"), var4);
            return var5;
        } else {
            JSONObject var17 = var1.optJSONObject("settings");
            if (null != var17) {
                String var19 = var17.optString("maskVideo");
                if (!TextUtils.isEmpty(var19)) {
                    File var21 = new File(var2, var19);
                    String var22 = var17.optString("backgroundVideo");
                    String var12 = null;
                    if (!TextUtils.isEmpty(var22)) {
                        File var13 = new File(var2, var22);
                        var12 = var13.getAbsolutePath();
                        BackgroundMedia var14 = new BackgroundMedia(var12);
                        var14.thing((float) (var17.optDouble("duration") / 1000.0D));
                        var14.This(0.0F);
                        var14.thing("video");
                        ArrayList<BackgroundMedia> var15 = new ArrayList();
                        var15.add(var14);
                        var5.thing(var15);
                    }

                    BlendEffectObject var23 = new BlendEffectObject(var12, EffectObjectType.MASK);
                    var23.setMaskMediaPath(var21.getAbsolutePath());
                    var23.setStartTime(0.0F);
                    var23.setFilterType("video");
                    var23.setWidth((float) var17.optDouble("width"));
                    var23.setHeight((float) var17.optDouble("height"));
                    var23.setFPS(var17.optInt("fps"));
                    var23.setEndTime((float) (var17.optDouble("duration") / 1000.0D));
                    ArrayList<BlendEffectObject> var24 = new ArrayList();
                    var24.add(var23);
                    var5.This(var24);
                }

                return var5;
            } else {
                return var5;
            }
        }
    }

    public static AETemplateInfo of(String var0) throws JSONException {
        File var1 = new File(var0, "data.json");
        String var2 = FileUtils.readTxtFile(var1.getAbsolutePath());
        if (TextUtils.isEmpty(var2)) {
            return null;
        } else {
            JSONObject var3 = new JSONObject(var2);
            return This(var1, var3, var0, true);
        }
    }

    public static String This(String var0, List<AECustomTextInfo> var1) throws JSONException {
        File var2 = new File(var0);
        String var3 = "";

        try {
            FileInputStream var4 = new FileInputStream(var2);
            if (var4 != null) {
                InputStreamReader var5 = new InputStreamReader(var4);
                BufferedReader var6 = new BufferedReader(var5);
                StringBuffer var8 = new StringBuffer("");

                String var7;
                while ((var7 = var6.readLine()) != null) {
                    if (var7.contains("]")) {
                        var8.append(var7);
                        var8.append("\n");
                        String var9 = var7.substring(var7.indexOf("]") + 1);
                        String[] var10 = var7.substring(var7.indexOf("[") + 1, var7.indexOf("]")).split(",");
                        String[] var11 = var10[0].split(":");
                        String[] var12 = var10[1].split(":");
                        float var13 = Float.parseFloat(var11[0]) * 60.0F + Float.parseFloat(var11[1]);
                        float var14 = Float.parseFloat(var12[0]) * 60.0F + Float.parseFloat(var12[1]);
                        AECustomTextInfo var15 = new AECustomTextInfo(var9, var13, var14);
                        var1.add(var15);
                    }
                }

                var3 = var8.toString();
                var4.close();
            }
        } catch (FileNotFoundException var16) {
            var16.printStackTrace();
        } catch (IOException var17) {
            var17.printStackTrace();
        }

        return var3;
    }

    private static void This(AETemplateInfo var0, String var1, JSONObject var2, int var3) throws JSONException {
        if (null != var2) {
            String var4 = var2.optString(var3 >= 1 ? "fileName" : "src");
            if (!TextUtils.isEmpty(var4)) {
                Music var5 = VirtualVideo.createMusic((new File(var1, var4)).getAbsolutePath());
                int var6 = (int) (var2.optDouble("begintime") * 1000.0D);
                int var7 = var6 + (int) (var2.optDouble("duration") * 1000.0D);
                var5.setTimelineRange((float) var6, (float) var7);
                var0.This(var5);
            }
        }

    }

    private static void This(AETemplateInfo var0, String var1, JSONArray var2, int var3) throws JSONException {
        ArrayList<BlendEffectObject> var4 = new ArrayList();

        for (int var5 = 0; var2 != null && var5 < var2.length(); ++var5) {
            JSONObject var6 = var2.getJSONObject(var5);
            String var7 = var6.getString("filter");
            if (!TextUtils.isEmpty(var7)) {
                String var8 = var6.optString(var3 >= 1 ? "fileName" : "src");
                EffectObjectType var9 = null;
                if (var7.equalsIgnoreCase("mask")) {
                    var9 = EffectObjectType.MASK;
                } else if (var7.equalsIgnoreCase("screen")) {
                    var9 = EffectObjectType.SCREEN;
                }

                BlendEffectObject var10 = new BlendEffectObject((new File(var1, var8)).getAbsolutePath(), var9);
                var10.setStartTime((float) var6.optDouble("begintime"));
                var10.setEndTime(var10.getStartTime() + (float) var6.optDouble("duration"));
                var10.setRepeat(var6.optInt("repeat") == 1);
                var10.setFilterType("video");
                String var11 = var6.optString("srcmask");
                if (!TextUtils.isEmpty(var11)) {
                    File var12 = new File(var1, var11);
                    var10.setMaskMediaPath(var12.getAbsolutePath());
                }

                var4.add(var10);
            }
        }

        var0.This(var4);
    }

    private static void thing(AETemplateInfo var0, String var1, JSONArray var2, int var3) throws JSONException {
        ArrayList<BackgroundMedia> var4 = new ArrayList();

        for (int var5 = 0; var2 != null && var5 < var2.length(); ++var5) {
            JSONObject var6 = var2.getJSONObject(var5);
            String var7 = var6.optString(var3 >= 1 ? "fileName" : "src");
            BackgroundMedia var8 = new BackgroundMedia((new File(var1, var7)).getAbsolutePath());
            var8.This((float) var6.optDouble("begintime"));
            var8.thing((float) var6.optDouble("duration"));
            var8.thing(var6.optString("type"));
            var8.This(var6.optString("music"));
            JSONObject var9 = var6.optJSONObject("crop");
            if (var9 != null) {
                var8.This(new RectF((float) var9.optDouble("l"), (float) var9.optDouble("t"), (float) var9.optDouble("r"), (float) var9.optDouble("b")));
            }

            var4.add(var8);
        }

        var0.thing(var4);
    }

    private static void This(AETemplateInfo var0, String var1, JSONArray var2) throws JSONException {
        ArrayList<DefaultMedia> var3 = new ArrayList();

        for (int var4 = 0; var2 != null && var4 < var2.length(); ++var4) {
            JSONObject var5 = var2.getJSONObject(var4);
            DefaultMedia var6 = new DefaultMedia(var5.optString("id"), (new File(var1, var5.optString("u") + var5.optString("p"))).getAbsolutePath());
            var6.thing(var5.optInt("h"));
            var6.This(var5.optInt("w"));
            var3.add(var6);
        }

        var0.of(var3);
    }
}
