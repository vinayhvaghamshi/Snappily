package com.rd.recorder;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Message;

class intt {
    private boolean This = false;
    private breakk thing;
    private final int of = 6000;
    private Handler darkness = new Handler() {
        public void handleMessage(Message var1) {
            if (var1.what == 6000) {
                int var2 = (int) intt.this.thing.thing();
                intt.this.thing.This(intt.this.thing.thing());
                intt.this.darkness.postDelayed(intt.this.I, (long) var2);
            }

        }
    };
    private Runnable I = new Runnable() {
        public void run() {
            intt.this.darkness.removeCallbacks(this);
            intt.this.darkness.sendEmptyMessage(6000);
        }
    };

    public intt(Context var1) {
        this.thing = new breakk(var1);
    }

    void This(String var1) {
        this.This = false;
        this.thing.This(var1);
        if (this.thing.This()) {
            this.of();
        }

    }

    boolean This() {
        return this.thing.This();
    }

    boolean thing() {
        return this.This;
    }

    void of() {
        this.This = true;
        this.darkness.removeCallbacks(this.I);
        this.darkness.removeMessages(6000);
        this.darkness.sendEmptyMessage(6000);
    }

    void darkness() {
        if (this.This) {
            this.This = false;
        }

        this.darkness.removeCallbacks(this.I);
        this.darkness.removeMessages(6000);
    }

    void This(Canvas var1, int var2, int var3, int var4, int var5, int var6, int[] var7, int[] var8, int[] var9, RectF var10) {
        if (this.This && this.thing.This(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10)) {
        }

    }
}
