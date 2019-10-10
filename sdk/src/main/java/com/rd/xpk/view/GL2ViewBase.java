package com.rd.xpk.view;

import android.content.Context;
import android.opengl.GLDebugHelper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.SurfaceHolder.Callback;

import com.rd.xpk.editor.utils.EditorUtils;

import java.io.Writer;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;

import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import javax.microedition.khronos.opengles.GL;
import javax.microedition.khronos.opengles.GL10;

public abstract class GL2ViewBase extends SurfaceView implements Callback {
    public static final int RENDERMODE_WHEN_DIRTY = 0;
    public static final int RENDERMODE_CONTINUOUSLY = 1;
    public static final int DEBUG_CHECK_GL_ERROR = 1;
    public static final int DEBUG_LOG_GL_CALLS = 2;
    private static final GL2ViewBase.neww This = new GL2ViewBase.neww();
    private final WeakReference<GL2ViewBase> thing = new WeakReference(this);
    private GL2ViewBase.forr of;
    private GL2ViewBase.longg darkness;
    private boolean I;
    private GL2ViewBase.gotoo acknowledge;
    private GL2ViewBase.thisss mine;
    private GL2ViewBase.doo From;
    private GL2ViewBase.bytee The;
    private int Tempest;
    private int V;
    private boolean i;
    private boolean Though;

    public GL2ViewBase(Context var1) {
        super(var1);
        this.This();
    }

    public GL2ViewBase(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This();
    }

    protected void finalize() throws Throwable {
        try {
            if (this.of != null) {
                this.of.From();
            }
        } finally {
            super.finalize();
        }

    }

    private void This() {
        SurfaceHolder var1 = this.getHolder();
        var1.addCallback(this);
        if (!this.isInEditMode()) {
            this.initRenderer(false, 0, 8);
        }

    }

    public void setGLWrapper(GL2ViewBase.bytee var1) {
        this.The = var1;
    }

    public void setDebugFlags(int var1) {
        this.Tempest = var1;
    }

    public int getDebugFlags() {
        return this.Tempest;
    }

    public void setPreserveEGLContextOnPause(boolean var1) {
        this.Though = var1;
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.Though;
    }

    public void setRenderer(GL2ViewBase.longg var1) {
        this.of();
        if (this.acknowledge == null) {
            this.acknowledge = new GL2ViewBase.voidd(true);
        }

        if (this.mine == null) {
            this.mine = new GL2ViewBase.tryy();
        }

        if (this.From == null) {
            this.From = new GL2ViewBase.charr();
        }

        this.darkness = var1;
        this.of = new GL2ViewBase.forr(this.thing);
        this.of.start();
    }

    public void setEGLContextFactory(GL2ViewBase.thisss var1) {
        this.of();
        this.mine = var1;
    }

    public void setEGLWindowSurfaceFactory(GL2ViewBase.doo var1) {
        this.of();
        this.From = var1;
    }

    public void setEGLConfigChooser(GL2ViewBase.gotoo var1) {
        this.of();
        this.acknowledge = var1;
    }

    public void setEGLConfigChooser(boolean var1) {
        this.setEGLConfigChooser(new GL2ViewBase.voidd(var1));
    }

    public void setEGLConfigChooser(boolean var1, int var2, int var3) {
        if (EditorUtils.hasJellyBeanMR2()) {
            if (var1) {
                this.setEGLConfigChooser(8, 8, 8, 8, var2, var3);
            }

            this.setEGLConfigChooser(8, 8, 8, 0, var2, var3);
        } else {
            this.setEGLConfigChooser(5, 6, 5, 0, var2, var3);
        }

        if (var1) {
            this.getHolder().setFormat(-3);
        }

    }

    public void setEGLConfigChooser(int var1, int var2, int var3, int var4, int var5, int var6) {
        this.setEGLConfigChooser(new GL2ViewBase.casee(var1, var2, var3, var4, var5, var6));
    }

    public void setEGLContextClientVersion(int var1) {
        this.of();
        this.V = var1;
    }

    public void setRenderMode(int var1) {
        this.of.This(var1);
    }

    public int getRenderMode() {
        return this.of.thing();
    }

    public void requestRender() {
        this.of.of();
    }

    public void surfaceCreated(SurfaceHolder var1) {
        this.of.darkness();
    }

