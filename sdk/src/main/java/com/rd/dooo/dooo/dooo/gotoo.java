package com.rd.dooo.dooo.dooo;

import android.annotation.TargetApi;
import android.os.Build.VERSION;

import com.rd.dooo.forrr.ifff.casee;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.Path.Op;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

@TargetApi(19)
public class gotoo implements charr, longg {
    private final Path This = new Path();
    private final Path thing = new Path();
    private final Path of = new Path();
    private final String darkness;
    private final List<longg> I = new ArrayList();
    private final casee acknowledge;

    public gotoo(casee var1) {
        if (VERSION.SDK_INT < 19) {
            throw new IllegalStateException("Merge paths are not supported pre-KitKat.");
        } else {
            this.darkness = var1.This();
            this.acknowledge = var1;
        }
    }

    public void This(ListIterator<iff> var1) {
        while (var1.hasPrevious() && var1.previous() != this) {
        }

        while (var1.hasPrevious()) {
            iff var2 = (iff) var1.previous();
            if (var2 instanceof longg) {
                this.I.add((longg) var2);
                var1.remove();
            }
        }

    }

    public void This(List<iff> var1, List<iff> var2) {
        for (int var3 = 0; var3 < this.I.size(); ++var3) {
            ((longg) this.I.get(var3)).This(var1, var2);
        }

    }

    public Path darkness() {
        this.of.reset();
        switch (this.acknowledge.thing().ordinal()) {
            case 1:
                this.This();
                break;
            case 2:
                this.This(Op.UNION);
                break;
            case 3:
                this.This(Op.REVERSE_DIFFERENCE);
                break;
            case 4:
                this.This(Op.INTERSECT);
                break;
            case 5:
                this.This(Op.XOR);
        }

        return this.of;
    }

    private void This() {
        for (int var1 = 0; var1 < this.I.size(); ++var1) {
            this.of.addPath(((longg) this.I.get(var1)).darkness());
        }

    }

    @TargetApi(19)
    private void This(Op var1) {
        this.thing.reset();
        this.This.reset();

        for (int var2 = this.I.size() - 1; var2 >= 1; --var2) {
            longg var3 = (longg) this.I.get(var2);
            if (var3 instanceof forr) {
                List var4 = ((forr) var3).thing();

                for (int var5 = var4.size() - 1; var5 >= 0; --var5) {
                    Path var6 = ((longg) var4.get(var5)).darkness();
                    var6.transform(((forr) var3).of());
                    this.thing.addPath(var6);
                }
            } else {
                this.thing.addPath(var3.darkness());
            }
        }

        longg var7 = (longg) this.I.get(0);
        if (var7 instanceof forr) {
            List var8 = ((forr) var7).thing();

            for (int var9 = 0; var9 < var8.size(); ++var9) {
                Path var10 = ((longg) var8.get(var9)).darkness();
                var10.transform(((forr) var7).of());
                this.This.addPath(var10);
            }
        } else {
            this.This.set(var7.darkness());
        }

        this.of.op(this.This, this.thing, var1);
    }
}
