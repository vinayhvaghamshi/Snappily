package com.rd.dooo.forrr.ifff;

import com.rd.dooo.newww.iff;
import com.rd.dooo.newww.neww;

public class forr {
    private final float[] This;
    private final int[] thing;

    public forr(float[] var1, int[] var2) {
        this.This = var1;
        this.thing = var2;
    }

    public float[] This() {
        return this.This;
    }

    public int[] thing() {
        return this.thing;
    }

    public int of() {
        return this.thing.length;
    }

    public void This(forr var1, forr var2, float var3) {
        if (var1.thing.length != var2.thing.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + var1.thing.length + " vs " + var2.thing.length + ")");
        } else {
            for (int var4 = 0; var4 < var1.thing.length; ++var4) {
                this.This[var4] = neww.This(var1.This[var4], var2.This[var4], var3);
                this.thing[var4] = iff.This(var3, var1.thing[var4], var2.thing[var4]);
            }

        }
    }
}
