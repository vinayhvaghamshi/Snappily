package com.rd.vecore.models;

public class AECustomTextInfo {
    private String This;
    private float thing;
    private float of;

    public AECustomTextInfo(String var1, float var2, float var3) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
    }

    public String getText() {
        return this.This;
    }

    public float getStartTime() {
        return this.thing;
    }

    public float getEndTime() {
        return this.of;
    }
}
