package com.rd.veuisdk.utils;

import android.graphics.PointF;

import com.rd.vecore.models.AnimationObject;

import java.util.List;

public class nativee {
    private double This;
    private List<Float> thing;

    public nativee() {
    }

    public double This() {
        return this.This;
    }

    public void This(AnimationObject var1) {
        var1.setShowPointFs(new PointF((Float) this.thing.get(0) / 540.0F, (Float) this.thing.get(1) / 960.0F), new PointF((Float) this.thing.get(2) / 540.0F, (Float) this.thing.get(3) / 960.0F), new PointF((Float) this.thing.get(4) / 540.0F, (Float) this.thing.get(5) / 960.0F), new PointF((Float) this.thing.get(6) / 540.0F, (Float) this.thing.get(7) / 960.0F));
    }
}
