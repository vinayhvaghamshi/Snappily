package com.rd.veuisdk.model;

import android.graphics.Rect;
import com.rd.vecore.models.EffectType;

public class forr {
private EffectType This;
private int thing;
private float of;
private float darkness;
private Rect I = new Rect();
private int acknowledge = -1;

public int This() {
        return this.acknowledge;
        }

public String toString() {
        return "FilterEffectItem{type=" + this.This + ", color=" + this.thing + ", startTime=" + this.of + ", endTime=" + this.darkness + ", specialRect=" + this.I + ", filterId=" + this.acknowledge + '}';
        }

public forr(int var1, float var2, float var3, int var4) {
        this.This = EffectType.NONE;
        this.acknowledge = var1;
        this.of = var2;
        this.darkness = var3;
        this.thing = var4;
        }

public int thing() {
        return this.thing;
        }

public EffectType of() {
        return this.This;
        }

public void This(int var1, int var2, int var3, int var4) {
        this.I.set(var1, var2, var3, var4);
        }

public Rect darkness() {
        return this.I;
        }

public float I() {
        return this.of;
        }

public void This(float var1) {
        this.of = var1;
        }

public float acknowledge() {
        return this.darkness;
        }

public void thing(float var1) {
        this.darkness = var1;
        }
        }
