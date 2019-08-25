package com.rd.dooo.newww;

import android.annotation.SuppressLint;
import android.view.Choreographer;
import android.view.Choreographer.FrameCallback;

public class forr extends doo implements FrameCallback {
    private float thing = 1.0F;
    private boolean of = false;
    private long darkness = 0L;
    private float I = 0.0F;
    private int acknowledge = 0;
    private float mine = -2.14748365E9F;
    private float From = 2.14748365E9F;
    private com.rd.dooo.forr The;
    protected boolean This = false;

    public forr() {
    }

    public Object getAnimatedValue() {
        return this.darkness();
    }

    public float darkness() {
        return this.The == null ? 0.0F : (this.I - this.The.darkness()) / (this.The.I() - this.The.darkness());
    }

    public float getAnimatedFraction() {
        if (this.The == null) {
            return 0.0F;
        } else {
            return this.Though() ? (this.The() - this.I) / (this.The() - this.From()) : (this.I - this.From()) / (this.The() - this.From());
        }
    }

    public long getDuration() {
        return this.The == null ? 0L : (long) this.The.of();
    }

    public boolean isRunning() {
        return this.This;
    }

    @SuppressLint("WrongConstant")
    public void doFrame(long var1) {
        this.Tempest();
        if (this.The != null && this.isRunning()) {
            long var3 = System.nanoTime();
            long var5 = var3 - this.darkness;
            float var7 = this.i();
            float var8 = (float) var5 / var7;
            this.I += this.Though() ? -var8 : var8;
            boolean var9 = !neww.of(this.I, this.From(), this.The());
            this.I = neww.thing(this.I, this.From(), this.The());
            this.darkness = var3;
            this.of();
            if (var9) {
                if (this.getRepeatCount() != -1 && this.acknowledge >= this.getRepeatCount()) {
                    this.I = this.The();
                    this.V();
                    this.This(this.Though());
                } else {
                    this.This();
                    ++this.acknowledge;
                    if (this.getRepeatMode() == 2) {
                        this.of = !this.of;
                        this.acknowledge();
                    } else {
                        this.I = this.Though() ? this.The() : this.From();
                    }

                    this.darkness = var3;
                }
            }

            this.thisss();
        }
    }

    private float i() {
        return this.The == null ? 3.4028235E38F : 1.0E9F / this.The.acknowledge() / Math.abs(this.thing);
    }

    public void I() {
        this.The = null;
        this.mine = -2.14748365E9F;
        this.From = 2.14748365E9F;
    }

    public void This(com.rd.dooo.forr var1) {
        boolean var2 = this.The == null;
        this.The = var1;
        if (var2) {
            this.This((int) Math.max(this.mine, var1.darkness()), (int) Math.min(this.From, var1.I()));
        } else {
            this.This((int) var1.darkness(), (int) var1.I());
        }

        this.This((int) this.I);
        this.darkness = System.nanoTime();
    }

    public void This(int var1) {
        if (this.I != (float) var1) {
            this.I = neww.thing((float) var1, this.From(), this.The());
            this.darkness = System.nanoTime();
            this.of();
        }
    }

    public void This(int var1, int var2) {
        float var3 = this.The == null ? 1.4E-45F : this.The.darkness();
        float var4 = this.The == null ? 3.4028235E38F : this.The.I();
        this.mine = neww.thing((float) var1, var3, var4);
        this.From = neww.thing((float) var2, var3, var4);
        this.This((int) neww.thing(this.I, (float) var1, (float) var2));
    }

    public void acknowledge() {
        this.This(-this.mine());
    }

    public void This(float var1) {
        this.thing = var1;
    }

    public float mine() {
        return this.thing;
    }

    public void setRepeatMode(int var1) {
        super.setRepeatMode(var1);
        if (var1 != 2 && this.of) {
            this.of = false;
            this.acknowledge();
        }

    }

    public void cancel() {
        this.thing();
        this.V();
    }

    private boolean Though() {
        return this.mine() < 0.0F;
    }

    public float From() {
        if (this.The == null) {
            return 0.0F;
        } else {
            return this.mine == -2.14748365E9F ? this.The.darkness() : this.mine;
        }
    }

    public float The() {
        if (this.The == null) {
            return 0.0F;
        } else {
            return this.From == 2.14748365E9F ? this.The.I() : this.From;
        }
    }

    protected void Tempest() {
        this.V();
        Choreographer.getInstance().postFrameCallback(this);
        this.This = true;
    }

    protected void V() {
        Choreographer.getInstance().removeFrameCallback(this);
        this.This = false;
    }

    private void thisss() {
        if (this.The != null) {
            if (this.I < this.mine || this.I > this.From) {
                throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", this.mine, this.From, this.I));
            }
        }
    }
}
