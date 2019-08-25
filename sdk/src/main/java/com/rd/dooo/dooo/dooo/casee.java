package com.rd.dooo.dooo.dooo;
        import android.graphics.PointF;
        import android.graphics.RectF;
        import android.util.LongSparseArray;
        import com.rd.dooo.intt;
        import com.rd.dooo.forrr.ifff.forr;
        import com.rd.dooo.forrr.ifff.neww;
        import com.rd.dooo.forrr.ifff.tryy;
        import com.rd.vecore.graphics.Canvas;
        import com.rd.vecore.graphics.LinearGradient;
        import com.rd.vecore.graphics.Matrix;
        import com.rd.vecore.graphics.RadialGradient;
        import com.rd.vecore.graphics.Shader.TileMode;

public class casee extends doo {
private final String thing;
private final LongSparseArray<LinearGradient> of = new LongSparseArray();
private final LongSparseArray<RadialGradient> darkness = new LongSparseArray();
private final RectF I = new RectF();
private final tryy acknowledge;
private final int mine;
private final com.rd.dooo.dooo.ifff.doo<forr, forr> From;
private final com.rd.dooo.dooo.ifff.doo<PointF, PointF> The;
private final com.rd.dooo.dooo.ifff.doo<PointF, PointF> Tempest;

public casee(intt var1, com.rd.dooo.forrr.forrr.doo var2, neww var3) {
        super(var1, var2, var3.From().toPaintCap(), var3.The().toPaintJoin(), var3.darkness(), var3.mine(), var3.Tempest(), var3.V());
        this.thing = var3.This();
        this.acknowledge = var3.thing();
        this.mine = (int)(var1.acknowledge().of() / 32.0F);
        this.From = var3.of().This();
        this.From.This(this);
        var2.This(this.From);
        this.The = var3.I().This();
        this.The.This(this);
        var2.This(this.The);
        this.Tempest = var3.acknowledge().This();
        this.Tempest.This(this);
        var2.This(this.Tempest);
        }

public void This(Canvas var1, Matrix var2, int var3) {
        this.This(this.I, var2);
        if (this.acknowledge == tryy.Linear) {
        this.This.setShader(this.thing());
        } else {
        this.This.setShader(this.of());
        }

        super.This(var1, var2, var3);
        }

private LinearGradient thing() {
        int var1 = this.darkness();
        LinearGradient var2 = (LinearGradient)this.of.get((long)var1);
        if (var2 != null) {
        return var2;
        } else {
        PointF var3 = (PointF)this.The.I();
        PointF var4 = (PointF)this.Tempest.I();
        forr var5 = (forr)this.From.I();
        int[] var6 = var5.thing();
        float[] var7 = var5.This();
        int var8 = (int)(this.I.left + this.I.width() / 2.0F + var3.x);
        int var9 = (int)(this.I.top + this.I.height() / 2.0F + var3.y);
        int var10 = (int)(this.I.left + this.I.width() / 2.0F + var4.x);
        int var11 = (int)(this.I.top + this.I.height() / 2.0F + var4.y);
        var2 = new LinearGradient((float)var8, (float)var9, (float)var10, (float)var11, var6, var7, TileMode.CLAMP);
        this.of.put((long)var1, var2);
        return var2;
        }
        }

private RadialGradient of() {
        int var1 = this.darkness();
        RadialGradient var2 = (RadialGradient)this.darkness.get((long)var1);
        if (var2 != null) {
        return var2;
        } else {
        PointF var3 = (PointF)this.The.I();
        PointF var4 = (PointF)this.Tempest.I();
        forr var5 = (forr)this.From.I();
        int[] var6 = var5.thing();
        float[] var7 = var5.This();
        int var8 = (int)(this.I.left + this.I.width() / 2.0F + var3.x);
        int var9 = (int)(this.I.top + this.I.height() / 2.0F + var3.y);
        int var10 = (int)(this.I.left + this.I.width() / 2.0F + var4.x);
        int var11 = (int)(this.I.top + this.I.height() / 2.0F + var4.y);
        float var12 = (float)Math.hypot((double)(var10 - var8), (double)(var11 - var9));
        var2 = new RadialGradient((float)var8, (float)var9, var12, var6, var7, TileMode.CLAMP);
        this.darkness.put((long)var1, var2);
        return var2;
        }
        }

private int darkness() {
        int var1 = Math.round(this.The.acknowledge() * (float)this.mine);
        int var2 = Math.round(this.Tempest.acknowledge() * (float)this.mine);
        int var3 = Math.round(this.From.acknowledge() * (float)this.mine);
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
