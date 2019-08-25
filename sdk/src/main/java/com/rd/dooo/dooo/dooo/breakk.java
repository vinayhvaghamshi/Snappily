package com.rd.dooo.dooo.dooo;

import android.graphics.RectF;
import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.forrr.ifff.gotoo;
import com.rd.dooo.newww.neww;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

public class breakk implements charr, elsee, intt, longg, com.rd.dooo.dooo.ifff.doo.dooo {
private final Matrix This = new Matrix();
private final Path thing = new Path();
private final com.rd.dooo.intt of;
private final com.rd.dooo.forrr.forrr.doo darkness;
private final String I;
private final com.rd.dooo.dooo.ifff.doo<Float, Float> acknowledge;
private final com.rd.dooo.dooo.ifff.doo<Float, Float> mine;
private final com.rd.dooo.dooo.ifff.breakk From;
private forr The;

public breakk(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, gotoo var3) {
        this.of = var1;
        this.darkness = var2;
        this.I = var3.This();
        this.acknowledge = var3.thing().This();
        var2.This(this.acknowledge);
        this.acknowledge.This(this);
        this.mine = var3.of().This();
        var2.This(this.mine);
        this.mine.This(this);
        this.From = var3.darkness().From();
        this.From.This(var2);
        this.From.This(this);
        }

public void This(ListIterator<iff> var1) {
        if (this.The == null) {
        while(var1.hasPrevious() && var1.previous() != this) {
        }

        ArrayList var2 = new ArrayList();

        while(var1.hasPrevious()) {
        var2.add(var1.previous());
        var1.remove();
        }

        Collections.reverse(var2);
        this.The = new forr(this.of, this.darkness, "Repeater", var2, (com.rd.dooo.forrr.dooo.longg)null);
        }
        }

public void This(List<iff> var1, List<iff> var2) {
        this.The.This(var1, var2);
        }

public Path darkness() {
        Path var1 = this.The.darkness();
        this.thing.reset();
        float var2 = (Float)this.acknowledge.I();
        float var3 = (Float)this.mine.I();

        for(int var4 = (int)var2 - 1; var4 >= 0; --var4) {
        this.This.set(this.From.thing((float)var4 + var3));
        this.thing.addPath(var1, this.This);
        }

        return this.thing;
        }

public void This(Canvas var1, Matrix var2, int var3) {
        float var4 = (Float)this.acknowledge.I();
        float var5 = (Float)this.mine.I();
        float var6 = (Float)this.From.thing().I() / 100.0F;
        float var7 = (Float)this.From.of().I() / 100.0F;

        for(int var8 = (int)var4 - 1; var8 >= 0; --var8) {
        this.This.set(var2);
        this.This.preConcat(this.From.thing((float)var8 + var5));
        float var9 = (float)var3 * neww.This(var6, var7, (float)var8 / var4);
        this.The.This(var1, this.This, (int)var9);
        }

        }

public void This(RectF var1, Matrix var2) {
        this.The.This(var1, var2);
        }

public void This() {
        }
        }
