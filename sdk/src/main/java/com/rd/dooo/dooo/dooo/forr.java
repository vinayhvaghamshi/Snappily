package com.rd.dooo.dooo.dooo;

import android.graphics.RectF;

import com.rd.dooo.dooo.ifff.breakk;
import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.forrr.ifff.voidd;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Path;

import java.util.ArrayList;
import java.util.List;

public class forr implements intt, longg, com.rd.dooo.dooo.ifff.doo.dooo {
    private final Matrix This;
    private final Path thing;
    private final RectF of;
    private final String darkness;
    private final List<iff> I;
    private final com.rd.dooo.intt acknowledge;
    private List<longg> mine;
    private breakk From;

    private static List<iff> This(com.rd.dooo.intt var0, com.rd.dooo.forrr.forrr.doo var1, List<com.rd.dooo.forrr.ifff.iff> var2) {
        ArrayList var3 = new ArrayList(var2.size());

        for (int var4 = 0; var4 < var2.size(); ++var4) {
            iff var5 = ((com.rd.dooo.forrr.ifff.iff) var2.get(var4)).This(var0, var1);
            if (var5 != null) {
                var3.add(var5);
            }
        }

        return var3;
    }

    static com.rd.dooo.forrr.dooo.longg This(List<com.rd.dooo.forrr.ifff.iff> var0) {
        for (int var1 = 0; var1 < var0.size(); ++var1) {
            com.rd.dooo.forrr.ifff.iff var2 = (com.rd.dooo.forrr.ifff.iff) var0.get(var1);
            if (var2 instanceof com.rd.dooo.forrr.dooo.longg) {
                return (com.rd.dooo.forrr.dooo.longg) var2;
            }
        }

        return null;
    }

    public forr(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, voidd var3) {
        this(var1, var2, var3.This(), This(var1, var2, var3.thing()), This(var3.thing()));
    }

    forr(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, String var3, List<iff> var4, com.rd.dooo.forrr.dooo.longg var5) {
        this.This = new Matrix();
        this.thing = new Path();
        this.of = new RectF();
        this.darkness = var3;
        this.acknowledge = var1;
        this.I = var4;
        if (var5 != null) {
            this.From = var5.From();
            this.From.This(var2);
            this.From.This(this);
        }

        ArrayList var6 = new ArrayList();

        int var7;
        for (var7 = var4.size() - 1; var7 >= 0; --var7) {
            iff var8 = (iff) var4.get(var7);
            if (var8 instanceof charr) {
                var6.add((charr) var8);
            }
        }

        for (var7 = var6.size() - 1; var7 >= 0; --var7) {
            ((charr) var6.get(var7)).This(var4.listIterator(var4.size()));
        }

    }

    public void This() {
    }

    public void This(List<iff> var1, List<iff> var2) {
        ArrayList var3 = new ArrayList(var1.size() + this.I.size());
        var3.addAll(var1);

        for (int var4 = this.I.size() - 1; var4 >= 0; --var4) {
            iff var5 = (iff) this.I.get(var4);
            var5.This(var3, this.I.subList(0, var4));
            var3.add(var5);
        }

    }

    List<longg> thing() {
        if (this.mine == null) {
            this.mine = new ArrayList();

            for (int var1 = 0; var1 < this.I.size(); ++var1) {
                iff var2 = (iff) this.I.get(var1);
                if (var2 instanceof longg) {
                    this.mine.add((longg) var2);
                }
            }
        }

        return this.mine;
    }

    Matrix of() {
        if (this.From != null) {
            return this.From.darkness();
        } else {
            this.This.reset();
            return this.This;
        }
    }

    public Path darkness() {
        this.This.reset();
        if (this.From != null) {
            this.This.set(this.From.darkness());
        }

        this.thing.reset();

        for (int var1 = this.I.size() - 1; var1 >= 0; --var1) {
            iff var2 = (iff) this.I.get(var1);
            if (var2 instanceof longg) {
                this.thing.addPath(((longg) var2).darkness(), this.This);
            }
        }

        return this.thing;
    }

    public void This(Canvas var1, Matrix var2, int var3) {
        this.This.set(var2);
        int var4;
        if (this.From != null) {
            this.This.preConcat(this.From.darkness());
            var4 = (int) ((float) (Integer) this.From.This().I() / 100.0F * (float) var3 / 255.0F * 255.0F);
        } else {
            var4 = var3;
        }

        for (int var5 = this.I.size() - 1; var5 >= 0; --var5) {
            Object var6 = this.I.get(var5);
            if (var6 instanceof intt) {
                ((intt) var6).This(var1, this.This, var4);
            }
        }

    }

    public void This(RectF var1, Matrix var2) {
        this.This.set(var2);
        if (this.From != null) {
            this.This.preConcat(this.From.darkness());
        }

        this.of.set(0.0F, 0.0F, 0.0F, 0.0F);

        for (int var3 = this.I.size() - 1; var3 >= 0; --var3) {
            iff var4 = (iff) this.I.get(var3);
            if (var4 instanceof intt) {
                ((intt) var4).This(this.of, this.This);
                if (var1.isEmpty()) {
                    var1.set(this.of);
                } else {
                    var1.set(Math.min(var1.left, this.of.left), Math.min(var1.top, this.of.top), Math.max(var1.right, this.of.right), Math.max(var1.bottom, this.of.bottom));
                }
            }
        }

    }
}
