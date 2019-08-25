package com.rd.ireader;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.media.Image.Plane;
import android.media.ImageReader.OnImageAvailableListener;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.view.Surface;
import com.rd.lib.utils.CoreUtils;
import com.rd.lib.utils.DeviceSupportUtils;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;

@TargetApi(19)
public final class ExImageReader implements OnImageAvailableListener {
    public static final int ERROR_SURFACE_FORMAT = -201;
    public static final int ERROR_IMAGE_READER_OTHER = -401;
    private ImageReader This;
    private long m_lNativeContext;
    private HandlerThread thing;

    public ExImageReader(int var1, int var2, int var3, int var4) {
        if (var3 == -1) {
            var3 = DeviceSupportUtils.getImageReaderFormat();
        }

        var3 = (new ExImageReader.doo()).This(var1, var2, var3, var4);
        if (var3 == -1) {
            throw new UnsupportedOperationException("Image reader check failed.");
        } else {
            this.This = ImageReader.newInstance(var1, var2, var3, var4);
            this.thing = new HandlerThread("HandlerThread");
            this.thing.start();
            this.This.setOnImageAvailableListener(this, new Handler(this.thing.getLooper()));
            this.native_setup(new WeakReference(this), var3);
        }
    }

    private synchronized Surface This() {
        return null != this.This ? this.This.getSurface() : null;
    }

    private synchronized void thing() {
        if (null != this.This) {
            this.This.close();
            this.This = null;
        }

        if (this.thing != null) {
            if (CoreUtils.hasJELLY_BEAN_MR2()) {
                this.thing.quitSafely();
            } else {
                this.thing.quit();
            }

            this.thing = null;
        }

        if (this.m_lNativeContext != 0L) {
            this.native_release();
        }

    }

    private static Object postEventFromNative(Object var0, int var1, int var2, int var3, Object var4) {
        ExImageReader var5 = (ExImageReader)((WeakReference)var0).get();
        if (var5 == null) {
            return null;
        } else if (var1 == 1) {
            return var5.This();
        } else {
            if (var1 == 2) {
                var5.thing();
            }

            return null;
        }
    }

    public static final native void native_init();

    private final native void native_setup(Object var1, int var2);

    private native void native_release();

    private native void native_encodedata(long var1, ByteBuffer var3, int var4, int var5);

    private native void native_error(int var1);

    public synchronized void onImageAvailable(ImageReader var1) {
        if (this.This != null && this.m_lNativeContext != 0L && this.thing != null) {
            try {
                Image var2 = var1.acquireNextImage();
                if (null != var2) {
                    Plane[] var3 = var2.getPlanes();
                    int var4 = var2.getWidth();
                    int var5 = var3[0].getPixelStride();
                    int var6 = var3[0].getRowStride();
                    int var7 = var6 - var5 * var4;
                    long var8 = var2.getTimestamp();
                    ByteBuffer var10 = var3[0].getBuffer();
                    this.native_encodedata(var8, var10, var5, var7);
                    var2.close();
                }
            } catch (Exception var11) {
                if (!TextUtils.isEmpty(var11.getMessage()) && var11.getMessage().contains("format")) {
                    this.native_error(-201);
                } else {
                    this.native_error(-401);
                }
            }
        }

    }

    private static class doo implements OnImageAvailableListener {
        private ImageReader This;
        private HandlerThread thing;
        private int of;
        private EGLDisplay darkness;
        private EGLContext I;
        private EGLConfig acknowledge;
        private EGLSurface mine;

        private doo() {
            this.of = -1;
            this.darkness = EGL14.EGL_NO_DISPLAY;
            this.I = EGL14.EGL_NO_CONTEXT;
            this.acknowledge = null;
            this.mine = EGL14.EGL_NO_SURFACE;
        }

        public int This(int var1, int var2, int var3, int var4) {
            synchronized(this) {
                this.of = var3;
                this.This = ImageReader.newInstance(var1, var2, var3, var4);
                this.thing = new HandlerThread("HandlerThread");
                this.thing.start();
                this.This.setOnImageAvailableListener(this, new Handler(this.thing.getLooper()));
                this.thing();
                this.This((Object)this.This.getSurface());
                this.darkness();
                GLES20.glClear(16640);
                GLES20.glClearColor(0.0F, 0.0F, 0.0F, 1.0F);
                this.acknowledge();

                try {
                    this.wait();
                } catch (InterruptedException var8) {
                    var8.printStackTrace();
                }

                this.I();
                this.This();
            }

            return this.of;
        }

