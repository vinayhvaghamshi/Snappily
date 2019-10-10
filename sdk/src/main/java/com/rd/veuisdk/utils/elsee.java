package com.rd.veuisdk.utils;

import org.json.JSONObject;

import android.os.AsyncTask;
import android.os.Handler;
import android.util.Log;

import com.rd.vecore.RdVECore;
import com.rd.vecore.customFilter.TextureResource;
import com.rd.vecore.customFilter.UniformValue;

import android.text.TextUtils;

import com.rd.vecore.models.VisualCustomFilter;
import com.rd.net.JSONObjectEx;

import java.io.File;

import org.json.JSONException;

import android.graphics.Color;

import org.json.JSONArray;

import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.MediaObject;
import com.rd.vecore.VirtualVideoView;
import com.rd.veuisdk.ifff.forr;

import android.content.Context;

import java.util.Iterator;
import java.util.Set;
import java.util.Map;
import java.util.ArrayList;

import com.rd.veuisdk.model.iff;

import java.util.List;
import java.util.HashMap;

public class elsee {
    private final String This = "EffectManager";
    private static volatile elsee thing;
    private HashMap<String, Integer> of;
    private List<iff> darkness;

    private elsee() {
        this.of = new HashMap<String, Integer>();
        this.darkness = new ArrayList<iff>();
    }

    public static elsee This() {
        if (null == elsee.thing) {
            synchronized (elsee.class) {
                if (null == elsee.thing) {
                    elsee.thing = new elsee();
                }
            }
        }
        return elsee.thing;
    }

    public void This(final String key, final int i) {
        this.of.put(key, i);
    }

    public int This(final String key) {
        final Integer n = this.of.get(key);
        if (null == n) {
            return 0;
        }
        return n;
    }

    public String This(final int n) {
        String s = null;
        final Set<Map.Entry<String, Integer>> entrySet = this.of.entrySet();
        if (null != entrySet) {
            for (final Map.Entry<String, Integer> entry : entrySet) {
                if (entry.getValue() == n) {
                    s = entry.getKey();
                    break;
                }
            }
        }
        return s;
    }

    public int thing(final String anObject) {
        int intValue = 0;
        final Set<Map.Entry<String, Integer>> entrySet = this.of.entrySet();
        if (null != entrySet) {
            for (final Map.Entry<String, Integer> entry : entrySet) {
                if (entry.getKey().equals(anObject)) {
                    final Integer n = entry.getValue();
                    if (null != n) {
                        intValue = n;
                        break;
                    }
                    break;
                }
            }
        }
        return intValue;
    }

    public int thing(final int n) {
        int thing = -65536;
        for (int size = this.darkness.size(), i = 0; i < size; ++i) {
            final iff if1 = this.darkness.get(i);
            if (if1.This() == n) {
                thing = if1.thing();
                break;
            }
        }
        return thing;
    }

    public synchronized void This(final List<iff> darkness) {
        this.darkness = darkness;
    }

    private void thing() {
        this.of.clear();
        this.darkness.clear();
    }

    public void This(final Context context) {
        this.thing();
        forr.This().This(context);
        final List<iff> thing = forr.This().thing();
        if (null != thing && thing.size() > 0) {
            for (int size = thing.size(), i = 0; i < size; ++i) {
                final iff if1 = thing.get(i);
                this.This(context, if1, null);
                this.This(if1.I(), if1.This());
            }
            this.This(thing);
        }
    }

    public static void This(final MediaObject mediaObject, final ArrayList<EffectInfo> effectInfos) {
        if (null != effectInfos && effectInfos.size() > 0) {
            for (int i = 0; i < effectInfos.size(); ++i) {
                final EffectInfo o = effectInfos.get(i);
                if (o.getFilterId() == -1) {
                    effectInfos.remove(o);
                }
            }
            if (effectInfos.size() > 0) {
                mediaObject.setEffectInfos((ArrayList) effectInfos);
            }
        }
    }

    private int This(final JSONArray jsonArray) {
        if (null != jsonArray && jsonArray.length() == 4) {
            try {
                return Color.argb((int) (jsonArray.getDouble(3) * 255.0), (int) jsonArray.getDouble(0), (int) jsonArray.getDouble(1), (int) jsonArray.getDouble(2));
            } catch (JSONException ex) {
                ex.printStackTrace();
            }
        }
        return 0;
    }

    private float[] thing(final JSONArray jsonArray) throws JSONException {
        float[] array = null;
        if (null != jsonArray) {
            final int length = jsonArray.length();
            array = new float[length];
            for (int i = 0; i < length; ++i) {
                array[i] = (float) jsonArray.getDouble(i);
            }
        }
        return array;
    }

