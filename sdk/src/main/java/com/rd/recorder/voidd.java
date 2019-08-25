package com.rd.recorder;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ImageFormat;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.hardware.Camera;
import android.hardware.Camera.AutoFocusCallback;
import android.hardware.Camera.CameraInfo;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera.Size;
import android.media.Image;
import android.media.ImageReader;
import android.media.Image.Plane;
import android.media.ImageReader.OnImageAvailableListener;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.DeviceSupportUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.GL2Renderer.doo;
import com.rd.recorder.api.ICameraPreviewer;
import com.rd.recorder.api.IRecorderPreivewCallBack;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.api.ICameraPreviewer.ICameraPreviewerCallback;
import com.rd.recorder.api.ICameraPreviewer.PreviewerConfig;
import com.rd.recorder.dooo.iff;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

class voidd implements OnFrameAvailableListener, PreviewCallback, Callback, doo, ICameraPreviewer {
    private Context This;
    private HandlerThread thing;
    private Handler of;
    private Handler darkness;
    private ICameraPreviewerCallback I;
    private finall acknowledge;
    private GL2Renderer mine;
    private GL2Renderer From;
    private IRecorderPreivewCallBack The;
    private IRecorderTextureCallBack Tempest;
    private com.doo.doo.doo V;
    private EGLSurface i;
    private EGLSurface Though;
    private ImageReader thiss;
    private Camera be;
    private byte[] madness;
    private SurfaceTexture yet;
    private boolean there;
    private int is;
    private ICameraZoomHandler method;
    private boolean in;
    private boolean t;
    private boolean Hamlet;
    private boolean II;
    private ArrayList<String> ii;
    private SurfaceView What;
    private android.view.SurfaceHolder.Callback s;

