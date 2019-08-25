package com.rd.xpk.editor;

import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.opengl.GLES20;
import android.os.Build.VERSION;

import com.rd.xpk.editor.modal.M;
import com.rd.xpk.editor.utils.doo;
import com.rd.xpk.editor.utils.iff;
import com.rd.xpk.view.GL2ViewBase;
import com.rd.xpk.view.GL2ViewBase.longg;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public final class SurfaceRenderer implements longg {
    public static final int RENDER_NONE = 0;
    public static final int RENDER_INIT = 1;
    public static final int RENDER_INIT_RANGE = 2;
    public static final int RENDER_INIT_FILTER = 3;
    public static final int RENDER_RESET = 4;
    public static final int RENDING = 5;
    private int This = 0;
    protected int m_nWidth = 0;
    protected int m_nHeight = 0;
    private long m_lNativeContext;
    private GL2ViewBase thing;
    private ArrayList<ExSurfaceTexture> of;
    private boolean darkness;
    private float I = 0.0F;
    private final Rect acknowledge = new Rect();
    private boolean mine;
    private int From;
    private int The = 1;
    private int Tempest = -16777216;

    public SurfaceRenderer(GL2ViewBase var1) {
        this.thing = var1;
        this.acknowledge();
        if (Resources.getSystem().getDisplayMetrics().widthPixels > 720 && VERSION.SDK_INT >= 21) {
            this.From = 960;
        } else {
            this.From = 640;
        }

    }

    public SurfaceRenderer setMaxWH(int var1) {
        this.From = Math.min(Resources.getSystem().getDisplayMetrics().widthPixels, var1);
        return this;
    }

    void This(int var1) {
        this.Tempest = var1;
    }

    boolean This() {
        return this.mine;
    }

    void This(boolean var1) {
        this.mine = var1;
    }

    void This(float var1) {
        synchronized (this.acknowledge) {
            if (this.I != var1) {
                this.I = var1;
                this.thing();
            }

        }
    }

    void thing(int var1) {
        synchronized (this.acknowledge) {
            if (this.The != var1) {
                this.The = var1;
                this.thing();
            }

        }
    }

    public void onSurfaceCreated(GL10 var1, EGLConfig var2) {
        this.This = 1;
        this.thing.setRenderMode(1);
    }

    private void thing() {
        if (this.This > 2) {
            if (this.This == 3) {
                this.darkness = true;
            }

            this.This = 2;
        }

        this.thing.setRenderMode(1);
    }

    public void onSurfaceChanged(GL10 var1, int var2, int var3) {
        this.m_nWidth = var2;
        this.m_nHeight = var3;
        this.thing();
    }

    private void of(int var1) {
        GLES20.glColorMask(true, true, true, true);
        GLES20.glClearColor((float) Color.red(var1) / 255.0F, (float) Color.green(var1) / 255.0F, (float) Color.blue(var1) / 255.0F, (float) Color.alpha(var1) / 255.0F);
        GLES20.glClear(16640);
    }

    private void of() {
        this.of(this.Tempest);
    }

    public void onDrawFrame(GL10 var1) {
        this.This(var1);
    }

    private void This(GL10 var1) {
        this.of();
        synchronized (this.acknowledge) {
            switch (this.This) {
                case 1:
                    this.This = 2;
                    this.This(0, 0, 0);
                    break;
                case 2:
                    if (this.m_nWidth != 0 && this.m_nHeight != 0 && this.I > 0.0F) {
                        switch (this.The) {
                            case 1:
                                M.getClipSrcRect(this.m_nWidth, this.m_nHeight, this.I, this.acknowledge);
                                break;
                            case 2:
                                M.getClipDstRect(this.I, this.m_nWidth, this.m_nHeight, this.acknowledge);
                                break;
                            default:
                                this.acknowledge.set(0, 0, this.m_nWidth, this.m_nHeight);
                        }

                        GLES20.glViewport(this.acknowledge.left, this.acknowledge.top, this.acknowledge.width(), this.acknowledge.height());
                        this.This(1, this.acknowledge.width(), this.acknowledge.height());
                        if (this.darkness) {
                            this.This(2, this.acknowledge.width(), this.acknowledge.height());
                            this.darkness = false;
                            this.This = 4;
                        } else {
                            this.This = 5;
                        }
                    }
                    break;
                case 3:
                    this.This(2, this.acknowledge.width(), this.acknowledge.height());
                    this.darkness = false;
                    this.This = 4;
                    break;
                case 4:
                    this.native_reset();
                    this.This = 5;
                    break;
                case 5:
                    GLES20.glViewport(this.acknowledge.left, this.acknowledge.top, this.acknowledge.width(), this.acknowledge.height());
                    this.thing.setRenderMode(0);
                    this.native_renderFrame();
            }

        }
    }

    public void onSurfaceDestroyed(GL10 var1) {
        this.I();
        this.native_viewDestroyed();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.m_lNativeContext != 0L) {
                this.native_finalize();
            }

            this.thing = null;
        } finally {
            super.finalize();
        }

    }

    public void release() {
        this.native_release();
        this.thing = null;
    }

    private void darkness() {
        this.thing.requestRender();
    }

    private static Object postEventFromNative(Object var0, int var1, final int var2, final int var3, Object var4) {
        final SurfaceRenderer var5 = (SurfaceRenderer) ((WeakReference) var0).get();
        if (var5 == null) {
            return null;
        } else if (var1 == 2) {
            return var5.darkness(var2);
        } else if (var5.m_lNativeContext == 0L) {
            iff.w("Renderer", "Surface renderer went away with unhandled events");
            return null;
        } else {
            switch (var1) {
                case 1:
                    if (var5.This == 5) {
                        var5.darkness();
                    }
                    break;
                case 2:
                default:
                    iff.e("Renderer", "Unknown message type " + var1);
                    break;
                case 3:
                    synchronized (var5.acknowledge) {
                        if (var5.This > 3) {
                            var5.This = 3;
                            var5.thing.setRenderMode(1);
                        } else {
                            var5.darkness = true;
                        }
                        break;
                    }
                case 4:
                    synchronized (var5.acknowledge) {
                        if (var5.This > 4) {
                            var5.This = 4;
                        }

                        var5.thing.setRenderMode(1);
                        break;
                    }
                case 5:
                    var5.thing.queueEvent(new Runnable() {
                        public void run() {
                            var5.This(3, var2, var3);
                        }
                    });
            }

            return null;
        }
    }

    private void This(int var1, int var2, int var3) {
        if (var2 > 0 && var3 > 0 && Math.max(var2, var3) > this.From) {
            float var4 = (float) var2 / (float) var3;
            if (var4 == 1.0F) {
                var2 = this.From;
                var3 = (int) ((float) this.From / 1.7777778F);
                var3 = var3 + 1 & -2;
                var2 = (int) Math.floor(Math.pow((double) (var2 * var3), 0.5D));
                var3 = var2 = var2 + 1 & -2;
            } else if (var2 >= var3) {
                var3 = (int) ((float) this.From * (float) var3 / (float) var2);
                var3 = var3 + 1 & -2;
                var2 = this.From;
            } else {
                var2 = (int) ((float) this.From * (float) var2 / (float) var3);
                var2 = var2 + 1 & -2;
                var3 = this.From;
            }
        }

        this.native_initRenderer(var1, var2, var3);
    }

    private ExSurfaceTexture darkness(int var1) {
        ExSurfaceTexture var2 = new ExSurfaceTexture(var1);
        if (null == this.of) {
            this.of = new ArrayList();
        }

        this.of.add(var2);
        return var2;
    }

    private void I() {
        if (null != this.of) {
            Iterator var1 = this.of.iterator();

            while (var1.hasNext()) {
                ExSurfaceTexture var2 = (ExSurfaceTexture) var1.next();
                var2.release();
            }

            this.of.clear();
            this.of = null;
        }

    }

    private void acknowledge() {
        this.native_setup(new WeakReference(this));
    }

    private static native void native_init();

    private native void native_setup(Object var1);

    private native void native_initRenderer(int var1, int var2, int var3);

    private native void native_reset();

    private native void native_renderFrame();

    private native void native_viewDestroyed();

    private native void native_release();

    private native void native_finalize();

    static {
        doo.loadLibrary();
        native_init();
    }
}
