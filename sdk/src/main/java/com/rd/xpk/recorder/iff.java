package com.rd.xpk.recorder;

import android.media.AudioRecord;
import android.media.AudioRecord.OnRecordPositionUpdateListener;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;

class iff extends Thread implements OnRecordPositionUpdateListener {
    private com.rd.xpk.recorder.iff.doo This;
    private byte[] thing;
    private FileOutputStream of;
    private CountDownLatch darkness = new CountDownLatch(1);
    private List<com.rd.xpk.recorder.iff.ifff> I = Collections.synchronizedList(new ArrayList());

    public iff(File var1, int var2) throws FileNotFoundException {
        this.of = new FileOutputStream(var1);
        this.thing = new byte[(int) (7200.0D + (double) (var2 * 2) * 1.25D)];
    }

    public void run() {
        Looper.prepare();
        this.This = new com.rd.xpk.recorder.iff.doo(this);
        this.darkness.countDown();
        Looper.loop();
    }

    public Handler This() {
        try {
            this.darkness.await();
        } catch (InterruptedException var2) {
            var2.printStackTrace();
        }

        return this.This;
    }

    public void onMarkerReached(AudioRecord var1) {
    }

    public void onPeriodicNotification(AudioRecord var1) {
        this.thing();
    }

    private int thing() {
        if (this.I.size() > 0) {
            com.rd.xpk.recorder.iff.ifff var1 = (com.rd.xpk.recorder.iff.ifff) this.I.remove(0);
            short[] var2 = var1.This();
            int var3 = var1.thing();
            int var4 = LameUtil.encode(var2, var2, var3, this.thing);
            if (var4 > 0) {
                try {
                    this.of.write(this.thing, 0, var4);
                } catch (IOException var6) {
                    var6.printStackTrace();
                }
            }

            Object var7 = null;
            var1 = null;
            return var3;
        } else {
            return 0;
        }
    }

    private void of() {
        int var1 = LameUtil.flush(this.thing);
        if (var1 > 0) {
            try {
                this.of.write(this.thing, 0, var1);
            } catch (IOException var11) {
                var11.printStackTrace();
            } finally {
                if (this.of != null) {
                    try {
                        this.of.close();
                    } catch (IOException var10) {
                        var10.printStackTrace();
                    }
                }

                LameUtil.close();
            }
        }

    }

    public void This(short[] var1, int var2) {
        this.I.add(new com.rd.xpk.recorder.iff.ifff(var1, var2));
    }

    private class ifff {
        private short[] thing;
        private int of;

        public ifff(short[] var2, int var3) {
            this.thing = (short[]) var2.clone();
            this.of = var3;
        }

        public short[] This() {
            return this.thing;
        }

        public int thing() {
            return this.of;
        }
    }

    static class doo extends Handler {
        WeakReference<com.rd.xpk.recorder.iff> This;

        public doo(com.rd.xpk.recorder.iff var1) {
            this.This = new WeakReference(var1);
        }

        public void handleMessage(Message var1) {
            if (var1.what == 1) {
                com.rd.xpk.recorder.iff var2 = (com.rd.xpk.recorder.iff) this.This.get();

                while (true) {
                    if (var2.thing() <= 0) {
                        this.removeCallbacksAndMessages((Object) null);
                        var2.of();
                        this.getLooper().quit();
                        break;
                    }
                }
            }

            super.handleMessage(var1);
        }
    }
}
