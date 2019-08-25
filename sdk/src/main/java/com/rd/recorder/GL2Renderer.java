package com.rd.recorder;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.text.TextUtils;

import com.rd.lib.utils.DeviceSupportUtils;
import com.rd.lib.utils.FileUtils;
//import com.rd.lib.utils.//LogUtil;
import com.rd.recorder.api.IRecorderTextureCallBack;
import com.rd.recorder.dooo.iff;
import com.rd.recorder.widget.GLSurfaceView.longg;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

class GL2Renderer implements longg {
    private static String I = "GL2Renderer";
    private int m_nNativeHandle;
    private int acknowledge;
    int This;
    int thing;
    private int mine;
    private int From;
    private boolean The;
    private GL2Renderer.doo Tempest;
    private final float[] V = new float[16];
    private int i;
    private SurfaceTexture Though;
    private int[] thiss;
    private int[] be = null;
    private double madness = 1.0D;
    private String yet = null;
    private ICustomData there;
    private Bitmap is;
    public boolean of = false;
    private Bitmap method = null;
    private boolean in = true;
    private Runnable t;
    public boolean darkness;
    private int Hamlet;
    private int II;
    private Handler ii;
    private boolean What;
    private Object s;
    private com.rd.recorder.longg a;
    private boolean name;
    private boolean That;
    private int which;
    private boolean we;
    private boolean call;
    private boolean rose;
    private String By;

    public void This(int[] var1) {
        GL2Renderer.this.thiss = var1;
    }

    public void This(String var1) {
        GL2Renderer.this.thing(var1);
    }

    public void This(int[] var1, int[] var2, double var3) {
        GL2Renderer.this.thiss = var1;
        GL2Renderer.this.be = var2;
        GL2Renderer.this.madness = var3;
    }

    public void This(String var1, int[] var2, String var3, int[] var4, double var5) {
        GL2Renderer.this.thing(var2[0], var1);
        GL2Renderer.this.thing(var4[0], var3);
        GL2Renderer.this.thiss = var2;
        GL2Renderer.this.be = var4;
        GL2Renderer.this.madness = var5;
    }

    public int This() {
        return null != GL2Renderer.this.thiss ? GL2Renderer.this.thiss[0] : 0;
    }

    public GL2Renderer(GL2Renderer.doo var1, String var2) {
        GL2Renderer.this.t = new Runnable() {
            public void run() {
                if (null != GL2Renderer.this.there) {
                    Bitmap var1 = GL2Renderer.this.there.getBmp();
                    if (null != var1 && !var1.isRecycled()) {
                        if (null != GL2Renderer.this.method && GL2Renderer.this.method != var1 && !GL2Renderer.this.method.isRecycled()) {
                            GL2Renderer.this.method.recycle();
                        }

                        GL2Renderer.this.ii.obtainMessage(56, var1).sendToTarget();
                        GL2Renderer.this.method = var1;
                    } else {
                        GL2Renderer.this.ii.obtainMessage(57).sendToTarget();
                    }
                } else {
                    GL2Renderer.this.ii.obtainMessage(57).sendToTarget();
                }

            }
        };
        GL2Renderer.this.darkness = false;
        GL2Renderer.this.Hamlet = 56;
        GL2Renderer.this.II = 57;
        GL2Renderer.this.ii = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 56:
                        synchronized (GL2Renderer.this) {
                            GL2Renderer.this.initilizeCustomFrameBmp((Bitmap) var1.obj);
                            if (!GL2Renderer.this.darkness) {
                                GL2Renderer.this.darkness = true;
                            }
                            break;
                        }
                    case 57:
                        synchronized (GL2Renderer.this) {
                            if (GL2Renderer.this.darkness) {
                                GL2Renderer.this.darkness = false;
                            }

                            GL2Renderer.this.initilizeCustomFrameBmp((Bitmap) null);
                        }
                }

