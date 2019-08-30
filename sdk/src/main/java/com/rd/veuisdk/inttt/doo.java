package com.rd.veuisdk.inttt;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.os.Handler;

import androidx.recyclerview.widget.RecyclerView;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;

import com.faceunity.wrapper.faceunity;
import com.rd.recorder.api.IRecorderPreivewCallBack;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.api.RecorderCore;
//import com.rd.vecore.utils.Log;
import com.rd.veuisdk.manager.FaceuConfig;
import com.rd.veuisdk.manager.FaceuInfo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class doo implements IRecorderPreivewCallBack, IRecorderTextureCallBack {
    private byte[] This;
    private String thing = "";
    private String of = "";
    private boolean darkness;
    private int I;
    private forr acknowledge;
    private String mine;
    private byte[] From;
    private FaceuConfig The;
    private int[] Tempest;
    private int V;
    private int i;
    private AssetManager Though;
    private Context thiss;
    private boolean be;
    private boolean madness;
    private int yet;
    private int there;
    private String is;
    private Handler method;
    private Runnable in;
    private Runnable t;
    private boolean Hamlet;

    public boolean This() {
        return doo.this.acknowledge.thing();
    }

    public doo(Context var1, RadioGroup var2, RecyclerView var3, View var4, byte[] var5, FaceuConfig var6, View var7, LinearLayout var8, LinearLayout var9, LinearLayout var10, intt var11) {
        doo.this.mine = doo.this.toString();
        doo.this.Tempest = new int[3];
        doo.this.V = 0;
        doo.this.i = 0;
        doo.this.be = false;
        doo.this.madness = false;
        doo.this.is = "FaceuHandler";
        doo.this.method = new Handler();
        doo.this.in = new Runnable() {
            public void run() {
                if (!TextUtils.isEmpty(doo.this.of) && !TextUtils.equals(doo.this.of, "111")) {
                    File var1 = new File(doo.this.of);
                    if (null != var1 && var1.exists() && var1.length() > 0L) {
                        try {
                            FileInputStream var2 = new FileInputStream(var1);
                            byte[] var3 = new byte[var2.available()];
                            var2.read(var3);
                            var2.close();
                            doo.this.i = faceunity.fuCreateItemFromPackage(var3);
                            doo.this.Tempest[1] = doo.this.i;
                        } catch (IOException var4) {
                            var4.printStackTrace();
//        Log.e(doo.this.mine, "IOException: " + var4.toString());
                        }
                    }
                }

            }
        };
        doo.this.t = new Runnable() {
            public void run() {
                doo.this.V = 0;
                try {
                    InputStream var1 = doo.this.Though.open("faceu/face_beautification.mp3");
                    if (null != var1) {
                        byte[] var2 = new byte[var1.available()];
                        var1.read(var2);
                        var1.close();
                        doo.this.V = faceunity.fuCreateItemFromPackage(var2);
                    }
                } catch (IOException var6) {
                    var6.printStackTrace();
//                    Log.e(doo.this.mine, "IOException: " + var6);
                } finally {
                    doo.this.Tempest[0] = doo.this.V;
                }

            }
        };
        doo.this.Hamlet = false;
        doo.this.thiss = var1;
        doo.this.Though = var1.getAssets();
        doo.this.The = var6;
        doo.this.From = var5;
        doo.this.acknowledge = new forr(var2, var3, var4, null != doo.this.From && doo.this.From.length > 0, doo.this.The, var7, new iff() {
            public void This(String var1, int var2) {
                doo.this.of = var1;
            }
        }, var8, var9, var10, var11);
    }

    public void thing() {
        if (doo.this.Tempest()) {
            doo.this.be = false;
            doo.this.darkness = true;
            doo.this.I = 0;
            doo.this.This = null;
            byte[] var1 = null;
            doo.this.madness = false;

            try {
                InputStream var2 = doo.this.Though.open("faceu/v3.mp3");
                if (null != var2) {
                    var1 = new byte[var2.available()];
                    var2.read(var1);
                    var2.close();
                    doo.this.madness = true;
                }
            } catch (IOException var6) {
                var6.printStackTrace();
//                Log.e(doo.this.mine, "IOException: " + var6);
            } finally {
                if (doo.this.madness) {
                    faceunity.fuSetup(var1, (byte[]) null, doo.this.From);
                    faceunity.fuSetMaxFaces(1);
                }

                doo.this.be = true;
                doo.this.V = 0;
                doo.this.i = 0;
                doo.this.Tempest[0] = doo.this.V;
                doo.this.Tempest[1] = doo.this.i;
            }
        }

        doo.this.be = true;
    }

    public void onPreviewFrame(byte[] var1, int var2, int var3) {
        doo.this.yet = var2;
        doo.this.there = var3;
        doo.this.This = var1;
    }

    public int onDrawFrame(int var1, float[] var2, int var3) {
        if (doo.this.madness) {
            if (doo.this.darkness) {
                return var1;
            } else {
                if (!doo.this.thing.equals(doo.this.of)) {
                    if (doo.this.Tempest[1] != 0) {
                        faceunity.fuDestroyItem(doo.this.Tempest[1]);
                        doo.this.Tempest[1] = 0;
                        doo.this.i = 0;
                    }

                    doo.this.thing = doo.this.of;
                }

                int var4;
                if (null != doo.this.This) {
                    if (!TextUtils.isEmpty(doo.this.of) && doo.this.Tempest[1] == 0 && doo.this.be) {
                        doo.this.method.post(doo.this.in);
                    }

                    faceunity.fuItemSetParam(doo.this.i, "isAndroid", 1.0D);
                    if (doo.this.V == 0 && doo.this.be) {
                        doo.this.method.post(doo.this.t);
                    }

                    long var5 = System.currentTimeMillis();
                    if (doo.this.V != 0) {
                        faceunity.fuItemSetParam(doo.this.V, "color_level", (double) doo.this.acknowledge.darkness());
                        faceunity.fuItemSetParam(doo.this.V, "blur_level", (double) doo.this.acknowledge.I());
                        faceunity.fuItemSetParam(doo.this.V, "cheek_thinning", (double) doo.this.acknowledge.of());
                        faceunity.fuItemSetParam(doo.this.V, "eye_enlarging", (double) doo.this.acknowledge.acknowledge());
                    }

                    var3 = var3 == 1 ? 1 : 0;
                    var4 = faceunity.fuDualInputToTexture(doo.this.This, var1, var3, doo.this.yet, doo.this.there, doo.this.I++, doo.this.Tempest);
                } else {
                    var4 = var1;
                }

                return var4;
            }
        } else {
            return var1;
        }
    }

    public void This(Intent var1) {
        FaceuInfo var2 = new FaceuInfo();
        if (null != doo.this.acknowledge) {
            var2.setBlur_level(doo.this.acknowledge.I());
            var2.setColor_level(doo.this.acknowledge.darkness());
            var2.setEye_enlarging(doo.this.acknowledge.acknowledge());
            var2.setCheek_thinning(doo.this.acknowledge.of());
            var1.putExtra("intent_key_faceu", var2);
        }

    }

    public void of() {
        doo.this.darkness = true;
    }

    public void darkness() {
        if (doo.this.madness) {
            faceunity.fuOnCameraChange();
        }

        doo.this.I = 0;
        doo.this.darkness = false;
    }

    private boolean Tempest() {
        return null != doo.this.acknowledge && doo.this.acknowledge.This();
    }

    public void This(boolean var1) {
        doo.this.darkness = var1;
        if (!doo.this.darkness) {
            doo.this.I = 0;
        }

    }

    public void I() {
        if (doo.this.Tempest()) {
            doo.this.darkness = true;
            doo.this.i = 0;
            doo.this.V = 0;
            if (0 != doo.this.Tempest[1]) {
                faceunity.fuDestroyItem(doo.this.Tempest[1]);
                doo.this.Tempest[1] = doo.this.i;
            }

            if (0 != doo.this.Tempest[0]) {
                faceunity.fuDestroyItem(doo.this.Tempest[0]);
                doo.this.Tempest[0] = doo.this.V;
            }

            doo.this.I = 0;
            if (doo.this.madness) {
                faceunity.fuOnDeviceLost();
            }
        }

    }

    public void acknowledge() {
        if (doo.this.Tempest()) {
            doo.this.darkness = true;
        }

        if (null != doo.this.acknowledge) {
            doo.this.acknowledge.mine();
            doo.this.acknowledge = null;
        }

        doo.this.Tempest = null;
        doo.this.This = null;
    }

    public void mine() {
        if (doo.this.Tempest()) {
            RecorderCore.setPreviewCallBack(doo.this);
            RecorderCore.setTextureCallBack(doo.this);
        } else {
            doo.this.From();
        }

    }

    public void From() {
        RecorderCore.setPreviewCallBack((IRecorderPreivewCallBack) null);
        RecorderCore.setTextureCallBack((IRecorderTextureCallBack) null);
    }

    public boolean The() {
        return doo.this.Hamlet;
    }

    public void thing(boolean var1) {
        if (doo.this.Hamlet != var1) {
            doo.this.Hamlet = var1;
            if (doo.this.Tempest()) {
                doo.this.acknowledge.This(doo.this.Hamlet);
            }
        }

    }

    public void This(int var1) {
        doo.this.acknowledge.This(var1);
    }
}
