package com.rd.veuisdk.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.rd.lib.utils.CoreUtils;

public class ZoomControlBar extends ZoomControl {
    private static final int From = CoreUtils.dpToPixel(10.0F);
    private static final int The = CoreUtils.dpToPixel(12.0F);
    private View Tempest;
    private boolean V;
    private int i = 0;
    private int Though;
    private int thiss;
    private int be;
    private int madness;
    private int yet = CoreUtils.dpToPixel(5.0F);
    private int there = CoreUtils.dpToPixel(10.0F);

    public ZoomControlBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        ZoomControlBar.this.Tempest = new View(var1);
        ZoomControlBar.this.addView(ZoomControlBar.this.Tempest);
    }

    public void setActivated(boolean var1) {
        if (VERSION.SDK_INT >= 11) {
            super.setActivated(var1);
            ZoomControlBar.this.Tempest.setActivated(var1);
        }

    }

    private int of(int var1) {
        int var2;
        if (ZoomControlBar.this.darkness == 90) {
            var2 = ZoomControlBar.this.thiss - ZoomControlBar.this.madness - var1;
        } else {
            var2 = var1 - ZoomControlBar.this.madness;
        }

        if (var2 < 0) {
            var2 = 0;
        }

        if (var2 > ZoomControlBar.this.Though) {
            var2 = ZoomControlBar.this.Though;
        }

        return var2;
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        ZoomControlBar.this.thiss = var1;
        ZoomControlBar.this.be = ZoomControlBar.this.This.getMeasuredWidth();
        ZoomControlBar.this.madness = ZoomControlBar.this.be + The;
        ZoomControlBar.this.Though = ZoomControlBar.this.thiss - 2 * ZoomControlBar.this.madness;
    }

    @TargetApi(11)
    public boolean dispatchTouchEvent(MotionEvent var1) {
        if (ZoomControlBar.this.isEnabled() && ZoomControlBar.this.thiss != 0) {
            int var2 = var1.getAction();
            switch (var2) {
                case 0:
                    ZoomControlBar.this.setActivated(true);
                    ZoomControlBar.this.V = false;
                case 2:
                    int var3 = ZoomControlBar.this.of((int) var1.getX());
                    if (!ZoomControlBar.this.V) {
                        int var4 = ZoomControlBar.this.i - var3;
                        if (var4 > From || var4 < -From) {
                            ZoomControlBar.this.V = true;
                        }
                    }

                    if (ZoomControlBar.this.V) {
                        ZoomControlBar.this.This(1.0D * (double) var3 / (double) ZoomControlBar.this.Though);
                        ZoomControlBar.this.i = var3;
                    }

                    ZoomControlBar.this.requestLayout();
                    break;
                case 1:
                case 3:
                case 4:
                    ZoomControlBar.this.setActivated(false);
                    ZoomControlBar.this.This();
            }

            return true;
        } else {
            return false;
        }
    }

    public void setOrientation(int var1) {
        if (var1 == 90 || ZoomControlBar.this.darkness == 90) {
            ZoomControlBar.this.requestLayout();
        }

        super.setOrientation(var1);
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        if (ZoomControlBar.this.I != 0) {
            int var6 = var5 - var3;
            ZoomControlBar.this.Tempest.layout(ZoomControlBar.this.madness, 0, ZoomControlBar.this.thiss - ZoomControlBar.this.madness, var6);
            int var8;
            if (ZoomControlBar.this.i != -1) {
                var8 = ZoomControlBar.this.i;
            } else {
                var8 = (int) ((double) ZoomControlBar.this.Though * (double) ZoomControlBar.this.acknowledge / (double) ZoomControlBar.this.I);
            }

            int var7;
            if (ZoomControlBar.this.darkness == 90) {
                ZoomControlBar.this.This.layout(ZoomControlBar.this.yet, 0, ZoomControlBar.this.be + ZoomControlBar.this.yet, var6);
                ZoomControlBar.this.thing.layout(ZoomControlBar.this.thiss - ZoomControlBar.this.be - ZoomControlBar.this.there, 0, ZoomControlBar.this.thiss, var6);
                var7 = ZoomControlBar.this.Tempest.getRight() - var8;
            } else {
                ZoomControlBar.this.thing.layout(ZoomControlBar.this.yet, 0, ZoomControlBar.this.be + ZoomControlBar.this.yet, var6);
                ZoomControlBar.this.This.layout(ZoomControlBar.this.thiss - ZoomControlBar.this.be - ZoomControlBar.this.there, 0, ZoomControlBar.this.thiss, var6);
                var7 = ZoomControlBar.this.Tempest.getLeft() + var8;
            }

            int var9 = ZoomControlBar.this.of.getMeasuredWidth();
            ZoomControlBar.this.of.layout(var7 - var9 / 2, 0, var7 + var9 / 2, var6);
        }
    }

    public void thing(int var1) {
        super.thing(var1);
        ZoomControlBar.this.i = -1;
        ZoomControlBar.this.requestLayout();
    }
}
