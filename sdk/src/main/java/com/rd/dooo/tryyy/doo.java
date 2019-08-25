package com.rd.dooo.tryyy;

import android.graphics.PointF;
import android.view.animation.Interpolator;

import com.rd.dooo.forr;

public class doo<T> {
    private final forr From;
    public T This;
    public T thing;
    public final Interpolator of;
    public float darkness;
    public Float I;
    private float The = 1.4E-45F;
    private float Tempest = 1.4E-45F;
    public PointF acknowledge = null;
    public PointF mine = null;

    public doo(forr var1, T var2, T var3, Interpolator var4, float var5, Float var6) {
        this.From = var1;
        this.This = var2;
        this.thing = var3;
        this.of = var4;
        this.darkness = var5;
        this.I = var6;
    }

    public doo(T var1) {
        this.From = null;
        this.This = var1;
        this.thing = var1;
        this.of = null;
        this.darkness = 1.4E-45F;
        this.I = 3.4028235E38F;
    }

    public float thing() {
        if (this.From == null) {
            return 0.0F;
        } else {
            if (this.The == 1.4E-45F) {
                this.The = (this.darkness - this.From.darkness()) / this.From.The();
            }

            return this.The;
        }
    }

    public float of() {
        if (this.From == null) {
            return 1.0F;
        } else {
            if (this.Tempest == 1.4E-45F) {
                if (this.I == null) {
                    this.Tempest = 1.0F;
                } else {
                    float var1 = this.thing();
                    float var2 = this.I - this.darkness;
                    float var3 = var2 / this.From.The();
                    this.Tempest = var1 + var3;
                }
            }

            return this.Tempest;
        }
    }

    public boolean darkness() {
        return this.of == null;
    }

    public boolean This(float var1) {
        return var1 >= this.thing() && var1 < this.of();
    }

    public String toString() {
        return "Keyframe{startValue=" + this.This + ", endValue=" + this.thing + ", startFrame=" + this.darkness + ", endFrame=" + this.I + ", interpolator=" + this.of + '}';
    }
}
