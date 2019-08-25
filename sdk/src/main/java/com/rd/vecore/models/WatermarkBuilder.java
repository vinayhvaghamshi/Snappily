package com.rd.vecore.models;

import android.graphics.RectF;
import android.view.View;

public abstract class WatermarkBuilder {
    private String This;
    private float thing = 0.0F;
    private float of = 0.0F;
    private RectF darkness = new RectF();

    public WatermarkBuilder() {
    }

    public abstract View getView();

    public String getPath() {
        return this.This;
    }

    public void setPath(String var1) {
        this.This = var1;
    }

    public float getStartTime() {
        return this.thing;
    }

    public void setStartTime(float var1) {
        this.thing = var1;
    }

    public float getEndTime() {
        return this.of;
    }

    public void setEndTime(float var1) {
        this.of = var1;
    }

    public RectF getShowRect() {
        return this.darkness;
    }

    public void setShowRect(RectF var1) {
        this.darkness = var1;
    }
}
