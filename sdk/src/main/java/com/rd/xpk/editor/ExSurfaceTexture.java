package com.rd.xpk.editor;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture.OnFrameAvailableListener;
import android.os.Build.VERSION;
import android.view.Surface;
import com.rd.xpk.editor.utils.iff;
import java.lang.ref.WeakReference;

final class ExSurfaceTexture implements OnFrameAvailableListener {
    public static final String TAG = "ExSurfaceTexture";
    private SurfaceTexture This;
    private long m_lNativeContext;
    private boolean thing;
    private float[] of;
    private final Object darkness = new Object();
    private int I;
    private int acknowledge;

    public ExSurfaceTexture(int var1) {
        this.This();
        this.of = new float[16];

        for(int var2 = 0; var2 < this.of.length; ++var2) {
            this.of[var2] = 1.0F;
        }

        this.This = new SurfaceTexture(var1);
        this.This.setOnFrameAvailableListener(this);
        this.This(1, 1);
        Surface var4 = new Surface(this.This);
        Canvas var3 = null;
        if (VERSION.SDK_INT >= 23) {
            var3 = var4.lockHardwareCanvas();
        } else {
            var3 = var4.lockCanvas((Rect)null);
        }

        var3.drawColor(0);
        var4.unlockCanvasAndPost(var3);
        var4.release();
        this.This.updateTexImage();
    }

    private void This(int var1, int var2) {
        if (this.I != var1 || this.acknowledge != var2) {
            if (VERSION.SDK_INT >= 15) {
                this.This.setDefaultBufferSize(var1, var2);
            }

            this.I = var1;
            this.acknowledge = var2;
        }

    }

    public void release() {
        if (this.This != null) {
            if (VERSION.SDK_INT >= 16) {
                this.This.detachFromGLContext();
            }

            this.This.setOnFrameAvailableListener((OnFrameAvailableListener)null);
            this.This.release();
            this.This = null;
        }

        if (this.m_lNativeContext != 0L) {
            this.native_release();
        }

        this.of = null;
    }

    public void onFrameAvailable(SurfaceTexture var1) {
        synchronized(this.darkness) {
            if (this.thing) {
                iff.w("ExSurfaceTexture", " frame could be dropped");
            }

            this.thing = true;
            this.darkness.notifyAll();
        }
    }

    private boolean This(int var1) {
        synchronized(this.darkness) {
            while(true) {
                if (!this.thing) {
                    boolean var10000;
                    try {
                        if (var1 > 0) {
                            this.darkness.wait((long)var1);
                        }

                        if (this.thing) {
                            continue;
                        }

                        var10000 = false;
                    } catch (InterruptedException var5) {
                        iff.d("HWCodec", "updateTexImage called," + var5.toString());
                        return false;
                    }

                    return var10000;
                }

                this.thing = false;
                break;
            }
        }

        this.This.updateTexImage();
        this.This.getTransformMatrix(this.of);
        this.native_setTransformMatrix(this.of);
        return true;
    }

    public Surface getSurface() {
        return new Surface(this.This);
    }

    private static Object postEventFromNative(Object var0, int var1, int var2, int var3, Object var4) {
        ExSurfaceTexture var5 = (ExSurfaceTexture)((WeakReference)var0).get();
        if (var5 == null) {
            return null;
        } else if (var1 == 1) {
            return var5.This(var2) ? true : null;
        } else if (var1 == 2) {
            return var5.getSurface();
        } else {
            if (var1 == 3) {
                var5.release();
            } else if (var1 == 4 && var2 > 0 && var3 > 0) {
                var5.This(var2, var3);
            }

            return null;
        }
    }

    private void This() {
        this.native_setup(new WeakReference(this));
    }

    static native void native_init();

    private native void native_setup(Object var1);

    private native void native_setTransformMatrix(float[] var1);

    private native void native_release();

    private native void native_finalize();
}
