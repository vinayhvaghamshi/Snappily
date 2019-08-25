package com.rd.dooo.dooo.ifff;

import android.graphics.PointF;

import com.rd.dooo.forrr.dooo.longg;
import com.rd.dooo.tryyy.intt;
import com.rd.vecore.graphics.Matrix;

public class breakk {
    private final Matrix This = new Matrix();
    private final doo<PointF, PointF> thing;
    private final doo<?, PointF> of;
    private final doo<com.rd.dooo.tryyy.intt, com.rd.dooo.tryyy.intt> darkness;
    private final doo<Float, Float> I;
    private final doo<Integer, Integer> acknowledge;
    private final doo<?, Float> mine;
    private final doo<?, Float> From;

    public breakk(longg var1) {
        this.thing = var1.This().This();
        this.of = var1.thing().This();
        this.darkness = var1.of().This();
        this.I = var1.darkness().This();
        this.acknowledge = var1.I().This();
        if (var1.acknowledge() != null) {
            this.mine = var1.acknowledge().This();
        } else {
            this.mine = null;
        }

        if (var1.mine() != null) {
            this.From = var1.mine().This();
        } else {
            this.From = null;
        }

    }

    public void This(com.rd.dooo.forrr.forrr.doo var1) {
        var1.This(this.thing);
        var1.This(this.of);
        var1.This(this.darkness);
        var1.This(this.I);
        var1.This(this.acknowledge);
        if (this.mine != null) {
            var1.This(this.mine);
        }

        if (this.From != null) {
            var1.This(this.From);
        }

    }

    public void This(com.rd.dooo.dooo.ifff.doo.dooo var1) {
        this.thing.This(var1);
        this.of.This(var1);
        this.darkness.This(var1);
        this.I.This(var1);
        this.acknowledge.This(var1);
        if (this.mine != null) {
            this.mine.This(var1);
        }

        if (this.From != null) {
            this.From.This(var1);
        }

    }

    public void This(float var1) {
        this.thing.This(var1);
        this.of.This(var1);
        this.darkness.This(var1);
        this.I.This(var1);
        this.acknowledge.This(var1);
        if (this.mine != null) {
            this.mine.This(var1);
        }

        if (this.From != null) {
            this.From.This(var1);
        }

    }

    public doo<?, Integer> This() {
        return this.acknowledge;
    }

    public doo<?, Float> thing() {
        return this.mine;
    }

    public doo<?, Float> of() {
        return this.From;
    }

    public Matrix darkness() {
        this.This.reset();
        PointF var1 = (PointF) this.of.I();
        if (var1.x != 0.0F || var1.y != 0.0F) {
            this.This.preTranslate(var1.x, var1.y);
        }

        float var2 = (Float) this.I.I();
        if (var2 != 0.0F) {
            this.This.preRotate(var2);
        }

        intt var3 = (intt) this.darkness.I();
        if (var3.This() != 1.0F || var3.thing() != 1.0F) {
            this.This.preScale(var3.This(), var3.thing());
        }

        PointF var4 = (PointF) this.thing.I();
        if (var4.x != 0.0F || var4.y != 0.0F) {
            this.This.preTranslate(-var4.x, -var4.y);
        }

        return this.This;
    }

    public Matrix thing(float var1) {
        PointF var2 = (PointF) this.of.I();
        PointF var3 = (PointF) this.thing.I();
        intt var4 = (intt) this.darkness.I();
        float var5 = (Float) this.I.I();
        this.This.reset();
        this.This.preTranslate(var2.x * var1, var2.y * var1);
        this.This.preScale((float) Math.pow((double) var4.This(), (double) var1), (float) Math.pow((double) var4.thing(), (double) var1));
        this.This.preRotate(var5 * var1, var3.x, var3.y);
        return this.This;
    }
}
