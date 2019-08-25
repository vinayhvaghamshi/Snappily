package com.rd.veuisdk.crop;

import android.graphics.RectF;

public class intt {
    private doo This;
    private float thing = 1.0F;
    private float of = 1.0F;
    private boolean darkness = false;
    private float I = 0.0F;
    private float acknowledge = 45.0F;
    private float mine = 20.0F;
    private int From = 0;

    public intt(RectF var1, RectF var2, int var3) {
        this.This = new doo((float) (var3 % 360), var1, var2);
    }

    public void This(RectF var1, RectF var2) {
        this.This.This(0.0F, var2, var1);
    }

    public void This(RectF var1) {
        this.This.thing(var1);
    }

    public RectF This() {
        return this.This.This();
    }

    public RectF thing() {
        return this.This.thing();
    }

    public int of() {
        return this.From;
    }

    public boolean darkness() {
        return this.darkness;
    }

    public boolean This(float var1, float var2) {
        if (var1 > 0.0F && var2 > 0.0F) {
            RectF var3 = this.This.This();
            forr.thing(var3, var1, var2);
            if (var3.width() >= this.mine && var3.height() >= this.mine) {
                this.thing = var1;
                this.of = var2;
                this.darkness = true;
                this.thing(var3);
                this.acknowledge();
                return true;
            } else {
                return false;
            }
        } else {
            throw new IllegalArgumentException("Width and Height must be greater than zero");
        }
    }

    public void thing(RectF var1) {
        this.This.This(var1);
    }

    public void This(float var1) {
        if (var1 <= 0.0F) {
            throw new IllegalArgumentException("Tolerance must be greater than zero");
        } else {
            this.acknowledge = var1;
        }
    }

    public void thing(float var1) {
        if (var1 <= 0.0F) {
            throw new IllegalArgumentException("Min dide must be greater than zero");
        } else {
            this.mine = var1;
        }
    }

    public void I() {
        this.darkness = false;
        this.acknowledge();
    }

    public static boolean This(int var0) {
        return var0 == 3 || var0 == 6 || var0 == 12 || var0 == 9;
    }

    public static boolean thing(int var0) {
        return var0 == 1 || var0 == 2 || var0 == 4 || var0 == 8;
    }

    public static boolean of(int var0) {
        return var0 == 16;
    }

    public static boolean darkness(int var0) {
        return var0 == 0 || of(var0) || thing(var0) || This(var0);
    }

    public void acknowledge() {
        this.From = 0;
    }

    public boolean I(int var1) {
        if (!darkness(var1)) {
            throw new IllegalArgumentException("bad edge selected");
        } else if (this.darkness && !This(var1) && !of(var1) && var1 != 0) {
            throw new IllegalArgumentException("bad corner selected");
        } else {
            this.From = var1;
            return true;
        }
    }

    public boolean thing(float var1, float var2) {
        int var3 = this.darkness(var1, var2);
        if (this.darkness) {
            var3 = acknowledge(var3);
        }

        return var3 == 0 ? false : this.I(var3);
    }

    public boolean of(float var1, float var2) {
        if (this.From == 0) {
            return false;
        } else {
            RectF var3 = this.This.This();
            float var4 = this.mine;
            int var5 = this.From;
            if (var5 == 16) {
                this.This.This(var1, var2);
                return true;
            } else {
                float var6 = 0.0F;
                float var7 = 0.0F;
                if ((var5 & 1) != 0) {
                    var6 = Math.min(var3.left + var1, var3.right - var4) - var3.left;
                }

                if ((var5 & 2) != 0) {
                    var7 = Math.min(var3.top + var2, var3.bottom - var4) - var3.top;
                }

                if ((var5 & 4) != 0) {
                    var6 = Math.max(var3.right + var1, var3.left + var4) - var3.right;
                }

                if ((var5 & 8) != 0) {
                    var7 = Math.max(var3.bottom + var2, var3.top + var4) - var3.bottom;
                }

                if (this.darkness) {
                    float[] var8 = new float[]{var3.left, var3.bottom};
                    float[] var9 = new float[]{var3.right, var3.top};
                    if (var5 == 3 || var5 == 12) {
                        var8[1] = var3.top;
                        var9[1] = var3.bottom;
                    }

                    float[] var10 = new float[]{var8[0] - var9[0], var8[1] - var9[1]};
                    float[] var11 = new float[]{var6, var7};
                    float[] var12 = neww.thing(var10);
                    float var13 = neww.darkness(var11, var12);
                    var6 = var13 * var12[0];
                    var7 = var13 * var12[1];
                    RectF var14 = This(var3, var5, var6, var7);
                    this.This.darkness(var14);
                } else {
                    if ((var5 & 1) != 0) {
                        var3.left += var6;
                    }

                    if ((var5 & 2) != 0) {
                        var3.top += var7;
                    }

                    if ((var5 & 4) != 0) {
                        var3.right += var6;
                    }

                    if ((var5 & 8) != 0) {
                        var3.bottom += var7;
                    }

                    this.This.of(var3);
                }

                return true;
            }
        }
    }

    private int darkness(float var1, float var2) {
        RectF var3 = this.This.This();
        float var4 = Math.abs(var1 - var3.left);
        float var5 = Math.abs(var1 - var3.right);
        float var6 = Math.abs(var2 - var3.top);
        float var7 = Math.abs(var2 - var3.bottom);
        int var8 = 0;
        if (var4 <= this.acknowledge && var2 + this.acknowledge >= var3.top && var2 - this.acknowledge <= var3.bottom && var4 < var5) {
            var8 |= 1;
        } else if (var5 <= this.acknowledge && var2 + this.acknowledge >= var3.top && var2 - this.acknowledge <= var3.bottom) {
            var8 |= 4;
        }

        if (var6 <= this.acknowledge && var1 + this.acknowledge >= var3.left && var1 - this.acknowledge <= var3.right && var6 < var7) {
            var8 |= 2;
        } else if (var7 <= this.acknowledge && var1 + this.acknowledge >= var3.left && var1 - this.acknowledge <= var3.right) {
            var8 |= 8;
        }

        return var8;
    }

    private static RectF This(RectF var0, int var1, float var2, float var3) {
        RectF var4 = null;
        if (var1 == 12) {
            var4 = new RectF(var0.left, var0.top, var0.left + var0.width() + var2, var0.top + var0.height() + var3);
        } else if (var1 == 9) {
            var4 = new RectF(var0.right - var0.width() + var2, var0.top, var0.right, var0.top + var0.height() + var3);
        } else if (var1 == 3) {
            var4 = new RectF(var0.right - var0.width() + var2, var0.bottom - var0.height() + var3, var0.right, var0.bottom);
        } else if (var1 == 6) {
            var4 = new RectF(var0.left, var0.bottom - var0.height() + var3, var0.left + var0.width() + var2, var0.bottom);
        }

        return var4;
    }

    private static int acknowledge(int var0) {
        if (var0 == 1) {
            var0 |= 2;
        }

        if (var0 == 2) {
            var0 |= 1;
        }

        if (var0 == 4) {
            var0 |= 8;
        }

        if (var0 == 8) {
            var0 |= 4;
        }

        return var0;
    }
}
