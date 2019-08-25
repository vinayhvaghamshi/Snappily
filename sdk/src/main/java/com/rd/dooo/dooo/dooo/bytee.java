package com.rd.dooo.dooo.dooo;

import android.graphics.PointF;
import android.graphics.RectF;
import android.util.LongSparseArray;

import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.forrr.ifff.forr;
import com.rd.dooo.forrr.ifff.tryy;
import com.rd.dooo.newww.neww;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.ColorFilter;
import com.rd.vecore.graphics.LinearGradient;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.Path;
import com.rd.vecore.graphics.RadialGradient;
import com.rd.vecore.graphics.Shader;
import com.rd.vecore.graphics.Shader.TileMode;

import java.util.ArrayList;
import java.util.List;

public class bytee implements elsee, intt, com.rd.dooo.dooo.ifff.doo.dooo {
    private String This;
    private com.rd.dooo.forrr.forrr.doo thing;
    private LongSparseArray<LinearGradient> of = new LongSparseArray();
    private LongSparseArray<RadialGradient> darkness = new LongSparseArray();
    private Matrix I = new Matrix();
    private Path acknowledge = new Path();
    private Paint mine = new Paint(1);
    private RectF From = new RectF();
    private List<longg> The = new ArrayList();
    private tryy Tempest;
    private com.rd.dooo.dooo.ifff.doo<forr, forr> V;
    private com.rd.dooo.dooo.ifff.doo<Integer, Integer> i;
    private com.rd.dooo.dooo.ifff.doo<PointF, PointF> Though;
    private com.rd.dooo.dooo.ifff.doo<PointF, PointF> thiss;
    private com.rd.dooo.dooo.ifff.doo<ColorFilter, ColorFilter> be;
    private com.rd.dooo.intt madness;
    private int yet;

    public bytee(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, com.rd.dooo.forrr.ifff.intt var3) {
        bytee.this.thing = var2;
        bytee.this.This = var3.This();
        bytee.this.madness = var1;
        bytee.this.Tempest = var3.thing();
        bytee.this.acknowledge.setFillType(var3.of());
        bytee.this.yet = (int) (var1.acknowledge().of() / 32.0F);
        bytee.this.V = var3.darkness().This();
        bytee.this.V.This(bytee.this);
        var2.This(bytee.this.V);
        bytee.this.i = var3.I().This();
        bytee.this.i.This(bytee.this);
        var2.This(bytee.this.i);
        bytee.this.Though = var3.acknowledge().This();
        bytee.this.Though.This(bytee.this);
        var2.This(bytee.this.Though);
        bytee.this.thiss = var3.mine().This();
        bytee.this.thiss.This(bytee.this);
        var2.This(bytee.this.thiss);
    }

    public void This() {
    }

    public void This(List<iff> var1, List<iff> var2) {
        for (int var3 = 0; var3 < var2.size(); ++var3) {
            iff var4 = (iff) var2.get(var3);
            if (var4 instanceof longg) {
                bytee.this.The.add((longg) var4);
            }
        }

    }

    public void This(Canvas var1, Matrix var2, int var3) {
        com.rd.dooo.iff.thing("GradientFillContent#draw");
        bytee.this.acknowledge.reset();

        for (int var4 = 0; var4 < bytee.this.The.size(); ++var4) {
            bytee.this.acknowledge.addPath(((longg) bytee.this.The.get(var4)).darkness(), var2);
        }

        bytee.this.acknowledge.computeBounds(bytee.this.From, false);
        Object var6;
        if (bytee.this.Tempest == tryy.Linear) {
            var6 = bytee.this.thing();
        } else {
            var6 = bytee.this.of();
        }

        bytee.this.I.set(var2);
        ((Shader) var6).setLocalMatrix(bytee.this.I);
        bytee.this.mine.setShader((Shader) var6);
        if (bytee.this.be != null) {
            bytee.this.mine.setColorFilter((ColorFilter) bytee.this.be.I());
        }

        int var5 = (int) ((float) var3 / 255.0F * (float) (Integer) bytee.this.i.I() / 100.0F * 255.0F);
        bytee.this.mine.setAlpha(neww.This(var5, 0, 255));
        var1.drawPath(bytee.this.acknowledge, bytee.this.mine);
        com.rd.dooo.iff.of("GradientFillContent#draw");
    }

    public void This(RectF var1, Matrix var2) {
        bytee.this.acknowledge.reset();

        for (int var3 = 0; var3 < bytee.this.The.size(); ++var3) {
            bytee.this.acknowledge.addPath(((longg) bytee.this.The.get(var3)).darkness(), var2);
        }

        bytee.this.acknowledge.computeBounds(var1, false);
        var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
    }

    private LinearGradient thing() {
        int var1 = bytee.this.darkness();
        LinearGradient var2 = (LinearGradient) bytee.this.of.get((long) var1);
        if (var2 != null) {
            return var2;
        } else {
            PointF var3 = (PointF) bytee.this.Though.I();
            PointF var4 = (PointF) bytee.this.thiss.I();
            forr var5 = (forr) bytee.this.V.I();
            int[] var6 = var5.thing();
            float[] var7 = var5.This();
            var2 = new LinearGradient(var3.x, var3.y, var4.x, var4.y, var6, var7, TileMode.CLAMP);
            bytee.this.of.put((long) var1, var2);
            return var2;
        }
    }

    private RadialGradient of() {
        int var1 = bytee.this.darkness();
        RadialGradient var2 = (RadialGradient) bytee.this.darkness.get((long) var1);
        if (var2 != null) {
            return var2;
        } else {
            PointF var3 = (PointF) bytee.this.Though.I();
            PointF var4 = (PointF) bytee.this.thiss.I();
            forr var5 = (forr) bytee.this.V.I();
            int[] var6 = var5.thing();
            float[] var7 = var5.This();
            float var8 = var3.x;
            float var9 = var3.y;
            float var10 = var4.x;
            float var11 = var4.y;
            float var12 = (float) Math.hypot((double) (var10 - var8), (double) (var11 - var9));
            var2 = new RadialGradient(var8, var9, var12, var6, var7, TileMode.CLAMP);
            bytee.this.darkness.put((long) var1, var2);
            return var2;
        }
    }

    private int darkness() {
        int var1 = Math.round(bytee.this.Though.acknowledge() * (float) bytee.this.yet);
        int var2 = Math.round(bytee.this.thiss.acknowledge() * (float) bytee.this.yet);
        int var3 = Math.round(bytee.this.V.acknowledge() * (float) bytee.this.yet);
        int var4 = 17;
        if (var1 != 0) {
            var4 = var4 * 31 * var1;
        }

        if (var2 != 0) {
            var4 = var4 * 31 * var2;
        }

        if (var3 != 0) {
            var4 = var4 * 31 * var3;
        }

        return var4;
    }
}
