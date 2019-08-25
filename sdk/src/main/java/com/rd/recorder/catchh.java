package com.rd.recorder;

import android.graphics.Bitmap;
import android.opengl.EGLContext;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

import com.doo.doo.intt;

import java.io.IOException;
import java.lang.ref.WeakReference;

class catchh implements Runnable {
    private intt This;
    private com.doo.doo.doo thing;
    private volatile catchh.doo of;
    private Object darkness = new Object();
    private boolean I;
    private boolean acknowledge;
    private catchh.forr mine;
    private String From;
    private int The;

    public catchh(catchh.forr var1) {
        this.mine = var1;
    }

    public void This(EGLContext var1, int var2, int var3, String var4, int var5, longg var6) {
        if (null == this.thing) {
            this.thing = new com.doo.doo.doo(var1, 0);
        }

        this.This(new catchh.iff(var2, var3, var4, var5));
        this.This(var6);
    }

    public String This() {
        return this.From;
    }

    public int thing() {
        return this.The;
    }

    public void This(catchh.iff var1) {
        synchronized (this.darkness) {
            if (this.acknowledge) {
                Log.w("EglShotView", "Previewer thread already running");
                return;
            }

            this.acknowledge = true;
            (new Thread(this, "ScreenShot")).start();

            while (true) {
                if (this.I) {
                    break;
                }

                try {
                    this.darkness.wait();
                } catch (InterruptedException var5) {
                }
            }
        }

        this.of.sendMessage(this.of.obtainMessage(0, var1));
    }

    public void of() {
        if (null != this.of) {
            this.of.sendMessage(this.of.obtainMessage(1));
            this.of.sendMessage(this.of.obtainMessage(5));
        }

    }

    public void This(longg var1) {
        synchronized (this.darkness) {
            if (!this.I) {
                return;
            }
        }

        this.of.sendMessage(this.of.obtainMessage(2, 0, 0, var1));
    }

    public void run() {
        Looper.prepare();
        synchronized (this.darkness) {
            this.of = new catchh.doo(this);
            this.I = true;
            this.darkness.notify();
        }

        Looper.loop();
        synchronized (this.darkness) {
            this.I = this.acknowledge = false;
            this.of = null;
        }
    }

    private void thing(catchh.iff var1) {
        this.From = var1.of;
        this.The = var1.darkness;
        this.This(var1.This, var1.thing);
    }

    private void thing(longg var1) {
        if (null != var1.mine) {
            var1.mine.This(var1);
            this.I();
        }

        this.of();
    }

    private void darkness() {
        this.acknowledge();
    }

    private void I() {
        try {
            Bitmap var1 = this.This.I();
            if (this.mine != null) {
                this.mine.This(var1);
            }
        } catch (IOException var2) {
            if (this.mine != null) {
                this.mine.This((Bitmap) null);
            }
        }

    }

    private void This(int var1, int var2) {
        this.This = new intt(this.thing, var1, var2);
        this.This.darkness();
    }

    private void acknowledge() {
        if (this.This != null) {
            this.This.acknowledge();
            this.This = null;
        }

        if (this.thing != null) {
            this.thing.This();
            this.thing = null;
        }

    }

    private static class doo extends Handler {
        private WeakReference<catchh> This;

        public doo(catchh var1) {
            this.This = new WeakReference(var1);
        }

        public void handleMessage(Message var1) {
            int var2 = var1.what;
            Object var3 = var1.obj;
            catchh var4 = (catchh) this.This.get();
            if (var4 == null) {
                Log.w("EglShotView", "PreviewerHandler.handleMessage: Previewer is null");
            } else {
                switch (var2) {
                    case 0:
                        var4.thing((catchh.iff) var3);
                        break;
                    case 1:
                        var4.darkness();
                        break;
                    case 2:
                        var4.thing((longg) var3);
                        break;
                    case 3:
                    case 4:
                    default:
                        throw new RuntimeException("Unhandled msg what=" + var2);
                    case 5:
                        Looper.myLooper().quit();
                }

            }
        }
    }

    private class iff {
        int This;
        int thing;
        String of;
        int darkness;

        public iff(int var2, int var3, String var4, int var5) {
            this.This = var2;
            this.thing = var3;
            this.of = var4;
            this.darkness = var5;
        }

        public String toString() {
            return "TexturePreviewConfig [mWidth=" + this.This + ", mHeight=" + this.thing + ", mfilepath=" + this.of + "]";
        }
    }

    public interface forr {
        void This(Bitmap var1);
    }
}
