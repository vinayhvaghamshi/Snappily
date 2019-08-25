package com.rd.vecore.models.dooo;

import com.rd.vecore.models.EffectInfo;
import com.rd.vecore.models.EffectResourceStore;
import com.rd.vecore.models.EffectType;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public final class intt implements EffectResourceStore {
    private EffectType This;
    private int thing;
    private float of;
    private float darkness;
    private EffectResourceStore I;
    private Object[] acknowledge;

    public int This() {
        return this.thing;
    }

    public Object[] thing() {
        return this.acknowledge;
    }

    public intt(EffectInfo var1) {
        this.thing = -1;
        this.thing = var1.getFilterId();
        this.This = var1.getEffectType();
        this.of = var1.getStartTime();
        this.darkness = var1.getEndTime();
    }

    public intt(int var1, EffectType var2, float var3, float var4, Object... var5) {
        this.thing = -1;
        this.thing = var1;
        this.This = var2;
        this.of = var3;
        this.darkness = var4;
        this.acknowledge = var5;
        if (var5 != null && var5.length > 0 && var5[0] != null && var5[0] instanceof EffectResourceStore) {
            this.I = (EffectResourceStore) var5[0];
        }

    }

    public String toString() {
        return "EffectResource{mEffectType=" + this.This + ", nFilterId=" + this.thing + ", mTimeStart=" + this.of + ", mTimeEnd=" + this.darkness + ", mResourceStore=" + this.I + ", extraArgs=" + Arrays.toString(this.acknowledge) + '}';
    }

    public intt(intt var1) {
        this(var1.This(), var1.of(), var1.darkness(), var1.I());
    }

    public boolean This(intt var1) {
        return this.of < this.darkness && this.of <= var1.darkness() && this.darkness >= var1.I();
    }

    public boolean thing(intt var1) {
        return this.of < var1.I() && this.darkness > var1.darkness();
    }

    public boolean This(List<intt> var1) {
        Iterator var2 = var1.iterator();

        intt var3;
        do {
            if (!var2.hasNext()) {
                return false;
            }

            var3 = (intt) var2.next();
        } while (!this.thing(var3));

        return true;
    }

    public boolean thing(List<intt> var1) {
        boolean var2 = false;
        Iterator var3 = var1.iterator();

        while (var3.hasNext()) {
            intt var4 = (intt) var3.next();
            if (this.of(var4)) {
                var2 = true;
            }
        }

        return var2;
    }

    public boolean of(intt var1) {
        if (var1.of() == this.of() && var1.This() == this.This()) {
            if (var1.darkness() < this.of) {
                this.of = var1.darkness();
            }

            if (var1.I() > this.darkness) {
                this.darkness = var1.I();
            }

            return false;
        } else {
            return true;
        }
    }

    public EffectType of() {
        return this.This;
    }

    public float darkness() {
        return this.of;
    }

    public void This(float var1) {
        this.of = var1;
    }

    public float I() {
        return this.darkness;
    }

    public void thing(float var1) {
        this.darkness = var1;
    }

    public EffectResourceStore acknowledge() {
        return this.I;
    }

    public void setData(Object var1) {
        if (this.I != null) {
            this.I.setData(var1);
        }

    }

    public Object getData() {
        return this.I != null ? this.I.getData() : null;
    }
}
