package com.rd.dooo.dooo.dooo;

import android.graphics.PointF;

import com.rd.dooo.intt;
import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.forrr.ifff.charr;
import com.rd.dooo.newww.tryy;
import com.rd.vecore.graphics.Path;

import java.util.List;

public class thisss implements elsee, longg, com.rd.dooo.dooo.ifff.doo.dooo {
    private final Path This = new Path();
    private final String thing;
    private final intt of;
    private final com.rd.dooo.forrr.ifff.charr.doo darkness;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> I;
    private final com.rd.dooo.dooo.ifff.doo<?, PointF> acknowledge;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> mine;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> From;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> The;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> Tempest;
    private final com.rd.dooo.dooo.ifff.doo<?, Float> V;
    private constt i;
    private boolean Though;

    public thisss(intt var1, com.rd.dooo.forrr.forrr.doo var2, charr var3) {
        this.of = var1;
        this.thing = var3.This();
        this.darkness = var3.thing();
        this.I = var3.of().This();
        this.acknowledge = var3.darkness().This();
        this.mine = var3.I().This();
        this.The = var3.mine().This();
        this.V = var3.The().This();
        if (this.darkness == com.rd.dooo.forrr.ifff.charr.doo.Star) {
            this.From = var3.acknowledge().This();
            this.Tempest = var3.From().This();
        } else {
            this.From = null;
            this.Tempest = null;
        }

        var2.This(this.I);
        var2.This(this.acknowledge);
        var2.This(this.mine);
        var2.This(this.The);
        var2.This(this.V);
        if (this.darkness == com.rd.dooo.forrr.ifff.charr.doo.Star) {
            var2.This(this.From);
            var2.This(this.Tempest);
        }

        this.I.This(this);
        this.acknowledge.This(this);
        this.mine.This(this);
        this.The.This(this);
        this.V.This(this);
        if (this.darkness == com.rd.dooo.forrr.ifff.charr.doo.Star) {
            this.The.This(this);
            this.V.This(this);
        }

    }

    public void This() {
        this.Though = false;
    }

