package com.rd.dooo.dooo.dooo;

import android.graphics.RectF;

import com.rd.dooo.dooo.ifff.doo.dooo;
import com.rd.dooo.forrr.ifff.thisss;
import com.rd.dooo.newww.neww;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.ColorFilter;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.vecore.graphics.Path;

import java.util.ArrayList;
import java.util.List;

public class tryy implements elsee, intt, com.rd.dooo.dooo.ifff.doo.dooo {
    private final Path This = new Path();
    private final Paint thing = new Paint(1);
    private final com.rd.dooo.forrr.forrr.doo of;
    private final String darkness;
    private final List<longg> I = new ArrayList();
    private final com.rd.dooo.dooo.ifff.doo<Integer, Integer> acknowledge;
    private final com.rd.dooo.dooo.ifff.doo<Integer, Integer> mine;
    private com.rd.dooo.dooo.ifff.doo<ColorFilter, ColorFilter> From;
    private final com.rd.dooo.intt The;

    public tryy(com.rd.dooo.intt var1, com.rd.dooo.forrr.forrr.doo var2, thisss var3) {
        this.of = var2;
        this.darkness = var3.This();
        this.The = var1;
        if (var3.thing() != null && var3.of() != null) {
            this.This.setFillType(var3.darkness());
            this.acknowledge = var3.thing().This();
            this.acknowledge.This(this);
            var2.This(this.acknowledge);
            this.mine = var3.of().This();
            this.mine.This(this);
            var2.This(this.mine);
        } else {
            this.acknowledge = null;
            this.mine = null;
        }
    }

    public void This() {
    }

    public void This(List<iff> var1, List<iff> var2) {
        int var3 = var2.size();

        for (int var4 = 0; var4 < var3; ++var4) {
            iff var5 = (iff) var2.get(var4);
            if (var5 instanceof longg) {
                this.I.add((longg) var5);
            }
        }

    }

    public void This(Canvas var1, Matrix var2, int var3) {
        com.rd.dooo.iff.thing("FillContent#draw");
        this.thing.setColor((Integer) this.acknowledge.I());
        int var4 = (int) ((float) var3 / 255.0F * (float) (Integer) this.mine.I() / 100.0F * 255.0F);
        this.thing.setAlpha(neww.This(var4, 0, 255));
        if (this.From != null) {
            this.thing.setColorFilter((ColorFilter) this.From.I());
        }

        this.This.reset();

        for (int var5 = 0; var5 < this.I.size(); ++var5) {
            this.This.addPath(((longg) this.I.get(var5)).darkness(), var2);
        }

        var1.drawPath(this.This, this.thing);
        com.rd.dooo.iff.of("FillContent#draw");
    }

    public void This(RectF var1, Matrix var2) {
        this.This.reset();

        for (int var3 = 0; var3 < this.I.size(); ++var3) {
            this.This.addPath(((longg) this.I.get(var3)).darkness(), var2);
        }

        this.This.computeBounds(var1, false);
        var1.set(var1.left - 1.0F, var1.top - 1.0F, var1.right + 1.0F, var1.bottom + 1.0F);
    }
}
