package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.rd.lib.ui.Rotatable;
import com.rd.lib.ui.RotateImageView;

public abstract class ZoomControl extends RelativeLayout implements Rotatable {
    protected ImageView This;
    protected ImageView thing;
    protected ImageView of;
    protected int darkness;
    private Handler From = new Handler();
    protected int I;
    protected int acknowledge;
    private boolean The;
    private ZoomControl.doo Tempest;
    private int V;
    private int i;
    protected final Runnable mine = new Runnable() {
        public void run() {
            ZoomControl.this.This(ZoomControl.this.V, false);
        }
    };

    public ZoomControl(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public void This() {
        this.of.setPressed(false);
        this.darkness();
        if (!this.The) {
            this.From.removeCallbacks(this.mine);
        }

    }

    public void This(int var1) {
        this.I = var1;
        this.requestLayout();
    }

    public void This(ZoomControl.doo var1) {
        this.Tempest = var1;
    }

    public void thing(int var1) {
        if (var1 >= 0 && var1 <= this.I) {
            this.acknowledge = var1;
            this.invalidate();
        } else {
            throw new IllegalArgumentException("Invalid zoom value:" + var1);
        }
    }

    public void This(boolean var1) {
        this.The = var1;
    }

    private boolean thing() {
        return this.acknowledge == this.I ? false : this.of(this.acknowledge + this.i);
    }

    private boolean of() {
        return this.acknowledge == 0 ? false : this.of(this.acknowledge - this.i);
    }

    private void darkness() {
        if (this.The && this.Tempest != null) {
            this.Tempest.thing(2);
        }

    }

    private void This(int var1, boolean var2) {
        if (this.V != var1 || !var2) {
            if (var2) {
                this.From.removeCallbacks(this.mine);
            }

            this.V = var1;
            switch (var1) {
                case 0:
                    this.thing();
                    break;
                case 1:
                    this.of();
                    break;
                case 2:
                    this.darkness();
            }

            if (!this.The) {
                this.From.postDelayed(this.mine, (long) (1000 / this.I));
            }

        }
    }

    protected void This(double var1) {
        int var3 = (int) ((double) this.I * var1);
        if (this.acknowledge != var3) {
            this.of(var3);
        }
    }

    private boolean of(int var1) {
        if (this.Tempest != null) {
            if (this.The) {
                int var2 = var1 < this.acknowledge ? 1 : 0;
                if (var2 == 0 && this.acknowledge != this.I || var2 == 1 && this.acknowledge != 0) {
                    this.Tempest.thing(var2);
                }
            } else {
                if (var1 > this.I) {
                    var1 = this.I;
                }

                if (var1 < 0) {
                    var1 = 0;
                }

                this.Tempest.This(var1);
                this.acknowledge = var1;
            }
        }

        return true;
    }

    public void setOrientation(int var1) {
        this.darkness = var1;
        int var2 = this.getChildCount();

        for (int var3 = 0; var3 < var2; ++var3) {
            View var4 = this.getChildAt(var3);
            if (var4 instanceof RotateImageView) {
                ((RotateImageView) var4).setOrientation(var1);
            }
        }

    }

    @SuppressLint({"NewApi"})
    public void setActivated(boolean var1) {
        if (VERSION.SDK_INT >= 11) {
            super.setActivated(var1);
            this.This.setActivated(var1);
            this.thing.setActivated(var1);
        }

    }

    public interface doo {
        void This(int var1);

        void thing(int var1);
    }
}
