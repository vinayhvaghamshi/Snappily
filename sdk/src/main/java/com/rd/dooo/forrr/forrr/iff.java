package com.rd.dooo.forrr.forrr;

import android.graphics.RectF;
import android.util.LongSparseArray;

import com.rd.dooo.forr;
import com.rd.dooo.intt;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Matrix;

import java.util.ArrayList;
import java.util.List;

public class iff extends doo {
    private com.rd.dooo.dooo.ifff.doo<Float, Float> mine;
    private final List<doo> From = new ArrayList();
    private final RectF The = new RectF();
    private final RectF Tempest = new RectF();
    public static int acknowledge = 0;

    public iff(intt var1, com.rd.dooo.forrr.forrr.intt var2, List<com.rd.dooo.forrr.forrr.intt> var3, forr var4) {
        super(var1, var2);
        com.rd.dooo.forrr.dooo.iff var5 = var2.is();
        if (var5 != null) {
            this.mine = var5.This();
            this.This(this.mine);
            this.mine.This(this);
        } else {
            this.mine = null;
        }

        LongSparseArray var6 = new LongSparseArray(var4.mine().size());
        doo var7 = null;

        int var8;
        try {
            for (var8 = var3.size() - 1; var8 >= 0; --var8) {
                com.rd.dooo.forrr.forrr.intt var9 = (com.rd.dooo.forrr.forrr.intt) var3.get(var8);
                doo var10 = doo.This(var9, var1, var4);
                if (var10 != null) {
                    var6.put(var10.thing().I(), var10);
                    if (var7 != null) {
                        var7.This(var10);
                        var7 = null;
                    } else {
                        this.From.add(0, var10);
                        switch (var9.i().ordinal()) {
                            case 1:
                            case 2:
                                var7 = var10;
                        }
                    }
                }
            }
        } catch (Exception ex) {

        }
        for (var8 = 0; var8 < var6.size(); ++var8) {
            long var13 = var6.keyAt(var8);
            doo var11 = (doo) var6.get(var13);
            if (var11 != null) {
                doo var12 = (doo) var6.get(var11.thing().Though());
                if (var12 != null) {
                    var11.thing(var12);
                }
            }
        }

    }

    void thing(Canvas var1, Matrix var2, int var3) {
        com.rd.dooo.iff.thing("CompositionLayer#draw");
        var1.save();
        this.Tempest.set(0.0F, 0.0F, (float) this.of.From(), (float) this.of.The());
        var2.mapRect(this.Tempest);

        for (int var4 = this.From.size() - 1; var4 >= 0; --var4) {
            boolean var5 = true;
            if (!this.Tempest.isEmpty()) {
                var5 = var1.clipRect(this.Tempest);
            }

            if (var5) {
                doo var6 = (doo) this.From.get(var4);
                var6.This(var1, var2, var3);
            }
        }

        var1.restore();
        com.rd.dooo.iff.of("CompositionLayer#draw");
    }

    public void This(RectF var1, Matrix var2) {
        super.This(var1, var2);
        this.The.set(0.0F, 0.0F, 0.0F, 0.0F);

        for (int var3 = this.From.size() - 1; var3 >= 0; --var3) {
            doo var4 = (doo) this.From.get(var3);
            var4.This(this.The, this.This);
            if (var1.isEmpty()) {
                var1.set(this.The);
            } else {
                var1.set(Math.min(var1.left, this.The.left), Math.min(var1.top, this.The.top), Math.max(var1.right, this.The.right), Math.max(var1.bottom, this.The.bottom));
            }
        }

    }

    public static void I() {
    }

    public void This(float var1) {
        super.This(var1);
        if (this.mine != null) {
            float var2 = this.thing.acknowledge().of();
            long var3 = (long) ((Float) this.mine.I() * 1000.0F);
            var1 = (float) var3 / var2;
        }

        if (this.of.thing() != 0.0F) {
            var1 /= this.of.thing();
        }

        var1 -= this.of.of();
        int var5 = this.From.size();

        for (int var6 = var5 - 1; var6 >= 0; --var6) {
            ((doo) this.From.get(var6)).This(var1);
        }

    }
}