    public void surfaceDestroyed(SurfaceHolder var1) {
        this.of.I();
    }

    public void surfaceChanged(SurfaceHolder var1, int var2, int var3, int var4) {
        this.of.This(var3, var4);
    }

    public void onPause() {
        this.of.acknowledge();
    }

    public void onResume() {
        this.of.mine();
    }

    public void queueEvent(Runnable var1) {
        this.of.This(var1);
    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.I && this.darkness != null) {
            int var1 = 1;
            if (this.of != null) {
                var1 = this.of.thing();
            }

            this.of = new GL2ViewBase.forr(this.thing);
            if (var1 != 1) {
                this.of.This(var1);
            }

            this.of.start();
        }

        this.I = false;
    }

    protected void onDetachedFromWindow() {
        if (this.of != null) {
            this.of.From();
        }

        this.I = true;
        super.onDetachedFromWindow();
    }

    private void of() {
        if (this.of != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    protected abstract void initRenderer(boolean var1, int var2, int var3);

    protected void checkEglError(String var1, EGL10 var2) {
        int var3;
        while ((var3 = var2.eglGetError()) != 12288) {
            Log.e("GL2ViewBase", String.format("%s: EGL error: 0x%x", var1, var3));
        }

    }

    private static class neww {
        private static String This = "GLThreadManager";
        private boolean thing;
        private int of;
        private boolean darkness;
        private boolean I;
        private boolean acknowledge;
        private GL2ViewBase.forr mine;

        private neww() {
        }

        public synchronized void This(GL2ViewBase.forr var1) {
            var1.thing = true;
            if (this.mine == var1) {
                this.mine = null;
            }

            this.notifyAll();
        }

        public boolean thing(GL2ViewBase.forr var1) {
            if (this.mine != var1 && this.mine != null) {
                this.of();
                if (this.I) {
                    return true;
                } else {
                    if (this.mine != null) {
                        this.mine.The();
                    }

                    return false;
                }
            } else {
                this.mine = var1;
                this.notifyAll();
                return true;
            }
        }

        public void of(GL2ViewBase.forr var1) {
            if (this.mine == var1) {
                this.mine = null;
            }

            this.notifyAll();
        }

        public synchronized boolean This() {
            return this.acknowledge;
        }

        public synchronized boolean thing() {
            this.of();
            return !this.I;
        }

        public synchronized void This(GL10 var1) {
            if (!this.darkness) {
                this.of();
                String var2 = var1.glGetString(7937);
                if (this.of < 131072) {
                    this.I = !var2.startsWith("Q3Dimension MSM7500 ");
                    this.notifyAll();
                }

                this.acknowledge = !this.I;
                this.darkness = true;
            }

        }

        private void of() {
            if (!this.thing) {
                try {
                    Class var1 = Class.forName("android.os.SystemProperties");
                    Method var2 = var1.getMethod("getInt", String.class, Integer.TYPE);
                    this.of = (Integer) var2.invoke(var1, "ro.opengles.version", 0);
                    var2 = null;
                } catch (Exception var3) {
                    var3.printStackTrace();
                }

                if (this.of >= 131072) {
                    this.I = true;
                }

                this.thing = true;
            }

        }
    }

    static class elsee extends Writer {
        private StringBuilder This = new StringBuilder();

        elsee() {
        }

        public void close() {
            this.This();
        }

        public void flush() {
            this.This();
        }

        public void write(char[] var1, int var2, int var3) {
            for (int var4 = 0; var4 < var3; ++var4) {
                char var5 = var1[var2 + var4];
                if (var5 == '\n') {
                    this.This();
                } else {
                    this.This.append(var5);
                }
            }

        }

        private void This() {
            if (this.This.length() > 0) {
                Log.v("GLSurfaceView", this.This.toString());
                this.This.delete(0, this.This.length());
            }

        }
    }

    static class forr extends Thread {
        private boolean This;
        private boolean thing;
        private boolean of;
        private boolean darkness;
        private boolean I;
        private boolean acknowledge;
        private boolean mine;
        private boolean From;
        private boolean The;
        private boolean Tempest;
        private boolean V;
        private int i = 0;
        private int Though = 0;
        private int thiss = 1;
        private boolean be = true;
        private boolean madness;
        private ArrayList<Runnable> yet = new ArrayList();
        private boolean there = true;
        private GL2ViewBase.iff is;
        private WeakReference<GL2ViewBase> method;

        forr(WeakReference<GL2ViewBase> var1) {
            forr.this.method = var1;
        }

        public void run() {
            forr.this.setName("GLThread " + forr.this.getId());

            try {
                forr.this.i();
            } catch (InterruptedException var5) {
            } finally {
                GL2ViewBase.This.This(forr.this);
            }

        }

        private void Tempest() {
            if (forr.this.The) {
                GL2ViewBase var1 = (GL2ViewBase) forr.this.method.get();
                if (var1 != null) {
                    var1.darkness.onSurfaceDestroyed((GL10) null);
                }

                forr.this.The = false;
                forr.this.is.I();
            }

        }

        private void V() {
            if (forr.this.From) {
                forr.this.is.acknowledge();
                forr.this.From = false;
                GL2ViewBase.This.of(forr.this);
            }

        }

        private void i() throws InterruptedException {
            forr.this.is = new GL2ViewBase.iff(forr.this.method);
            forr.this.From = false;
            forr.this.The = false;
            boolean var33 = false;

            GL2ViewBase var15;
            try {
                var33 = true;
                GL10 var1 = null;
                boolean var2 = false;
                boolean var3 = false;
                boolean var4 = false;
                boolean var5 = false;
                boolean var6 = false;
                boolean var7 = false;
                boolean var8 = false;
                boolean var9 = false;
                int var10 = 0;
                int var11 = 0;
                Runnable var12 = null;

                label445:
                while (true) {
                    while (true) {
                        synchronized (GL2ViewBase.This) {
                            while (true) {
                                if (forr.this.This) {
                                    var33 = false;
                                    break label445;
                                }

                                if (!forr.this.yet.isEmpty()) {
                                    var12 = (Runnable) forr.this.yet.remove(0);
                                    break;
                                }

                                boolean var14 = false;
                                if (forr.this.darkness != forr.this.of) {
                                    var14 = forr.this.of;
                                    forr.this.darkness = forr.this.of;
                                    GL2ViewBase.This.notifyAll();
                                }

                                if (forr.this.V) {
                                    forr.this.Tempest();
                                    forr.this.V();
                                    forr.this.V = false;
                                    var9 = true;
                                }

                                if (var5) {
                                    forr.this.Tempest();
                                    forr.this.V();
                                    var5 = false;
                                }

                                if (var14 && forr.this.The) {
                                    forr.this.Tempest();
                                }

                                if (var14 && forr.this.From) {
                                    var15 = (GL2ViewBase) forr.this.method.get();
                                    boolean var16 = var15 == null ? false : var15.Though;
                                    if (!var16 || GL2ViewBase.This.This()) {
                                        forr.this.V();
                                    }
                                }

                                if (var14 && GL2ViewBase.This.thing()) {
                                    forr.this.is.acknowledge();
                                }

                                if (!forr.this.I && !forr.this.mine) {
                                    if (forr.this.The) {
                                        forr.this.Tempest();
                                    }

                                    forr.this.mine = true;
                                    forr.this.acknowledge = false;
                                    GL2ViewBase.This.notifyAll();
                                }

                                if (forr.this.I && forr.this.mine) {
                                    forr.this.mine = false;
                                    GL2ViewBase.This.notifyAll();
                                }

                                if (var8) {
                                    var7 = false;
                                    var8 = false;
                                    forr.this.madness = true;
                                    GL2ViewBase.This.notifyAll();
                                }

                                if (forr.this.Though()) {
                                    if (!forr.this.From) {
                                        if (var9) {
                                            var9 = false;
                                        } else if (GL2ViewBase.This.thing(forr.this)) {
                                            try {
                                                forr.this.is.This();
                                            } catch (RuntimeException var39) {
                                                GL2ViewBase.This.of(forr.this);
                                                throw var39;
                                            }

                                            forr.this.From = true;
                                            var2 = true;
                                            GL2ViewBase.This.notifyAll();
                                        }
                                    }

                                    if (forr.this.From && !forr.this.The) {
                                        forr.this.The = true;
                                        var3 = true;
                                        var4 = true;
                                        var6 = true;
                                    }

                                    if (forr.this.The) {
                                        if (forr.this.there) {
                                            var6 = true;
                                            var10 = forr.this.i;
                                            var11 = forr.this.Though;
                                            var7 = true;
                                            var3 = true;
                                            forr.this.there = false;
                                        }

                                        forr.this.be = false;
                                        GL2ViewBase.This.notifyAll();
                                        break;
                                    }
                                }

                                GL2ViewBase.This.wait();
                            }
                        }

                        if (var12 != null) {
                            var12.run();
                            var12 = null;
                        } else {
                            if (var3) {
                                if (!forr.this.is.thing()) {
                                    synchronized (GL2ViewBase.This) {
                                        forr.this.Tempest = true;
                                        forr.this.acknowledge = true;
                                        GL2ViewBase.This.notifyAll();
                                        continue;
                                    }
                                }

                                synchronized (GL2ViewBase.This) {
                                    forr.this.Tempest = true;
                                    GL2ViewBase.This.notifyAll();
                                }

                                var3 = false;
                            }

                            if (var4) {
                                var1 = (GL10) forr.this.is.of();
                                GL2ViewBase.This.This(var1);
                                var4 = false;
                            }

                            GL2ViewBase var13;
                            if (var2) {
                                var13 = (GL2ViewBase) forr.this.method.get();
                                if (var13 != null) {
                                    var13.darkness.onSurfaceCreated(var1, forr.this.is.darkness);
                                }

                                var2 = false;
                            }

                            if (var6) {
                                var13 = (GL2ViewBase) forr.this.method.get();
                                if (var13 != null) {
                                    var13.darkness.onSurfaceChanged(var1, var10, var11);
                                }

                                var6 = false;
                            }

                            var13 = (GL2ViewBase) forr.this.method.get();
                            if (var13 != null) {
                                var13.darkness.onDrawFrame(var1);
                            }

                            int var42 = forr.this.is.darkness();
                            switch (var42) {
                                case 12288:
                                    break;
                                case 12302:
                                    var5 = true;
                                    break;
                                default:
                                    GL2ViewBase.iff.This("GLThread", "eglSwapBuffers", var42);
                                    synchronized (GL2ViewBase.This) {
                                        forr.this.acknowledge = true;
                                        GL2ViewBase.This.notifyAll();
                                    }
                            }

                            if (var7) {
                                var8 = true;
                            }
                        }
                    }
                }
            } finally {
                if (var33) {
                    synchronized (GL2ViewBase.This) {
                        forr.this.Tempest();
                        forr.this.V();
                        GL2ViewBase var23 = (GL2ViewBase) forr.this.method.get();
                        if (var23 != null) {
                            var23.darkness = null;
                            System.gc();
                        }

                    }
                }
            }

            synchronized (GL2ViewBase.This) {
                forr.this.Tempest();
                forr.this.V();
                var15 = (GL2ViewBase) forr.this.method.get();
                if (var15 != null) {
                    var15.darkness = null;
                    System.gc();
                }

            }
        }

        public boolean This() {
            return forr.this.From && forr.this.The && forr.this.Though();
        }

        private boolean Though() {
            return !forr.this.darkness && forr.this.I && !forr.this.acknowledge && forr.this.i > 0 && forr.this.Though > 0 && (forr.this.be || forr.this.thiss == 1);
        }

        public void This(int var1) {
            if (0 <= var1 && var1 <= 1) {
                synchronized (GL2ViewBase.This) {
                    forr.this.thiss = var1;
                    GL2ViewBase.This.notifyAll();
                }
            } else {
                throw new IllegalArgumentException("renderMode");
            }
        }

        public int thing() {
            synchronized (GL2ViewBase.This) {
                return forr.this.thiss;
            }
        }

        public void of() {
            synchronized (GL2ViewBase.This) {
                forr.this.be = true;
                GL2ViewBase.This.notifyAll();
            }
        }

        public void darkness() {
            synchronized (GL2ViewBase.This) {
                forr.this.I = true;
                forr.this.Tempest = false;
                GL2ViewBase.This.notifyAll();

                while (forr.this.mine && !forr.this.Tempest && !forr.this.thing) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void I() {
            synchronized (GL2ViewBase.This) {
                forr.this.I = false;
                GL2ViewBase.This.notifyAll();

                while (!forr.this.mine && !forr.this.thing) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void acknowledge() {
            synchronized (GL2ViewBase.This) {
                forr.this.of = true;
                GL2ViewBase.This.notifyAll();

                while (!forr.this.thing && !forr.this.darkness) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void mine() {
            synchronized (GL2ViewBase.This) {
                forr.this.of = false;
                forr.this.be = true;
                forr.this.madness = false;
                GL2ViewBase.This.notifyAll();

                while (!forr.this.thing && forr.this.darkness && !forr.this.madness) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void This(int var1, int var2) {
            synchronized (GL2ViewBase.This) {
                forr.this.i = var1;
                forr.this.Though = var2;
                forr.this.there = true;
                forr.this.be = true;
                forr.this.madness = false;
                GL2ViewBase.This.notifyAll();

                while (!forr.this.thing && !forr.this.darkness && !forr.this.madness && forr.this.This()) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var6) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void From() {
            synchronized (GL2ViewBase.This) {
                forr.this.This = true;
                GL2ViewBase.This.notifyAll();

                while (!forr.this.thing) {
                    try {
                        GL2ViewBase.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void The() {
            forr.this.V = true;
            GL2ViewBase.This.notifyAll();
        }

        public void This(Runnable var1) {
            if (var1 == null) {
                throw new IllegalArgumentException("r must not be null");
            } else {
                synchronized (GL2ViewBase.This) {
                    forr.this.yet.add(var1);
                    GL2ViewBase.This.notifyAll();
                }
            }
        }
    }

    private static class iff {
        private WeakReference<GL2ViewBase> acknowledge;
        EGL10 This;
        EGLDisplay thing;
        EGLSurface of;
        EGLConfig darkness;
        EGLContext I;

        public iff(WeakReference<GL2ViewBase> var1) {
            this.acknowledge = var1;
        }

        public void This() {
            this.This = (EGL10) EGLContext.getEGL();
            this.thing = this.This.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (this.thing == EGL10.EGL_NO_DISPLAY) {
                throw new RuntimeException("eglGetDisplay failed");
            } else {
                int[] var1 = new int[2];
                if (!this.This.eglInitialize(this.thing, var1)) {
                    throw new RuntimeException("eglInitialize failed");
                } else {
                    GL2ViewBase var2 = (GL2ViewBase) this.acknowledge.get();
                    if (var2 == null) {
                        this.darkness = null;
                        this.I = null;
                    } else {
                        while (true) {
                            try {
                                this.darkness = var2.acknowledge.This(this.This, this.thing);
                                if (null != this.darkness) {
                                    this.I = var2.mine.This(this.This, this.thing, this.darkness);
                                }
                            } catch (Exception var4) {
                            }

                            if (null != this.darkness && this.This.eglGetError() == 12288 && this.I != null && this.I != EGL10.EGL_NO_CONTEXT) {
                                break;
                            }

                            if (var2.i) {
                                var2.i = false;
                                var2.acknowledge = var2.acknowledge.This();
                            } else {
                                if (var2.V != 3) {
                                    break;
                                }

                                var2.V = 2;
                                var2.acknowledge = var2.acknowledge.This();
                            }
                        }
                    }

                    if (this.I == null || this.I == EGL10.EGL_NO_CONTEXT) {
                        this.I = null;
                        this.This("createContext");
                    }

                    this.of = null;
                }
            }
        }

        public boolean thing() {
            if (this.This == null) {
                throw new RuntimeException("egl not initialized");
            } else if (this.thing == null) {
                throw new RuntimeException("eglDisplay not initialized");
            } else if (this.darkness == null) {
                throw new RuntimeException("mEglConfig not initialized");
            } else {
                this.mine();
                GL2ViewBase var1 = (GL2ViewBase) this.acknowledge.get();
                if (var1 != null) {
                    this.of = var1.From.This(this.This, this.thing, this.darkness, var1.getHolder());
                } else {
                    this.of = null;
                }

                if (this.of != null && this.of != EGL10.EGL_NO_SURFACE) {
                    if (!this.This.eglMakeCurrent(this.thing, this.of, this.of, this.I)) {
                        This("EGLHelper", "eglMakeCurrent", this.This.eglGetError());
                        return false;
                    } else {
                        return true;
                    }
                } else {
                    int var2 = this.This.eglGetError();
                    if (var2 == 12299) {
                        Log.e("EglHelper", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
                    }

                    return false;
                }
            }
        }

        GL of() {
            GL var1 = this.I.getGL();
            GL2ViewBase var2 = (GL2ViewBase) this.acknowledge.get();
            if (var2 != null) {
                if (var2.The != null) {
                    var1 = var2.The.This(var1);
                }

                if ((var2.Tempest & 3) != 0) {
                    int var3 = 0;
                    GL2ViewBase.elsee var4 = null;
                    if ((var2.Tempest & 1) != 0) {
                        var3 |= 1;
                    }

                    if ((var2.Tempest & 2) != 0) {
                        var4 = new GL2ViewBase.elsee();
                    }

                    var1 = GLDebugHelper.wrap(var1, var3, var4);
                }
            }

            return var1;
        }

        public int darkness() {
            return !this.This.eglSwapBuffers(this.thing, this.of) ? this.This.eglGetError() : 12288;
        }

        public void I() {
            this.mine();
        }

        private void mine() {
            if (this.of != null && this.of != EGL10.EGL_NO_SURFACE) {
                this.This.eglMakeCurrent(this.thing, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_SURFACE, EGL10.EGL_NO_CONTEXT);
                GL2ViewBase var1 = (GL2ViewBase) this.acknowledge.get();
                if (var1 != null) {
                    var1.From.This(this.This, this.thing, this.of);
                }

                this.of = null;
            }

        }

        public void acknowledge() {
            if (this.I != null) {
                GL2ViewBase var1 = (GL2ViewBase) this.acknowledge.get();
                if (var1 != null) {
                    var1.mine.This(this.This, this.thing, this.I);
                }

                this.I = null;
            }

            if (this.thing != null) {
                this.This.eglTerminate(this.thing);
                this.thing = null;
            }

        }

        private void This(String var1) {
            This(var1, this.This.eglGetError());
        }

        public static void This(String var0, int var1) {
            String var2 = thing(var0, var1);
            throw new RuntimeException(var2);
        }

        public static void This(String var0, String var1, int var2) {
            //Log.w(var0, thing(var1, var2));
        }

        public static String thing(String var0, int var1) {
            return var0 + " failed: " + var1;
        }
    }

    private class voidd extends GL2ViewBase.casee {
        public voidd(boolean var2) {
            super(5, 6, 5, 0, var2 ? 16 : 0, 0);
        }
    }

    private class casee extends GL2ViewBase.intt {
        private int[] Tempest = new int[1];
        int of;
        int darkness;
        int I;
        int acknowledge;
        int mine;
        int From;

        public casee(int var2, int var3, int var4, int var5, int var6, int var7) {
            super(new int[]{12324, var2, 12323, var3, 12322, var4, 12321, var5, 12325, var6, 12326, var7, 12339, GL2ViewBase.this.i ? 1028 : 4, 12344});
            this.of = var2;
            this.darkness = var3;
            this.I = var4;
            this.acknowledge = var5;
            this.mine = var6;
            this.From = var7;
        }

        public GL2ViewBase.gotoo This() {
            return GL2ViewBase.this.new casee(this.of, this.darkness, this.I, this.acknowledge, this.mine, this.From);
        }

        public EGLConfig This(EGL10 var1, EGLDisplay var2, EGLConfig[] var3) {
            EGLConfig[] var4 = var3;
            int var5 = var3.length;

            for (int var6 = 0; var6 < var5; ++var6) {
                EGLConfig var7 = var4[var6];
                int var8 = this.This(var1, var2, var7, 12325, 0);
                int var9 = this.This(var1, var2, var7, 12326, 0);
                if (var8 >= this.mine && var9 >= this.From) {
                    int var10 = this.This(var1, var2, var7, 12324, 0);
                    int var11 = this.This(var1, var2, var7, 12323, 0);
                    int var12 = this.This(var1, var2, var7, 12322, 0);
                    int var13 = this.This(var1, var2, var7, 12321, 0);
                    if (var10 == this.of && var11 == this.darkness && var12 == this.I && var13 == this.acknowledge) {
                        return var7;
                    }
                }
            }

            return null;
        }

        private int This(EGL10 var1, EGLDisplay var2, EGLConfig var3, int var4, int var5) {
            return var1.eglGetConfigAttrib(var2, var3, var4, this.Tempest) ? this.Tempest[0] : var5;
        }
    }

    private abstract class intt implements GL2ViewBase.gotoo {
        int[] This;

        public intt(int[] var2) {
            this.This = this.This(var2);
        }

        public EGLConfig This(EGL10 var1, EGLDisplay var2) {
            int[] var3 = new int[1];
            if (!var1.eglChooseConfig(var2, this.This, (EGLConfig[]) null, 0, var3)) {
                throw new IllegalArgumentException("eglChooseConfig failed");
            } else {
                int var4 = var3[0];
                if (var4 <= 0) {
                    throw new IllegalArgumentException("No configs match configSpec");
                } else {
                    EGLConfig[] var5 = new EGLConfig[var4];
                    if (!var1.eglChooseConfig(var2, this.This, var5, var4, var3)) {
                        return null;
                    } else {
                        EGLConfig var6 = this.This(var1, var2, var5);
                        if (var6 == null) {
                            throw new IllegalArgumentException("No config chosen");
                        } else {
                            return var6;
                        }
                    }
                }
            }
        }

        abstract EGLConfig This(EGL10 var1, EGLDisplay var2, EGLConfig[] var3);

        private int[] This(int[] var1) {
            if (GL2ViewBase.this.V != 2 && GL2ViewBase.this.V != 3) {
                return var1;
            } else {
                int var2 = var1.length;
                int[] var3 = new int[var2 + 2];
                System.arraycopy(var1, 0, var3, 0, var2 - 1);
                var3[var2 - 1] = 12352;
                int var4 = 4;
                if (GL2ViewBase.this.V >= 3) {
                    var4 |= 64;
                }

                var3[var2] = var4;
                var3[var2 + 1] = 12344;
                return var3;
            }
        }
    }

    public interface gotoo {
        EGLConfig This(EGL10 var1, EGLDisplay var2);

        GL2ViewBase.gotoo This();
    }

    private static class charr implements GL2ViewBase.doo {
        private charr() {
        }

        public EGLSurface This(EGL10 var1, EGLDisplay var2, EGLConfig var3, Object var4) {
            EGLSurface var5 = null;

            try {
                var5 = var1.eglCreateWindowSurface(var2, var3, var4, (int[]) null);
            } catch (IllegalArgumentException var7) {
                Log.e("GL2ViewBase", "eglCreateWindowSurface", var7);
            }

            return var5;
        }

        public void This(EGL10 var1, EGLDisplay var2, EGLSurface var3) {
            var1.eglDestroySurface(var2, var3);
        }
    }

    public interface doo {
        EGLSurface This(EGL10 var1, EGLDisplay var2, EGLConfig var3, Object var4);

        void This(EGL10 var1, EGLDisplay var2, EGLSurface var3);
    }

    private class tryy implements GL2ViewBase.thisss {
        private int thing;

        private tryy() {
            this.thing = 12440;
        }

        public EGLContext This(EGL10 var1, EGLDisplay var2, EGLConfig var3) {
            int[] var4 = new int[]{this.thing, GL2ViewBase.this.V, 12344};
            return var1.eglCreateContext(var2, var3, EGL10.EGL_NO_CONTEXT, GL2ViewBase.this.V != 0 ? var4 : null);
        }

        public void This(EGL10 var1, EGLDisplay var2, EGLContext var3) {
            if (!var1.eglDestroyContext(var2, var3)) {
                Log.e("DefaultContextFactory", "display:" + var2 + " context: " + var3);
                GL2ViewBase.iff.This("eglDestroyContex", var1.eglGetError());
            }

        }
    }

    public interface thisss {
        EGLContext This(EGL10 var1, EGLDisplay var2, EGLConfig var3);

        void This(EGL10 var1, EGLDisplay var2, EGLContext var3);
    }

    public interface longg {
        void onSurfaceCreated(GL10 var1, EGLConfig var2);

        void onSurfaceChanged(GL10 var1, int var2, int var3);

        void onDrawFrame(GL10 var1);

        void onSurfaceDestroyed(GL10 var1);
    }

    public interface bytee {
        GL This(GL var1);
    }
}
