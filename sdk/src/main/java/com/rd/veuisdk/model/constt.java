package com.rd.veuisdk.model;

import android.graphics.Rect;

import java.util.ArrayList;

public class constt {
    private int This;
    private int thing;
    private int of;
    private int darkness;
    private Rect I;
    private ArrayList<finall> acknowledge = new ArrayList();

    public constt() {
    }

    public int This() {
        return this.of;
    }

    public int thing() {
        return this.This;
    }

    public void This(int var1) {
        this.This = var1;
    }

    public int of() {
        return this.thing;
    }

    public void thing(int var1) {
        this.thing = var1;
    }

    public void of(int var1) {
        this.of = var1;
    }

    public int darkness() {
        return this.darkness;
    }

    public void darkness(int var1) {
        this.darkness = var1;
    }

    public Rect I() {
        return this.I;
    }

    public int acknowledge() {
        return this.darkness - this.of;
    }

    public void This(Rect var1) {
        this.I = var1;
    }

    public String toString() {
        return "SplitItem [tlstart=" + this.This + ", tlend=" + this.thing + ", start=" + this.of + ", end=" + this.darkness + ", mRect=" + this.I + ", list=" + this.acknowledge + "]";
    }

    public ArrayList<finall> mine() {
        return this.acknowledge;
    }

    public void This(ArrayList<finall>var1) {
        this.acknowledge = var1;
    }
}
