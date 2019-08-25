package com.rd.recorder;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.hardware.Camera.AutoFocusCallback;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Face;
import android.hardware.Camera.FaceDetectionListener;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera.Size;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Message;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.util.Log;
import android.view.OrientationEventListener;
import android.view.View;
import android.widget.FrameLayout;

import com.rd.lib.utils.CoreUtils;
//import com.rd.lib.utils.////LogUtil;
import com.rd.recorder.api.AudioFilter;

import java.io.IOException;
import java.util.List;

abstract class charr extends FrameLayout implements Callback {
    private com.rd.recorder.dooo.iff Hamlet;
    protected Camera This;
    protected int thing;
    protected boolean of;
    protected Recorder darkness;
    private charr.doo II;
    private boolean ii;
    private String What = "none";
    protected String I = "";
    private Handler s;
    View acknowledge;
    protected OSDBuilder mine;
    protected int From = 0;
    protected ICameraZoomHandler The;
    private int[] a = null;
    protected boolean Tempest = true;
    protected boolean V = false;
    protected int i = 90;
    private constt name;
    private boolean That = true;
    protected Runnable Though;
    private boolean which;
    private boolean we;
    private boolean call;
    protected charr.intt thiss;
    protected Bitmap be;
    private charr.iff rose;
    protected Runnable madness;
    Runnable yet;
    protected boolean there;
    private boolean By;
    private boolean any;
    private int other;
    private int word;
    private Handler would;
    protected boolean is;
    private boolean smell;
    private boolean as;
    private boolean sweet;
    protected boolean method;
    int in;
    private charr.tryy Romeo;
    protected charr.forr t;
    private com.rd.recorder.tryy.doo and;
    private charr.neww Juliet;
    private int b;
    private int var3;
    private int var4;

    protected abstract void t();

    protected abstract void Hamlet();

    public boolean II() {
        return charr.this.e() % 180 != 0;
    }

    public void ii() {
        if (null != charr.this.mine) {
            charr.this.mine.onOriChange(charr.this.acknowledge);
        }

    }

    public void What() {
        if (null != charr.this.mine) {
            charr.this.mine.This(charr.this.acknowledge, charr.this.II());
        }

        if (null != charr.this.Romeo) {
            charr.this.Romeo.This();
        }

    }

    protected abstract com.rd.recorder.iff.doo i();

