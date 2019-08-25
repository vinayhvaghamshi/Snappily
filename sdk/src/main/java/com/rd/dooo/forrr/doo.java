package com.rd.dooo.forrr;

import android.graphics.PointF;

public class doo {
    private PointF This;
    private PointF thing;
    private PointF of;

    public doo() {
        this.This = new PointF();
        this.thing = new PointF();
        this.of = new PointF();
    }

    public doo(PointF var1, PointF var2, PointF var3) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
    }

    public void This(float var1, float var2) {
        this.This.set(var1, var2);
    }

    public PointF This() {
        return this.This;
    }

    public void thing(float var1, float var2) {
        this.thing.set(var1, var2);
    }

    public PointF thing() {
        return this.thing;
    }

    public void of(float var1, float var2) {
        this.of.set(var1, var2);
    }

    public PointF of() {
        return this.of;
    }
}
