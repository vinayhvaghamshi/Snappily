package com.rd.vecore.customFilter;

import android.renderscript.Matrix4f;
import com.rd.xpk.editor.modal.M.doo;

public final class UniformValue {
    private int This;
    private int thing;
    private doo of;
    private Object darkness;

    public UniformValue(float[] var1) {
        this.of = doo.LINER;
        this.darkness = var1;
    }

    public UniformValue(int var1) {
        this.of = doo.LINER;
        this.darkness = var1;
    }

    public UniformValue(int var1, int var2) {
        this.of = doo.LINER;
    }

    public UniformValue(int var1, int var2, int var3) {
        this(var1, var2, doo.LINER, var3);
    }

    public UniformValue(int var1, int var2, doo var3, int var4) {
        this.of = doo.LINER;
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public UniformValue(int var1, int var2, float[] var3) {
        this(var1, var2, doo.LINER, var3);
    }

    public UniformValue(int var1, int var2, doo var3, float[] var4) {
        this.of = doo.LINER;
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public UniformValue setTimeline(int var1, int var2) {
        this.This = var1;
        this.thing = var2;
        return this;
    }

    public UniformValue setValue(int var1) {
        this.darkness = var1;
        return this;
    }

    public UniformValue setValue(float[] var1) {
        this.darkness = var1;
        return this;
    }

    public UniformValue setValue(Matrix4f var1) {
        this.darkness = var1.getArray();
        return this;
    }

    public UniformValue setInterpolation(doo var1) {
        this.of = var1;
        return this;
    }

    public int getTimelineFrom() {
        return this.This;
    }

    public int getTimelineTo() {
        return this.thing;
    }

    public int getIntegerValue() {
        return this.darkness instanceof Integer ? (Integer)this.darkness : 0;
    }

    public float[] getFloatArrayValue() {
        return this.darkness instanceof float[] ? (float[])((float[])this.darkness) : null;
    }

    public Matrix4f getMat4Value() {
        if (this.darkness instanceof float[]) {
            float[] var1 = (float[])((float[])this.darkness);
            if (var1.length == 16) {
                return new Matrix4f(var1);
            }
        }

        return null;
    }

    public doo getInterpolation() {
        return null == this.of ? doo.LINER : this.of;
    }

    public Object getValue() {
        return this.darkness;
    }
}
