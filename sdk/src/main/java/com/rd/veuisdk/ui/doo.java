package com.rd.veuisdk.ui;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.SystemClock;

class doo extends Drawable implements Animatable, Callback, Runnable {
    private com.rd.veuisdk.ui.doo.dooo This;
    private boolean thing;
    private float of;
    private float darkness;
    private boolean I;
    private Callback acknowledge = null;

    public doo(com.rd.veuisdk.ui.doo.dooo var1, Resources var2) {
        this.This = new com.rd.veuisdk.ui.doo.dooo(var1, this, var2);
        this.This();
    }

    private void This() {
        com.rd.veuisdk.ui.doo.dooo var1 = this.This;
        this.darkness = 360.0F / (float) var1.From;
        Drawable var2 = var1.This;
        if (var2 != null) {
            var2.setFilterBitmap(true);
            if (var2 instanceof BitmapDrawable) {
                ((BitmapDrawable) var2).setAntiAlias(true);
            }
        }

    }

    public void draw(Canvas var1) {
        int var2 = var1.save();
        com.rd.veuisdk.ui.doo.dooo var3 = this.This;
        Drawable var4 = var3.This;
        Rect var5 = var4.getBounds();
        int var6 = var5.right - var5.left;
        int var7 = var5.bottom - var5.top;
        float var8 = var3.of ? (float) var6 * var3.darkness : var3.darkness;
        float var9 = var3.I ? (float) var7 * var3.acknowledge : var3.acknowledge;
        var1.rotate(this.of, var8, var9);
        var4.draw(var1);
        var1.restoreToCount(var2);
    }

    public void start() {
        if (!this.I) {
            this.I = true;
            this.thing();
        }

    }

    public void stop() {
        this.I = false;
        this.unscheduleSelf(this);
    }

    public boolean isRunning() {
        return this.I;
    }

    private void thing() {
        this.unscheduleSelf(this);
        this.scheduleSelf(this, SystemClock.uptimeMillis() + (long) this.This.mine);
    }

    public void run() {
        this.of += this.darkness;
        if (this.of > 360.0F - this.darkness) {
            this.of = 0.0F;
        }

        this.invalidateSelf();
        this.thing();
    }

    public boolean setVisible(boolean var1, boolean var2) {
        this.This.This.setVisible(var1, var2);
        boolean var3 = super.setVisible(var1, var2);
        if (var1) {
            if (var3 || var2) {
                this.of = 0.0F;
                this.thing();
            }
        } else {
            this.unscheduleSelf(this);
        }

        return var3;
    }

    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.This.thing | this.This.This.getChangingConfigurations();
    }

    public void setAlpha(int var1) {
        this.This.This.setAlpha(var1);
    }

    public void setColorFilter(ColorFilter var1) {
        this.This.This.setColorFilter(var1);
    }

    public int getOpacity() {
        return this.This.This.getOpacity();
    }

    public void invalidateDrawable(Drawable var1) {
        if (this.acknowledge != null) {
            this.acknowledge.invalidateDrawable(this);
        }

    }

    public void scheduleDrawable(Drawable var1, Runnable var2, long var3) {
        if (this.acknowledge != null) {
            this.acknowledge.scheduleDrawable(this, var2, var3);
        }

    }

    public void unscheduleDrawable(Drawable var1, Runnable var2) {
        if (this.acknowledge != null) {
            this.acknowledge.unscheduleDrawable(this, var2);
        }

    }

    public boolean getPadding(Rect var1) {
        return this.This.This.getPadding(var1);
    }

    public boolean isStateful() {
        return this.This.This.isStateful();
    }

    protected void onBoundsChange(Rect var1) {
        this.This.This.setBounds(var1.left, var1.top, var1.right, var1.bottom);
    }

    public int getIntrinsicWidth() {
        return this.This.This.getIntrinsicWidth();
    }

    public int getIntrinsicHeight() {
        return this.This.This.getIntrinsicHeight();
    }

    public ConstantState getConstantState() {
        if (this.This.This()) {
            this.This.thing = super.getChangingConfigurations();
            return this.This;
        } else {
            return null;
        }
    }

    public static com.rd.veuisdk.ui.doo.dooo This(Drawable var0) {
        com.rd.veuisdk.ui.doo.dooo var1 = new com.rd.veuisdk.ui.doo.dooo((com.rd.veuisdk.ui.doo.dooo) null, (com.rd.veuisdk.ui.doo) null, (Resources) null);
        var1.This = var0;
        var1.of = true;
        var1.darkness = 0.5F;
        var1.I = true;
        var1.acknowledge = 0.5F;
        var1.From = 12;
        var1.mine = 100;
        return var1;
    }

    public Drawable mutate() {
        if (!this.thing && super.mutate() == this) {
            this.This.This.mutate();
            this.thing = true;
        }

        return this;
    }

    static final class dooo extends ConstantState {
        Drawable This;
        int thing;
        boolean of;
        float darkness;
        boolean I;
        float acknowledge;
        int mine;
        int From;
        private boolean The;
        private boolean Tempest;

        public dooo(com.rd.veuisdk.ui.doo.dooo var1, com.rd.veuisdk.ui.doo var2, Resources var3) {
            if (var1 != null) {
                if (var3 != null) {
                    this.This = var1.This.getConstantState().newDrawable(var3);
                } else {
                    this.This = var1.This.getConstantState().newDrawable();
                }

                this.This.setCallback(var2);
                this.of = var1.of;
                this.darkness = var1.darkness;
                this.I = var1.I;
                this.acknowledge = var1.acknowledge;
                this.From = var1.From;
                this.mine = var1.mine;
                this.The = this.Tempest = true;
            }

        }

        public Drawable newDrawable() {
            return new com.rd.veuisdk.ui.doo(this, (Resources) null);
        }

        public Drawable newDrawable(Resources var1) {
            return new com.rd.veuisdk.ui.doo(this, var1);
        }

        public int getChangingConfigurations() {
            return this.thing;
        }

        public boolean This() {
            if (!this.Tempest) {
                this.The = this.This.getConstantState() != null;
                this.Tempest = true;
            }

            return this.The;
        }
    }
}
