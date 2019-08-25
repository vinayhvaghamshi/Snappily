package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout.LayoutParams;
import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.anim;
import com.rd.veuisdk.R.color;

class FocuView extends View {
    private Paint This = new Paint();
    private boolean thing = false;
    private int of;
    private int darkness;
    private int I = 25;
    private Runnable acknowledge = new Runnable() {
        public void run() {
            FocuView.this.thing();
        }
    };

    public FocuView(Context var1, AttributeSet var2) {
        super(var1, var2);
        this.This.setColor(this.getResources().getColor(color.transparent_white));
        this.I = CoreUtils.dpToPixel(35.0F);
        this.This.setStrokeWidth(2.0F);
        this.This.setAntiAlias(true);
        this.This.setStyle(Style.STROKE);
    }

    @SuppressLint("WrongConstant")
    void This(int var1, int var2) {
        this.of = var1;
        this.darkness = var2;
        LayoutParams var3 = new LayoutParams(this.I, this.I);
        var3.leftMargin = var1 - this.I / 2;
        var3.topMargin = var2 - this.I / 2;
        var3.rightMargin = 0;
        var3.bottomMargin = 0;
        this.setLayoutParams(var3);
        this.startAnimation(AnimationUtils.loadAnimation(this.getContext(), anim.alpha_in));
        this.setVisibility(0);
        this.removeCallbacks(this.acknowledge);
        this.postDelayed(this.acknowledge, 800L);
    }

    void This() {
        this.removeCallbacks(this.acknowledge);
        this.thing();
    }

    @SuppressLint("WrongConstant")
    private void thing() {
        if (this.getVisibility() == 0) {
            this.setVisibility(8);
            this.startAnimation(AnimationUtils.loadAnimation(this.getContext(), anim.alpha_out));
        }

    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        var1.drawCircle((float)this.of, (float)this.darkness, (float)this.I, this.This);
        var1.drawCircle((float)this.of, (float)this.darkness, 15.0F, this.This);
    }
}
