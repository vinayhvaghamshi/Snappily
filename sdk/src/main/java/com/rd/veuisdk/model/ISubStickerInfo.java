package com.rd.veuisdk.model;

import android.os.Parcelable;

import com.rd.veuisdk.newww.iff;

public abstract class ISubStickerInfo implements Parcelable {
    int This = 100;
    int thing = 100;
    double of = 0.5D;
    double darkness = 0.5D;
    double I = 0.2D;
    double acknowledge = 0.5D;
    public int mine = -1;
    protected int From;
    float[] The;
    String Tempest;
    int V;
    int i;
    boolean Though;

    public ISubStickerInfo() {
        this.From = iff.This;
        this.The = new float[]{0.5F, 0.5F};
        this.V = -1;
        this.Though = false;
    }

    public double This() {
        return this.I;
    }

    public void This(Double var1) {
        this.I = var1;
    }

    public double thing() {
        return this.acknowledge;
    }

    public void thing(Double var1) {
        this.acknowledge = var1;
    }

    public int of() {
        return this.This;
    }

    public void This(int var1) {
        this.This = var1;
    }

    public int darkness() {
        return this.thing;
    }

    public double I() {
        return this.of;
    }

    public void This(double var1) {
        this.of = var1;
    }

    public double acknowledge() {
        return this.darkness;
    }

    public void thing(double var1) {
        this.darkness = var1;
    }

    public void thing(int var1) {
        this.thing = var1;
    }

    public float[] mine() {
        return this.The;
    }

    public void This(float[] var1) {
        this.The = var1;
        this.be();
    }

    public void of(int var1) {
        this.This(this.From() + (long) var1, this.The() + (long) var1);
    }

    public abstract long From();

    public abstract long The();

    public abstract void This(long var1, long var3);

    public void darkness(int var1) {
        this.From = var1;
        this.be();
    }

    public int Tempest() {
        return this.From;
    }

    public int V() {
        return this.mine;
    }

    public void I(int var1) {
        this.mine = var1;
    }

    public abstract void This(String var1);

    public String i() {
        return this.Tempest;
    }

    public void thing(String var1) {
        this.Tempest = var1;
        this.This(var1);
    }

    public int Though() {
        return this.V;
    }

    public void acknowledge(int var1) {
        this.V = var1;
        this.mine(this.V);
    }

    public int thisss() {
        return this.i;
    }

    public void mine(int var1) {
        this.i = var1;
    }

    public void be() {
        this.Though = true;
    }

    public boolean madness() {
        return this.Though;
    }

    public void yet() {
        this.Though = false;
    }
}
