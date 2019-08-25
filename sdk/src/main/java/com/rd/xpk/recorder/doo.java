package com.rd.xpk.recorder;

import android.media.AudioRecord;
import android.os.Message;
import android.os.Process;

import java.io.File;
import java.io.IOException;

public final class doo {
    private static final forr This;
    private AudioRecord thing = null;
    private int of;
    private short[] darkness;
    private iff I;
    private boolean acknowledge = false;
    private File mine;
    private long From;

    public doo(File var1) {
        this.mine = var1;
    }

    public void This() throws IOException {
        if (!this.acknowledge) {
            this.of();
            this.thing.startRecording();
            (new Thread() {
                long This = 0L;

                public void run() {
                    Process.setThreadPriority(-19);
                    doo.this.acknowledge = true;
                    synchronized (doo.this) {
                        doo.this.notifyAll();
                    }

                    doo.this.From = System.currentTimeMillis();

                    while (doo.this.acknowledge) {
                        int var1 = doo.this.thing.read(doo.this.darkness, 0, doo.this.of);
                        if (var1 > 0) {
                            this.This += (long) var1;
                            doo.this.I.This(doo.this.darkness, var1);
                        }
                    }

                    long var7 = System.currentTimeMillis() - doo.this.From;
                    long var3 = 44100L * var7 / 1000L;

                    while (this.This < var3 && doo.this.acknowledge) {
                        int var5 = doo.this.thing.read(doo.this.darkness, 0, doo.this.of);
                        if (var5 > 0) {
                            this.This += (long) var5;
                            doo.this.I.This(doo.this.darkness, var5);
                        }
                    }

                    doo.this.thing.stop();
                    doo.this.thing.release();
                    doo.this.thing = null;
                    Message var8 = Message.obtain(doo.this.I.This(), 1);
                    var8.sendToTarget();
                }
            }).start();
            synchronized (this) {
                try {
                    this.wait();
                } catch (InterruptedException var4) {
                }

            }
        }
    }

    public void thing() {
        this.acknowledge = false;

        try {
            this.I.join(1500L);
        } catch (InterruptedException var2) {
            var2.printStackTrace();
        }

    }

    private void of() throws IOException {
        this.of = AudioRecord.getMinBufferSize(44100, 16, This.thing());
        int var1 = This.This();
        int var2 = this.of / var1;
        if (var2 % 160 != 0) {
            var2 += 160 - var2 % 160;
            this.of = var2 * var1;
        }

        this.thing = new AudioRecord(1, 44100, 16, This.thing(), this.of);
        this.darkness = new short[this.of];
        LameUtil.init(44100, 1, 44100, 32, 7);
        this.I = new iff(this.mine, this.of);
        this.I.start();
        this.thing.setRecordPositionUpdateListener(this.I, this.I.This());
        this.thing.setPositionNotificationPeriod(160);
    }

    static {
        This = forr.thing;
    }
}