    public void This(final Context context, final iff if1, final VirtualVideoView virtualVideoView) {
       /* new Handler().post(new Runnable() {
            @Override
            public void run() {
                This1(context, if1, virtualVideoView);
            }
        });*/

        /*new Thread(new Runnable() {
            @Override
            public void run() {
                This1(context, if1, virtualVideoView);
            }
        }).start();*/

        This1(context, if1, virtualVideoView);
    }

    private void This1(final Context context, final iff if1, final VirtualVideoView virtualVideoView) {
        final String from = if1.From();
        if (voidd.isExist(from)) {
            final String txtFile = voidd.readTxtFile(new File(from, "config.json").getAbsolutePath());
            try {
                final JSONObjectEx jsonObjectEx = new JSONObjectEx(txtFile);
                final JSONArray optJSONArray = jsonObjectEx.optJSONArray("color");
                if (null != optJSONArray && optJSONArray.length() == 4) {
                    if1.thing(this.This(optJSONArray));
                }
                if (jsonObjectEx.optString("builtIn", "").equals("illusion")) {
                    if1.This(65557);
//                    if1.This(65558);
                } else {
                    final VisualCustomFilter visualCustomFilter = new VisualCustomFilter();
                    String s = jsonObjectEx.optString("fragShader");
                    if (!TextUtils.isEmpty((CharSequence) s)) {
                        s = voidd.readTxtFile(new File(from, s).getAbsolutePath());
                    }
                    if (!TextUtils.isEmpty((CharSequence) s)) {
                        visualCustomFilter.setFragmentShader(s);
                    }
                    visualCustomFilter.setTextureNames(new String[]{"inputImageTexture"});
                    final JSONArray optJSONArray2 = jsonObjectEx.optJSONArray("uniformParams");
                    if (null != optJSONArray2 && optJSONArray2.length() > 0) {
                        for (int length = optJSONArray2.length(), i = 0; i < length; ++i) {
                            final JSONObject jsonObject = optJSONArray2.getJSONObject(i);
                            final String optString = jsonObject.optString("paramName");
                            final String optString2 = jsonObject.optString("type");
                            final boolean b = jsonObject.optInt("repeat", 0) == 1;
                            final JSONArray jsonArray = jsonObject.getJSONArray("frameArray");
                            if (null != jsonArray && jsonArray.length() > 0) {
                                final int length2 = jsonArray.length();
                                final UniformValue[] array = new UniformValue[length2 - 1];
                                int n = 0;
                                for (int j = 1; j < length2; ++j) {
                                    final JSONObject jsonObject2 = jsonArray.getJSONObject(j);
                                    final JSONArray jsonArray2 = jsonObject2.getJSONArray("value");
                                    final int this2 = switchh.This((float) jsonObject2.getDouble("time"));
                                    if ("floatArray".equals(optString2)) {
                                        if (null != jsonArray2) {
                                            final float[] thing = this.thing(jsonArray2);
                                            if (null != thing) {
                                                array[j - 1] = new UniformValue(n, this2, thing);
                                            }
                                        }
                                        n = this2;
                                    } else if ("Matrix4x4".equals(optString2)) {
                                    }
                                }
                                visualCustomFilter.setUniform(optString, array, b);
                            }
                        }
                    }
                    final JSONArray optJSONArray3 = jsonObjectEx.optJSONArray("textureParams");
                    if (null != optJSONArray3 && optJSONArray3.length() > 0) {
                        final JSONObject jsonObject3 = optJSONArray3.getJSONObject(0);
                        final String optString3 = jsonObject3.optString("paramName", "");
                        final String optString4 = jsonObject3.optString("warpMode", "");
                        final String absolutePath = new File(from, jsonObject3.optString("source", "")).getAbsolutePath();
                        if (voidd.isExist(absolutePath)) {
                            TextureResource.TextureWarpMode textureWarpMode = TextureResource.TextureWarpMode.Repeat;
                            if ("ClampToEdge".toLowerCase().equals(optString4.toLowerCase())) {
                                textureWarpMode = TextureResource.TextureWarpMode.ClampToEdge;
                            } else if ("MirroredRepeat".toLowerCase().equals(optString4.toLowerCase())) {
                                textureWarpMode = TextureResource.TextureWarpMode.MirroredRepeat;
                            }
                            visualCustomFilter.setTextureResources(new TextureResource[]{new TextureResource("inputImageTexture"), new TextureResource(optString3, 2, absolutePath, textureWarpMode)});
                        }
                    }
                    try {
                        if (null != virtualVideoView) {
                            if1.This(virtualVideoView.registerCustomFilter(visualCustomFilter));
                        } else {
                            if1.This(RdVECore.registerCustomFilter(context, visualCustomFilter));
                        }
                    } catch (Exception ex) {
                        Log.d("EffectManager", ex.getMessage() + " and " + ex.toString());
                    }
//                    Log.d("EffectManager", "path:" + from + ",id: " + if1.This());
                }
            } catch (JSONException ex) {
                ex.printStackTrace();
            }
        }
    }
}