    voidd() {
        voidd.this.s = new android.view.SurfaceHolder.Callback() {
            public void surfaceCreated(SurfaceHolder var1) {
                voidd.this.of.obtainMessage(3).sendToTarget();
            }

            public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
                voidd.this.of.obtainMessage(4, var3, var4).sendToTarget();
            }

            public void surfaceDestroyed(SurfaceHolder var1) {
                voidd.this.of.obtainMessage(6).sendToTarget();
            }
        };
        voidd.this.darkness = new Handler(Looper.getMainLooper(), voidd.this);
    }

    public void initialize(Context var1, PreviewerConfig var2, ICameraPreviewerCallback var3, SurfaceView var4) {
        if (voidd.this.thing != null) {
            if (var3 != null) {
                var3.onPrepared(voidd.this, -301, (String) null);
            }
        } else {
            voidd.this.I = var3;
            voidd.this.This = var1.getApplicationContext();
            voidd.this.From = new GL2Renderer(voidd.this, (String) null);
            voidd.this.thing = new HandlerThread("PreviewerRendererThread");
            voidd.this.thing.start();
            voidd.this.of = new Handler(voidd.this.thing.getLooper(), voidd.this);
            voidd.this.This(var2);
            voidd.this.of.obtainMessage(0).sendToTarget();
            if (null != var4) {
                voidd.this.What = var4;
                var4.getHolder().addCallback(voidd.this.s);
                voidd.this.mine = new GL2Renderer(voidd.this, (String) null);
            }
        }

    }

    private void This(PreviewerConfig var1) {
        voidd.this.acknowledge = new finall();
        voidd.this.acknowledge.setVideoSize(var1.outputWidth, var1.outputHeight);
        voidd.this.acknowledge.setEnableFront(var1.isEnableFront);
        iff var2 = new iff();
        var2.thing(30);
        if (CoreUtils.hasJELLY_BEAN_MR2()) {
            if (var1.outputWidth != var1.outputHeight) {
                if (CoreUtils.hasKitKat()) {
                    var2.thing(1280, 720);
                } else {
                    var2.thing(640, 480);
                }
            } else {
                var2.thing(640, 480);
            }

            var2.of(var1.outputWidth, var1.outputHeight);
        } else {
            var2.thing(640, 480);
            var2.of(var2.From(), var2.The());
        }

        voidd.this.acknowledge.This(var2);
    }

    public void startPreview() {
        if (voidd.this.t) {
            voidd.this.Hamlet = false;
            voidd.this.darkness.obtainMessage(258).sendToTarget();
        } else {
            voidd.this.Hamlet = true;
        }

    }

    public void stopPreview() {
        if (voidd.this.t) {
            voidd.this.s();
        }

    }

    public void onDestroy() {
        if (voidd.this.in) {
            voidd.this.stopPreview();
        }

        if (voidd.this.of != null) {
            voidd.this.of.obtainMessage(1).sendToTarget();
            voidd.this.of.removeMessages(2);
            voidd.this.of = null;
        }

        if (voidd.this.thing != null) {
            if (VERSION.SDK_INT >= 18) {
                voidd.this.thing.quitSafely();
            } else {
                voidd.this.thing.quit();
            }

            voidd.this.thing = null;
        }

        if (voidd.this.What != null) {
            voidd.this.What.getHolder().removeCallback(voidd.this.s);
        }

        voidd.this.of = null;
        voidd.this.I = null;
        voidd.this.The = null;
        voidd.this.Tempest = null;
        voidd.this.This = null;
    }

    public boolean switchCamera() {
        if (!voidd.this.there) {
            voidd.this.there = true;
            if (null != voidd.this.be) {
                voidd.this.be.setPreviewCallback((PreviewCallback) null);
                voidd.this.be.setPreviewCallbackWithBuffer((PreviewCallback) null);
                voidd.this.be.stopPreview();

                try {
                    voidd.this.be.setPreviewTexture((SurfaceTexture) null);
                } catch (IOException var2) {
                    var2.printStackTrace();
                }

                voidd.this.be.release();
                voidd.this.be = null;
            }

            int var1 = Camera.getNumberOfCameras();
            voidd.this.is = (voidd.this.is + 1) % var1;
            return voidd.this.What();
        } else {
            return false;
        }
    }

    public void cameraAutoFocus() {
        voidd.this.This(0.0F, 0.0F);
    }

    protected void This(float var1, float var2) {
        if (null != voidd.this.be && !voidd.this.of().Tempest()) {
            try {
                Parameters var3 = voidd.this.be.getParameters();
                if (var3.getFocusMode().equals("auto")) {
                    voidd.this.be.autoFocus(new AutoFocusCallback() {
                        public void onAutoFocus(boolean var1, Camera var2) {
                        }
                    });
                    return;
                }

                var3 = null;
            } catch (Exception var4) {
            }
        }

    }

    public ICameraPreviewer enableBeautify(boolean var1) {
        if (voidd.this.t) {
            voidd.this.acknowledge.setEnableBeautify(var1);
            voidd.this.setColorEffect(voidd.this.From.This() + "");
        }

        return voidd.this;
    }

    public boolean isBeautifyEnabled() {
        return voidd.this.t && voidd.this.acknowledge.isEnableBeautify();
    }

    public ICameraPreviewer setCameraZoomHandler(ICameraZoomHandler var1) {
        voidd.this.method = var1;
        return voidd.this;
    }

    public boolean isFacingFront() {
        return voidd.this.of().Tempest();
    }

    public boolean getFlashMode() {
        return voidd.this.II;
    }

    public boolean setFlashMode(boolean var1) {
        voidd.this.II = var1;
        if (voidd.this.be != null) {
            try {
                Parameters var2 = voidd.this.be.getParameters();
                if (com.rd.recorder.ifff.iff.This("torch", var2.getSupportedFlashModes())) {
                    var2.setFlashMode(voidd.this.II ? "torch" : "off");
                    voidd.this.be.setParameters(var2);
                }
            } catch (Exception var3) {
                //LogUtil.e("CameraPreviewer", "setFlashMode->" + var3.getMessage() + "..");
                var3.printStackTrace();
            }
        }

        return true;
    }

    public List<String> getSupportedColorEffects() {
        if (null != voidd.this.ii) {
            ArrayList var1 = new ArrayList();
            var1.addAll(voidd.this.ii);
            Collections.sort(var1, new com.rd.recorder.thisss.doo(false));
            return var1;
        } else {
            return null;
        }
    }

    public ICameraPreviewer setColorEffect(String var1) {
        if (voidd.this.t && !TextUtils.isEmpty(var1)) {
            int var2 = 0;

            try {
                var2 = Integer.parseInt(var1);
            } catch (Exception var4) {
            }

            int[] var3;
            if (voidd.this.isBeautifyEnabled() && voidd.this.Though() == null) {
                var3 = new int[]{var2, 65538};
            } else {
                var3 = new int[]{var2};
            }

            if (null != voidd.this.From) {
                voidd.this.From.This(var3);
            }
        }

        return voidd.this;
    }

    public ICameraPreviewer setColorEffect(String var1, String var2, double var3) {
        if (voidd.this.t && !TextUtils.isEmpty(var1) && !TextUtils.isEmpty(var2)) {
            int var5 = 0;

            try {
                var5 = Integer.parseInt(var1);
            } catch (Exception var9) {
            }

            int[] var6;
            if (voidd.this.isBeautifyEnabled() && voidd.this.Though() == null) {
                var6 = new int[]{var5, 65538};
            } else {
                var6 = new int[]{var5};
            }

            try {
                var5 = Integer.parseInt(var2);
            } catch (Exception var8) {
            }

            int[] var7;
            if (voidd.this.isBeautifyEnabled() && voidd.this.Though() == null) {
                var7 = new int[]{var5, 65538};
            } else {
                var7 = new int[]{var5};
            }

            if (null != voidd.this.From) {
                voidd.this.From.This(var6, var7, var3);
            }
        }

        return voidd.this;
    }

    public int getMinExposureCompensation() {
        if (null != voidd.this.be) {
            Parameters var1 = voidd.this.be.getParameters();
            if (null != var1) {
                return var1.getMinExposureCompensation();
            }
        }

        return 0;
    }

    public int getMaxExposureCompensation() {
        if (null != voidd.this.be) {
            Parameters var1 = voidd.this.be.getParameters();
            if (null != var1) {
                return var1.getMaxExposureCompensation();
            }
        }

        return 0;
    }

    public boolean setExposureCompensation(int var1) {
        if (null != voidd.this.be) {
            voidd.this.acknowledge.setExposureCompensation(var1);
            com.rd.recorder.ifff.iff.This(voidd.this.be, var1);
        }

        return false;
    }

    public int getExposureCompensation() {
        if (null != voidd.this.be) {
            Parameters var1 = voidd.this.be.getParameters();
            if (null != var1) {
                return var1.getExposureCompensation();
            }
        }

        return 0;
    }

    public ICameraPreviewer setPreviewCallBack(IRecorderPreivewCallBack var1) {
        voidd.this.The = var1;
        return voidd.this;
    }

    public ICameraPreviewer setTextureCallBack(IRecorderTextureCallBack var1) {
        voidd.this.Tempest = var1;
        return voidd.this;
    }

    public boolean handleMessage(Message var1) {
        switch (var1.what) {
            case 0:
                voidd.this.t();
                break;
            case 1:
                voidd.this.Hamlet();
                break;
            case 2:
                if (voidd.this.Though != null) {
                    voidd.this.V.thing(voidd.this.Though);
                    voidd.this.From.thing((GL10) null);
                    voidd.this.V.of(voidd.this.Though);
                }
                break;
            case 3:
                voidd.this.II();
                break;
            case 4:
                voidd.this.This(var1.arg1, var1.arg2);
                break;
            case 5:
                voidd.this.This((longg) var1.obj);
                break;
            case 6:
                voidd.this.ii();
                break;
            case 257:
                if (voidd.this.I != null) {
                    voidd.this.I.onPrepared(voidd.this, var1.arg1, (String) null);
                }
                break;
            case 258:
                voidd.this.What();
                break;
            case 259:
                if (voidd.this.I != null) {
                    voidd.this.I.onCamera(voidd.this, var1.arg1, (String) null);
                }
                break;
            default:
                //LogUtil.w("CameraPreviewer", "unknown msg what:" + var1.what);
        }

        return false;
    }

    private void t() {
        try {
            if (null != voidd.this.V) {
                voidd.this.V.This();
            }

            voidd.this.V = new com.doo.doo.doo();
            com.rd.recorder.iff.doo var1 = voidd.this.i();
            if (VERSION.SDK_INT >= 19) {
                voidd.this.thiss = ImageReader.newInstance(var1.This, var1.thing, DeviceSupportUtils.getImageReaderFormat(), 1);
                voidd.this.thiss.setOnImageAvailableListener(voidd.this.That(), voidd.this.darkness);
                voidd.this.Though = voidd.this.V.This(voidd.this.thiss.getSurface());
            } else {
                voidd.this.Though = voidd.this.V.This(var1.This, var1.thing);
            }

            voidd.this.V.thing(voidd.this.Though);
            voidd.this.From.This((GL10) null, (EGLConfig) null);
            voidd.this.From.This((GL10) null, var1.This, var1.thing);
        } catch (Exception var2) {
            voidd.this.darkness.obtainMessage(257, -1, 0).sendToTarget();
        }

    }

    private void Hamlet() {
        if (voidd.this.Though != null) {
            voidd.this.V.thing(voidd.this.Though);
            voidd.this.From.This((GL10) null);
            if (VERSION.SDK_INT >= 19) {
                voidd.this.thiss.close();
            }
        }

        if (null != voidd.this.V) {
            if (voidd.this.Though != null) {
                voidd.this.V.This(voidd.this.Though);
                voidd.this.Though = null;
            }

            voidd.this.V.This();
            voidd.this.V = null;
        }

    }

    private void II() {
        voidd.this.i = voidd.this.V.This(voidd.this.What.getHolder().getSurface());
        voidd.this.V.thing(voidd.this.i);
        voidd.this.mine.I();
    }

    private void This(int var1, int var2) {
        voidd.this.V.thing(voidd.this.i);
        voidd.this.mine.This((GL10) null, var1, var2);
    }

    private void This(longg var1) {
        if (voidd.this.i != null && voidd.this.mine != null) {
            voidd.this.V.thing(voidd.this.i);
            if (null != var1) {
                voidd.this.mine.This(var1);
            } else {
                voidd.this.mine.thing((GL10) null);
            }

            voidd.this.V.of(voidd.this.i);
        }

    }

    private void ii() {
        if (voidd.this.i != null) {
            voidd.this.V.thing(voidd.this.i);
            voidd.this.mine.This((GL10) null);
            voidd.this.V.This(voidd.this.i);
            voidd.this.i = null;
        }

    }

    public void This(GL2Renderer var1, SurfaceTexture var2, EGLContext var3, int var4) {
        if (var1 == voidd.this.From) {
            voidd.this.yet = var2;
            if (CoreUtils.hasL()) {
                voidd.this.yet.setOnFrameAvailableListener(voidd.this, voidd.this.darkness);
            } else {
                voidd.this.darkness.post(new Runnable() {
                    public void run() {
                        voidd.this.yet.setOnFrameAvailableListener(voidd.this);
                    }
                });
            }

            voidd.this.t = true;
            if (voidd.this.acknowledge.isEnableFront() && Camera.getNumberOfCameras() > 1) {
                voidd.this.is = 1;
            } else {
                voidd.this.is = 0;
            }

            voidd.this.darkness.obtainMessage(257, 1, 0).sendToTarget();
            if (voidd.this.Hamlet) {
                voidd.this.startPreview();
            }
        }

    }

    public void This(GL2Renderer var1) {
        if (var1 == voidd.this.From) {
            voidd.this.t = false;
        }

    }

    public String[] This() throws IOException {
        return voidd.this.This.getResources().getAssets().list("filter");
    }

    public void thing() {
        if (voidd.this.ii == null) {
            voidd.this.ii = new ArrayList();
        }

        voidd.this.ii.add("0");
        voidd.this.ii.add("1");
        voidd.this.ii.add("2");
        voidd.this.ii.add("3");
        voidd.this.ii.add("4");
    }

    public List<String> This(int var1, boolean var2) {
        label14:
        {
            if (voidd.this.ii == null) {
                voidd.this.ii = new ArrayList();
            } else {
                if (!var2) {
                    break label14;
                }

                voidd.this.ii.clear();
            }

            voidd.this.thing();
        }

        voidd.this.ii.add(var1 + "");
        return voidd.this.ii;
    }

    public void This(GL2Renderer var1, EGLContext var2, SurfaceTexture var3, longg var4) {
        if (var1 == voidd.this.From && voidd.this.mine != null) {
            if (var4.I == 0) {
                var4.I = var1.of();
            }

            voidd.this.of.obtainMessage(5, var4).sendToTarget();
        }

    }

    public void This(GL2Renderer var1, int var2) {
        if (var2 == 1) {
            voidd.this.thing(var1 == voidd.this.From);
        }

    }

    public iff of() {
        return voidd.this.acknowledge.thing();
    }

    public void This(boolean var1) {
    }

    public boolean darkness() {
        return false;
    }

    public void I() {
    }

    public void acknowledge() {
    }

    public void mine() {
    }

    public RdMediaPlayer[] From() {
        return null;
    }

    public int The() {
        return com.rd.recorder.ifff.iff.This(voidd.this.This, voidd.this.is);
    }

    public RectF Tempest() {
        return null;
    }

    public float V() {
        return 0.0F;
    }

    public com.rd.recorder.iff.doo i() {
        iff var1 = voidd.this.of();
        int var2 = voidd.this.The();
        com.rd.recorder.iff.doo var3;
        if (var2 % 180 != 0) {
            var3 = new com.rd.recorder.iff.doo(var1.I(), var1.darkness());
        } else {
            var3 = new com.rd.recorder.iff.doo(var1.darkness(), var1.I());
        }

        return var3;
    }

    public IRecorderTextureCallBack Though() {
        return voidd.this.Tempest;
    }

    public boolean thisss() {
        return null != voidd.this.Tempest && null != voidd.this.The;
    }

    public Object be() {
        return voidd.this.darkness;
    }

    public boolean madness() {
        return false;
    }

    public ICameraPreviewer setBeautifyLevel(int var1) {
        voidd.this.acknowledge.setBeauitifyLevel(var1);
        return voidd.this;
    }

    public int yet() {
        return voidd.this.acknowledge.getBeautifyLevel();
    }

    public float[] there() {
        return new float[0];
    }

    public Bitmap is() {
        return null;
    }

    public void method() {
    }

    public InputStream This(String var1) throws IOException {
        return (InputStream) (var1.startsWith("filter") ? voidd.this.This.getResources().getAssets().open(var1) : new FileInputStream(var1));
    }

    public Map<String, String> in() {
        return null;
    }

    private boolean What() {
        try {
            if (CoreUtils.hasFroyo()) {
                voidd.this.be = Camera.open(voidd.this.is);
            } else {
                voidd.this.be = Camera.open();
            }

            if (null != voidd.this.be) {
                if (voidd.this.method != null) {
                    voidd.this.method.setMainCamera(voidd.this.be);
                }

                voidd.this.name();
                voidd.this.a();
                if (voidd.this.method != null) {
                    voidd.this.method.initializeZoom();
                }

                voidd.this.From.This(voidd.this.of().Tempest());
                if (voidd.this.mine != null) {
                    voidd.this.mine.This(voidd.this.of().Tempest());
                }

                voidd.this.be.setDisplayOrientation(voidd.this.The());

                try {
                    voidd.this.madness = new byte[(int) ((float) (voidd.this.of().From() * voidd.this.of().The()) * 1.5F)];
                    voidd.this.be.addCallbackBuffer(voidd.this.madness);
                    voidd.this.be.setPreviewCallbackWithBuffer(voidd.this);
                    voidd.this.be.setPreviewTexture(voidd.this.yet);
                } catch (IOException var2) {
                    var2.printStackTrace();
                }

                voidd.this.From.thing(true);
                voidd.this.be.startPreview();
                voidd.this.in = true;
                voidd.this.cameraAutoFocus();
                return true;
            }
        } catch (Exception var3) {
            voidd.this.darkness.obtainMessage(259, -2, 0);
        }

        return false;
    }

    private void s() {
        if (voidd.this.be != null) {
            voidd.this.be.setPreviewCallback((PreviewCallback) null);
            voidd.this.be.setPreviewCallbackWithBuffer((PreviewCallback) null);
            if (voidd.this.in) {
                voidd.this.be.stopPreview();
                voidd.this.in = false;
            }

            voidd.this.be.release();
            voidd.this.be = null;
        }

    }

    @SuppressLint({"NewApi"})
    private boolean a() {
        if (null == voidd.this.be) {
            //LogUtil.i("CameraPreviewer", "The Camera is closed the time!");
            return false;
        } else {
            try {
                Parameters var1 = voidd.this.be.getParameters();
                com.rd.recorder.ifff.iff.This(var1, 30000);
                List var2 = var1.getSupportedFocusModes();
                if (com.rd.recorder.ifff.iff.This("auto", var2)) {
                    var1.setFocusMode("auto");
                } else if (com.rd.recorder.ifff.iff.This("continuous-video", var2)) {
                    var1.setFocusMode("continuous-video");
                }

                var1.setWhiteBalance("auto");
                if (voidd.this.isFacingFront()) {
                    String var3 = var1.get("auto-exposure-values");
                    if (var3 != null && var3.contains("spot-metering")) {
                        var1.set("auto-exposure", "spot-metering");
                    }
                }

                if (var1.isZoomSupported() && null != voidd.this.method) {
                    var1.setZoom(voidd.this.method.getZoomValue());
                }

                var1.setFlashMode(voidd.this.II ? "torch" : "off");
                if ("true".equals(var1.get("video-stabilization-supported"))) {
                    var1.set("video-stabilization", "true");
                }

                com.rd.recorder.ifff.iff.This(voidd.this.be, voidd.this.acknowledge.getExposureCompensation());
                voidd.this.be.setParameters(var1);
                return true;
            } catch (Exception var4) {
                com.rd.recorder.ifff.doo.This("setCameraParameters->" + var4.getMessage() + "..");
                return false;
            }
        }
    }

    private void name() {
        short var1 = 1280;
        short var2 = 720;

        Camera var10002;
        Parameters var3;
        try {
            var3 = voidd.this.be.getParameters();
            Size var4;
            if (!voidd.this.acknowledge.isEnableLowPreview() && !voidd.this.acknowledge.isEnableLowBeautify()) {
                var10002 = voidd.this.be;
                var10002.getClass();
                var4 = var10002.new Size(voidd.this.of().From(), voidd.this.of().The());
                com.rd.recorder.ifff.iff.This(var4, var3.getSupportedPreviewSizes());
                voidd.this.of().thing(var4.width, var4.height);
                var3.setPreviewSize(voidd.this.of().From(), voidd.this.of().The());
            } else {
                var4 = charr.This(voidd.this.be, var3.getSupportedPreviewSizes());
                if (null != var4) {
                    var3.setPreviewSize(var4.width, var4.height);
                    voidd.this.of().thing(var4.width, var4.height);
                } else {
                    var3.setPreviewSize(var1, var2);
                    voidd.this.of().thing(var1, var2);
                }
            }

            voidd.this.be.setParameters(var3);
        } catch (Exception var7) {
            var7.printStackTrace();
            //LogUtil.e("CameraPreviewer", "preparePreview->" + var7.getMessage() + "..");
            var10002 = voidd.this.be;
            var10002.getClass();
            Size var5 = var10002.new Size(var1, var2);
            var3 = voidd.this.be.getParameters();
            if (!voidd.this.acknowledge.isEnableLowPreview() && !voidd.this.acknowledge.isEnableLowBeautify()) {
                com.rd.recorder.ifff.iff.This(var5, var3.getSupportedPreviewSizes());
                var3.setPreviewSize(var5.width, var5.height);
                voidd.this.of().thing(var5.width, var5.height);
            } else {
                Size var6 = charr.This(voidd.this.be, var3.getSupportedPreviewSizes());
                if (null != var6) {
                    var3.setPreviewSize(var6.width, var6.height);
                    voidd.this.of().thing(var6.width, var6.height);
                } else {
                    com.rd.recorder.ifff.iff.This(var5, var3.getSupportedPreviewSizes());
                    var3.setPreviewSize(var5.width, var5.height);
                    voidd.this.of().thing(var5.width, var5.height);
                }
            }

            voidd.this.be.setParameters(var3);
        }

        if (CoreUtils.hasFroyo()) {
            CameraInfo var8 = new CameraInfo();
            Camera.getCameraInfo(voidd.this.is, var8);
            voidd.this.of().thing(var8.facing == 1);
        } else {
            voidd.this.of().thing(false);
        }

    }

    public void onPreviewFrame(byte[] var1, Camera var2) {
        if (null != voidd.this.be) {
            if (voidd.this.The != null) {
                iff var3 = voidd.this.of();
                if (null != var1 && var1.length == voidd.this.madness.length) {
                    voidd.this.The.onPreviewFrame(var1, var3.From(), var3.The());
                } else {
                    voidd.this.The.onPreviewFrame((byte[]) null, 0, 0);
                }
            }

            voidd.this.be.addCallbackBuffer(voidd.this.madness);
        }

    }

    public void onFrameAvailable(SurfaceTexture var1) {
        if (voidd.this.there) {
            voidd.this.From.thing(true);
            voidd.this.there = false;
        }

        voidd.this.thing(true);
    }

    private void thing(boolean var1) {
        if (voidd.this.of != null) {
            int var2 = var1 ? 2 : 5;
            voidd.this.of.obtainMessage(var2).sendToTarget();
        }

    }

    private OnImageAvailableListener That() {
        return VERSION.SDK_INT >= 19 ? new OnImageAvailableListener() {
            byte[] This;
            private Rect of = null;
            private PixelFormat darkness = null;

            @TargetApi(19)
            public void onImageAvailable(ImageReader var1) {
                try {
                    Image var2 = var1.acquireNextImage();
                    if (null != var2) {
                        byte[] var3 = this.This(var2);
                        if (voidd.this.I != null) {
                            voidd.this.I.onPreviewFrame(voidd.this, var2.getFormat(), var3, this.of.width(), this.of.height());
                        }

                        var2.close();
                    }
                } catch (Exception var4) {
                    var4.printStackTrace();
                }

            }

            @TargetApi(19)
            private byte[] This(Image var1) {
//        Assert.assertTrue("Invalid image:", var1);
                int var2 = var1.getFormat();
                int var3 = var1.getWidth();
                int var4 = var1.getHeight();
                if (this.of == null) {
                    this.of = new Rect();
                }

                if (VERSION.SDK_INT >= 21) {
                    this.of.set(var1.getCropRect());
                    var3 = this.of.width();
                    var4 = this.of.height();
                } else {
                    this.of.set(0, 0, var3, var4);
                }

                Plane[] var7 = var1.getPlanes();
//        Assert.assertTrue("Fail to get image planes", var7 != null && var7.length > 0);
                ByteBuffer var8 = null;
                if (this.darkness == null) {
                    this.darkness = new PixelFormat();
                }

                boolean var9 = false;

                int var21;
                try {
                    PixelFormat.getPixelFormatInfo(var2, this.darkness);
                    var21 = this.darkness.bitsPerPixel;
                } catch (Exception var20) {
                    var21 = ImageFormat.getBitsPerPixel(var2);
                }

                int var10 = 0;
                if (null == this.This) {
                    this.This = new byte[var3 * var4 * var21 / 8];
                }

                //LogUtil.v("CameraPreviewer", "get m_aImageData from " + var7.length + " planes");

                for (int var11 = 0; var11 < var7.length; ++var11) {
                    int var12 = var11 == 0 ? 0 : 1;
                    var8 = var7[var11].getBuffer();
//        Assert.assertNotNull("Fail to get bytebuffer from plane", var8);
                    int var5 = var7[var11].getRowStride();
                    int var6 = var7[var11].getPixelStride();
                    int var13 = this.of.width() >> var12;
                    int var14 = this.of.height() >> var12;
                    var8.position(var5 * (this.of.top >> var12) + var6 * (this.of.left >> var12));

                    for (int var15 = 0; var15 < var14; ++var15) {
                        int var16 = var21 / 8;
                        int var17;
                        if (var6 == var16) {
                            var17 = var13 * var16;
                            var8.get(this.This, var10, var17);
                            var10 += var17;
                        } else {
                            byte[] var18 = new byte[var7[0].getRowStride()];
                            var17 = (var13 - 1) * var6 + var16;
                            var8.get(var18, 0, var17);

                            for (int var19 = 0; var19 < var13; ++var19) {
                                this.This[var10++] = var18[var19 * var6];
                            }
                        }

                        if (var15 < var14 - 1) {
                            var8.position(var8.position() + var5 - var17);
                        }
                    }
                }

                return this.This;
            }
        } : null;
    }
}
