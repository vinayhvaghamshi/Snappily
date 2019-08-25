package com.rd.dooo.forrr.ifff;

import android.graphics.PointF;

import com.rd.dooo.forrr.doo;
import com.rd.dooo.newww.neww;

import java.util.ArrayList;
import java.util.List;

public class longg {
    private final List<doo> This = new ArrayList();
    private PointF thing;
    private boolean of;

    public longg(PointF var1, boolean var2, List<doo> var3) {
        this.thing = var1;
        this.of = var2;
        this.This.addAll(var3);
    }

    public longg() {
    }

    private void This(float var1, float var2) {
        if (this.thing == null) {
            this.thing = new PointF();
        }

        this.thing.set(var1, var2);
    }

    public PointF This() {
        return this.thing;
    }

    public boolean thing() {
        return this.of;
    }

    public List<doo> of() {
        return this.This;
    }

    public void This(longg var1, longg var2, float var3) {
        if (this.thing == null) {
            this.thing = new PointF();
        }

        this.of = var1.thing() || var2.thing();
        if (!this.This.isEmpty() && this.This.size() != var1.of().size() && this.This.size() != var2.of().size()) {
            throw new IllegalStateException("Curves must have the same number of control points. This: " + this.of().size() + "\tShape 1: " + var1.of().size() + "\tShape 2: " + var2.of().size());
        } else {
            if (this.This.isEmpty()) {
                for (int var4 = var1.of().size() - 1; var4 >= 0; --var4) {
                    this.This.add(new doo());
                }
            }

            PointF var15 = var1.This();
            PointF var5 = var2.This();
            this.This(neww.This(var15.x, var5.x, var3), neww.This(var15.y, var5.y, var3));

            for (int var6 = this.This.size() - 1; var6 >= 0; --var6) {
                doo var7 = (doo) var1.of().get(var6);
                doo var8 = (doo) var2.of().get(var6);
                PointF var9 = var7.This();
                PointF var10 = var7.thing();
                PointF var11 = var7.of();
                PointF var12 = var8.This();
                PointF var13 = var8.thing();
                PointF var14 = var8.of();
                ((doo) this.This.get(var6)).This(neww.This(var9.x, var12.x, var3), neww.This(var9.y, var12.y, var3));
                ((doo) this.This.get(var6)).thing(neww.This(var10.x, var13.x, var3), neww.This(var10.y, var13.y, var3));
                ((doo) this.This.get(var6)).of(neww.This(var11.x, var14.x, var3), neww.This(var11.y, var14.y, var3));
            }

        }
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.This.size() + "closed=" + this.of + '}';
    }
}
