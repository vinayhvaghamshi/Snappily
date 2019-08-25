package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils.TruncateAt;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.rd.lib.ui.ExtTextView;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;

public class AutoView extends LinearLayout {
    private final int This = 45;
    private Paint thing = new Paint();
    private boolean of;
    private boolean darkness;
    private int I;
    private double acknowledge;
    private View mine;
    private ExtTextView From;
    private String The;
    private int Tempest = -1;

    @SuppressLint("WrongConstant")
    public AutoView(Context var1, AttributeSet var2) {
        super(var1, var2);
        float var3 = 15.0F;
        this.setOrientation(1);
        this.From = new ExtTextView(var1, (AttributeSet)null);
        this.From.setText(this.The);
        this.From.setTextSize(var3);
        this.thing.setTextSize(var3);
        this.thing.setAntiAlias(true);
        this.From.setTextColor(this.getResources().getColor(color.black));
        this.From.setPadding(8, 8, 8, 8);
        this.From.setBackgroundResource(drawable.autoview_bg);
        this.From.setSingleLine(true);
        this.From.setMarqueeRepeatLimit(1);
        this.From.setEllipsize(TruncateAt.MARQUEE);
        this.mine = new View(var1);
    }

    public TextView This() {
        return this.From;
    }

    public void This(int var1) {
        this.Tempest = var1;
    }

    @SuppressLint("WrongConstant")
    public void This(boolean var1, int var2, int var3, boolean var4, double var5) {
        this.of = var1;
        this.darkness = var4;
        this.acknowledge = var5;
        if (var2 == -1) {
            this.mine.setVisibility(8);
        }

        this.The = this.From.getResources().getString(var3);
        var2 -= 22;
        this.I = var2;
        this.From.setText(this.The);
        LayoutParams var7 = new LayoutParams(-2, -2);
        this.From.setLayoutParams(var7);
        LayoutParams var8 = new LayoutParams(45, 45);
        int var9;
        if (var1) {
            this.mine.setBackgroundResource(drawable.up);
            if (this.darkness) {
                var8.setMargins(this.I, 0, this.I + var8.width, var8.height);
            } else {
                var9 = this.From.getWidth() - this.I;
                var8.setMargins(var9 - 45, 0, var9, var8.height);
            }

            this.mine.setLayoutParams(var8);
            this.addView(this.mine);
            var7.setMargins(0, -var8.bottomMargin, 0, 0);
            this.From.setLayoutParams(var7);
            this.addView(this.From);
        } else {
            this.From.setLayoutParams(var7);
            this.addView(this.From);
            if (this.darkness) {
                if (this.Tempest != -1) {
                    var8.setMargins(this.Tempest, 0, 0, var8.height);
                } else {
                    var8.setMargins(this.I, 0, this.I + var8.width, var8.height);
                }
            } else {
                var9 = this.From.getWidth() - this.I;
                var8.setMargins(var9 - 45, 0, var9, var8.height);
            }

            this.mine.setBackgroundResource(drawable.down);
            this.mine.setLayoutParams(var8);
            this.addView(this.mine);
        }

    }

    public int[] thing() {
        LayoutParams var1 = new LayoutParams(45, 45);
        if (this.acknowledge != 0.0D) {
            this.I = (int)((double)this.From.getWidth() * this.acknowledge - (double)(this.mine.getWidth() / 2));
        }

        int var2;
        if (this.of) {
            if (this.darkness) {
                var1.setMargins(this.I, 0, this.I + var1.width, var1.height);
            } else {
                var2 = this.From.getWidth() - this.I;
                var1.setMargins(var2 - 45, 0, var2, var1.height);
            }

            this.mine.setLayoutParams(var1);
        } else {
            if (this.darkness) {
                var1.setMargins(this.I, 0, this.I + var1.width, var1.height);
            } else {
                var2 = this.From.getWidth() - this.I;
                var1.setMargins(var2 - 45, 0, var2, var1.height);
            }

            this.mine.setLayoutParams(var1);
        }

        int[] var3 = new int[]{this.From.getWidth(), this.From.getHeight() + this.mine.getHeight()};
        return var3;
    }
}