    public void This(List<iff> var1, List<iff> var2) {
        int var3 = var1.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            iff var5 = (iff) var1.get(var4);
            if (var5 instanceof constt && ((constt) var5).thing() == com.rd.dooo.forrr.ifff.classs.doo.Simultaneously) {
                this.i = (constt) var5;
                this.i.This(this);
            }
        }

    }

    public Path darkness() {
        if (this.Though) {
            return this.This;
        } else {
            this.This.reset();
            switch (this.darkness.ordinal()) {
                case 1:
                    this.thing();
                    break;
                case 2:
                    this.of();
            }

            this.This.close();
            tryy.This(this.This, this.i);
            this.Though = true;
            return this.This;
        }
    }

    private void thing() {
        float var1 = (Float) this.I.I();
        double var2 = this.mine == null ? 0.0D : (double) (Float) this.mine.I();
        var2 -= 90.0D;
        var2 = Math.toRadians(var2);
        float var4 = (float) (6.283185307179586D / (double) var1);
        float var5 = var4 / 2.0F;
        float var6 = var1 - (float) ((int) var1);
        if (var6 != 0.0F) {
            var2 += (double) (var5 * (1.0F - var6));
        }

        float var7 = (Float) this.The.I();
        float var8 = (Float) this.From.I();
        float var9 = 0.0F;
        if (this.Tempest != null) {
            var9 = (Float) this.Tempest.I() / 100.0F;
        }

        float var10 = 0.0F;
        if (this.V != null) {
            var10 = (Float) this.V.I() / 100.0F;
        }

        float var15 = 0.0F;
        float var11;
        float var12;
        if (var6 != 0.0F) {
            var15 = var8 + var6 * (var7 - var8);
            var11 = (float) ((double) var15 * Math.cos(var2));
            var12 = (float) ((double) var15 * Math.sin(var2));
            this.This.moveTo(var11, var12);
            var2 += (double) (var4 * var6 / 2.0F);
        } else {
            var11 = (float) ((double) var7 * Math.cos(var2));
            var12 = (float) ((double) var7 * Math.sin(var2));
            this.This.moveTo(var11, var12);
            var2 += (double) var5;
        }

        boolean var16 = false;
        double var17 = Math.ceil((double) var1) * 2.0D;

        for (int var19 = 0; (double) var19 < var17; ++var19) {
            float var20 = var16 ? var7 : var8;
            float var21 = var5;
            if (var15 != 0.0F && (double) var19 == var17 - 2.0D) {
                var21 = var4 * var6 / 2.0F;
            }

            if (var15 != 0.0F && (double) var19 == var17 - 1.0D) {
                var20 = var15;
            }

            float var13 = var11;
            float var14 = var12;
            var11 = (float) ((double) var20 * Math.cos(var2));
            var12 = (float) ((double) var20 * Math.sin(var2));
            if (var9 == 0.0F && var10 == 0.0F) {
                this.This.lineTo(var11, var12);
            } else {
                float var22 = (float) (Math.atan2((double) var14, (double) var13) - 1.5707963267948966D);
                float var23 = (float) Math.cos((double) var22);
                float var24 = (float) Math.sin((double) var22);
                float var25 = (float) (Math.atan2((double) var12, (double) var11) - 1.5707963267948966D);
                float var26 = (float) Math.cos((double) var25);
                float var27 = (float) Math.sin((double) var25);
                float var28 = var16 ? var9 : var10;
                float var29 = var16 ? var10 : var9;
                float var30 = var16 ? var8 : var7;
                float var31 = var16 ? var7 : var8;
                float var32 = var30 * var28 * 0.47829F * var23;
                float var33 = var30 * var28 * 0.47829F * var24;
                float var34 = var31 * var29 * 0.47829F * var26;
                float var35 = var31 * var29 * 0.47829F * var27;
                if (var6 != 0.0F) {
                    if (var19 == 0) {
                        var32 *= var6;
                        var33 *= var6;
                    } else if ((double) var19 == var17 - 1.0D) {
                        var34 *= var6;
                        var35 *= var6;
                    }
                }

                this.This.cubicTo(var13 - var32, var14 - var33, var11 + var34, var12 + var35, var11, var12);
            }

            var2 += (double) var21;
            var16 = !var16;
        }

        PointF var36 = (PointF) this.acknowledge.I();
        this.This.offset(var36.x, var36.y);
        this.This.close();
    }

    private void of() {
        int var1 = (int) Math.floor((double) (Float) this.I.I());
        double var2 = this.mine == null ? 0.0D : (double) (Float) this.mine.I();
        var2 -= 90.0D;
        var2 = Math.toRadians(var2);
        float var4 = (float) (6.283185307179586D / (double) var1);
        float var5 = (Float) this.V.I() / 100.0F;
        float var6 = (Float) this.The.I();
        float var7 = (float) ((double) var6 * Math.cos(var2));
        float var8 = (float) ((double) var6 * Math.sin(var2));
        this.This.moveTo(var7, var8);
        var2 += (double) var4;
        double var11 = Math.ceil((double) var1);

        for (int var13 = 0; (double) var13 < var11; ++var13) {
            float var9 = var7;
            float var10 = var8;
            var7 = (float) ((double) var6 * Math.cos(var2));
            var8 = (float) ((double) var6 * Math.sin(var2));
            if (var5 != 0.0F) {
                float var14 = (float) (Math.atan2((double) var10, (double) var9) - 1.5707963267948966D);
                float var15 = (float) Math.cos((double) var14);
                float var16 = (float) Math.sin((double) var14);
                float var17 = (float) (Math.atan2((double) var8, (double) var7) - 1.5707963267948966D);
                float var18 = (float) Math.cos((double) var17);
                float var19 = (float) Math.sin((double) var17);
                float var20 = var6 * var5 * 0.25F * var15;
                float var21 = var6 * var5 * 0.25F * var16;
                float var22 = var6 * var5 * 0.25F * var18;
                float var23 = var6 * var5 * 0.25F * var19;
                this.This.cubicTo(var9 - var20, var10 - var21, var7 + var22, var8 + var23, var7, var8);
            } else {
                this.This.lineTo(var7, var8);
            }

            var2 += (double) var4;
        }

        PointF var24 = (PointF) this.acknowledge.I();
        this.This.offset(var24.x, var24.y);
        this.This.close();
    }
}
