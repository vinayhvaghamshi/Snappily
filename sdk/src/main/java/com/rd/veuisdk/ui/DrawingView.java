package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Bitmap.Config;
import android.graphics.BlurMaskFilter.Blur;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.Iterator;

public class DrawingView extends View {
    private Paint This;
    private Paint thing;
    private Paint of;
    private Matrix darkness;
    private Canvas I;
    private Bitmap acknowledge;
    private ArrayList<DrawingView.doo> mine;
    private DrawingView.doo From;
    private ArrayList<DrawingView.doo> The;

    public DrawingView(Context var1) {
        this(var1, (AttributeSet) null, 0);
        this.This();
    }

    public DrawingView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
        this.This();
    }

    public DrawingView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        this.This = new Paint(1);
        this.thing = new Paint(1);
        this.of = new Paint(1);
        this.darkness = new Matrix();
        this.I = new Canvas();
        this.mine = new ArrayList();
        this.From = new DrawingView.doo();
        this.The = new ArrayList();
        this.This();
    }

    private void This() {
        this.This.setStyle(Style.STROKE);
        this.This.setStrokeJoin(Join.ROUND);
        this.This.setStrokeCap(Cap.ROUND);
        this.of.set(this.This);
        this.of.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
        this.of.setMaskFilter(new BlurMaskFilter(this.getResources().getDisplayMetrics().density * 4.0F, Blur.NORMAL));
        this.thing.set(this.This);
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        this.acknowledge = Bitmap.createBitmap(var1, var2, Config.ARGB_8888);
        this.I.setBitmap(this.acknowledge);
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (!this.isInEditMode()) {
            this.I.drawColor(0, Mode.CLEAR);
            Iterator var2 = this.mine.iterator();

            while (var2.hasNext()) {
                DrawingView.doo var3 = (DrawingView.doo) var2.next();
                this.This(this.I, var3);
            }

            this.This(this.I, this.From);
            var1.drawBitmap(this.acknowledge, 0.0F, 0.0F, (Paint) null);
        }
    }

    private void This(Canvas var1, DrawingView.doo var2) {
        if (!var2.This.isEmpty()) {
            Paint var3;
            if (var2.thing == DrawingView.doo.dooo.This) {
                var3 = this.This;
                var3.setColor(var2.of);
                var3.setStrokeWidth((float) var2.darkness);
            } else if (var2.thing == DrawingView.doo.dooo.of) {
                var3 = this.thing;
                var3.setShader(var2.I);
                var3.setStrokeWidth((float) var2.darkness);
            } else {
                var3 = this.of;
                var3.setStrokeWidth((float) var2.darkness);
            }

            var1.drawPath(var2.This, var3);
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent var1) {
        float var2 = var1.getX();
        float var3 = var1.getY();
        switch (var1.getAction()) {
            case 0:
                this.The.clear();
                this.From.This.moveTo(var2, var3);
                break;
            case 1:
            case 3:
                this.From.This.lineTo(var2, var3);
                this.mine.add(new DrawingView.doo(this.From));
                this.From.This.reset();
                break;
            case 2:
                this.From.This.lineTo(var2, var3);
        }

        this.invalidate();
        return true;
    }

    private static class doo {
        public final Path This = new Path();
        public DrawingView.doo.dooo thing;
        public int of;
        public int darkness;
        public BitmapShader I;

        public doo() {
            this.thing = DrawingView.doo.dooo.This;
            this.darkness = 5;
            this.I = null;
        }

        public doo(DrawingView.doo var1) {
            this.This.set(var1.This);
            this.thing = var1.thing;
            this.of = var1.of;
            this.darkness = var1.darkness;
            this.I = var1.I;
        }

        public static enum dooo {
            This,
            thing,
            of;

            private dooo() {
            }
        }
    }
}
