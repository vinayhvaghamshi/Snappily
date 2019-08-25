package com.rd.veuisdk.model;

import android.content.Context;
import android.graphics.Rect;

import com.rd.vecore.models.EffectType;
import com.rd.veuisdk.R.color;

public class throww {
    private Context This;
    private EffectType thing;
    private int of;
    private float darkness;
    private float I;
    private Rect acknowledge;

    public throww(Context var1) {
        this.thing = EffectType.NONE;
        this.acknowledge = new Rect();
        this.This = var1;
        this.This(var1);
    }

    public EffectType This() {
        return this.thing;
    }

    public void This(EffectType var1) {
        this.thing = var1;
        this.This(this.This);
    }

    public int thing() {
        return this.of;
    }

    private void This(Context var1) {
        if (this.thing == EffectType.NONE) {
            this.of = 0;
        } else {
            this.of = var1.getResources().getColor(color.color_time_effect_bg);
        }

    }

    public Rect of() {
        return this.acknowledge;
    }

    public void This(int var1, int var2, int var3, int var4) {
        this.acknowledge.set(var1, var2, var3, var4);
    }

    public float darkness() {
        return this.darkness;
    }

    public void This(float var1) {
        this.darkness = var1;
    }

    public float I() {
        return this.I;
    }

    public void thing(float var1) {
        this.I = var1;
    }
}
