package com.doo.doo;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;

@TargetApi(17)
public final class doo {
    private EGLDisplay This;
    private EGLContext thing;
    private EGLConfig of;
    private int darkness;

    public doo() {
        this((EGLContext) null, 0);
    }

    public doo(EGLContext var1, int var2) {
        this.This = EGL14.EGL_NO_DISPLAY;
        this.thing = EGL14.EGL_NO_CONTEXT;
        this.of = null;
        this.darkness = -1;
        if (this.This != EGL14.EGL_NO_DISPLAY) {
            throw new RuntimeException("EGL already set up");
        } else {
            if (var1 == null) {
                var1 = EGL14.EGL_NO_CONTEXT;
            }

            this.This = EGL14.eglGetDisplay(0);
            if (this.This == EGL14.EGL_NO_DISPLAY) {
                throw new RuntimeException("unable to get EGL14 display");
            } else {
                int[] var3 = new int[2];
                if (!EGL14.eglInitialize(this.This, var3, 0, var3, 1)) {
                    this.This = null;
                    throw new RuntimeException("unable to initialize EGL14");
                } else {
                    EGLConfig var4;
                    int[] var5;
                    EGLContext var6;
                    if ((var2 & 2) != 0) {
                        var4 = this.thing(var2, 3);
                        if (var4 != null) {
                            var5 = new int[]{12440, 3, 12344};
                            var6 = EGL14.eglCreateContext(this.This, var4, var1, var5, 0);
                            if (EGL14.eglGetError() == 12288) {
                                this.of = var4;
                                this.thing = var6;
                                this.darkness = 3;
                            }
                        }
                    }

                    if (this.thing == EGL14.EGL_NO_CONTEXT) {
                        var4 = this.thing(var2, 2);
                        if (var4 == null) {
                            throw new RuntimeException("Unable to find a suitable EGLConfig");
                        }

                        var5 = new int[]{12440, 2, 12344};
                        var6 = EGL14.eglCreateContext(this.This, var4, var1, var5, 0);
                        this.This("eglCreateContext");
                        this.of = var4;
                        this.thing = var6;
                        this.darkness = 2;
                    }

                    int[] var7 = new int[1];
                    EGL14.eglQueryContext(this.This, this.thing, 12440, var7, 0);
                }
            }
        }
    }

    private EGLConfig thing(int var1, int var2) {
        int var3 = 4;
        if (var2 >= 3) {
            var3 |= 64;
        }

        int[] var4 = new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 0, 12352, var3, 12344, 0, 12344};
        if ((var1 & 1) != 0) {
            var4[var4.length - 3] = 12610;
            var4[var4.length - 2] = 1;
        }

        EGLConfig[] var5 = new EGLConfig[1];
        int[] var6 = new int[1];
        return !EGL14.eglChooseConfig(this.This, var4, 0, var5, 0, var5.length, var6, 0) ? null : var5[0];
    }

    public void This() {
        if (this.This != EGL14.EGL_NO_DISPLAY) {
            EGL14.eglMakeCurrent(this.This, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_SURFACE, EGL14.EGL_NO_CONTEXT);
            EGL14.eglDestroyContext(this.This, this.thing);
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.This);
        }

        this.This = EGL14.EGL_NO_DISPLAY;
        this.thing = EGL14.EGL_NO_CONTEXT;
        this.of = null;
    }

    protected void finalize() throws Throwable {
        try {
            if (this.This != EGL14.EGL_NO_DISPLAY) {
                this.This();
            }
        } finally {
            super.finalize();
        }

    }

    public void This(EGLSurface var1) {
        EGL14.eglDestroySurface(this.This, var1);
    }

    public EGLSurface This(Object var1) {
        if (!(var1 instanceof Surface) && !(var1 instanceof SurfaceTexture)) {
            throw new RuntimeException("invalid surface: " + var1);
        } else {
            int[] var2 = new int[]{12344};
            EGLSurface var3 = EGL14.eglCreateWindowSurface(this.This, this.of, var1, var2, 0);
            this.This("eglCreateWindowSurface");
            if (var3 == null) {
                throw new RuntimeException("surface was null");
            } else {
                return var3;
            }
        }
    }

    public EGLSurface This(int var1, int var2) {
        int[] var3 = new int[]{12375, var1, 12374, var2, 12344};
        EGLSurface var4 = EGL14.eglCreatePbufferSurface(this.This, this.of, var3, 0);
        this.This("eglCreatePbufferSurface");
        if (var4 == null) {
            throw new RuntimeException("surface was null");
        } else {
            return var4;
        }
    }

    public void thing(EGLSurface var1) {
        if (this.This == EGL14.EGL_NO_DISPLAY) {
        }

        if (!EGL14.eglMakeCurrent(this.This, var1, var1, this.thing)) {
            throw new RuntimeException("eglMakeCurrent failed");
        }
    }

    public boolean of(EGLSurface var1) {
        return EGL14.eglSwapBuffers(this.This, var1);
    }

    public boolean darkness(EGLSurface var1) {
        return this.thing.equals(EGL14.eglGetCurrentContext()) && var1.equals(EGL14.eglGetCurrentSurface(12377));
    }

    public int This(EGLSurface var1, int var2) {
        int[] var3 = new int[1];
        EGL14.eglQuerySurface(this.This, var1, var2, var3, 0);
        return var3[0];
    }

    private void This(String var1) {
        int var2;
        if ((var2 = EGL14.eglGetError()) != 12288) {
            throw new RuntimeException(var1 + ": EGL error: 0x" + Integer.toHexString(var2));
        }
    }
}
