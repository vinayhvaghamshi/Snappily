package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;

import java.util.ArrayList;

public class SizePicker extends View {
    private final int This;
    private final int thing;
    private final int of;
    private final int darkness;
    private final int I;
    private float acknowledge;
    private float mine;
    private Paint From;
    private int The;
    private ArrayList<SizePicker.doo> Tempest;

    public SizePicker(Context var1) {
        this(var1, (AttributeSet) null, 0);
    }

    public SizePicker(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public SizePicker(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This = 5;
        this.thing = 16;
        this.of = 35;
        this.darkness = 1;
        this.I = 100;
        this.acknowledge = 1.0F;
        this.mine = 2.5F;
        this.From = new Paint();
        this.The = 0;
        this.Tempest = new ArrayList();
        this.This(var1);
    }

    private void This(Context var1) {
        this.From.setAntiAlias(true);
        this.From.setColor(Color.parseColor("#6B6A70"));
    }

    private void thing() {
        this.Tempest.clear();
        int var1 = this.getHeight() - 150;
        int var2 = this.getHeight() - 100;
        int var3 = 0;

        for (int var4 = 16; var4 <= 35; ++var4) {
            for (int var5 = 0; var5 < 100; ++var5) {
                boolean var6 = false;
                int var7;
                if (var5 == 0) {
                    var7 = var3;
                    if (var4 == 35) {
                        var5 = 100;
                    }

                    var3 += 5;
                    this.Tempest.add(new SizePicker.doo(new Rect(var7, var1, var3, this.getHeight()), (double) var4));
                } else {
                    var7 = var3;
                    if (var5 != 33 && var5 != 67) {
                        var3 += 3;
                    } else {
                        var3 += 5;
                    }

                    this.Tempest.add(new SizePicker.doo(new Rect(var7, var2, var3, this.getHeight()), (double) var4 + (double) var5 * 1.0D / 100.0D));
                }
            }
        }

    }

    public int This() {
        int var1 = 0;

        for (int var2 = 16; var2 <= 35; ++var2) {
            for (int var3 = 0; var3 < 100; ++var3) {
                boolean var4 = false;
                if (var3 == 0) {
                    if (var2 == 35) {
                        var3 = 100;
                    }

                    var1 += 5;
                } else if (var3 != 33 && var3 != 67) {
                    var1 += 3;
                } else {
                    var1 += 5;
                }
            }
        }

        return var1;
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        this.thing();
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        int var2 = this.Tempest.size();

        for (int var3 = 0; var3 < var2; ++var3) {
            int var4 = var3 % 100;
            if (var4 == 0 || var4 == 33 || var4 == 67) {
                var1.drawRect(((SizePicker.doo) this.Tempest.get(var3)).This, this.From);
            }
        }

    }

    public double[] This(int var1) {
        if (var1 > 0) {
            byte var2 = 0;
            int var3 = this.Tempest.size();
            int var4 = 0;

            for (int var5 = 0; var5 < var3; ++var5) {
                Rect var6 = ((SizePicker.doo) this.Tempest.get(var5)).This;
                if (var6.left - var2 <= var1 && var1 <= var6.right + var2) {
                    var4 = var5;
                    break;
                }
            }

            if (this.The != var4 && var4 != 0) {
                this.The = var4;
            }
        } else {
            this.The = 0;
        }

        double[] var7 = new double[]{this.Tempest.size() > 0 ? (double) this.acknowledge + (double) (this.mine - this.acknowledge) * (((double) this.The + 0.0D) / (double) this.Tempest.size()) : 0.0D, this.The < this.Tempest.size() ? ((SizePicker.doo) this.Tempest.get(this.The)).thing : 0.0D};
        return var7;
    }

    public int This(float var1) {
        float var2 = var1 - this.acknowledge;
        int var3 = this.Tempest.size();
        float var4 = (this.mine - this.acknowledge) / (float) var3;
        int var5 = (int) (var2 / var4);
        int var6 = 0;
        if (var5 >= var3 - 1) {
            return this.getWidth();
        } else {
            for (int var7 = 0; var7 < var3; ++var7) {
                if (var7 == var5) {
                    var6 = ((SizePicker.doo) this.Tempest.get(var7)).This.centerX();
                    break;
                }
            }

            return var6;
        }
    }

    public float thing(int var1) {
        var1 = Math.min(35, Math.max(16, var1));
        return this.acknowledge + (this.mine - this.acknowledge) * (float) (var1 - 16) / 19.0F;
    }

    private class doo {
        Rect This;
        double thing;

        public doo(Rect var2, double var3) {
            this.This = var2;
            this.thing = var3;
        }
    }
}