    public charr(Context var1) {
        super(var1);
        charr.this.Though = new Runnable() {
            public void run() {
                charr.this.What();
                charr.this.would();
            }
        };
        charr.this.which = false;
        charr.this.we = false;
        charr.this.call = false;
        charr.this.thiss = null;
        charr.this.be = null;
        charr.this.madness = new Runnable() {
            public void run() {
                com.rd.recorder.iff.would().I();
            }
        };
        charr.this.yet = new Runnable() {
            public void run() {
                charr.this.smell();
            }
        };
        charr.this.there = false;
        charr.this.By = false;
        charr.this.any = false;
        charr.this.other = 100;
        charr.this.word = 101;
        charr.this.would = new Handler() {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 100:
                        try {
                            charr.this.darkness.Tempest();
                            charr.this.any = false;
                            charr.this.of = true;
                        } catch (RecorderStateException var3) {
                            var3.printStackTrace();
                            Log.e("CameraCoderBaseView", "startRecord", var3);
                            com.rd.recorder.iff.would().This(var3);
                        }
                        break;
                    case 101:
                        charr.this.darkness.of(true);
                        charr.this.darkness.thing(false);
                        charr.this.darkness.I(true);
                        charr.this.II = null;
                        com.rd.recorder.iff.would().This(new RecorderStateException(-3, "Audio recorder start failed!"));
                }

            }
        };
        charr.this.smell = false;
        charr.this.as = false;
        charr.this.sweet = true;
        charr.this.method = false;
        charr.this.in = 0;
        charr.this.t = new charr.forr();
        charr.this.and = new com.rd.recorder.tryy.doo() {
            public void This() {
                if (com.rd.recorder.iff.would().method()) {
                    if (charr.this.call) {
                        com.rd.recorder.iff.would().Hamlet();
                    }
                } else if (charr.this.we) {
                    com.rd.recorder.iff.would().Hamlet();
                }

            }
        };
        charr.this.b = 0;
        charr.this.setBackgroundColor(0);
        charr.this.bringToFront();
        charr.this.That = charr.this instanceof thisss;
        if (com.rd.recorder.iff.would().mine) {
            charr.this.Juliet = new charr.neww(var1.getApplicationContext(), 3);
        }

        charr.this.we = com.rd.recorder.iff.would().is().isEnableAutoFocus();
        charr.this.call = com.rd.recorder.iff.would().is().isEnableAutoFocusRecording();
        charr.this.which = charr.this.we || charr.this.call;
        charr.this.any = false;
        charr.this.thiss = new charr.intt();
        if (charr.this.That) {
            charr.this.a = new int[]{1280, 720};
        } else {
            charr.this.a = new int[]{640, 480};
        }

        charr.this.s = new Handler(charr.this);
        charr.this.darkness = new Recorder(var1, 0, charr.this.s);
        charr.this.name = new constt(charr.this.thiss);
        if (charr.this.call() > 1) {
            if (com.rd.recorder.iff.would().is().isEnableFront()) {
                charr.this.thing = 1;
            } else {
                charr.this.thing = 0;
            }
        } else {
            charr.this.thing = 0;
        }

    }

    public void s() {
        com.rd.recorder.neww.This();
    }

    public void This(ICameraZoomHandler var1) {
        charr.this.The = var1;
    }

    public boolean a() {
        return null == charr.this.darkness ? false : charr.this.darkness.mine();
    }

    public boolean name() {
        if (null != charr.this.II) {
            return charr.this.II.of();
        } else {
            return null == charr.this.darkness ? false : charr.this.darkness.The();
        }
    }

    public boolean That() {
        return null == charr.this.darkness ? false : charr.this.darkness.V();
    }

    protected abstract void thing(boolean var1);

    protected com.rd.recorder.dooo.iff which() {
        if (null == charr.this.Hamlet) {
            charr.this.Hamlet = com.rd.recorder.iff.would().is().thing();
        }

        return charr.this.Hamlet;
    }

    void we() {
        charr.this.Hamlet = null;
    }

    @TargetApi(9)
    public int call() {
        return CoreUtils.hasFroyo() ? Camera.getNumberOfCameras() : 1;
    }

    protected void rose() {
        try {
            charr.this.Hamlet = null;
            if (CoreUtils.hasFroyo()) {
                charr.this.This = Camera.open(charr.this.thing);
            } else {
                charr.this.This = Camera.open();
            }

            charr.this.other();
            charr.this.any();
            if (charr.this.The != null) {
                charr.this.The.setMainCamera(charr.this.This);
                charr.this.The.initializeZoom();
            }
        } catch (Exception var2) {
            charr.this.This = null;
            com.rd.recorder.iff.would().This(charr.this.getContext(), 0, new RecorderStateException(-2, var2.getMessage()));
        }

    }

    protected abstract void By();

    protected abstract void any() throws IOException;

    protected void other() {
        charr.this.word();
        charr.this.l();
        com.rd.recorder.dooo.iff var1 = charr.this.which();
        com.rd.recorder.dooo.iff var2 = charr.this.which();
        var2.This(var1.From(), var1.The(), false);
        var2.thing(var1.Tempest());
        var2.thing(Math.min(30, var2.thing()));
        var2.of(var1.darkness(), var2.I());
        charr.this.darkness.This(var2);
        charr.this.darkness.darkness(com.rd.recorder.iff.would().is().isEnableHW());
        charr.this.darkness.This(com.rd.recorder.iff.would().is().This());
        charr.this.darkness.darkness(charr.this.e());
    }

    protected void word() {
        charr.this.which();
        int var1 = charr.this.a[0];
        int var2 = charr.this.a[1];

        Camera var10002;
        Parameters var3;
        Size var5;
        try {
            var3 = charr.this.This.getParameters();
            var3.setRecordingHint(com.rd.recorder.iff.would().is().isEnableRecordingHint());
            Size var4 = null;
            if (!com.rd.recorder.iff.would().is().isEnableLowPreview() && !com.rd.recorder.iff.would().s()) {
                var10002 = charr.this.This;
                var10002.getClass();
                var5 = var10002.new Size(charr.this.Hamlet.From(), charr.this.Hamlet.The());
                com.rd.recorder.ifff.iff.This(var5, var3.getSupportedPreviewSizes());
                charr.this.Hamlet.thing(var5.width, var5.height);
                var3.setPreviewSize(charr.this.Hamlet.From(), charr.this.Hamlet.The());
            } else {
                var4 = This(charr.this.This, var3.getSupportedPreviewSizes());
                if (null != var4) {
                    var3.setPreviewSize(var4.width, var4.height);
                    charr.this.Hamlet.thing(var4.width, var4.height);
                } else {
                    var3.setPreviewSize(var1, var2);
                    charr.this.Hamlet.thing(var1, var2);
                }
            }

            charr.this.This.setParameters(var3);
        } catch (Exception var7) {
            var7.printStackTrace();
            com.rd.recorder.ifff.doo.This(charr.this.toString() + "preparePreview-Exception" + var7.getMessage() + "..");
            ////LogUtil.e("CameraCoderBaseView", "preparePreview->" + var7.getMessage() + "..");
            var10002 = charr.this.This;
            var10002.getClass();
            var5 = var10002.new Size(var1, var2);
            var3 = charr.this.This.getParameters();
            var3.setRecordingHint(com.rd.recorder.iff.would().is().isEnableRecordingHint());
            Size var6 = null;
            if (!com.rd.recorder.iff.would().is().isEnableLowPreview() && !com.rd.recorder.iff.would().s()) {
                com.rd.recorder.ifff.iff.This(var5, var3.getSupportedPreviewSizes());
                var3.setPreviewSize(var5.width, var5.height);
                charr.this.Hamlet.thing(var5.width, var5.height);
            } else {
                var6 = This(charr.this.This, var3.getSupportedPreviewSizes());
                if (null != var6) {
                    var3.setPreviewSize(var6.width, var6.height);
                    charr.this.Hamlet.thing(var6.width, var6.height);
                } else {
                    com.rd.recorder.ifff.iff.This(var5, var3.getSupportedPreviewSizes());
                    var3.setPreviewSize(var5.width, var5.height);
                    charr.this.Hamlet.thing(var5.width, var5.height);
                }
            }

            charr.this.This.setParameters(var3);
        }

        if (CoreUtils.hasFroyo()) {
            CameraInfo var8 = new CameraInfo();
            Camera.getCameraInfo(charr.this.thing, var8);
            charr.this.Hamlet.thing(var8.facing == 1);
        } else {
            charr.this.Hamlet.thing(false);
        }

        charr.this.thing(com.rd.recorder.iff.would().is().isEnableBeautify());
        com.rd.recorder.iff.would().I();
    }

    static Size This(Camera var0, List<Size> var1) {
        int var2 = var1.size();
        var0.getClass();
        Size var3 = var0.new Size(640, 480);

        for (int var4 = 0; var4 < var2; ++var4) {
            Size var5 = (Size) var1.get(var4);
            if (var5.width == 640 && var5.height == 360) {
                var3.height = var5.height;
                break;
            }
        }

        return var3;
    }

    public void would() {
        com.rd.recorder.dooo.iff var1 = charr.this.which();
        int var2 = charr.this.The();
        if (var2 % 180 != 0) {
            com.rd.recorder.neww.This(charr.this.getContext(), charr.this.thing, charr.this.e(), var1.The(), var1.From());
        } else {
            com.rd.recorder.neww.This(charr.this.getContext(), charr.this.thing, charr.this.e(), var1.From(), var1.The());
        }

    }

    public boolean smell() {
        try {
            if (null != charr.this.This) {
                charr.this.would();
                if (!charr.this.By) {
                    try {
                        charr.this.This.setFaceDetectionListener(charr.this.name);
                        charr.this.This.startFaceDetection();
                        charr.this.By = true;
                        charr.this.there = true;
                        charr.this.rose = new charr.iff();
                    } catch (Exception var2) {
                        var2.printStackTrace();
                        charr.this.By = false;
                        charr.this.there = false;
                    }
                }
            }
        } catch (Exception var3) {
            var3.printStackTrace();
            charr.this.By = false;
            charr.this.there = false;
        }

        return charr.this.there;
    }

    protected boolean as() {
        if (null != charr.this.This && charr.this.By && charr.this.there) {
            try {
                charr.this.This.stopFaceDetection();
            } catch (Exception var2) {
                var2.printStackTrace();
            }

            charr.this.This.setFaceDetectionListener((FaceDetectionListener) null);
        }

        charr.this.By = false;
        charr.this.method();
        charr.this.s();
        return true;
    }

    protected abstract void method();

    public int sweet() {
        if (null == charr.this.darkness) {
            return -1;
        } else if (!charr.this.darkness.mine()) {
            return -2;
        } else {
            return charr.this.darkness.V() ? -3 : charr.this.darkness.i();
        }
    }

    public int Romeo() {
        if (null == charr.this.darkness) {
            return -1;
        } else if (!charr.this.darkness.mine()) {
            return -2;
        } else {
            return !charr.this.darkness.V() ? -3 : charr.this.darkness.Though();
        }
    }

    public void This(int var1, String var2, String var3, double var4) throws RecorderStateException {
        charr.this.darkness.This(var1);
        if (charr.this.darkness.The()) {
            throw new RecorderStateException(-4, "录制准备中..");
        } else if (charr.this.darkness.mine()) {
            throw new RecorderStateException(-4, "录制进行中..");
        } else if (var1 != 1 || !TextUtils.isEmpty(var2) && var2.startsWith("rtmp")) {
            if (!charr.this.of && !charr.this.b()) {
                charr.this.of = false;
            }

            if (var1 == 1 && CoreUtils.checkNetworkInfo(charr.this.getContext()) == 0) {
                throw new RecorderStateException(-6, "无网络连接!");
            } else {
                charr.this.darkness.This(var2, var3, var4);
                charr.this.darkness.darkness(charr.this.e());
                charr.this.any = true;
                if (charr.this.V) {
                    charr.this.and();
                    charr.this.This();
                }

            }
        } else {
            throw new RecorderStateException(-9, "直播地址无效!");
        }
    }

    protected abstract void and();

    public void Juliet() {
        if (charr.this.any) {
            try {
                charr.this.This();
            } catch (RecorderStateException var2) {
                var2.printStackTrace();
            }
        }

        charr.this.u();
    }

    private void This() throws RecorderStateException {
        if (charr.this.V) {
            if (null != charr.this.darkness) {
                charr.this.darkness.of(false);
                charr.this.darkness.thing(true);
            }

            if (null != com.rd.recorder.iff.would().is().This() && charr.this.II == null) {
                try {
                    if (null != charr.this.darkness) {
                        charr.this.darkness.thing(true);
                    }

                    charr.this.II = new charr.doo();
                    charr.this.II.This(com.rd.recorder.iff.would().is().This());
                    charr.this.II.This();
                    charr.this.would.removeMessages(100);
                    charr.this.would.obtainMessage(100).sendToTarget();
                } catch (Exception var2) {
                    charr.this.darkness.I(true);
                    charr.this.II = null;
                    if (null != charr.this.darkness) {
                        charr.this.darkness.thing(false);
                    }

                    throw new RecorderStateException(-3, "Audio recorder start failed!！", var2);
                }
            } else {
                charr.this.would.removeMessages(100);
                charr.this.would.obtainMessage(100).sendToTarget();
            }
        }

    }

    protected abstract boolean b();

    protected abstract boolean c();

    public boolean d() {
        charr.this.Hamlet = charr.this.which();
        return charr.this.Hamlet.Tempest();
    }

    public void This(int var1) {
        if (!charr.this.darkness.mine() && charr.this.From != var1) {
            charr.this.From = var1;
            if (null != charr.this.mine) {
                charr.this.mine.This(charr.this.From, charr.this.acknowledge);
            }
        }

    }

    public int e() {
        return (charr.this.From + charr.this.The()) % 360;
    }

    public boolean f() {
        if (null != charr.this.II) {
            charr.this.II.thing();
            charr.this.II = null;
        }

        charr.this.darkness.of(true);
        if (!charr.this.darkness.mine()) {
            return false;
        } else {
            if (null != charr.this.This) {
                charr.this.This.addCallbackBuffer((byte[]) null);
            }

            charr.this.of = false;
            return charr.this.darkness.I(true);
        }
    }

    protected boolean g() {
        try {
            if (charr.this.The != null) {
                charr.this.The.setZoomState(0);
            }

            return true;
        } catch (Exception var2) {
            return false;
        }
    }

    int h() {
        if (null != charr.this.This) {
            Parameters var1 = charr.this.This.getParameters();
            if (null != var1) {
                return var1.getMinExposureCompensation();
            }
        }

        return 0;
    }

    int j() {
        if (null != charr.this.This) {
            Parameters var1 = charr.this.This.getParameters();
            if (null != var1) {
                return var1.getExposureCompensation();
            }
        }

        return 0;
    }

    boolean thing(int var1) {
        if (null != charr.this.This) {
            com.rd.recorder.iff.would().is().setExposureCompensation(var1);
            com.rd.recorder.ifff.iff.This(charr.this.This, var1);
        }

        return false;
    }

    int k() {
        if (null != charr.this.This) {
            Parameters var1 = charr.this.This.getParameters();
            if (null != var1) {
                return var1.getMaxExposureCompensation();
            }
        }

        return 0;
    }

    @SuppressLint({"NewApi"})
    protected boolean l() {
        if (null == charr.this.This) {
            ////LogUtil.i("CameraCoderBaseView", "The Camera is closed the time!");
            return false;
        } else {
            try {
                Parameters var1 = charr.this.This.getParameters();
                var1.set("max-num-detected-faces-hw", 2);
                com.rd.recorder.ifff.iff.This(var1, 30000);
                var1.setRecordingHint(com.rd.recorder.iff.would().is().isEnableRecordingHint());
                List var2 = var1.getSupportedFocusModes();
                if (com.rd.recorder.ifff.iff.This("auto", var2)) {
                    var1.setFocusMode("auto");
                } else if (com.rd.recorder.ifff.iff.This("continuous-video", var2)) {
                    var1.setFocusMode("continuous-video");
                }

                var1.setWhiteBalance("auto");
                if (charr.this.d()) {
                    String var3 = var1.get("auto-exposure-values");
                    if (var3 != null && var3.indexOf("spot-metering") >= 0) {
                        var1.set("auto-exposure", "spot-metering");
                    }
                }

                if (var1.isZoomSupported() && null != charr.this.The) {
                    var1.setZoom(charr.this.The.getZoomValue());
                }

                List var6 = var1.getSupportedColorEffects();
                if (com.rd.recorder.ifff.iff.This(charr.this.What, var6)) {
                    var1.setColorEffect(charr.this.What);
                }

                var1.setFlashMode(charr.this.ii ? "torch" : "off");
                var1.set("max-num-detected-faces-hw", 2);
                boolean var4 = com.rd.recorder.iff.would().is().isToggleVideoStabilization();
                if (var4 && var1.isVideoStabilizationSupported()) {
                    var1.setVideoStabilization(true);
                }

                com.rd.recorder.ifff.iff.This(charr.this.This, com.rd.recorder.iff.would().is().getExposureCompensation());
                charr.this.This.setParameters(var1);
                return true;
            } catch (Exception var5) {
                com.rd.recorder.ifff.doo.This("setCameraParameters->" + var5.getMessage() + "..");
                return false;
            }
        }
    }

    public boolean of(boolean var1) {
        charr.this.ii = var1;
        if (charr.this.This != null) {
            try {
                Parameters var2 = charr.this.This.getParameters();
                if (com.rd.recorder.ifff.iff.This("torch", var2.getSupportedFlashModes())) {
                    var2.setFlashMode(charr.this.ii ? "torch" : "off");
                    charr.this.This.setParameters(var2);
                }
            } catch (Exception var3) {
                ////LogUtil.e("CameraCoderBaseView", "setFlashMode->" + var3.getMessage() + "..");
                var3.printStackTrace();
            }
        }

        return true;
    }

    public boolean m() {
        return charr.this.ii;
    }

    public abstract List<String> n();

    public void thing(String var1) {
        charr.this.What = var1;
        if (null != charr.this.This) {
            try {
                Parameters var2 = charr.this.This.getParameters();
                List var3 = var2.getSupportedColorEffects();
                if (com.rd.recorder.ifff.iff.This(charr.this.What, var3)) {
                    ////LogUtil.i("CameraCoderBaseView", "setColorEffect:" + charr.this.What);
                    var2.setColorEffect(charr.this.What);
                }

                charr.this.This.setParameters(var2);
            } catch (Exception var4) {
                var4.printStackTrace();
            }
        }

    }

    public void o() {
        charr.this.This(charr.this.getWidth() / 2, charr.this.getHeight() / 2);
    }

    public void This(int var1, int var2) {
        var3 = var1;
        var4 = var2;
        if (0 >= var1 || var1 >= charr.this.getWidth() || 0 >= var2 || var2 >= charr.this.getHeight()) {
            var3 = charr.this.getWidth() / 2;
            var4 = charr.this.getHeight() / 2;
        }

        charr.this.post(new Runnable() {
            public void run() {
                charr.this.This((float) var3, (float) var4);
            }
        });
    }

    protected void This(float var1, float var2) {
        if (null != charr.this.This) {
            if (!charr.this.Hamlet.Tempest()) {
                try {
                    Parameters var3 = charr.this.This.getParameters();
                    if (var3.getFocusMode().equals("auto")) {
                        charr.this.This.autoFocus(new AutoFocusCallback() {
                            public void onAutoFocus(boolean var1, Camera var2) {
                            }
                        });
                        return;
                    }

                    var3 = null;
                } catch (Exception var4) {
                }
            }

            charr.this.t.thing = false;
        }

    }

    protected abstract void p();

    public void darkness(boolean var1) {
        charr.this.smell = var1;
        charr.this.darkness.setAudioMute(var1);
    }

    public void I(boolean var1) {
        charr.this.darkness.setAudioMute(var1);
    }

    protected abstract void q();

    public void r() {
        if (null != charr.this.II) {
            charr.this.II.thing();
            charr.this.II = null;
        }

        if (null != charr.this.darkness) {
            charr.this.darkness.This();
        }

        charr.this.q();
        if (null != charr.this.rose && null != charr.this.thiss) {
            charr.this.thiss.removeCallbacks(charr.this.rose);
            charr.this.rose = null;
        }

        charr.this.removeAllViews();
        charr.this.Hamlet = null;
        charr.this.v();
        com.rd.recorder.tryy.This(charr.this.getContext()).This();
        if (null != charr.this.Juliet) {
            charr.this.Juliet.disable();
            charr.this.Juliet = null;
        }

        ////LogUtil.i("onPause", charr.this.toString());
    }

    public void acknowledge(boolean var1) {
        charr.this.as = var1;
        if (charr.this.as) {
            charr.this.u();
        } else {
            charr.this.v();
        }

    }

    void u() {
        charr.this.v();
        charr.this.mine = com.rd.recorder.iff.would().This(charr.this.getContext());
        if (null != charr.this.mine) {
            charr.this.sweet = true;
        } else {
            charr.this.sweet = false;
            charr.this.mine = com.rd.recorder.iff.would().Though();
        }

        if (null != charr.this.mine) {
            charr.this.mine.This(charr.this.That);
            charr.this.acknowledge = charr.this.mine.This(charr.this, charr.this.II(), charr.this.From);
            charr.this.Romeo = new charr.tryy();
            charr.this.mine.This(charr.this.Romeo);
        }

    }

    void v() {
        if (charr.this.mine != null) {
            charr.this.mine.This(charr.this.acknowledge, charr.this, charr.this.Romeo);
            if (charr.this.sweet) {
                charr.this.acknowledge = null;
                charr.this.mine.cleanUp();
                charr.this.mine = null;
            }
        }

        charr.this.sweet = true;
        if (null != charr.this.darkness) {
            charr.this.darkness.updateOSD((Bitmap) null, -1.0F, -1.0F, -1.0F, -1.0F);
        }

    }

    public void w() {
        if (null != charr.this.thiss) {
            charr.this.thiss.removeCallbacks(charr.this.yet);
        }

        if (charr.this.This != null) {
            charr.this.as();
            charr.this.This.setPreviewCallback((PreviewCallback) null);
            charr.this.This.setPreviewCallbackWithBuffer((PreviewCallback) null);
            if (charr.this.method) {
                charr.this.This.stopPreview();
                charr.this.method = false;
            }

            charr.this.This.release();
            charr.this.This = null;
        }

        charr.this.By = false;
    }

    public boolean handleMessage(Message var1) {
        if (var1.what == 1) {
            if (!charr.this.darkness.mine() && null != charr.this.II) {
                charr.this.II.thing();
                charr.this.II = null;
            }

            return true;
        } else {
            return false;
        }
    }

    public int The() {
        return com.rd.recorder.ifff.iff.This(charr.this.getContext(), charr.this.thing);
    }

    public String x() {
        synchronized (charr.this) {
            return charr.this.t.of;
        }
    }

    public void of(String var1) {
        if (TextUtils.isEmpty(var1)) {
            charr.this.t.of = com.rd.recorder.ifff.forr.thing("jpg");
        } else {
            charr.this.t.of = var1;
        }

    }

    public void This(int var1, int var2, int var3, boolean var4) {
        charr.this.t.darkness = var1;
        charr.this.t.I = var2;
        charr.this.t.acknowledge = var3;
        charr.this.t.mine = var4;
    }

    public boolean y() {
        return charr.this.t.thing;
    }

    public void mine(boolean var1) {
        charr.this.t.thing = var1;
    }

    public boolean z() {
        return charr.this.t.This;
    }

    public void From(boolean var1) {
        charr.this.t.This = var1;
    }

    public boolean A() {
        return charr.this.t.This();
    }

    protected boolean B() {
        return charr.this.smell;
    }

    public void The(boolean var1) {
        if (null != charr.this.darkness) {
            charr.this.darkness.enableMixAudio(var1);
        }

    }

    public void of(int var1) {
        if (null != charr.this.darkness) {
            charr.this.darkness.of(var1);
        }

    }

    public void This(AudioFilter var1) {
        if (null != charr.this.darkness && null != var1) {
            charr.this.darkness.setAudioFilter(var1.ordinal());
        }

    }

    public boolean darkness(int var1) {
        if (null != charr.this.darkness) {
            return charr.this.darkness.setAudioNsLevel(var1) >= 0;
        } else {
            return false;
        }
    }

    public void C() {
        RdMediaPlayer[] var1 = com.rd.recorder.iff.would().which();
        if (null != var1 && null != charr.this.darkness) {
            charr.this.darkness.onBind(var1);
        }

    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (charr.this.which) {
            com.rd.recorder.tryy.This(charr.this.getContext()).of();
            com.rd.recorder.tryy.This(charr.this.getContext()).This((com.rd.recorder.tryy.doo) null);
        }

        if (null != charr.this.Juliet) {
            charr.this.Juliet.disable();
        }

    }

    protected void onWindowVisibilityChanged(int var1) {
        super.onWindowVisibilityChanged(var1);
        if (var1 == 0) {
            if (null != charr.this.Juliet) {
                charr.this.Juliet.enable();
            }

            if (charr.this.which) {
                com.rd.recorder.tryy.This(charr.this.getContext()).This(charr.this.and);
                com.rd.recorder.tryy.This(charr.this.getContext()).thing();
            }
        } else {
            if (null != charr.this.Juliet) {
                charr.this.Juliet.disable();
            }

            if (charr.this.which) {
                com.rd.recorder.tryy.This(charr.this.getContext()).This((com.rd.recorder.tryy.doo) null);
                com.rd.recorder.tryy.This(charr.this.getContext()).of();
            }
        }

    }

    private class neww extends OrientationEventListener {
        int This = -1;
        private int of;
        private int darkness = 0;

        public neww(Context var2, int var3) {
            super(var2, var3);
        }

        private int This() {
            this.This = com.rd.recorder.ifff.iff.This(this.of, this.This);
            this.darkness = com.rd.recorder.ifff.iff.This(charr.this.getContext().getApplicationContext());
            int var1 = this.This + this.darkness;
            return var1 % 360;
        }

        public void onOrientationChanged(int var1) {
            if (var1 != -1) {
                this.of = var1;
                this.This();
                if (charr.this.b != this.darkness) {
                    if (!charr.this.a()) {
                        ////LogUtil.i("change", var1 + "---tdisplayRotation--" + charr.this.b);
                        com.rd.recorder.iff.would().of();
                    }

                    charr.this.b = this.darkness;
                } else {
                    int var2 = charr.this.b + var1;
                    if (charr.this.b == 0) {
                        if (var1 >= 30 && var1 <= 325) {
                            com.rd.recorder.neww.This(false);
                        } else {
                            com.rd.recorder.neww.This(true);
                        }
                    } else if (Math.abs(var2 - 360) > 35) {
                        com.rd.recorder.neww.This(false);
                    } else {
                        com.rd.recorder.neww.This(true);
                    }
                }

            }
        }
    }

    protected class doo extends Thread {
        private AudioRecord acknowledge = null;
        private Boolean mine = false;
        private int From = 0;
        private final String The = "AudioRecordThread";
        private int Tempest = 44100;
        long This = 0L;
        long thing = 0L;
        long of = 0L;
        long darkness = 0L;

        protected doo() {
        }

        private void This(Boolean var1) {
            synchronized (this.mine) {
                this.mine = var1;
            }
        }

        private boolean of() {
            synchronized (this.mine) {
                return this.mine;
            }
        }

        public void This(com.rd.recorder.dooo.doo var1) {
            byte var2 = 2;
            boolean var3 = true;
            if (var1.From() == 8) {
                var2 = 3;
            }

            byte var4 = 16;
            this.From = AudioRecord.getMinBufferSize(var1.of(), var4, var2);
            this.acknowledge = new AudioRecord(5, var1.of(), var4, var2, this.From);
            this.Tempest = var1.of();
        }

        public void This() {
            try {
                this.acknowledge.startRecording();
                this.This = System.currentTimeMillis();
            } catch (Exception var2) {
                var2.printStackTrace();
            }

            this.This(true);
            this.start();
        }

        public void thing() {
            if (this.of()) {
                this.This(false);
                synchronized (this.acknowledge) {
                    try {
                        this.acknowledge.wait();
                    } catch (InterruptedException var4) {
                        var4.printStackTrace();
                    }
                }
            }

            charr.this.darkness.This(false);
            if (this.acknowledge != null) {
                this.acknowledge.stop();
                this.acknowledge.release();
                this.acknowledge = null;
            }

        }

        public void run() {
            short[] var1 = new short[this.From];
            int var2 = 0;
            synchronized (this.acknowledge) {
                this.acknowledge.notifyAll();
            }

            charr.this.darkness.This(false);
            this.thing = 0L;
            boolean var3 = false;
            boolean var4 = true;
            long var5 = 0L;
            long var7 = 0L;
            byte var9 = 3;

            while (this.of()) {
                try {
                    if (this.thing == 0L) {
                        var5 = System.currentTimeMillis();
                        var2 = this.acknowledge.read(var1, 0, this.From);
                        var7 = System.currentTimeMillis();
                        int var16 = (int) (System.currentTimeMillis() - this.This);
                        this.of = (long) (var16 * this.Tempest / 1000);
                    } else {
                        var5 = System.currentTimeMillis();
                        var2 = this.acknowledge.read(var1, 0, this.From);
                        var7 = System.currentTimeMillis();
                    }

                    if (var7 - var5 < (long) (var2 * 1000 / this.Tempest / 2)) {
                        var9 = 5;
                    }

                    if (var2 <= 0) {
                        ////LogUtil.e("AudioRecordThread", this.thing + "Read PCM data failed! result = " + Integer.toString(var2));
                        this.This(false);
                        charr.this.darkness.This(false);
                        if (this.thing == 0L) {
                            charr.this.would.removeMessages(101);
                            charr.this.would.obtainMessage(101).sendToTarget();
                        }
                    } else if (this.thing == 0L) {
                    }
                } catch (Exception var13) {
                    var13.printStackTrace();
                    charr.this.darkness.This(false);
                    com.rd.recorder.ifff.doo.This(this.toString() + ".exception.audio.Read PCM data failed! result = " + Integer.toString(var2));
                    charr.this.would.removeMessages(101);
                    charr.this.would.obtainMessage(101).sendToTarget();
                }

                if (charr.this.darkness.mine()) {
                    if (this.thing == 0L) {
                        com.rd.recorder.iff.would().This(2, 1, "开始录制");
                    } else if (this.thing >= (long) var9) {
                        if (var4) {
                            var4 = false;
                            charr.this.darkness.This(true);
                        }

                        charr.this.darkness.audioEncodeAndTransmit(var1, var2);
                    }

                    ++this.thing;
                }
            }

            synchronized (this.acknowledge) {
                this.acknowledge.notifyAll();
            }

            Object var15 = null;
        }
    }

    protected static class forr {
        public boolean This;
        public boolean thing;
        public String of;
        public int darkness = 0;
        public int I = 0;
        public int acknowledge = 80;
        public boolean mine = false;
        private boolean From = false;

        protected forr() {
        }

        public void This(boolean var1) {
            synchronized (this) {
                this.From = var1;
            }
        }

        public boolean This() {
            synchronized (this) {
                return this.From;
            }
        }
    }

    private class tryy implements Runnable {
        private Rect thing = new Rect();
        private int of = 0;
        private int darkness = 0;
        private int I = 1;
        private int acknowledge = 1;
        private com.rd.recorder.dooo.iff mine;
        private boolean From = true;
        private int[] The = new int[2];
        private RectF Tempest = new RectF();

        public tryy() {
            this.This();
        }

        public void This() {
            this.mine = charr.this.which();
            this.From = charr.this.II();
            this.I = this.mine.darkness();
            this.acknowledge = this.mine.I();
            if (charr.this.That) {
                if (this.From) {
                    this.of = this.mine.From();
                    this.darkness = this.mine.The();
                } else {
                    this.of = this.mine.The();
                    this.darkness = this.mine.From();
                }
            } else if (this.From) {
                this.of = charr.this.getWidth();
                this.darkness = charr.this.getHeight();
            } else {
                this.of = charr.this.getWidth();
                this.darkness = charr.this.getHeight();
            }

        }

        public void run() {
            if (null != charr.this.mine && null != charr.this.Hamlet) {
                synchronized (charr.this.darkness) {
                    if (charr.this.V) {
                        charr.this.mine.This(charr.this.acknowledge);
                        if (charr.this.darkness.mine() && !charr.this.darkness.V()) {
                            this.This();
                            this.thing.set(0, 0, this.of, this.darkness);
                            Bitmap var2 = charr.this.mine.This(charr.this.acknowledge, this.of, this.darkness, this.mine.From(), this.mine.The(), this.From, this.I, this.acknowledge, this.Tempest);
                            if (var2 != null) {
                                charr.this.darkness.updateOSD(var2, this.Tempest.left, this.Tempest.top, this.Tempest.right, this.Tempest.bottom);
                            }
                        }

                        charr.this.mine.This(charr.this.acknowledge, this, 100L);
                    }
                }
            }

        }
    }

    private class iff implements Runnable {
        Face[] This;

        private iff() {
        }

        public void This(Face[] var1) {
            this.This = var1;
        }

        public void run() {
            charr.this.be = com.rd.recorder.neww.This(this.This);
        }
    }

    class intt extends Handler {
        intt() {
        }

        public void handleMessage(Message var1) {
            switch (var1.what) {
                case 501:
                    Face[] var2 = (Face[]) ((Face[]) var1.obj);
                    if (null != charr.this.rose) {
                        charr.this.rose.This(var2);
                        this.removeCallbacks(charr.this.rose);
                        this.post(charr.this.rose);
                    }
                default:
                    super.handleMessage(var1);
            }
        }
    }
}
