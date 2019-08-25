package com.rd.vecore.models;

public class Trailer {
    private String This;
    private float thing;
    private float of;

    public Trailer(String var1, float var2) {
        this(var1, var2, 0.0F);
    }

    public Trailer(String var1, float var2, float var3) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
    }

    public String getPath() {
        return this.This;
    }

    public void setPath(String var1) {
        this.This = var1;
    }

    public float getTrailerDuration() {
        return this.thing;
    }

    public void setTrailerDuration(float var1) {
        this.thing = var1;
    }

    public float getFadeDuration() {
        return this.of;
    }

    public void setFadeDuration(float var1) {
        this.of = var1;
    }
}
