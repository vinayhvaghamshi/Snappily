package com.rd.dooo.forrr.forrr;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;

import com.rd.dooo.intt;
import com.rd.dooo.neww;
import com.rd.dooo.ifff.doo.iff;
import com.rd.dooo.newww.tryy;
import com.rd.vecore.graphics.Canvas;
import com.rd.vecore.graphics.ColorFilter;
import com.rd.vecore.graphics.Matrix;
import com.rd.vecore.graphics.Paint;
import com.rd.xpk.editor.modal.MGroup;

public class forr extends doo {
    private final Paint acknowledge = new Paint(3);
    private final Rect mine = new Rect();
    private final Rect From = new Rect();
    private com.rd.dooo.dooo.ifff.doo<ColorFilter, ColorFilter> The;
    private final int Tempest;
    private final int V;

    forr(intt var1, com.rd.dooo.forrr.forrr.intt var2) {
        super(var1, var2);
        neww var3 = (neww) var2.This().From().get(var2.mine());
        if (var3 != null) {
            this.Tempest = var3.This();
            this.V = var3.thing();
        } else {
            this.Tempest = var2.This().thing().width();
            this.V = var2.This().thing().height();
        }

    }

    public void thing(Canvas var1, Matrix var2, int var3) {
        float var4 = tryy.This();
        this.acknowledge.setAlpha(var3);
        if (this.The != null) {
            this.acknowledge.setColorFilter((ColorFilter) this.The.I());
        }

        var1.save();
        var1.concat(var2);
        com.rd.dooo.doo.dooo var5 = this.I();
        if (var5 != null) {
            if (var5 instanceof com.rd.dooo.ifff.doo.dooo) {
                Bitmap var6 = ((com.rd.dooo.ifff.doo.dooo) var5).of();
                if (var6 != null && !var6.isRecycled()) {
                    this.mine.set(0, 0, var6.getWidth(), var6.getHeight());
                    this.From.set(0, 0, (int) ((float) var6.getWidth() * var4), (int) ((float) var6.getHeight() * var4));
                    var1.drawBitmap(var6, this.mine, this.From, this.acknowledge);
                }
            } else if (var5 instanceof iff) {
                var1.drawMGroupLayer((MGroup) var5.This(), this.Tempest, this.V, this.acknowledge);
            }
        }

        var1.restore();
    }

    public void This(RectF var1, Matrix var2) {
        super.This(var1, var2);
        com.rd.dooo.doo.dooo var3 = this.I();
        if (var3 != null) {
            int var4 = this.Tempest;
            int var5 = this.V;
            var4 = Math.min(var3.thing().getWidth(), var4);
            var5 = Math.min(var3.thing().getHeight(), var5);
            var1.set(var1.left, var1.top, Math.min(var1.right, (float) var4), Math.min(var1.bottom, (float) var5));
            this.This.mapRect(var1);
        }

    }

    private com.rd.dooo.doo.dooo I() {
        String var1 = this.of.mine();
        return this.thing.This(var1);
    }
}
