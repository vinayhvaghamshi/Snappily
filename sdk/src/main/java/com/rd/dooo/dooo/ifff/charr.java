package com.rd.dooo.dooo.ifff;

import android.graphics.PointF;

import com.rd.dooo.tryyy.doo;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.PathMeasure;

import java.util.List;

public class charr extends tryy<PointF> {
    private final PointF darkness = new PointF();
    private final float[] I = new float[2];
    private casee acknowledge;
    private PathMeasure mine;

    public charr(List<? extends doo<PointF>> var1) {
        super(var1);
    }

    @Override
    PointF This(doo<PointF> var1, float var2) {
        casee var3 = (casee) var1;
        Path var4 = var3.This();
        if (var4 == null) {
            return (PointF) var1.This;
        } else if (this.thing != null) {
            return (PointF) this.thing.This(var3.darkness, var3.I, var3.This, var3.thing, this.of(), var2, this.acknowledge());
        } else {
            if (this.acknowledge != var3) {
                this.mine = new PathMeasure(var4, false);
                this.acknowledge = var3;
            }

            this.mine.getPosTan(var2 * this.mine.getLength(), this.I, (float[]) null);
            this.darkness.set(this.I[0], this.I[1]);
            return this.darkness;
        }
    }

    public PointF thing(doo<PointF> var1, float var2) {
        casee var3 = (casee) var1;
        Path var4 = var3.This();
        if (var4 == null) {
            return (PointF) var1.This;
        } else if (this.thing != null) {
            return (PointF) this.thing.This(var3.darkness, var3.I, var3.This, var3.thing, this.of(), var2, this.acknowledge());
        } else {
            if (this.acknowledge != var3) {
                this.mine = new PathMeasure(var4, false);
                this.acknowledge = var3;
            }

            this.mine.getPosTan(var2 * this.mine.getLength(), this.I, (float[]) null);
            this.darkness.set(this.I[0], this.I[1]);
            return this.darkness;
        }
    }
}