                GL2Renderer.this.ii.removeCallbacks(GL2Renderer.this.t);
            }
        };
        GL2Renderer.this.What = true;
        GL2Renderer.this.s = new Object();
        GL2Renderer.this.a = new com.rd.recorder.longg();
        GL2Renderer.this.name = false;
        GL2Renderer.this.That = false;
        GL2Renderer.this.which = 0;
        GL2Renderer.this.we = true;
        GL2Renderer.this.call = true;
        GL2Renderer.this.rose = false;
        GL2Renderer.this.yet = var2;
        GL2Renderer.this.Tempest = var1;
        if (GL2Renderer.this.Tempest.isBeautifyEnabled()) {
            GL2Renderer.this. thiss = new int[]{0, 65538};
        } else {
            GL2Renderer.this. thiss = new int[]{0};
        }

        GL2Renderer.this.we = !DeviceSupportUtils.checkSupportAllKeyFrame();
    }

    public SurfaceTexture thing() {
        return GL2Renderer.this.Though;
    }

    public int of() {
        return GL2Renderer.this.i;
    }

    public void This(boolean var1) {
        GL2Renderer.this.The = var1;
        GL2Renderer.this.setFacingFrontCamera(GL2Renderer.this.The, GL2Renderer.this.Tempest.The());
    }

    private void This(GL2Renderer var1, int var2) {
        GL2Renderer.this.Tempest.This(var1, var2);
    }

    public void darkness() {
        GL2Renderer.this.mine = GL2Renderer.this.From = -1;
    }

    private void The() {
    }

    @SuppressLint({"NewApi"})
    public void This(GL10 var1, EGLConfig var2) {
        if (!TextUtils.isEmpty(GL2Renderer.this.yet)) {
            try {
                GL2Renderer.this.is = BitmapFactory.decodeFile(GL2Renderer.this.yet);
            } catch (Exception var4) {
                var4.printStackTrace();
                GL2Renderer.this.is = null;
            }
        }

        GL2Renderer.this.call = VERSION.SDK_INT >= 17;
        if (GL2Renderer.this.Tempest.Though() != null) {
            GL2Renderer.this.The();
        }

        GL2Renderer.this.i = GL2Renderer.this.initilize();
        GL2Renderer.this.Though = new SurfaceTexture(GL2Renderer.this.i);
        GL2Renderer.this.acknowledge = 1;
        GL2Renderer.this.i();
        if (VERSION.SDK_INT >= 17) {
            GL2Renderer.this.Tempest.This(GL2Renderer.this, GL2Renderer.this.Though, EGL14.eglGetCurrentContext(), GL2Renderer.this.i);
        }

        GL2Renderer.this.This(GL2Renderer.this, 1);
        if (null != GL2Renderer.this.is) {
            GL2Renderer.this.initilizeAlienMaskBmp(GL2Renderer.this.is);
        }

        GL2Renderer.this.Tempest.I();
        GLES20.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
    }

    public void I() {
        GL2Renderer.this.i = GL2Renderer.this.initilize();
        GL2Renderer.this.acknowledge = 1;
        GL2Renderer.this.This(GL2Renderer.this, 1);
    }

    public void This(GL10 var1, int var2, int var3) {
        GLES20.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
        GL2Renderer.this.This = var2;
        GL2Renderer.this.thing = var3;
        GL2Renderer.this.Tempest.This(false);
        GL2Renderer.this.Tempest.acknowledge();
        GL2Renderer.this.thing(true);
        GL2Renderer.this.acknowledge();
        GL2Renderer.this.Tempest.mine();
        GL2Renderer.this.That = true;
        GL2Renderer.this.name = true;
    }

    private void Tempest() {
        if (GL2Renderer.this.Tempest.From() != null) {
            GL2Renderer.this.initPlayer(GL2Renderer.this.Tempest.From());
        }

    }

    public void acknowledge() {
        synchronized (GL2Renderer.this.s) {
            iff var2 = GL2Renderer.this.Tempest.of();
            int var3 = GL2Renderer.this.Tempest.The();
            if (GL2Renderer.this.acknowledge > 2) {
                GL2Renderer.this.acknowledge = 2;
            }

            if (var3 % 180 != 0) {
                GL2Renderer.this.mine = var2.The();
                GL2Renderer.this.From = var2.From();
            } else {
                GL2Renderer.this.mine = var2.From();
                GL2Renderer.this.From = var2.The();
            }

            if (GL2Renderer.this.acknowledge >= 2) {
                GL2Renderer.this.acknowledge = 2;
            }

            GL2Renderer.this.This(GL2Renderer.this, 1);
        }
    }

    public void This(GL10 var1) {
        GL2Renderer.this.Tempest.This(GL2Renderer.this);
        if (GL2Renderer.this.Though != null) {
            GL2Renderer.this.Though.setOnFrameAvailableListener((OnFrameAvailableListener) null);
            GL2Renderer.this.Though.release();
            GL2Renderer.this.Though = null;
        }

        GL2Renderer.this.release();
        if (null != GL2Renderer.this.is) {
            if (!GL2Renderer.this.is.isRecycled()) {
                GL2Renderer.this.is.recycle();
            }

            GL2Renderer.this.is = null;
        }

    }

    public void thing(boolean var1) {
        GL2Renderer.this.which = 0;
        GL2Renderer.this.of = var1;
    }

    public void thing(GL10 var1) {
        GL2Renderer.this.V();
    }

    public void mine() {
        GL2Renderer.this.name = true;
    }

    public void From() {
        GL2Renderer.this.That = true;
    }

    @SuppressLint({"NewApi"})
    private void V() {
        if (GL2Renderer.this.name) {
            GL2Renderer.this.name = false;
            RectF var1 = GL2Renderer.this.Tempest.Tempest();
            if (null != var1) {
                GL2Renderer.this.setCameraTarget(true, var1.left, var1.top, var1.right, var1.bottom);
            } else {
                GL2Renderer.this.setCameraTarget(false, 0.0F, 0.0F, 0.0F, 0.0F);
            }
        }

        GL2Renderer.this.setCameraTargetOffset(GL2Renderer.this.Tempest.V());
        if (GL2Renderer.this.That) {
            GL2Renderer.this.That = false;
            GL2Renderer.this.Tempest();
        }

        switch (GL2Renderer.this.acknowledge) {
            case 1:
                GL2Renderer.this.acknowledge = 2;
                break;
            case 2:
                if (GL2Renderer.this.mine <= 0 || GL2Renderer.this.From <= 0 || GL2Renderer.this.This <= 0 || GL2Renderer.this.thing <= 0) {
                    return;
                }

                synchronized (GL2Renderer.this.s) {
                    int var2 = GL2Renderer.this.Tempest.The();
                    iff var3 = new iff();
                    var3.This(GL2Renderer.this.This, GL2Renderer.this.thing);
                    var3.thing(GL2Renderer.this.mine, GL2Renderer.this.From);
                    var3.thing(GL2Renderer.this.The);
                    com.rd.recorder.iff.doo var4 = GL2Renderer.this.Tempest.i();
                    GL2Renderer.this.initilizeConfiguration(var3.mine(), var2, var4.This, var4.thing);
                    GLES20.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
                    GL2Renderer.this.acknowledge = 3;
                    GL2Renderer.this.Tempest.This(false);
                    if (GL2Renderer.this.Tempest.Though() != null) {
                        GL2Renderer.this.thing(true);
                    }
                    break;
                }
            case 3:
                GL2Renderer.this.This(GL2Renderer.this, 0);
                if (null != GL2Renderer.this.Though) {
                    synchronized (GL2Renderer.this.Tempest.be()) {
                        GL2Renderer.this.Though.updateTexImage();
                    }

                    if (!GL2Renderer.this.Tempest.madness()) {
                        if (!GL2Renderer.this.of && !GL2Renderer.this.Tempest.darkness()) {
                            GL2Renderer.this.Though.getTransformMatrix(GL2Renderer.this.V);
                            GL2Renderer.this.a.darkness = GL2Renderer.this.V;
                            GL2Renderer.this.a.This = GL2Renderer.this.thiss;
                            GL2Renderer.this.a.thing = GL2Renderer.this.be;
                            GL2Renderer.this.a.of = GL2Renderer.this.madness;
                            GL2Renderer.this.rose = GL2Renderer.this.Tempest.thisss();
                            if (GL2Renderer.this.rose) {
                                int var9 = GL2Renderer.this.Tempest.Though().onDrawFrame(GL2Renderer.this.i, GL2Renderer.this.V, 1);
                                if (var9 != GL2Renderer.this.i) {
                                    GL2Renderer.this.a.I = var9;
                                    GL2Renderer.this.a.acknowledge = 0;
                                } else {
                                    var9 = GL2Renderer.this.a.I = 0;
                                    GL2Renderer.this.a.acknowledge = 0;
                                }

                                GL2Renderer.this.renderPreivewData(GL2Renderer.this.thiss, GL2Renderer.this.a.thing, GL2Renderer.this.a.of, GL2Renderer.this.a.darkness, GL2Renderer.this.Tempest.yet(), var9, 0, GL2Renderer.this.Tempest.there());
                            } else {
                                GL2Renderer.this.ii.post(GL2Renderer.this.t);
                                GL2Renderer.this.renderFrameFace(GL2Renderer.this.Tempest.is());
                                GL2Renderer.this.renderPreivewData(GL2Renderer.this.thiss, GL2Renderer.this.a.thing, GL2Renderer.this.a.of, GL2Renderer.this.a.darkness, GL2Renderer.this.Tempest.yet(), 0, 0, GL2Renderer.this.Tempest.there());
                                GL2Renderer.this.a.I = 0;
                                GL2Renderer.this.a.acknowledge = 1;
                            }

                            GL2Renderer.this.a.mine = GL2Renderer.this;
                            if (GL2Renderer.this.call) {
                                if (GL2Renderer.this.rose) {
                                    if (GL2Renderer.this.we && GL2Renderer.this.which < 1) {
                                        ++GL2Renderer.this.which;
                                    } else {
                                        GL2Renderer.this.Tempest.This(GL2Renderer.this, EGL14.eglGetCurrentContext(), GL2Renderer.this.Though, GL2Renderer.this.a);
                                    }
                                } else {
                                    GL2Renderer.this.Tempest.This(GL2Renderer.this, EGL14.eglGetCurrentContext(), GL2Renderer.this.Though, GL2Renderer.this.a);
                                }
                            }
                        } else {
                            GLES20.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
                            GLES20.glFlush();
                            GLES20.glFinish();
                            GL2Renderer.this.renderFrameFace((Bitmap) null);
                            GL2Renderer.this.Tempest.method();
                            GL2Renderer.this.thing(false);
                        }
                    } else {
                        GL2Renderer.this.thing(true);
                        GLES20.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
                        GLES20.glFlush();
                        GLES20.glFinish();
                    }
                }
        }

    }

    void This(com.rd.recorder.longg var1) {
        if (null != var1) {
            GL2Renderer.this.renderPreivewData(var1.This, var1.thing, var1.of, var1.darkness, GL2Renderer.this.Tempest.yet(), var1.I, var1.acknowledge, GL2Renderer.this.Tempest.there());
        }

    }

    private void i() {
        try {
            String[] var1 = GL2Renderer.this.Tempest.This();
            boolean var2 = true;
            if (var1 != null && var1.length > 0) {
                String[] var3 = var1;
                int var4 = var1.length;

                for (int var5 = 0; var5 < var4; ++var5) {
                    String var6 = var3[var5];

                    try {
                        String[] var7 = var6.split("-");
                        if (var7.length > 0) {
                            int var8 = Integer.parseInt(var7[0]);
                            GL2Renderer.this.Tempest.This(var8, var2);
                            GL2Renderer.this.This(var8, "filter/" + var6);
                            var2 = false;
                        }
                    } catch (Exception var9) {
                    }
                }
            } else {
                GL2Renderer.this.Tempest.thing();
            }

            Map var11 = GL2Renderer.this.Tempest.in();
            if (var11 != null) {
                Iterator var12 = var11.keySet().iterator();

                while (var12.hasNext()) {
                    String var13 = (String) var12.next();
                    int var14 = Integer.parseInt(var13);
                    GL2Renderer.this.This(var14, (String) var11.get(var13));
                }
            }
        } catch (IOException var10) {
        }

        if (null != GL2Renderer.this.be) {
            GL2Renderer.this.be[0] = 0;
        }

        if (GL2Renderer.this.thiss != null && GL2Renderer.this.thiss[0] >= 256) {
//            //LogUtil.i(I, "initializeAllFilters: " + Arrays.toString(GL2Renderer.this.thiss) + "   " + GL2Renderer.this.By);
            GL2Renderer.this.thing(GL2Renderer.this.By);
        }

    }

    private boolean This(int var1, String var2) {
        try {
            InputStream var3 = GL2Renderer.this.Tempest.This(var2);
            byte[] var4 = new byte[var3.available()];
            var3.read(var4);
            var3.close();
            if (GL2Renderer.this.initilizeFilter(var1, var4) < 0) {
//                //LogUtil.e(I, "Initilize camera filter failed!");
            }

            return false;
        } catch (Exception var5) {
            return true;
        }
    }

    private boolean thing(int var1, String var2) {
        try {
            if (!TextUtils.isEmpty(var2) && FileUtils.isExist(var2)) {
                Bitmap var3 = BitmapFactory.decodeFile(var2);
                int var4 = var3.getWidth();
                int var5 = var3.getHeight();
                int var6 = var4 * var5 * 4;
                ByteBuffer var7 = ByteBuffer.allocate(var6);
                var3.copyPixelsToBuffer(var7);
                var3.recycle();
                byte[] var8 = var7.array();
                GL2Renderer.this.By = var2;
                if (GL2Renderer.this.initilizeFilterLookup(var1, var8) < 0) {
//                    //LogUtil.e(I, "initializeFilterLookup camera filter failed!");
                }

                var7.reset();
            }

            return false;
        } catch (Exception var9) {
            return true;
        }
    }

    private boolean thing(String var1) {
        return GL2Renderer.this.thing(256, var1);
    }

    private native int initilize();

    private native int setCameraTarget(boolean var1, float var2, float var3, float var4, float var5);

    private native void setCameraTargetOffset(float var1);

    private native int initilizeConfiguration(int[] var1, int var2, int var3, int var4);

    public native void initilizeCustomFrameBmp(Bitmap var1);

    public native void initilizeAlienMaskBmp(Bitmap var1);

    public native void renderFrameFace(Bitmap var1);

    public native void renderOSD(Bitmap var1, int var2, int var3);

    private native int initilizeFilter(int var1, byte[] var2);

    private native int initilizeFilterLookup(int var1, byte[] var2);

    private native int renderPreivewData(int[] var1, int[] var2, double var3, float[] var5, int var6, int var7, int var8, float[] var9);

    private native int initPlayer(RdMediaPlayer[] var1);

    private native void setFacingFrontCamera(boolean var1, int var2);

    private native void release();

    interface doo {
        void This(GL2Renderer var1, SurfaceTexture var2, EGLContext var3, int var4);

        void This(GL2Renderer var1);

        String[] This() throws IOException;

        void thing();

        List<String> This(int var1, boolean var2);

        boolean isBeautifyEnabled();

        void This(GL2Renderer var1, int var2);

        iff of();

        void This(boolean var1);

        boolean darkness();

        void I();

        void acknowledge();

        void mine();

        RdMediaPlayer[] From();

        int The();

        RectF Tempest();

        float V();

        com.rd.recorder.iff.doo i();

        IRecorderTextureCallBack Though();

        boolean thisss();

        Object be();

        boolean madness();

        int yet();

        float[] there();

        Bitmap is();

        void This(GL2Renderer var1, EGLContext var2, SurfaceTexture var3, com.rd.recorder.longg var4);

        void method();

        InputStream This(String var1) throws IOException;

        Map<String, String> in();
    }
}
