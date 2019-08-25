package com.rd.recorder.dooo;

import java.io.Serializable;

public class doo implements Serializable {
    private int[] This = new int[7];

    public doo() {
    }

    public doo(int[] var1) {
        System.arraycopy(var1, 0, this.This, 0, var1.length);
    }

    public boolean This(doo var1) {
        return this.of() == var1.of() && this.acknowledge() == var1.acknowledge() && this.From() == var1.From() && this.darkness() == var1.darkness() && this.I() == var1.I() && this.mine() == var1.mine();
    }

    public String toString() {
        return String.format("bitrate:%d,sample rate:%d,channels:%d", this.darkness(), this.of(), this.acknowledge());
    }

    public void This() {
        this.This(44100);
        this.thing(65536);
        this.I(100);
        this.darkness(1);
        this.acknowledge(16);
        this.of(0);
    }

    public int[] thing() {
        return this.This;
    }

    public int of() {
        return this.This[1];
    }

    public void This(int var1) {
        this.This[1] = var1;
    }

    public int darkness() {
        return this.This[5];
    }

    public void thing(int var1) {
        this.This[5] = Math.max(8192, var1);
    }

    public int I() {
        return this.This[4];
    }

    public void of(int var1) {
        this.This[4] = var1;
    }

    public int acknowledge() {
        return this.This[2];
    }

    public void darkness(int var1) {
        this.This[2] = var1;
    }

    public int mine() {
        return this.This[3];
    }

    public void I(int var1) {
        this.This[3] = var1;
    }

    public int From() {
        return this.This[6];
    }

    public void acknowledge(int var1) {
        this.This[6] = var1;
    }
}
