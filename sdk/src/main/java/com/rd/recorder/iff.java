package com.rd.recorder;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.view.ViewGroup.LayoutParams;
import android.widget.RelativeLayout;

import com.rd.auth.LiveUtils;
import com.rd.auth.RdAuth;
import com.rd.http.AsyncHttpResponseHandler;
import com.rd.ireader.ExImageReader;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.CpuInfoReader;
import com.rd.lib.utils.DeviceSupportUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.lib.utils.ThreadPoolUtils;
import com.rd.recorder.api.AudioFilter;
import com.rd.recorder.api.ICameraPreviewer;
import com.rd.recorder.api.IRecorderCallBack;
import com.rd.recorder.api.IRecorderCallBackShot;
import com.rd.recorder.api.IRecorderPreivewCallBack;
import com.rd.recorder.api.IRecorderSourceCustom;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.api.RecorderConfig;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONException;
import org.json.JSONObject;

public class iff {
    public String This = "RecorderManager";
    private finall i = new finall();
    private charr Though;
    private Class<?> thiss;
    private OSDBuilder be;
    private boolean madness;
    private int yet = -1;
    private Handler there = new Handler(Looper.getMainLooper());
    private casee is;
    private RelativeLayout method;
    private IRecorderCallBack in;
    private forr t = null;
    private String Hamlet;
    private String II;
    private String ii;
    private Context What;
    private boolean s = false;
    boolean thing = true;
    boolean of = false;
    boolean darkness = false;
    String I = null;
    private final String a = "thisrdjnirtmp推流地址";
    private BroadcastReceiver name;
    private String That;
    private boolean which;
    private boolean we;
    private Runnable call;
    private Runnable rose;
    private int By;
    private boolean any;
    private String other;
    private String word;
    private String would;
    private String smell;
    private IAnchor as;
    private int sweet;
    private ArrayList<RdMediaPlayer> Romeo;
    private RdMediaPlayer[] and;
    private boolean Juliet;
    private int b;
    private IRecorderPreivewCallBack c;
    private IRecorderTextureCallBack d;
    boolean acknowledge;
    boolean mine;
    RectF From;
    float The;
    float[] Tempest;
    boolean V;
    private static iff e;
    private AudioFilter f;
    private int g;
    private LinkedHashMap<String, String> h;
    private SparseArray<String> j;
    private String k;

    public iff() {
        iff.this.name = new BroadcastReceiver() {
            public void onReceive(Context var1, Intent var2) {
                if (var2.getAction().equals("thisrdjnirtmp推流地址")) {
                    iff.this.V(var2.getStringExtra("pushrtmpdata"));
                    var1.unregisterReceiver(iff.this.name);
                }

            }
        };
        iff.this.which = true;
        iff.this.we = false;
        iff.this.call = new Runnable() {
            public void run() {
                if (!iff.this.we && !iff.this.method()) {
                    iff.this.there.removeCallbacks(this);
                } else {
                    if (!iff.this.of && !TextUtils.isEmpty(iff.this.other)) {
                        LiveUtils.setReconnection(iff.this.other);
                    }

                    iff.this.there.removeCallbacks(this);
                    iff.this.there.postDelayed(iff.this.call, 60000L);
                }

            }
        };
        iff.this.rose = new Runnable() {
            public void run() {
                if (!iff.this.method()) {
                    iff.this.we = false;
                    com.rd.recorder.ifff.doo.This(this.toString() + "onForcedExitRunnable--" + iff.this.we + iff.this.method());
                    iff.this.This(true, true);
                }

            }
        };
        iff.this.By = 5;
        iff.this.any = false;
        iff.this.word = "livingConfig";
        iff.this.would = "liveidstr";
        iff.this.smell = "rtmpstr";
        iff.this.sweet = 3;
        iff.this.Romeo = null;
        iff.this.and = null;
        iff.this.Juliet = false;
        iff.this.b = 50;
        iff.this.acknowledge = false;
        iff.this.mine = true;
        iff.this.From = null;
        iff.this.The = 0.0F;
        iff.this.Tempest = null;
        iff.this.V = false;
        iff.this.f = null;
        iff.this.g = -1;
        iff.this.h = new LinkedHashMap();
        iff.this.j = new SparseArray();
        iff.this.k = null;
    }

    public void This(boolean var1) {
        iff.this.madness = var1;
//        //LogUtil.enableDebug(iff.this.madness);
    }

    public boolean This() {
        return iff.this.madness;
    }

    @SuppressLint({"NewApi", "WrongConstant"})
    private charr of(Context var1) {
        if (CoreUtils.hasJELLY_BEAN_MR2()) {
            if (CoreUtils.getTargetSdk(var1) >= 23 && CoreUtils.hasM()) {
                StringBuffer var2 = new StringBuffer();
                var2.append("未获得");
                boolean var3 = false;
                int var4 = var1.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
                boolean var5 = var4 != 0;
                if (var5) {
                    var2.append("存储");
                    var3 = true;
                }

                if (var1.checkSelfPermission("android.permission.CAMERA") != 0) {
                    if (var3) {
                        var2.append("、");
                    }

                    var3 = true;
                    var2.append("相机");
                }

                if (var1.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                    if (var3) {
                        var2.append("、");
                    }

                    var2.append("录音");
                    var3 = true;
                }

                if (var3) {
                    if (null != iff.this.in) {
                        var2.append("权限，前往系统设置打开权限");
                        iff.this.in.onPermissionFailed(-101, var2.toString());
                    }
                } else {
                    iff.this.Though = new thisss(var1, iff.this.k);
                }
            } else {
                iff.this.Though = new thisss(var1, iff.this.k);
            }
        } else {
            iff.this.Though = new gotoo(var1);
        }

        return iff.this.Though;
    }

