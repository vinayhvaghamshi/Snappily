package com.rd.recorder.dooo;

import android.annotation.SuppressLint;

import java.io.Serializable;

public class iff implements Serializable {
    private int[] This = new int[20];
    private String thing = "VideoConfiguration";

    public iff() {
    }

    public boolean This(iff var1) {
        return this.darkness() == var1.darkness() && this.I() == var1.I() && this.From() == var1.From() && this.The() == var1.The() && this.thing() == var1.thing() && this.acknowledge() == var1.acknowledge() && this.This() == var1.This();
    }

    @SuppressLint("DefaultLocale")
    public String toString() {
        return String.format("vw:%d,vh:%d,pw:%d,ph:%d,bitrate:%d,frame rate:%d ,id:%d", this.darkness(), this.I(), this.From(), this.The(), this.This(), this.thing(), this.hashCode());
    }

    public iff(int[] var1) {
        System.arraycopy(var1, 0, this.This, 0, var1.length);
    }

    public void This(int var1) {
        this.This[3] = var1;
    }

    public int This() {
        return this.This[3];
    }

    public void thing(int var1) {
        this.This[4] = var1;
    }

    public int thing() {
        return this.This[4];
    }

    public void of(int var1) {
        if (var1 > 0) {
            this.This[11] = var1;
        } else if (var1 == 0) {
            this.This[11] = var1;
        }

    }

    public int of() {
        return this.This[11];
    }

    public void This(int var1, int var2) {
        this.This[1] = var1;
        this.This[2] = var2;
    }

    public void thing(int var1, int var2) {
        this.This(var1, var2, false);
    }

    public void This(int var1, int var2, boolean var3) {
        this.This[7] = var1;
        this.This[8] = var2;
        if (var3 && Math.max(this.darkness(), this.I()) > Math.max(this.From(), this.The())) {
            this.of(var1, var2);
        }

    }

    public void of(int var1, int var2) {
        this.This[5] = var1;
        this.This[6] = var2;
    }

    public int darkness() {
        return this.This[5];
    }

    public int I() {
        return this.This[6];
    }

    public int acknowledge() {
        return this.This[10];
    }

    public void This(boolean var1) {
        if (var1) {
            this.This(524288);
            this.thing(15);
            this.of(480, 640);
            this.of(5);
        } else {
            this.This(2097152);
            this.thing(24);
            this.of(480, 640);
            this.of(1);
        }

    }

    public int[] mine() {
        return this.This;
    }

    public int From() {
        return this.This[7] == 0 ? this.darkness() : this.This[7];
    }

    public int The() {
        return this.This[8] == 0 ? this.I() : this.This[8];
    }

    public void thing(boolean var1) {
        this.This[9] = var1 ? 1 : 0;
    }

    public boolean Tempest() {
        return this.This[9] == 1;
    }
}
