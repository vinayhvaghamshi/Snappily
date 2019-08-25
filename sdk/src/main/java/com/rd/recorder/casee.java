package com.rd.recorder;

import android.annotation.TargetApi;
import android.content.Context;
import android.opengl.EGL14;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.SystemClock;
import android.os.Build.VERSION;

import com.rd.recorder.api.IRecorderSourceCustom;

class casee implements IRecorderSourceCustom {
    private Recorder This;
    private int thing;
    private int of;
    private GLSurfaceView darkness;

    casee(Context var1) {
        this.This = new Recorder(var1, 2, (Handler) null);
    }

    @TargetApi(17)
    public boolean initialize(GLSurfaceView var1, int var2, int var3) {
        this.darkness = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness();
        if (this.This != null && var1 != null) {
            this.This.thing(-1);
            this.This.This(EGL14.eglGetCurrentContext());
            this.This.This(var2, var3);
        }

        return true;
    }

    public boolean videoEncodeAndTransmitBegin() {
        return this.This != null && this.This.mine() && this.This.darkness();
    }

    public boolean videoEncodeAndTransmitEnd() {
        if (this.This != null && this.This.mine()) {
            this.This.I();
            if (VERSION.SDK_INT >= 17) {
                this.This.This(SystemClock.elapsedRealtimeNanos(), (longg) null);
            }

            return true;
        } else {
            return false;
        }
    }

    public boolean audioEncodeAndTransmit(byte[] var1) {
        return this.This != null && this.This.mine() && this.This.thing(var1) >= 0;
    }

    public boolean audioMixEncodeAndTransmit(int var1, byte[] var2, float var3, int var4, int var5) {
        return this.This != null && this.This.mine() && var1 > 0 && this.This.This(var1, var2, var3, var4, var5) >= 0;
    }

    private void darkness() {
        if (this.This != null) {
            iff.would().is().This(this.thing, this.of);
            this.This.This(iff.would().is().thing());
            this.This.darkness(iff.would().is().isEnableHW());
            this.This.This(iff.would().is().This());
        }

    }

    public void This(int var1, String var2, String var3, double var4) throws RecorderStateException {
        if (this.This != null) {
            this.darkness();
            this.This.This(var1);
            if (this.This.The()) {
                throw new RecorderStateException(-4, "录制准备中..");
            } else if (this.This.mine()) {
                throw new RecorderStateException(-4, "录制进行中..");
            } else {
                this.This.This(var2, var3, var4);
                this.This.Tempest();
            }
        }
    }

    public boolean This() {
        return null != this.This && this.This.mine();
    }

    public boolean thing() {
        return null != this.This && this.This.I(true);
    }

    public void recycle() {
        if (this.darkness != null) {
            this.darkness.queueEvent(new Runnable() {
                public void run() {
                    synchronized (this) {
                        if (casee.this.This != null) {
                            casee.this.This.acknowledge();
                            casee.this.This.uninitializeTransmit();
                        }

                    }
                }
            });
            this.darkness = null;
        }

    }

    void of() {
        synchronized (this) {
            if (null != this.This) {
                this.This.This();
                this.This = null;
            }

        }
    }
}