    public void This(RelativeLayout var1, IRecorderCallBack var2) {
        if (null == var1) {
            //Log.e("onPrepare", "rlParent is null");
        } else {
            iff.this.in = var2;
            iff.this.method = var1;
            iff.this.method.removeAllViews();
            iff.this.of(var1.getContext());
            if (null != iff.this.Though) {
                LayoutParams var3 = new LayoutParams(-1, -1);
                iff.this.method.addView(iff.this.Though, var3);
            }

            if (null == iff.this.Romeo) {
                iff.this.Romeo = new ArrayList();
            }

            iff.this.Juliet();
            if (null != iff.this.in) {
                iff.this.any = true;
                iff.this.method.getContext().getApplicationContext().registerReceiver(iff.this.t, new IntentFilter("com.rd.recorder.RECORDER_MESSAGE"));
            }

            iff.this.yet = 0;
        }
    }

    public void thing() {
        if (null != iff.this.Though) {
            iff.this.Though.r();
            iff.this.Though = null;
        }

        if (null != iff.this.method) {
            iff.this.method.removeAllViews();
            iff.this.II();
        }

    }

    public void of() {
        if (null != iff.this.Though && (!iff.this.Though.a() || TextUtils.isEmpty(iff.this.That))) {
            iff.this.Though.By();
        }

    }

    private void Juliet() {
        if (null == iff.this.t) {
            iff.this.t = new forr() {
                private long thing = 0L;
                private long of = 0L;

                public void This(Context var1, int var2, String var3) {
                    if (iff.this.s) {
                        iff.this.s = false;
                        iff.this.darkness(var3);
                    } else if (null != iff.this.in && iff.this.in instanceof IRecorderCallBackShot) {
                        ((IRecorderCallBackShot) iff.this.in).onScreenShot(var2, var3);
                    }

                }

                public void This(Context var1) {
                }

                public void thing(Context var1, int var2, String var3) {
                }

                public void of(Context var1, int var2, String var3) {
                    com.rd.recorder.ifff.doo.This(this.toString() + "onLocalRecordFailed->" + var2 + ",.,," + var3);
                    this.thing = 0L;
                    if (null != iff.this.in) {
                        iff.this.in.onRecordFailed(var2, var3);
                    }

                }

                public void darkness(Context var1, int var2, String var3) {
                    if (null != iff.this.in) {
                        iff.this.in.onRecordEnd(var2, var3);
                    }

                }

                public void I(Context var1, int var2, String var3) {
                    this.thing = 0L;
                    if (null != iff.this.in) {
                        iff.this.in.onRecordBegin(var2, var3);
                    }

                }

                public void acknowledge(Context var1, int var2, String var3) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    this.of = 0L;
                    this.thing = 0L;
                    int var4 = CoreUtils.checkNetworkInfo(var1.getApplicationContext());
                    if (var2 == -10 && var4 == 0) {
                        var3 = "网络断开,直播已中断!";
                    }

                    if (var4 == 0) {
                        iff.this.The(true);
                        if (null != iff.this.in) {
                            iff.this.in.onRecordFailed(var2, var3);
                        }
                    } else {
                        boolean var5 = true;
                        if (var2 == -10) {
                            iff.this.which = true;
                            classs.This();
                            boolean var6 = null == iff.this.as;
                            if (var6) {
                                int var7 = classs.of();
                                if (var7 == -1) {
                                    iff.this.The(true);
                                    if (null != iff.this.in) {
                                        iff.this.in.onRecordFailed(var2, var3);
                                    }
                                }
                            } else {
                                ThreadPoolUtils.execute(new doo(var2, var3));
                            }
                        } else {
                            iff.this.The(true);
                            if (null != iff.this.in) {
                                iff.this.in.onRecordFailed(var2, var3);
                            }
                        }
                    }

                }

                public void mine(Context var1, int var2, String var3) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    com.rd.recorder.ifff.doo.This(this.toString() + "onLiveRecordEnd" + var2 + ",.,," + var3);
                    if (null != iff.this.in) {
                        iff.this.in.onRecordEnd(var2, var3);
                    }

                }

                public void From(Context var1, int var2, String var3) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    this.of = System.currentTimeMillis();
                    this.thing = 0L;
                    if (iff.this.s) {
                        String var4 = com.rd.recorder.ifff.forr.thing("jpg");
                        com.rd.recorder.dooo.iff var5 = iff.this.i.thing();
                        iff.this.This(true, var4, var5.The(), var5.From(), 60);
                    }

                    if (var2 >= 1) {
                        if (iff.this.darkness) {
                            if (null != iff.this.in) {
                                iff.this.in.onRecordBegin(var2, var3);
                            }
                        } else if (null != iff.this.in && iff.this.in instanceof com.rd.recorder.doo) {
                            ((com.rd.recorder.doo) iff.this.in).This(3, "重连成功!");
                        }
                    } else {
                        boolean var6 = false;
                        int var7 = CoreUtils.checkNetworkInfo(var1.getApplicationContext());
                        if (var7 == 0) {
                            var3 = "网络断开,直播已中断!";
                        }

                        if (var2 == -10) {
                            if (var7 == 0) {
                                var3 = "网络断开,无法直播!";
                            }
                        } else if (var2 == -8 && var7 == 0) {
                            var3 = "网络已断开,无法直播!";
                        }

                        if (var7 == 0) {
                            com.rd.recorder.ifff.doo.This(this.toString() + "onLiveRecordBegin" + var2 + ",.,," + var3 + "-UNCONNECTED");
                            if (null != iff.this.in) {
                                iff.this.in.onRecordBegin(var2, var3);
                            }
                        } else if (!iff.this.darkness && var2 == -8) {
                            boolean var8 = null == iff.this.as;
                            if (var8) {
                                classs.of();
                            } else {
                                ThreadPoolUtils.execute(new Runnable() {
                                    public void run() {
                                        if (iff.this.as.canRepush()) {
                                            classs.of();
                                        }

                                    }
                                });
                            }
                        } else {
                            iff.this.The(true);
                        }
                    }

                    if (iff.this.darkness) {
                        iff.this.darkness = false;
                    }

                }

