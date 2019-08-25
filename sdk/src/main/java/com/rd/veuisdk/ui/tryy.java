package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.OnTouchListener;
import android.widget.PopupWindow;
import android.widget.PopupWindow.OnDismissListener;

import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;

public class tryy {
    private static PopupWindow This;
    private static tryy.iff thing;
    private static Handler of = new Handler(Looper.getMainLooper()) {
        public void handleMessage(Message var1) {
            super.handleMessage(var1);
            switch (var1.what) {
                case 0:
                default:
            }
        }
    };

    public static void This(View var0, boolean var1, boolean var2, int var3, boolean var4, double var5, tryy.doo var7, int var8, double var9) {
        This(var0, var1, var2, var3, var4, var5, var7, var8, var9, true);
    }

    public static void This() {
        if (null != thing) {
            of.removeCallbacks(thing);
            thing = null;
        }

        if (null != This) {
            This.dismiss();
            This = null;
        }

    }

    @SuppressLint("WrongConstant")
    private static void This(View var0, boolean var1, boolean var2, int var3, boolean var4, double var5, tryy.doo var7, int var8, double var9, boolean var11) {
        if (null == This || !This.isShowing()) {
            View var12 = var0.getRootView();
            if (var12 instanceof ViewGroup) {
                ViewGroup var13 = (ViewGroup) var12;
                View var14 = LayoutInflater.from(var0.getContext()).inflate(layout.popwind_layout, (ViewGroup) null);
                AutoView var15 = (AutoView) var14.findViewById(id.auto_listview_drag);
                var15.This(var1, var3, var8, var2, var9);
                var14.setVisibility(4);
                var13.addView(var14);
                thing = new tryy.iff (var13,var14, var15, var7, var0, var1, var3, var4, var5, var11);
                of.removeCallbacks(thing);
                of.postDelayed(thing, 500L);
            }
        }

    }

    static class iff implements Runnable {
        private ViewGroup This;
        private View thing;
        private AutoView of;
        private tryy.doo darkness;
        private View I;
        private boolean acknowledge;
        private int mine;
        private boolean From;
        private double The;
        private boolean Tempest;

        public iff(ViewGroup var1, View var2, AutoView var3, tryy.doo var4, View var5, boolean var6, int var7, boolean var8, double var9, boolean var11) {
            this.This = var1;
            this.thing = var2;
            this.of = var3;
            this.darkness = var4;
            this.I = var5;
            this.acknowledge = var6;
            this.mine = var7;
            this.From = var8;
            this.The = var9;
            this.Tempest = var11;
        }

        @SuppressLint("WrongConstant")
        public void run() {
            int[] var1 = this.of.thing();
            this.This.removeView(this.thing);
            this.thing.setVisibility(0);
            tryy.This = new PopupWindow(this.thing, var1[0], var1[1], true);
            tryy.This.setTouchable(true);
            tryy.This.setOutsideTouchable(false);
            tryy.This.setOnDismissListener(new OnDismissListener() {
                public void onDismiss() {
                    tryy.This();
                    iff.this.darkness.This();
                }
            });
            this.thing.setOnTouchListener(new OnTouchListener() {
                public boolean onTouch(View var1, MotionEvent var2) {
                    iff.this.darkness.This();
                    tryy.This();
                    return false;
                }
            });

            try {
                double var2;
                if (this.acknowledge) {
                    if (this.From) {
                        var2 = this.The;
                        if (Math.abs(var2) == 0.5D) {
                            var2 = (double) (-(var1[0] - this.I.getWidth()) / 2);
                        }

                        if (this.Tempest) {
                            tryy.This.showAsDropDown(this.I, (int) var2 - var1[0] / 2, 0);
                        } else {
                            tryy.This.showAsDropDown(this.I, (int) var2, 0);
                        }
                    } else {
                        tryy.This.showAsDropDown(this.I, this.I.getWidth() - var1[0], 0);
                    }
                } else if (this.From) {
                    var2 = this.The;
                    if (Math.abs(var2) == 0.5D) {
                        var2 = (double) (-(var1[0] - this.I.getWidth()) / 2);
                    }

                    tryy.This.showAsDropDown(this.I, (int) var2, -(var1[1] + this.I.getHeight()));
                } else {
                    tryy.This.showAsDropDown(this.I, this.I.getWidth() - var1[0], -(var1[1] + this.I.getHeight()));
                }
            } catch (Exception var4) {
            }

        }
    }

    public interface doo {
        void This();
    }
}
