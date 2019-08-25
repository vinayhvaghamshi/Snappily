package com.rd.dooo.dooo.dooo;

import android.graphics.PointF;

import com.rd.dooo.intt;
import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.newww.tryy;
import com.rd.vecore.graphics.Path;

import java.util.List;

public class neww implements elsee, longg, com.rd.dooo.dooo.ifff.doo.dooo {
    private final Path This = new Path();
    private final String thing;
    private final intt of;
    private final com.rd.dooo.dooo.ifff.doo<?, PointF> darkness;
    private final com.rd.dooo.dooo.ifff.doo<?, PointF> I;
    private final com.rd.dooo.forrr.ifff.doo acknowledge;
    private constt mine;
    private boolean From;

    public neww(intt var1, com.rd.dooo.forrr.forrr.doo var2, com.rd.dooo.forrr.ifff.doo var3) {
        this.thing = var3.This();
        this.of = var1;
        this.darkness = var3.of().This();
        this.I = var3.thing().This();
        this.acknowledge = var3;
        var2.This(this.darkness);
        var2.This(this.I);
        this.darkness.This(this);
        this.I.This(this);
    }

    public void This() {
        this.From = false;
    }

    public void This(List<iff> var1, List<iff> var2) {
        int var3 = var1.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            iff var5 = (iff) var1.get(var4);
            if (var5 instanceof constt && ((constt) var5).thing() == com.rd.dooo.forrr.ifff.classs.doo.Simultaneously) {
                this.mine = (constt) var5;
                this.mine.This(this);
            }
        }

    }

    public Path darkness() {
        if (this.From) {
            return this.This;
        } else {
            this.This.reset();
            PointF var1 = (PointF) this.darkness.I();
            float var2 = var1.x / 2.0F;
            float var3 = var1.y / 2.0F;
            float var4 = var2 * 0.55228F;
            float var5 = var3 * 0.55228F;
            this.This.reset();
            if (this.acknowledge.darkness()) {
                this.This.moveTo(0.0F, -var3);
                this.This.cubicTo(0.0F - var4, -var3, -var2, 0.0F - var5, -var2, 0.0F);
                this.This.cubicTo(-var2, 0.0F + var5, 0.0F - var4, var3, 0.0F, var3);
                this.This.cubicTo(0.0F + var4, var3, var2, 0.0F + var5, var2, 0.0F);
                this.This.cubicTo(var2, 0.0F - var5, 0.0F + var4, -var3, 0.0F, -var3);
            } else {
                this.This.moveTo(0.0F, -var3);
                this.This.cubicTo(0.0F + var4, -var3, var2, 0.0F - var5, var2, 0.0F);
                this.This.cubicTo(var2, 0.0F + var5, 0.0F + var4, var3, 0.0F, var3);
                this.This.cubicTo(0.0F - var4, var3, -var2, 0.0F + var5, -var2, 0.0F);
                this.This.cubicTo(-var2, 0.0F - var5, 0.0F - var4, -var3, 0.0F, -var3);
            }

            PointF var6 = (PointF) this.I.I();
            this.This.offset(var6.x, var6.y);
            this.This.close();
            tryy.This(this.This, this.mine);
            this.From = true;
            return this.This;
        }
    }
}
