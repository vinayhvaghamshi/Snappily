package com.rd.xpk.editor.modal;

import android.graphics.PointF;

public class neww {
    private PointF This;
    private PointF thing;
    private PointF of;
    private PointF darkness;

    public neww(PointF var1, PointF var2, PointF var3, PointF var4) {
        this.This = var1;
        this.thing = var2;
        this.of = var3;
        this.darkness = var4;
    }

    public void offset(float var1, float var2) {
        PointF var10000 = this.This;
        var10000.x += var1;
        var10000 = this.This;
        var10000.y += var2;
        var10000 = this.thing;
        var10000.x += var1;
        var10000 = this.thing;
        var10000.y += var2;
        var10000 = this.of;
        var10000.x += var1;
        var10000 = this.of;
        var10000.y += var2;
        var10000 = this.darkness;
        var10000.x += var1;
        var10000 = this.darkness;
        var10000.y += var2;
    }

    public PointF getTopLeft() {
        return this.This;
    }

    public void setTopLeft(PointF var1) {
        this.This = var1;
    }

    public PointF getTopRight() {
        return this.thing;
    }

    public void setTopRight(PointF var1) {
        this.thing = var1;
    }

    public PointF getBottomLeft() {
        return this.of;
    }

    public void setBottomLeft(PointF var1) {
        this.of = var1;
    }

    public PointF getBottomRight() {
        return this.darkness;
    }

    public void setBottomRight(PointF var1) {
        this.darkness = var1;
    }

    protected long getTopLeftRange() {
        return this.This(this.This);
    }

    protected long getTopRightRange() {
        return this.This(this.thing);
    }

    protected long getButtomLeftRange() {
        return this.This(this.of);
    }

    protected long getButtomRightRange() {
        return this.This(this.darkness);
    }

    private long This(PointF var1) {
        try {
            long var2 = 0L;
            int var5 = (int) (var1.x * 100000.0F);
            if (var5 < 0) {
                var5 = Math.abs(var5) & 1073741823;
                var5 |= 1073741824;
            } else {
                var5 &= 1073741823;
            }

            var2 |= (long) var5;
            var5 = (int) (var1.y * 100000.0F);
            if (var5 < 0) {
                var5 = Math.abs(var5) & 1073741823;
                var5 |= 1073741824;
            } else {
                var5 &= 1073741823;
            }

            var2 |= (long) var5 << 32;
            return var2;
        } catch (Exception var6) {
            return 0L;
        }
    }
}
