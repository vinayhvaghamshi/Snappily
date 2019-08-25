package com.rd.vecore.models;

public class AETextFocusTimeLine {
    private float This;
    private float thing;

    public AETextFocusTimeLine(float var1, float var2) {
        this.This = var1;
        this.thing = var2;
    }

    public float getStartFrame() {
        return this.This;
    }

    public void setStartFrame(float var1) {
        this.This = var1;
    }

    public float getEndFrame() {
        return this.thing;
    }

    public void setEndFrame(float var1) {
        this.thing = var1;
    }
}
