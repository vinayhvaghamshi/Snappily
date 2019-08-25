package com.rd.vecore.graphics;

import android.graphics.Rect;
import com.rd.vecore.graphics.Path.Direction;

public final class Outline {
    Path This;
    Rect thing;
    float of;
    public float mAlpha;

    public Outline() {
    }

    public Outline(Outline var1) {
        this.set(var1);
    }

    public void setEmpty() {
        this.This = null;
        this.thing = null;
        this.of = 0.0F;
    }

    public boolean isEmpty() {
        return this.thing == null && this.This == null;
    }

    public boolean canClip() {
        return !this.isEmpty() && this.thing != null;
    }

    public void setAlpha(float var1) {
        this.mAlpha = var1;
    }

    public float getAlpha() {
        return this.mAlpha;
    }

    public void set(Outline var1) {
        if (var1.This != null) {
            if (this.This == null) {
                this.This = new Path();
            }

            this.This.set(var1.This);
            this.thing = null;
        }

        if (var1.thing != null) {
            if (this.thing == null) {
                this.thing = new Rect();
            }

            this.thing.set(var1.thing);
        }

        this.of = var1.of;
        this.mAlpha = var1.mAlpha;
    }

    public void setRect(int var1, int var2, int var3, int var4) {
        this.setRoundRect(var1, var2, var3, var4, 0.0F);
    }

    public void setRect(Rect var1) {
        this.setRect(var1.left, var1.top, var1.right, var1.bottom);
    }

    public void setRoundRect(int var1, int var2, int var3, int var4, float var5) {
        if (var1 < var3 && var2 < var4) {
            if (this.thing == null) {
                this.thing = new Rect();
            }

            this.thing.set(var1, var2, var3, var4);
            this.of = var5;
            this.This = null;
        } else {
            this.setEmpty();
        }
    }

    public void setRoundRect(Rect var1, float var2) {
        this.setRoundRect(var1.left, var1.top, var1.right, var1.bottom, var2);
    }

    public void setOval(int var1, int var2, int var3, int var4) {
        if (var1 < var3 && var2 < var4) {
            if (var4 - var2 == var3 - var1) {
                this.setRoundRect(var1, var2, var3, var4, (float)(var4 - var2) / 2.0F);
            } else {
                if (this.This == null) {
                    this.This = new Path();
                }

                this.This.reset();
                this.This.addOval((float)var1, (float)var2, (float)var3, (float)var4, Direction.CW);
                this.thing = null;
            }
        } else {
            this.setEmpty();
        }
    }

    public void setOval(Rect var1) {
        this.setOval(var1.left, var1.top, var1.right, var1.bottom);
    }

    public void setConvexPath(Path var1) {
        if (var1.isEmpty()) {
            this.setEmpty();
        } else if (!var1.isConvex()) {
            throw new IllegalArgumentException("path must be convex");
        } else {
            if (this.This == null) {
                this.This = new Path();
            }

            this.This.set(var1);
            this.thing = null;
            this.of = -1.0F;
        }
    }

    public void offset(int var1, int var2) {
        if (this.thing != null) {
            this.thing.offset(var1, var2);
        } else if (this.This != null) {
            this.This.offset((float)var1, (float)var2);
        }

    }
}