        private void This() {
            if (null != this.This) {
                this.This.close();
                this.This = null;
            }

            this.of();
            if (this.thing != null) {
                if (CoreUtils.hasJELLY_BEAN_MR2()) {
                    this.thing.quitSafely();
                } else {
                    this.thing.quit();
                }

                this.thing = null;
            }

        }

        public void onImageAvailable(ImageReader var1) {
            if (this.This != null && this.thing != null) {
                try {
                    var1.acquireNextImage().close();
                } catch (Exception var5) {
                    if (!TextUtils.isEmpty(var5.getMessage()) && var5.getMessage().contains("format")) {
                        if (this.of == 1) {
                            this.of = 2;
                        } else {
                            this.of = 1;
                        }
                    } else {
                        this.of = -1;
                    }
                }
            } else {
                this.of = -1;
            }

            synchronized(this) {
                this.notifyAll();
            }
        }

        private void thing() {
            if (this.darkness != EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("EGL already set up");
            } else {
                this.darkness = EGL14.eglGetDisplay(0);
                if (this.darkness == EGL14.EGL_NO_DISPLAY) {
                    throw new RuntimeException("unable to get EGL14 display");
                } else {
                    int[] var1 = new int[2];
                    if (!EGL14.eglInitialize(this.darkness, var1, 0, var1, 1)) {
                        this.darkness = null;
                        throw new RuntimeException("unable to initialize EGL14");
                    } else {
                        if (this.I == EGL14.EGL_NO_CONTEXT) {
                            EGLConfig var2 = this.This(0, 2);
                            if (var2 == null) {
                                throw new RuntimeException("Unable to find a suitable EGLConfig");
                            }

                            int[] var3 = new int[]{12440, 2, 12344};
                            EGLContext var4 = EGL14.eglCreateContext(this.darkness, var2, EGL14.EGL_NO_CONTEXT, var3, 0);
                            this.This("eglCreateContext");
                            this.acknowledge = var2;
                            this.I = var4;
                        }

                    }
                }
            }
        }

        private EGLConfig This(int var1, int var2) {
            int var3 = 4;
            if (var2 >= 3) {
                var3 |= 64;
            }

            int[] var4 = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 0, 12352, var3, 12344};
            EGLConfig[] var5 = new EGLConfig[1];
            int[] var6 = new int[1];
            return !EGL14.eglChooseConfig(this.darkness, var4, 0, var5, 0, var5.length, var6, 0) ? null : var5[0];
        }

        private void of() {
            if (this.darkness != EGL14.EGL_NO_DISPLAY) {
                EGL14.eglDestroySurface(this.darkness, this.mine);
                EGL14.eglMakeCurrent(this.darkness, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
                EGL14.eglDestroyContext(this.darkness, this.I);
                EGL14.eglReleaseThread();
                EGL14.eglTerminate(this.darkness);
            }

            this.darkness = EGL14.EGL_NO_DISPLAY;
            this.I = EGL14.EGL_NO_CONTEXT;
            this.acknowledge = null;
        }

        private void This(Object var1) {
            if (!(var1 instanceof Surface) && !(var1 instanceof SurfaceTexture)) {
                throw new RuntimeException("invalid surface: " + var1);
            } else {
                int[] var2 = new int[]{12344};
                this.mine = EGL14.eglCreateWindowSurface(this.darkness, this.acknowledge, var1, var2, 0);
                this.This("eglCreateWindowSurface");
                if (this.mine == null) {
                    throw new RuntimeException("surface was null");
                }
            }
        }

        private void darkness() {
            if (this.darkness == EGL14.EGL_NO_DISPLAY) {
            }

            if (!EGL14.eglMakeCurrent(this.darkness, this.mine, this.mine, this.I)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
        }

        private void I() {
            if (!EGL14.eglMakeCurrent(this.darkness, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT)) {
                throw new RuntimeException("eglMakeCurrent failed");
            }
        }

        private boolean acknowledge() {
            return EGL14.eglSwapBuffers(this.darkness, this.mine);
        }

        private void This(String var1) {
            int var2;
            if ((var2 = EGL14.eglGetError()) != 12288) {
                throw new RuntimeException(var1 + ": EGL error: 0x" + Integer.toHexString(var2));
            }
        }
    }
}
