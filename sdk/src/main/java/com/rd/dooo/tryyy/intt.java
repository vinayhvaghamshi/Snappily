package com.rd.dooo.tryyy;

public class intt {
    private final float This;
    private final float thing;

    public intt(float var1, float var2) {
        this.This = var1;
        this.thing = var2;
    }

    public intt() {
        this(1.0F, 1.0F);
    }

    public float This() {
        return this.This;
    }

    public float thing() {
        return this.thing;
    }

    public String toString() {
        return this.This() + "x" + this.thing();
    }
}