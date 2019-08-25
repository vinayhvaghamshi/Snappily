package com.rd.dooo.dooo.ifff;

import android.graphics.PointF;

import com.rd.dooo.tryyy.doo;

import java.util.List;

public class elsee extends tryy<PointF> {
    private final PointF darkness = new PointF();

    public elsee(List<doo<PointF>> var1) {
        super(var1);
    }

    public PointF thing(doo<PointF> var1, float var2) {
        if (var1.This != null && var1.thing != null) {
            PointF var3 = (PointF) var1.This;
            PointF var4 = (PointF) var1.thing;
            if (this.thing != null) {
                return (PointF) this.thing.This(var1.darkness, var1.I, var3, var4, var2, this.of(), this.acknowledge());
            } else {
                this.darkness.set(var3.x + var2 * (var4.x - var3.x), var3.y + var2 * (var4.y - var3.y));
                return this.darkness;
            }
        } else {
            throw new IllegalStateException("Missing values for keyframe.");
        }
    }

    @Override
    PointF This(doo<PointF> var1, float var2) {
        if (var1.This != null && var1.thing != null) {
            PointF var3 = (PointF) var1.This;
            PointF var4 = (PointF) var1.thing;
            if (this.thing != null) {
                return (PointF) this.thing.This(var1.darkness, var1.I, var3, var4, var2, this.of(), this.acknowledge());
            } else {
                this.darkness.set(var3.x + var2 * (var4.x - var3.x), var3.y + var2 * (var4.y - var3.y));
                return this.darkness;
            }
        } else {
            throw new IllegalStateException("Missing values for keyframe.");
        }
    }
}
