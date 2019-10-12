package com.rd.recorder.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.opengl.GLDebugHelper;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.SurfaceHolder.Callback;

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

public class GLSurfaceView extends SurfaceView implements Callback {
    private static final GLSurfaceView.neww This = new GLSurfaceView.neww();
    private final WeakReference<GLSurfaceView> thing = new WeakReference(this);
    private GLSurfaceView.forr of;
    private GLSurfaceView.longg darkness;
    private boolean I;
    private GLSurfaceView.gotoo acknowledge;
    private GLSurfaceView.thisss mine;
    private GLSurfaceView.doo From;
    private GLSurfaceView.bytee The;
    private int Tempest;
    private int V;
    private boolean i;

    public GLSurfaceView(Context var1, boolean var2) {
        super(var1);
        this.This(var2);
    }

    public GLSurfaceView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This(false);
    }

    protected void finalize() throws Throwable {
        try {
            if (this.of != null) {
                this.of.acknowledge();
            }
        } finally {
            super.finalize();
        }

    }

    private void This(boolean var1) {
        this.This(2);
        SurfaceHolder var2 = this.getHolder();
        if (var1) {
            this.This(8, 8, 8, 8, 16, 0);
            var2.setFormat(-3);
        } else {
            this.This(false, 16, 0);
        }

        this.setZOrderOnTop(true);
        this.setZOrderMediaOverlay(true);
        var2.addCallback(this);
    }

    public void This(GLSurfaceView.longg var1) {
        this.of();
        if (this.acknowledge == null) {
            this.acknowledge = new GLSurfaceView.voidd(true);
        }

        if (this.mine == null) {
            this.mine = new GLSurfaceView.tryy();
        }

        if (this.From == null) {
            this.From = new GLSurfaceView.charr();
        }

        this.darkness = var1;
        this.of = new GLSurfaceView.forr(this.thing);
        this.of.start();
    }

    public void This(GLSurfaceView.gotoo var1) {
        this.of();
        this.acknowledge = var1;
    }

    public void This(boolean var1, int var2, int var3) {
        if (VERSION.SDK_INT >= 18) {
            if (var1) {
                this.This(8, 8, 8, 8, var2, var3);
            }

            this.This(8, 8, 8, 0, var2, var3);
        } else {
            this.This(5, 6, 5, 0, var2, var3);
        }

        if (var1) {
            this.getHolder().setFormat(-3);
        }

    }

    public void This(int var1, int var2, int var3, int var4, int var5, int var6) {
        this.This((GLSurfaceView.gotoo) (new GLSurfaceView.casee(var1, var2, var3, var4, var5, var6)));
    }

    public void This(int var1) {
        this.of();
        this.V = var1;
    }

    public void thing(int var1) {
        this.of.This(var1);
    }

    public void This() {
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

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.I && this.darkness != null) {
            int var1 = 1;
            if (this.of != null) {
                var1 = this.of.thing();
            }

            this.of = new GLSurfaceView.forr(this.thing);
            if (var1 != 1) {
                this.of.This(var1);
            }

            this.of.start();
        }

        this.I = false;
    }

    protected void onDetachedFromWindow() {
        if (this.of != null) {
            this.of.acknowledge();
        }

        this.I = true;
        super.onDetachedFromWindow();
    }

    private void of() {
        if (this.of != null) {
            throw new IllegalStateException("setRenderer has already been called for this instance.");
        }
    }

    private static class neww {
        private static String This = "GLThreadManager";
        private boolean thing;
        private int of;
        private boolean darkness;
        private boolean I;
        private boolean acknowledge;
        private GLSurfaceView.forr mine;

        private neww() {
        }

        public synchronized void This(GLSurfaceView.forr var1) {
            var1.thing = true;
            if (this.mine == var1) {
                this.mine = null;
            }

            this.notifyAll();
        }

        public boolean thing(GLSurfaceView.forr var1) {
            if (this.mine != var1 && this.mine != null) {
                this.of();
                if (this.I) {
                    return true;
                } else {
                    if (this.mine != null) {
                        this.mine.mine();
                    }

                    return false;
                }
            } else {
                this.mine = var1;
                this.notifyAll();
                return true;
            }
        }

        public void of(GLSurfaceView.forr var1) {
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
                    @SuppressLint("PrivateApi") Class var1 = Class.forName("android.os.SystemProperties");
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
        private ArrayList<Runnable> yet = new ArrayList<>();
        private boolean there = true;
        private GLSurfaceView.iff is;
        private WeakReference<GLSurfaceView> method;

        forr(WeakReference<GLSurfaceView> var1) {
            forr.this.method = var1;
        }

        public void run() {
            forr.this.setName("GLThread " + forr.this.getId());

            try {
                forr.this.Tempest();
            } catch (InterruptedException var5) {
            } finally {
                GLSurfaceView.This.This(forr.this);
            }
        }

        private void From() {
            if (forr.this.The) {
                GLSurfaceView var1 = (GLSurfaceView) forr.this.method.get();
                if (var1 != null) {
                    var1.darkness.This((GL10) null);
                }

                forr.this.The = false;
                forr.this.is.I();
            }
        }

        private void The() {
            if (forr.this.From) {
                forr.this.is.acknowledge();
                forr.this.From = false;
                GLSurfaceView.This.of(forr.this);
            }
        }

        private void Tempest() throws InterruptedException {
            forr.this.is = new GLSurfaceView.iff(forr.this.method);
            forr.this.From = false;
            forr.this.The = false;
            boolean var32 = false;

            GLSurfaceView var14;
            try {
                var32 = true;
                GL10 var1 = null;
                boolean var2 = false;
                boolean var3 = false;
                boolean var4 = false;
                boolean var5 = false;
                boolean var6 = false;
                boolean var7 = false;
                boolean var8 = false;
                int var9 = 0;
                int var10 = 0;
                Runnable var11 = null;

                label439:
                while (true) {
                    while (true) {
                        synchronized (GLSurfaceView.This) {
                            while (true) {
                                if (forr.this.This) {
                                    var32 = false;
                                    break label439;
                                }

                                if (!forr.this.yet.isEmpty()) {
                                    var11 = (Runnable) forr.this.yet.remove(0);
                                    break;
                                }

                                boolean var13 = false;
                                if (forr.this.darkness != forr.this.of) {
                                    var13 = forr.this.of;
                                    forr.this.darkness = forr.this.of;
                                    GLSurfaceView.This.notifyAll();
                                }

                                if (forr.this.V) {
                                    forr.this.From();
                                    forr.this.The();
                                    forr.this.V = false;
                                }

                                if (var5) {
                                    forr.this.From();
                                    forr.this.The();
                                    var5 = false;
                                }

                                if (var13 && forr.this.The) {
                                    forr.this.From();
                                }

                                if (var13 && forr.this.From) {
                                    var14 = (GLSurfaceView) forr.this.method.get();
                                    boolean var15 = var14 == null ? false : var14.i;
                                    if (!var15 || GLSurfaceView.This.This()) {
                                        forr.this.The();
                                    }
                                }

                                if (var13 && GLSurfaceView.This.thing()) {
                                    forr.this.is.acknowledge();
                                }

                                if (!forr.this.I && !forr.this.mine) {
                                    if (forr.this.The) {
                                        forr.this.From();
                                    }

                                    forr.this.mine = true;
                                    forr.this.acknowledge = false;
                                    GLSurfaceView.This.notifyAll();
                                }

                                if (forr.this.I && forr.this.mine) {
                                    forr.this.mine = false;
                                    GLSurfaceView.This.notifyAll();
                                }

                                if (var8) {
                                    var7 = false;
                                    var8 = false;
                                    forr.this.madness = true;
                                    GLSurfaceView.This.notifyAll();
                                }

                                if (forr.this.V()) {
                                    if (!forr.this.From && GLSurfaceView.This.thing(forr.this)) {
                                        try {
                                            forr.this.is.This();
                                        } catch (RuntimeException var38) {
                                            GLSurfaceView.This.of(forr.this);
                                            throw var38;
                                        }

                                        forr.this.From = true;
                                        var2 = true;
                                        GLSurfaceView.This.notifyAll();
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
                                            var9 = forr.this.i;
                                            var10 = forr.this.Though;
                                            var7 = true;
                                            var3 = true;
                                            forr.this.there = false;
                                        }

                                        forr.this.be = false;
                                        GLSurfaceView.This.notifyAll();
                                        break;
                                    }
                                }

                                GLSurfaceView.This.wait();
                            }
                        }

                        if (var11 != null) {
                            var11.run();
                            var11 = null;
                        } else {
                            if (var3) {
                                if (!forr.this.is.thing()) {
                                    synchronized (GLSurfaceView.This) {
                                        forr.this.Tempest = true;
                                        forr.this.acknowledge = true;
                                        GLSurfaceView.This.notifyAll();
                                        continue;
                                    }
                                }

                                synchronized (GLSurfaceView.This) {
                                    forr.this.Tempest = true;
                                    GLSurfaceView.This.notifyAll();
                                }

                                var3 = false;
                            }

                            if (var4) {
                                var1 = (GL10) forr.this.is.of();
                                GLSurfaceView.This.This(var1);
                                var4 = false;
                            }

                            GLSurfaceView var12;
                            if (var2) {
                                var12 = (GLSurfaceView) forr.this.method.get();
                                if (var12 != null) {
                                    var12.darkness.This(var1, forr.this.is.darkness);
                                }

                                var2 = false;
                            }

                            if (var6) {
                                var12 = (GLSurfaceView) forr.this.method.get();
                                if (var12 != null) {
                                    var12.darkness.This(var1, var9, var10);
                                }

                                var6 = false;
                            }

                            var12 = (GLSurfaceView) forr.this.method.get();
                            if (var12 != null) {
                                var12.darkness.thing(var1);
                            }

                            int var41 = forr.this.is.darkness();
                            switch (var41) {
                                case 12288:
                                    break;
                                case 12302:
                                    var5 = true;
                                    break;
                                default:
                                    GLSurfaceView.iff.This("GLThread", "eglSwapBuffers", var41);
                                    synchronized (GLSurfaceView.This) {
                                        forr.this.acknowledge = true;
                                        GLSurfaceView.This.notifyAll();
                                    }
                            }

                            if (var7) {
                                var8 = true;
                            }
                        }
                    }
                }
            } finally {
                if (var32) {
                    synchronized (GLSurfaceView.This) {
                        forr.this.From();
                        forr.this.The();
                        GLSurfaceView var22 = (GLSurfaceView) forr.this.method.get();
                        if (var22 != null) {
                            var22.darkness = null;
                            System.gc();
                        }

                    }
                }
            }

            synchronized (GLSurfaceView.This) {
                forr.this.From();
                forr.this.The();
                var14 = (GLSurfaceView) forr.this.method.get();
                if (var14 != null) {
                    var14.darkness = null;
                    System.gc();
                }

            }
        }

        public boolean This() {
            return forr.this.From && forr.this.The && forr.this.V();
        }

        private boolean V() {
            return !forr.this.darkness && forr.this.I && !forr.this.acknowledge && forr.this.i > 0 && forr.this.Though > 0 && (forr.this.be || forr.this.thiss == 1);
        }

        public void This(int var1) {
            if (0 <= var1 && var1 <= 1) {
                synchronized (GLSurfaceView.This) {
                    forr.this.thiss = var1;
                    GLSurfaceView.This.notifyAll();
                }
            } else {
                throw new IllegalArgumentException("renderMode");
            }
        }

        public int thing() {
            synchronized (GLSurfaceView.This) {
                return forr.this.thiss;
            }
        }

        public void of() {
            synchronized (GLSurfaceView.This) {
                forr.this.be = true;
                GLSurfaceView.This.notifyAll();
            }
        }

        public void darkness() {
            synchronized (GLSurfaceView.This) {
                forr.this.I = true;
                forr.this.Tempest = false;
                GLSurfaceView.This.notifyAll();

                while (forr.this.mine && !forr.this.Tempest && !forr.this.thing) {
                    try {
                        GLSurfaceView.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void I() {
            synchronized (GLSurfaceView.This) {
                forr.this.I = false;
                GLSurfaceView.This.notifyAll();

                while (!forr.this.mine && !forr.this.thing) {
                    try {
                        GLSurfaceView.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

                forr.this.mine();
            }
        }

        public void This(int var1, int var2) {
            synchronized (GLSurfaceView.This) {
                forr.this.i = var1;
                forr.this.Though = var2;
                forr.this.there = true;
                forr.this.be = true;
                forr.this.madness = false;
                GLSurfaceView.This.notifyAll();

                while (!forr.this.thing && !forr.this.darkness && !forr.this.madness && forr.this.This()) {
                    try {
                        GLSurfaceView.This.wait();
                    } catch (InterruptedException var6) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void acknowledge() {
            synchronized (GLSurfaceView.This) {
                forr.this.This = true;
                GLSurfaceView.This.notifyAll();

                while (!forr.this.thing) {
                    try {
                        GLSurfaceView.This.wait();
                    } catch (InterruptedException var4) {
                        Thread.currentThread().interrupt();
                    }
                }

            }
        }

        public void mine() {
            forr.this.V = true;
            GLSurfaceView.This.notifyAll();
        }
    }

    private static class iff {
        private WeakReference<GLSurfaceView> acknowledge;
        EGL10 This;
        EGLDisplay thing;
        EGLSurface of;
        EGLConfig darkness;
        EGLContext I;

        public iff(WeakReference<GLSurfaceView> var1) {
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
                    GLSurfaceView var2 = (GLSurfaceView) this.acknowledge.get();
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

                            if (null != this.darkness && this.This.eglGetError() == 12288 && this.I != null && this.I != EGL10.EGL_NO_CONTEXT || var2.V != 3) {
                                break;
                            }

                            var2.V = 2;
                            var2.acknowledge = var2.acknowledge.This();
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
                GLSurfaceView var1 = (GLSurfaceView) this.acknowledge.get();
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
            GLSurfaceView var2 = (GLSurfaceView) this.acknowledge.get();
            if (var2 != null) {
                if (var2.The != null) {
                    var1 = var2.The.This(var1);
                }

                if ((var2.Tempest & 3) != 0) {
                    int var3 = 0;
                    GLSurfaceView.elsee var4 = null;
                    if ((var2.Tempest & 1) != 0) {
                        var3 |= 1;
                    }

                    if ((var2.Tempest & 2) != 0) {
                        var4 = new GLSurfaceView.elsee();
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
                GLSurfaceView var1 = (GLSurfaceView) this.acknowledge.get();
                if (var1 != null) {
                    var1.From.This(this.This, this.thing, this.of);
                }

                this.of = null;
            }

        }

        public void acknowledge() {
            if (this.I != null) {
                GLSurfaceView var1 = (GLSurfaceView) this.acknowledge.get();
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
            Log.w(var0, thing(var1, var2));
        }

        public static String thing(String var0, int var1) {
            return var0 + " failed: " + var1;
        }
    }

    private class voidd extends GLSurfaceView.casee {
        public voidd(boolean var2) {
            super(5, 6, 5, 0, var2 ? 16 : 0, 0);
        }
    }

    private class casee extends GLSurfaceView.intt {
        private int[] Tempest = new int[1];
        protected int of;
        protected int darkness;
        protected int I;
        protected int acknowledge;
        protected int mine;
        protected int From;

        public casee(int var2, int var3, int var4, int var5, int var6, int var7) {
            super(new int[]{12324, var2, 12323, var3, 12322, var4, 12321, var5, 12325, var6, 12326, var7, 12344});
            this.of = var2;
            this.darkness = var3;
            this.I = var4;
            this.acknowledge = var5;
            this.mine = var6;
            this.From = var7;
        }

        public GLSurfaceView.gotoo This() {
            return GLSurfaceView.this.new casee(this.of, this.darkness, this.I, this.acknowledge, this.mine, this.From);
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

    private abstract class intt implements GLSurfaceView.gotoo {
        protected int[] This;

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
            if (GLSurfaceView.this.V != 2 && GLSurfaceView.this.V != 3) {
                return var1;
            } else {
                int var2 = var1.length;
                int[] var3 = new int[var2 + 2];
                System.arraycopy(var1, 0, var3, 0, var2 - 1);
                var3[var2 - 1] = 12352;
                int var4 = 4;
                if (GLSurfaceView.this.V >= 3) {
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

        GLSurfaceView.gotoo This();
    }

    private static class charr implements GLSurfaceView.doo {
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

    private class tryy implements GLSurfaceView.thisss {
        private int thing;

        private tryy() {
            this.thing = 12440;
        }

        public EGLContext This(EGL10 var1, EGLDisplay var2, EGLConfig var3) {
            int[] var4 = new int[]{this.thing, GLSurfaceView.this.V, 12344};
            return var1.eglCreateContext(var2, var3, EGL10.EGL_NO_CONTEXT, GLSurfaceView.this.V != 0 ? var4 : null);
        }

        public void This(EGL10 var1, EGLDisplay var2, EGLContext var3) {
            if (!var1.eglDestroyContext(var2, var3)) {
                Log.e("DefaultContextFactory", "display:" + var2 + " context: " + var3);
                GLSurfaceView.iff.This("eglDestroyContex", var1.eglGetError());
            }

        }
    }

    public interface thisss {
        EGLContext This(EGL10 var1, EGLDisplay var2, EGLConfig var3);

        void This(EGL10 var1, EGLDisplay var2, EGLContext var3);
    }

    public interface longg {
        void This(GL10 var1, EGLConfig var2);

        void This(GL10 var1, int var2, int var3);

        void thing(GL10 var1);

        void This(GL10 var1);
    }

    public interface bytee {
        GL This(GL var1);
    }
}
