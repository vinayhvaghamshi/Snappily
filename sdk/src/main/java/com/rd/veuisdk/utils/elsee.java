package com.rd.veuisdk.utils;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
//import android.util.//LogUtil

import com.rd.net.JSONObjectEx;
import com.rd.vecore.RdVECore;
import com.rd.vecore.VirtualVideoView;
import com.rd.vecore.customFilter.TextureResource;
import com.rd.vecore.customFilter.UniformValue;
import com.rd.vecore.customFilter.TextureResource.TextureWarpMode;
import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.models.VisualCustomFilter;
import com.rd.veuisdk.ifff.forr;
import com.rd.veuisdk.model.iff;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class elsee {
    private final String This = "EffectManager";
    private static volatile elsee thing;
    private HashMap<String, Integer> of = new HashMap();
    private List<iff> darkness = new ArrayList();

    private elsee() {
    }

    public static elsee This() {
        if (null == thing) {
            Class var0 = elsee.class;
            synchronized (elsee.class) {
                if (null == thing) {
                    thing = new elsee();
                }
            }
        }

        return thing;
    }

    public void This(String var1, int var2) {
        this.of.put(var1, var2);
    }

    public int This(String var1) {
        Integer var2 = (Integer) this.of.get(var1);
        return null == var2 ? 0 : var2;
    }

    public String This(int var1) {
        String var2 = null;
        Set var3 = this.of.entrySet();
        if (null != var3) {
            Iterator var4 = var3.iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry) var4.next();
                if ((Integer) var5.getValue() == var1) {
                    var2 = (String) var5.getKey();
                    break;
                }
            }
        }

        return var2;
    }

    public int thing(String var1) {
        int var2 = 0;
        Set var3 = this.of.entrySet();
        if (null != var3) {
            Iterator var4 = var3.iterator();

            while (var4.hasNext()) {
                Entry var5 = (Entry) var4.next();
                if (((String) var5.getKey()).equals(var1)) {
                    Integer var6 = (Integer) var5.getValue();
                    if (null != var6) {
                        var2 = var6;
                    }
                    break;
                }
            }
        }

        return var2;
    }

    public int thing(int var1) {
        int var2 = -65536;
        int var3 = this.darkness.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            iff var5 = (iff) this.darkness.get(var4);
            if (var5.This() == var1) {
                var2 = var5.thing();
                break;
            }
        }

        return var2;
    }

    public synchronized void This(List<iff> var1) {
        this.darkness = var1;
    }

    private void thing() {
        this.of.clear();
        this.darkness.clear();
    }

    public void This(Context var1) {
        this.thing();
        forr.This().This(var1);
        List var2 = forr.This().thing();
        if (null != var2 && var2.size() > 0) {
            int var3 = var2.size();

            for (int var4 = 0; var4 < var3; ++var4) {
                iff var5 = (iff) var2.get(var4);
                this.This(var1, var5, (VirtualVideoView) null);
                this.This(var5.I(), var5.This());
            }

            this.This(var2);
        }

    }

    public static void This(MediaObject var0, ArrayList<EffectInfo> var1) {
        if (null != var1 && var1.size() > 0) {
            for (int var2 = 0; var2 < var1.size(); ++var2) {
                EffectInfo var3 = (EffectInfo) var1.get(var2);
                if (var3.getFilterId() == -1) {
                    var1.remove(var3);
                }
            }

            if (var1.size() > 0) {
                var0.setEffectInfos(var1);
            }
        }

    }

    private int This(JSONArray var1) {
        if (null != var1 && var1.length() == 4) {
            try {
                return Color.argb((int) (var1.getDouble(3) * 255.0D), (int) var1.getDouble(0), (int) var1.getDouble(1), (int) var1.getDouble(2));
            } catch (JSONException var3) {
                var3.printStackTrace();
            }
        }

        return 0;
    }

    private float[] thing(JSONArray var1) throws JSONException {
        float[] var2 = null;
        if (null != var1) {
            int var3 = var1.length();
            var2 = new float[var3];

            for (int var4 = 0; var4 < var3; ++var4) {
                var2[var4] = (float) var1.getDouble(var4);
            }
        }

        return var2;
    }

    public void This(Context var1, iff var2, VirtualVideoView var3) {
        String var4 = var2.From();
        if (voidd.isExist(var4)) {
            String var5 = voidd.readTxtFile((new File(var4, "config.json")).getAbsolutePath());

            try {
                JSONObjectEx var6 = new JSONObjectEx(var5);
                JSONArray var7 = var6.optJSONArray("color");
                if (null != var7 && var7.length() == 4) {
                    var2.thing(this.This(var7));
                }

                String var8 = var6.optString("builtIn", "");
                if (var8.equals("illusion")) {
                    var2.This(65557);
                } else {
                    VisualCustomFilter var9 = new VisualCustomFilter();
                    String var10 = var6.optString("fragShader");
                    if (!TextUtils.isEmpty(var10)) {
                        var10 = voidd.readTxtFile((new File(var4, var10)).getAbsolutePath());
                    }

                    if (!TextUtils.isEmpty(var10)) {
                        var9.setFragmentShader(var10);
                    }

                    var9.setTextureNames(new String[]{"inputImageTexture"});
                    var7 = var6.optJSONArray("uniformParams");
                    String var14;
                    if (null != var7 && var7.length() > 0) {
                        int var11 = var7.length();

                        for (int var12 = 0; var12 < var11; ++var12) {
                            JSONObject var13 = var7.getJSONObject(var12);
                            var14 = var13.optString("paramName");
                            String var15 = var13.optString("type");
                            boolean var16 = var13.optInt("repeat", 0) == 1;
                            JSONArray var17 = var13.getJSONArray("frameArray");
                            if (null != var17 && var17.length() > 0) {
                                int var18 = var17.length();
                                UniformValue[] var19 = new UniformValue[var18 - 1];
                                int var20 = 0;

                                for (int var21 = 1; var21 < var18; ++var21) {
                                    JSONObject var22 = var17.getJSONObject(var21);
                                    JSONArray var23 = var22.getJSONArray("value");
                                    int var24 = switchh.This((float) var22.getDouble("time"));
                                    if ("floatArray".equals(var15)) {
                                        if (null != var23) {
                                            float[] var25 = this.thing(var23);
                                            if (null != var25) {
                                                var19[var21 - 1] = new UniformValue(var20, var24, var25);
                                            }
                                        }

                                        var20 = var24;
                                    } else if ("Matrix4x4".equals(var15)) {
                                    }
                                }

                                var9.setUniform(var14, var19, var16);
                            }
                        }
                    }

                    var7 = var6.optJSONArray("textureParams");
                    if (null != var7 && var7.length() > 0) {
                        JSONObject var27 = var7.getJSONObject(0);
                        String var28 = var27.optString("paramName", "");
                        String var29 = var27.optString("warpMode", "");
                        var14 = (new File(var4, var27.optString("source", ""))).getAbsolutePath();
                        if (voidd.isExist(var14)) {
                            TextureWarpMode var30 = TextureWarpMode.Repeat;
                            if ("ClampToEdge".toLowerCase().equals(var29.toLowerCase())) {
                                var30 = TextureWarpMode.ClampToEdge;
                            } else if ("MirroredRepeat".toLowerCase().equals(var29.toLowerCase())) {
                                var30 = TextureWarpMode.MirroredRepeat;
                            }

                            TextureResource[] var31 = new TextureResource[]{new TextureResource("inputImageTexture"), new TextureResource(var28, 2, var14, var30)};
                            var9.setTextureResources(var31);
                        }
                    }

                    if (null != var3) {
                        var2.This(var3.registerCustomFilter(var9));
                    } else {
                        var2.This(RdVECore.registerCustomFilter(var1, var9));
                    }

                    //LogUtild("EffectManager", "path:" + var4 + ",id: " + var2.This());
                }
            } catch (JSONException var26) {
                var26.printStackTrace();
            }
        }

    }
}