                public void This(Context var1, int var2, int var3) {
                    if ((long) var2 > this.thing) {
                        this.thing = (long) var2;
                        int var4 = 0;
                        if (!iff.this.of) {
                            var4 = (int) (System.currentTimeMillis() - this.of - (long) var2);
                            if (var4 <= 0) {
                                var4 = 0;
                            }
                        }

                        if (null != iff.this.in) {
                            iff.this.in.onGetRecordStatus(var2, var3, var4);
                        }
                    }

                }

                public void This(int var1, String var2) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    if (null != iff.this.in) {
                        iff.this.in.onCamera(var1, var2);
                    }

                }

                public void thing(int var1, String var2) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    com.rd.recorder.ifff.doo.This(this.toString() + "onError->" + var1 + ",.,," + var2);
                    iff.this.The(true);
                    if (null != iff.this.in) {
                        iff.this.in.onRecordFailed(var1, var2);
                    }

                }

                public void of(int var1, String var2) {
                    iff.this.there.removeCallbacks(iff.this.rose);
                    if (var1 == -23) {
                        iff.this.The(true);
                    }

                    if (null != iff.this.in && iff.this.in instanceof com.rd.recorder.doo) {
                        ((com.rd.recorder.doo) iff.this.in).This(var1, var2);
                    }

                }

                public void This() {
                }

                class doo implements Runnable {
                    private int thing;
                    private String of;

                    public doo(int var2, String var3) {
                        this.thing = var2;
                        this.of = var3;
                    }

                    public void run() {
                        boolean var1 = iff.this.as.canRepush();
                        if (var1) {
                            int var2 = classs.of();
                            if (var2 == -1) {
                                iff.this.The(true);
                                if (null != iff.this.in) {
                                    iff.this.in.onRecordFailed(this.thing, this.of);
                                }
                            }
                        }

                    }
                }
            };
        }

    }

    private void b() {
        if (null != iff.this.Though && iff.this.Though instanceof gotoo && iff.this.method != null) {
            int var1 = iff.this.method.getWidth();
            int var2 = iff.this.method.getHeight();
            com.rd.recorder.dooo.iff var3 = iff.this.Though.which();
            int var4 = var3.From();
            int var5 = var3.The();
            int var6 = iff.this.Though.The();
            if (var6 % 180 != 0) {
                var4 = var3.The();
                var5 = var3.From();
            }

            float var7 = (float) ((double) var5 / ((double) var4 + 0.0D));
            float var8 = (float) ((double) var2 / ((double) var1 + 0.0D));
            Rect var9 = new Rect();
            if (var7 > var8) {
                double var12 = (double) var1 / ((double) var4 + 0.0D);
                double var14 = var12 * (double) var5;
                int var11 = (int) var14;
                int var16 = -(var11 - var2) / 2;
                var9.left = 0;
                var9.top = var16;
                var9.right = 0;
                var9.bottom = var16;
            } else {
                float var17 = (float) ((double) var2 / ((double) var5 + 0.0D));
                int var10 = (int) ((float) var4 * var17);
                int var13 = -(var10 - var1) / 2;
                var9.left = var13;
                var9.top = 0;
                var9.right = var13;
                var9.bottom = 0;
            }

            iff.this.method.setPadding(var9.left, var9.top, var9.right, var9.bottom);
        }

    }

    public void This(int var1) {
        if (null != iff.this.Though) {
            iff.this.Though.This(var1);
        }

    }

    public boolean darkness() {
        return null != iff.this.Though ? iff.this.Though.c() : false;
    }

    void I() {
        iff.this.b();
    }

    public void thing(boolean var1) {
        if (null != iff.this.Though && iff.this.Though instanceof thisss) {
            iff.this.is().setEnableBeautify(var1);
            ((thisss) iff.this.Though).thing(var1);
        }

    }

    public boolean acknowledge() {
        return iff.this.is().isEnableBeautify();
    }

    public boolean mine() {
        return iff.this.f();
    }

    public void This(ICameraZoomHandler var1) {
        if (iff.this.Though != null) {
            iff.this.Though.This(var1);
        }

    }

    public boolean From() {
        return null != iff.this.Though ? iff.this.Though.d() : false;
    }

    public boolean The() {
        return null != iff.this.Though ? iff.this.Though.m() : false;
    }

    public boolean of(boolean var1) {
        return null != iff.this.Though ? iff.this.Though.of(var1) : false;
    }

    public List<String> Tempest() {
        return iff.this.Though == null ? null : iff.this.Though.n();
    }

    public void This(String var1) {
        if (null != iff.this.Though) {
            iff.this.Though.thing(var1);
        }

    }

    public void thing(String var1) {
        if (null != iff.this.Though) {
            ((thisss) iff.this.Though).darkness(var1);
        }

    }

    public void This(int var1, int var2, double var3) {
        if (null != iff.this.Though && iff.this.Though instanceof thisss) {
            ((thisss) iff.this.Though).This(var1, var2, var3);
        }

    }

    public void This(String var1, String var2, double var3) {
        if (null != iff.this.Though && iff.this.Though instanceof thisss) {
            ((thisss) iff.this.Though).This(var1, var2, var3);
        }

    }

    public boolean This(Context var1, String var4, String var5, boolean thing) {
        iff.this.What = var1.getApplicationContext();
        iff.this.ii = var5;
        CoreUtils.init(iff.this.What);
        CpuInfoReader.readCpuAllInfo();
        if (CoreUtils.hasJellyBean()) {
            iff.this.e();
        }

//        boolean var6 = iff.this.This(APP_KEY, var3);
        com.rd.recorder.ifff.forr.This(var4);
        if (CoreUtils.hasKitKat()) {
            ExImageReader.native_init();
        }

        return true;
    }

    public boolean This(Context context, String APP_KEY, String APP_SECRET, String var4, String var5) {
        iff.this.What = context.getApplicationContext();
        iff.this.ii = var5;
        CoreUtils.init(iff.this.What);
        CpuInfoReader.readCpuAllInfo();
        if (CoreUtils.hasJellyBean()) {
            iff.this.e();
        }

        boolean var6 = iff.this.This(APP_KEY, APP_SECRET);
        com.rd.recorder.ifff.forr.This(var4);
        if (CoreUtils.hasKitKat()) {
            ExImageReader.native_init();
        }

        return var6;
    }

    private boolean This(String APP_KEY, String APP_SECRET) {
        if (!TextUtils.isEmpty(APP_KEY) && !TextUtils.isEmpty(APP_SECRET)) {
            iff.this.Hamlet = APP_KEY;
            if (APP_SECRET.length() > 32) {
                iff.this.II = APP_SECRET.substring(0, 32);
            } else {
                iff.this.II = APP_SECRET;
            }

            RdAuth.init(iff.this.What, APP_KEY, APP_SECRET, iff.this.ii);

            try {
                Class.forName("okhttp3.OkHttpClient");
                LiveUtils.initApp(iff.this.What, iff.this.Hamlet, iff.this.II);
            } catch (Exception ignored) {
            }

            return true;
        } else {
            //Log.e("Manager->checkAuth", "appkey or appSecret is null");
            return false;
        }
    }

    public void This(Class<?> var1) {
        iff.this.be = null;
        iff.this.thiss = var1;
        if (null != iff.this.Though) {
            if (null == iff.this.thiss && iff.this.be == null) {
                iff.this.Though.acknowledge(false);
            } else {
                iff.this.Though.acknowledge(true);
            }
        }

    }

    public void This(OSDBuilder var1) {
        iff.this.thiss = null;
        iff.this.be = var1;
        if (null != iff.this.Though) {
            if (iff.this.be != null) {
                iff.this.Though.acknowledge(true);
            } else {
                iff.this.Though.acknowledge(false);
            }
        }

    }

    public boolean V() {
        if (null != iff.this.thiss && null != iff.this.Though) {
            return true;
        } else {
            return null != iff.this.be && null != iff.this.Though;
        }
    }

    public boolean i() {
        if (null != iff.this.thiss) {
            return true;
        } else {
            return null != iff.this.be;
        }
    }

    OSDBuilder This(Context var1) {
        if (iff.this.thiss != null) {
            try {
                Constructor var2 = iff.this.thiss.getConstructor(Context.class);
                return (OSDBuilder) var2.newInstance(var1);
            } catch (Exception var3) {
                var3.printStackTrace();
            }
        } else if (null != iff.this.be) {
            return iff.this.be;
        }

        return null;
    }

    OSDBuilder Though() {
        return null != iff.this.be ? iff.this.be : null;
    }

    public void This(RecorderConfig var1) {
        if (null != var1) {
            finall var2 = new finall();
            iff.this.is().This(var1);
            var2.This(var1);
            com.rd.recorder.dooo.iff var3 = var2.thing();
            iff.this.This(var3.I(), var3.darkness(), var3.thing(), var3.This(), var1.isEnableHW(), var1.getKeyFrameTime());
            iff.this.is().setEnableFront(var1.isEnableFront());
            iff.this.is().setEnableBeautify(var1.isEnableBeautify());
            iff.this.is().setEnableFrontMirror(var1.isEnableFrontMirror());
            iff.this.is().setEnableAutoFocus(var1.isEnableAutoFocus());
            iff.this.is().setEnableAutoFocusRecording(var1.isEnableAutoFocusRecording());
            com.rd.recorder.dooo.doo var4 = var2.This();
            iff.this.is().setAudioEncodingParameters(var4.acknowledge(), var4.of(), var4.darkness());
        }

    }

    private void This(int var1, int var2, int var3, int var4, boolean var5, int var6) {
        com.rd.recorder.dooo.iff var7 = new com.rd.recorder.dooo.iff();
        var7.thing(Math.min(30, var3));
        var7.This(var4);
        var7.of(var6);
        if (CoreUtils.hasJELLY_BEAN_MR2()) {
            if (var2 != var1) {
                if (CoreUtils.hasKitKat()) {
                    var7.thing(1280, 720);
                } else {
                    var7.thing(640, 480);
                }
            } else {
                var7.thing(640, 480);
            }

            var7.of(var1, var2);
        } else {
            var7.thing(640, 480);
            var7.of(var7.From(), var7.The());
        }

        iff.this.i.This(var7);
        if (iff.this.i.getKeyFrameTime() == 0 && !DeviceSupportUtils.checkSupportAllKeyFrame()) {
            iff.this.i.setEnableHW(false);
        } else {
            iff.this.i.setEnableHW(CoreUtils.hasJELLY_BEAN_MR2() && var5);
        }

        if (null != iff.this.Though && !iff.this.method() && !iff.this.in() && iff.this.Though instanceof thisss) {
            iff.this.Though.t();
        }

    }

    private void Tempest(String var1) {
        iff.this.That = var1;
        iff.this.Though(var1);
    }

    public int thiss() {
        return iff.this.of && null != iff.this.Though && iff.this.Though.a() && !iff.this.Though.That() ? iff.this.Though.sweet() : -1;
    }

    public int be() {
        return iff.this.of && null != iff.this.Though && iff.this.Though.a() && iff.this.Though.That() ? iff.this.Though.Romeo() : -1;
    }

    private void c() {
        iff.this.of = false;
        iff.this.s = false;
        iff.this.other = null;
        iff.this.That = null;
        iff.this.which = true;
        iff.this.we = false;
        iff.this.darkness = false;
        iff.this.I = null;
    }

    public void This(String var1, String var2, String var3, String var4, double var5) {
        LiveUtils.initDeviceinfo(iff.this.What);
        iff.this.c();
        if (!TextUtils.isEmpty(var1)) {
            if (!var1.startsWith("/") && !var1.endsWith(".mp4")) {
                int var7;
                if (!var1.startsWith("rtmp:") && !var1.startsWith("rtsp:")) {
                    var7 = RdAuth.enableLiveYun();
                    if (var7 == 0) {
                        JSONObject var8 = new JSONObject();

                        try {
                            if (TextUtils.isEmpty(var2)) {
                                var2 = "未知";
                            }

                            com.rd.recorder.dooo.iff var9 = iff.this.is().thing();
                            var8.put("title", var2);
                            var8.put("content", TextUtils.isEmpty(var3) ? var2 : var3);
                            var8.put("encode", "1");
                            int var10 = var9.This() / 1000;
                            var8.put("bitrate", var10);
                            iff.doo var11 = iff.this.Though.i();
                            var8.put("scale", var11.This + "/" + var11.thing);
                            var8.put("uid", var1);
                            var8.put("os", "2");
                            var8.put("device", LiveUtils.getDeviceInfo());
                        } catch (JSONException var13) {
                            var13.printStackTrace();
                        }

                        try {
                            iff.this.What.registerReceiver(iff.this.name, new IntentFilter("thisrdjnirtmp推流地址"));
                        } catch (Exception var12) {
                            var12.printStackTrace();
                        }

                        RdAuth.getUidRtmp(var8.toString());
                    } else if (null != iff.this.in) {
                        if (var7 == 1) {
                            iff.this.in.onRecordFailed(-1, "Uid直播功能已过期,请联系我们");
                        } else {
                            iff.this.in.onRecordFailed(-1, "Uid直播功能未开通,请联系我们");
                        }
                    }
                } else {
                    var7 = RdAuth.enableLiveBase();
                    if (var7 != 0 && RdAuth.enableLiveYun() != 0) {
                        if (null != iff.this.in) {
                            if (var7 == 1) {
                                iff.this.in.onRecordFailed(-1, "Url直播功能已过期,请联系我们");
                            } else {
                                iff.this.in.onRecordFailed(-1, "Url直播功能未开通,请联系我们");
                            }
                        }
                    } else {
                        iff.this.darkness = true;
                        iff.this.Tempest(var1);
                    }
                }
            } else {
                iff.this.thing(var1, var4, var5);
            }
        } else {
            //Log.e("startRecord", "Invali local path or url");
        }

    }

    private void V(String var1) {
        if (!TextUtils.isEmpty(var1)) {
            try {
                JSONObject var2 = new JSONObject(var1);
                if (var2.getInt("code") == 200) {
                    JSONObject var3 = var2.getJSONObject("data");
                    String var4 = var3.getString("liveid");
                    String var5 = var3.getString("rtmpurl");
                    iff.this.darkness = true;
                    if (!TextUtils.isEmpty(var5) && var5.startsWith("rtmp:///live/")) {
                        iff.this.I = "";
                        String var6 = "获取推流地址失败,未绑定域名请联系管理员";
                        iff.this.i(var6);
                    } else {
                        iff.this.I = var3.getString("chatroomid");
                        iff.this.This(var5, var4, iff.this.thing, (String) null);
                    }
                } else {
                    iff.this.This((String) null, (String) null, false, var2.optString("message", ""));
                }
            } catch (JSONException var7) {
                iff.this.This((String) null, var7.getMessage(), false, (String) null);
            }
        }

    }

    void madness() {
        iff.this.there.removeCallbacks(iff.this.rose);
        iff.this.darkness = false;
        if (!iff.this.we) {
            iff.this.we = true;
        }

        if (!iff.this.of && !TextUtils.isEmpty(iff.this.That)) {
            iff.this.s = false;
            iff.this.there.postDelayed(iff.this.rose, 15000L);
            if (iff.this.which) {
                iff.this.which = false;
                if (null != iff.this.in && null != iff.this.What) {
                    iff.this.What.sendBroadcast(forr.of("准备重连!"));
                }

                if (!TextUtils.isEmpty(iff.this.other)) {
                    LiveUtils.setReconnection(iff.this.other);
                }
            }

            iff.this.This(iff.this.That, iff.this.other, false, (String) null);
        } else if (null != iff.this.in && null != iff.this.What) {
            iff.this.thing(-22, "重连失败!");
        }

    }

    private void This(String var1, String var2, boolean var3, String var4) {
        iff.this.That = var1;
        if (!TextUtils.isEmpty(iff.this.That)) {
            iff.this.s = var3;
            iff.this.other = var2;
            iff.this.d();
            iff.this.Tempest(iff.this.That);
            iff.this.we = true;
        } else {
            iff.this.other = "";
            if (null != iff.this.in && null != iff.this.What) {
                iff.this.thing(-24, TextUtils.isEmpty(var4) ? "推流地址异常！" : var4);
            }
        }

    }

    private void i(String var1) {
        iff.this.That = "";
        com.rd.recorder.ifff.doo.This("startLiveByJniHostError--->" + iff.this.other + "---" + var1 + "--->" + iff.this.That);
        iff.this.other = "";
        if (null != iff.this.in && null != iff.this.What) {
            iff.this.thing(-27, var1);
        }

    }

    private void thing(int var1, String var2) {
        iff.this.we = false;
        if (null != iff.this.in && null != iff.this.What) {
            Intent var3 = forr.This(0, 1);
            var3.putExtra("result", var1);
            var3.putExtra("result_info", var2);
            iff.this.What.sendBroadcast(var3);
        }

    }

    private void thing(String var1, String var2, double var3) {
        iff.this.of = true;
        iff.this.other = null;
        iff.this.darkness = false;
        iff.this.which = false;
        iff.this.This(2, var1, var2, var3);
    }

    private void Though(String var1) {
        iff.this.This(1, var1, "", 1.0D);
    }

    private void This(int var1, String var2, String var3, double var4) {
        if (iff.this.yet == 0 && iff.this.Though != null) {
            try {
                if (null == var3) {
                    var3 = "";
                }

                iff.this.Though.This(var1, var2, var3, var4);
            } catch (RecorderStateException var8) {
                if (null != iff.this.in) {
                    iff.this.thing(var8.getResult(), var8.getMessage());
                }

                com.rd.recorder.ifff.doo.This(var8);
            } catch (Exception var9) {
                com.rd.recorder.ifff.doo.This(var9);
            }
        } else if (iff.this.yet == 2 && iff.this.is != null) {
            try {
                iff.this.is.This(var1, var2, var3, var4);
            } catch (RecorderStateException var7) {
                var7.printStackTrace();
            }
        }

    }

    void This(RecorderStateException var1) {
        if (null != var1) {
            if (null != iff.this.in) {
                iff.this.thing(var1.getResult(), var1.getMessage());
            }

            com.rd.recorder.ifff.doo.This(var1);
        }

    }

    public void darkness(boolean var1) {
        if (null != iff.this.Though) {
            iff.this.Though.darkness(var1);
        }

    }

    public boolean yet() {
        return null != iff.this.Though ? iff.this.Though.B() : false;
    }

    private boolean This(boolean var1, boolean var2) {
        if (iff.this.yet == 0 && null != iff.this.Though) {
            iff.this.The(var1);
            if (!iff.this.method() && !iff.this.in()) {
                if (var2) {
                    if (null != iff.this.in) {
                        iff.this.in.onRecordFailed(-7, "直播连接超时!");
                    }

                    return false;
                } else {
                    return false;
                }
            } else {
                return iff.this.Though.f();
            }
        } else {
            return iff.this.yet == 2 && null != iff.this.is ? iff.this.is.thing() : false;
        }
    }

    void there() {
        iff.this.of("reconnect timeout," + classs.thing() / 1000 + "second!");
        iff.this.The(true);
    }

    private void d() {
        iff.this.there.postDelayed(iff.this.call, 10000L);
    }

    private void The(boolean var1) {
        iff.this.there.removeCallbacks(iff.this.call);
        iff.this.we = false;
        iff.this.which = false;
        if (var1) {
            LiveUtils.setLiveEnd(iff.this.other);
            iff.this.This(iff.this.What, "", "");
            iff.this.other = "";
            iff.this.That = "";
            iff.this.I = null;
        } else {
            LiveUtils.setLivePausing(iff.this.other);
        }

    }

    void of(String var1) {
        if (null != iff.this.in && null != iff.this.What) {
            Intent var2 = forr.thing(var1);
            iff.this.What.sendBroadcast(var2);
        }

    }

    finall is() {
        if (null == iff.this.i) {
            iff.this.i = new finall();
        }

        return iff.this.i;
    }

    private void e() {
        try {
            System.loadLibrary("RdBase");
            System.loadLibrary("RdVECore");
            System.loadLibrary("LiveRecorder");
        } catch (UnsatisfiedLinkError var2) {
            var2.printStackTrace();
        } catch (Exception var3) {
            var3.printStackTrace();
        }

    }

    public boolean method() {
        if (iff.this.yet == 0 && null != iff.this.Though) {
            return iff.this.Though.a();
        } else {
            return iff.this.yet == 2 && null != iff.this.is ? iff.this.is.This() : false;
        }
    }

    public boolean in() {
        return null != iff.this.Though ? iff.this.Though.name() : false;
    }

    int t() {
        return Math.min(30, Math.max(iff.this.By, 1)) * 1000000;
    }

    public void Hamlet() {
        if (null != iff.this.Though) {
            iff.this.Though.o();
        }

    }

    public void II() {
        if (null != iff.this.method && iff.this.any) {
            try {
                iff.this.any = false;
                iff.this.method.getContext().getApplicationContext().unregisterReceiver(iff.this.t);
//                //LogUtil.i(iff.this.This, "unRegisterReceiver");
            } catch (Exception var2) {
                var2.printStackTrace();
            }
        }

    }

    public void ii() {
        try {
            iff.this.yet = -1;
            iff.this.acknowledge = false;
            iff.this.c = null;
            iff.this.c = null;
            iff.this.II();
            iff.this.in = null;
            iff.this.any = false;
            if (null != iff.this.is) {
                iff.this.is.of();
                iff.this.is = null;
            }

            if (null != iff.this.Though) {
                iff.this.Though.r();
                iff.this.Though = null;
            }

            iff.this.The(true);
            iff.this.thiss = null;
            iff.this.be = null;
            neww.This((String) null);
            neww.This();
            if (null != iff.this.method) {
                iff.this.method.removeAllViews();
                iff.this.method = null;
            }

            iff.this.h();
            if (null != iff.this.Romeo) {
                iff.this.Romeo.clear();
                iff.this.Romeo = null;
            }

            if (null != iff.this.and) {
                iff.this.and = null;
            }

            iff.this.t = null;
//            //LogUtil.i(iff.this.This, "onExit_over");
            if (null != iff.this.Tempest) {
                iff.this.Tempest = null;
            }

            iff.this.V = false;
            iff.this.k = null;
        } catch (Exception var2) {
            var2.printStackTrace();
        }

        System.gc();
        System.runFinalization();
    }

    public void This(boolean var1, String var2, int var3, int var4, int var5) {
        if (null != iff.this.Though && !iff.this.Though.A()) {
            try {
                iff.this.This(var1, var2, var3, var4, var5, true);
            } catch (RemoteException var8) {
                Intent var7 = forr.darkness(-20, "截图失败");
                iff.this.What.sendBroadcast(var7);
            }
        }

    }

    private void This(boolean var1, String var2, int var3, int var4, int var5, boolean var6) throws RemoteException {
        if (null != iff.this.Though) {
            if (iff.this.Though.A()) {
                throw new RecorderStateException("正在截图中...");
            }

            synchronized (iff.this.Though) {
                iff.this.Though.mine(var1);
                iff.this.Though.of(var2);
                iff.this.Though.From(true);
                iff.this.Though.This(var3, var4, var5, var6);
                if (var1) {
                    iff.this.Though.o();
                }

                iff.this.Though.p();
            }
        }

    }

    void This(Context var1, int var2, RecorderStateException var3) {
        if (var3 != null) {
            if (var3.getResult() == -2) {
                var1.sendBroadcast(forr.This(var3.getMessage()));
            } else {
                Intent var4 = forr.thing();
                var4.putExtra("recorderSourceType", var2);
                var4.putExtra("result", var3.getResult());
                var4.putExtra("result_info", var3.getMessage());
                var1.sendBroadcast(var4);
            }
        }

    }

    void This(final int var1, final String var2) {
        if (null != iff.this.in && iff.this.there != null) {
            iff.this.there.post(new Runnable() {
                public void run() {
                    if (null != iff.this.in) {
                        iff.this.in.onPrepared(var1, var2);
                    }

                }
            });
        }

    }

    public void darkness(String var1) {
        if (!TextUtils.isEmpty(iff.this.other)) {
            File var2 = new File(var1);
            if (var2.exists()) {
                if (var2.length() != 0L) {
                    iff.this.I(var1);
                } else {
                    var2.delete();
                }
            }
        }

    }

    private void This(Context var1, String var2, String var3) {
        SharedPreferences var4 = null;
        if (null != var1) {
            var4 = var1.getSharedPreferences("livingConfig", 0);
        } else if (null != iff.this.What) {
            var4 = iff.this.What.getSharedPreferences("livingConfig", 0);
        }

        if (null != var4) {
            Editor var5 = var4.edit();
            var5.putString("liveidstr", var2);
            var5.putString("rtmpstr", var3);
            var5.commit();
        }
    }

    public boolean What() {
        return null != iff.this.Though ? iff.this.Though.That() : false;
    }

    public void I(final String var1) {
        LiveUtils.getuploadpath(new AsyncHttpResponseHandler(Looper.getMainLooper()) {
            public void onSuccess(String var1x) {
                try {
                    JSONObject var2 = new JSONObject(var1x);
                    if (null != var2 && var2.getInt("code") == 200) {
                        final String var3 = var2.getJSONObject("data").getString("path");
                        ThreadPoolUtils.execute(new Runnable() {
                            public void run() {
                                String var1x = LiveUtils.postFile(var3, var1, iff.this.other);
                                if (!TextUtils.isEmpty(var1x)) {
                                    (new File(var1)).delete();
                                }

                            }
                        });
                    }
                } catch (JSONException var4) {
                    var4.printStackTrace();
                }

            }
        }, iff.this.other);
    }

    void This(final int var1, final int var2) {
        iff.this.Though.post(new Runnable() {
            public void run() {
                if (null != iff.this.t) {
                    iff.this.t.This(iff.this.What, var1, var2);
                }

            }
        });
    }

    public boolean s() {
        return iff.this.is().isEnableLowBeautify();
    }

    public int a() {
        return iff.this.sweet;
    }

    private boolean f() {
        if (null != iff.this.Though) {
            return iff.this.Though instanceof thisss;
        } else {
            return CoreUtils.hasJELLY_BEAN_MR2();
        }
    }

    public void name() {
        iff.this.This(true, false);
    }

    public boolean That() {
        return null != iff.this.Though && iff.this.Though instanceof thisss ? true : CoreUtils.hasJELLY_BEAN_MR2();
    }

    void This(RdMediaPlayer var1) {
        if (null != var1) {
            if (null == iff.this.Romeo) {
                iff.this.Romeo = new ArrayList();
            }

            if (!iff.this.Romeo.contains(var1)) {
                iff.this.Romeo.add(var1);
                iff.this.g();
            }
        }

    }

    void thing(RdMediaPlayer var1) {
        if (null != var1 && null != iff.this.Romeo && iff.this.Romeo.contains(var1)) {
            iff.this.Romeo.remove(var1);
            iff.this.g();
        }

    }

    private void g() {
        iff.this.and = new RdMediaPlayer[iff.this.Romeo.size()];
        iff.this.Romeo.toArray(iff.this.and);
        if (null != iff.this.Though) {
            iff.this.Though.C();
        }

        if (null != iff.this.Though && iff.this.Though instanceof thisss) {
            iff.this.Though.Hamlet();
        }

    }

    RdMediaPlayer[] which() {
        return iff.this.and;
    }

    public void I(boolean var1) {
        iff.this.Juliet = var1;
        if (null != iff.this.Though) {
            iff.this.Though.The(iff.this.Juliet);
        }

    }

    public boolean we() {
        return iff.this.Juliet;
    }

    public void thing(int var1) {
        if (iff.this.Juliet) {
            iff.this.b = Math.min(100, Math.max(0, var1));
            if (null != iff.this.Though) {
                iff.this.Though.of(iff.this.b);
            }
        }

    }

    public int call() {
        return iff.this.b;
    }

    IRecorderTextureCallBack rose() {
        return iff.this.d;
    }

    IRecorderPreivewCallBack By() {
        return iff.this.c;
    }

    public void This(IRecorderPreivewCallBack var1) {
        iff.this.c = var1;
    }

    public void This(IRecorderTextureCallBack var1) {
        iff.this.d = var1;
    }

    public void acknowledge(boolean var1) {
        iff.this.acknowledge = var1;
    }

    public int acknowledge(String var1) {
        return Recorder.apiRDVideoEncypt(var1);
    }

    public int mine(String var1) {
        return Recorder.apiIsRDEncyptVideo(var1);
    }

    void This(final int var1, final int var2, final String var3) {
        if (null != iff.this.in && iff.this.Though != null) {
            iff.this.Though.post(new Runnable() {
                public void run() {
                    if (null != iff.this.t) {
                        if (var1 == 2) {
                            iff.this.t.I((Context) null, var2, var3);
                        } else if (var1 == 1) {
                            iff.this.t.From((Context) null, var2, var3);
                        }
                    }

                }
            });
        }

    }

    public void mine(boolean var1) {
        iff.this.mine = var1;
    }

    private void h() {
        iff.this.From = null;
        iff.this.The = 0.0F;
    }

    public void This(RectF var1) {
        if (null != var1 && var1.width() > 0.0F && var1.height() > 0.0F) {
            iff.this.From = new RectF();
            iff.this.From.set(var1.left, var1.top, var1.width(), var1.height());
        } else {
            iff.this.From = null;
        }

        if (null != iff.this.Though && iff.this.Though instanceof thisss) {
            ((thisss) iff.this.Though).H();
        }

    }

    public void This(float var1) {
        iff.this.The = var1;
    }

    public int any() {
        return null != iff.this.Though ? iff.this.Though.h() : 0;
    }

    public int other() {
        return null != iff.this.Though ? iff.this.Though.k() : 0;
    }

    public boolean of(int var1) {
        return null != iff.this.Though ? iff.this.Though.thing(var1) : false;
    }

    public int word() {
        return null != iff.this.Though ? iff.this.Though.j() : 0;
    }

    public boolean This(ArrayList<RectF> var1) {
        if (null != var1) {
            int var2 = var1.size();
            iff.this.Tempest = new float[var2 * 4];

            for (int var3 = 0; var3 < var2; ++var3) {
                RectF var4 = (RectF) var1.get(var3);
                if (null != var4 && !var4.isEmpty()) {
                    int var5 = var3 * 4;
                    iff.this.Tempest[var5 + 0] = var4.left;
                    iff.this.Tempest[var5 + 1] = var4.top;
                    iff.this.Tempest[var5 + 2] = var4.right;
                    iff.this.Tempest[var5 + 3] = var4.bottom;
                }
            }
        } else {
            iff.this.Tempest = null;
        }

        return true;
    }

    public boolean From(boolean var1) {
        iff.this.V = var1;
        return true;
    }

    public IRecorderSourceCustom thing(Context var1) {
        if (iff.this.yet != -1 && iff.this.yet != 2) {
            iff.this.This(-202, (String) null);
            return null;
        } else {
            boolean var2 = iff.this.yet == -1;
            iff.this.yet = 2;

            casee var3;
            try {
                if (null == iff.this.is) {
                    iff.this.is = new casee(var1);
                }

                var3 = iff.this.is;
            } finally {
                if (var2) {
                    iff.this.This(1, (String) null);
                }

            }

            return var3;
        }
    }

    public static iff would() {
        if (null == e) {
            e = new iff();
        }

        return e;
    }

    public ICameraPreviewer smell() {
        return CoreUtils.hasJELLY_BEAN_MR2() ? new voidd() : null;
    }

    AudioFilter as() {
        return iff.this.f;
    }

    public void This(AudioFilter var1) {
        iff.this.f = var1;
        if (null != iff.this.Though) {
            iff.this.Though.This(var1);
        }

    }

    public boolean darkness(int var1) {
        iff.this.g = var1;
        return null != iff.this.Though ? iff.this.Though.darkness(iff.this.g) : false;
    }

    int sweet() {
        return iff.this.g;
    }

    Map<String, String> Romeo() {
        return iff.this.h;
    }

    public String This(Context var1, String var2) {
        Object var3 = null;

        String var5;
        try {
            String var4;
            if (TextUtils.isEmpty(var2)) {
                var4 = null;
                return var4;
            }

            if (!TextUtils.isEmpty((CharSequence) iff.this.j.get(var2.hashCode()))) {
                var4 = (String) iff.this.j.get(var2.hashCode());
                return var4;
            }

            if (var2.startsWith("asset://") && var1 != null) {
                if (var2.startsWith("asset:///")) {
                    var4 = var2.replace("asset:///", "");
                } else {
                    var4 = var2.replace("asset://", "");
                }

                var3 = var1.getAssets().open(var4);
            } else {
                var3 = new FileInputStream(var2);
            }

            if (((InputStream) var3).available() <= 0) {
                var4 = null;
                return var4;
            }

            var4 = String.valueOf(111 + iff.this.h.size());
            iff.this.h.put(var4, var2);
            iff.this.j.put(var2.hashCode(), var4);
            var5 = var4;
        } catch (FileNotFoundException var20) {
            return null;
        } catch (IOException var21) {
            return null;
        } finally {
            if (null != var3) {
                try {
                    ((InputStream) var3).close();
                } catch (IOException var19) {
                }
            }

        }

        return var5;
    }

    public boolean From(String var1) {
        if (!TextUtils.isEmpty(var1) && iff.this.h.containsValue(var1)) {
            String var2 = (String) iff.this.h.get(var1);
            iff.this.h.remove(var1);
            if (!TextUtils.isEmpty(var2)) {
                iff.this.j.remove(var2.hashCode());
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean and() {
        iff.this.h.clear();
        iff.this.j.clear();
        return true;
    }

    public void The(String var1) {
        iff.this.k = var1;
    }

    public static class doo {
        public int This;
        public int thing;

        public doo(int var1, int var2) {
            this.This = var1;
            this.thing = var2;
        }

        public boolean equals(Object var1) {
            if (!(var1 instanceof iff.doo)) {
                return false;
            } else {
                iff.doo var2 = (iff.doo) var1;
                return this.This == var2.This && this.thing == var2.thing;
            }
        }

        public int hashCode() {
            return this.This * 32713 + this.thing;
        }
    }
}
