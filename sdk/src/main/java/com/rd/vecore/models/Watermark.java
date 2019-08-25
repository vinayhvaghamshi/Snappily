package com.rd.vecore.models;

import android.graphics.RectF;

public class Watermark {
    private String This;
    private float thing = 0.0F;
    private float of = 0.0F;
    private RectF darkness = new RectF();
    private int I;
    private boolean acknowledge;
    public static int MODE_DEFAULT = 0;
    public static int MODE_CUSTOM_RECT_EXPANDING = 1;
    public static int MODE_CUSTOM_RECT_KEEP = 2;
    public static int MODE_CUSTOM_RECT_NONE = 3;

    public Watermark(String var1) {
        this.I = MODE_DEFAULT;
        this.acknowledge = false;
        this.This = var1;
    }

    public String getPath() {
        return this.This;
    }

    public void setPath(String var1) {
        this.This = var1;
    }

    public int getShowMode() {
        return this.I;
    }

    public void setShowMode(int var1) {
        this.I = var1;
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

    public boolean isUseLayoutRect() {
        return this.acknowledge;
    }

    public void setUseLayoutRect(boolean var1) {
        this.acknowledge = var1;
    }
}
