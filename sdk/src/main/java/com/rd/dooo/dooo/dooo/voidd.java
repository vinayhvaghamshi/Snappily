package com.rd.dooo.dooo.dooo;


import android.graphics.PointF;
import android.graphics.RectF;

import com.rd.dooo.intt;
import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.newww.tryy;
import com.rd.vecore.graphics.Path;

import java.util.List;

public class voidd implements elsee, longg, com.rd.dooo.dooo.ifff.doo.dooo {
    private final Path This = new Path();
    private final RectF thing = new RectF();
    private final String of;
    private final intt darkness;
    private final com.rd.dooo.dooo.ifff.doo<?, PointF> I;
    private final com.rd.dooo.dooo.ifff.doo<?, PointF> acknowledge;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> mine;
    private constt From;
    private boolean The;

    public voidd(intt var1, com.rd.dooo.forrr.forrr.doo var2, com.rd.dooo.forrr.ifff.elsee var3) {
        this.of = var3.This();
        this.darkness = var1;
        this.I = var3.darkness().This();
        this.acknowledge = var3.of().This();
        this.mine = var3.thing().This();
        var2.This(this.I);
        var2.This(this.acknowledge);
        var2.This(this.mine);
        this.I.This(this);
        this.acknowledge.This(this);
        this.mine.This(this);
    }

    public void This() {
        this.The = false;
    }

    public void This(List<iff> var1, List<iff> var2) {
        int var3 = var1.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            iff var5 = (iff) var1.get(var4);
            if (var5 instanceof constt && ((constt) var5).thing() == com.rd.dooo.forrr.ifff.classs.doo.Simultaneously) {
                this.From = (constt) var5;
                this.From.This(this);
            }
        }

    }

    public Path darkness() {
        if (this.The) {
            return this.This;
        } else {
            this.This.reset();
            PointF var1 = (PointF) this.acknowledge.I();
            float var2 = var1.x / 2.0F;
            float var3 = var1.y / 2.0F;
            float var4 = this.mine == null ? 0.0F : (Float) this.mine.I();
            float var5 = Math.min(var2, var3);
            if (var4 > var5) {
                var4 = var5;
            }

            PointF var6 = (PointF) this.I.I();
            this.This.moveTo(var6.x + var2, var6.y - var3 + var4);
            this.This.lineTo(var6.x + var2, var6.y + var3 - var4);
            if (var4 > 0.0F) {
                this.thing.set(var6.x + var2 - 2.0F * var4, var6.y + var3 - 2.0F * var4, var6.x + var2, var6.y + var3);
                this.This.arcTo(this.thing, 0.0F, 90.0F, false);
            }

            this.This.lineTo(var6.x - var2 + var4, var6.y + var3);
            if (var4 > 0.0F) {
                this.thing.set(var6.x - var2, var6.y + var3 - 2.0F * var4, var6.x - var2 + 2.0F * var4, var6.y + var3);
                this.This.arcTo(this.thing, 90.0F, 90.0F, false);
            }

            this.This.lineTo(var6.x - var2, var6.y - var3 + var4);
            if (var4 > 0.0F) {
                this.thing.set(var6.x - var2, var6.y - var3, var6.x - var2 + 2.0F * var4, var6.y - var3 + 2.0F * var4);
                this.This.arcTo(this.thing, 180.0F, 90.0F, false);
            }

            this.This.lineTo(var6.x + var2 - var4, var6.y - var3);
            if (var4 > 0.0F) {
                this.thing.set(var6.x + var2 - 2.0F * var4, var6.y - var3, var6.x + var2, var6.y - var3 + 2.0F * var4);
                this.This.arcTo(this.thing, 270.0F, 90.0F, false);
            }

            this.This.close();
            tryy.This(this.This, this.From);
            this.The = true;
            return this.This;
        }
    }
}
