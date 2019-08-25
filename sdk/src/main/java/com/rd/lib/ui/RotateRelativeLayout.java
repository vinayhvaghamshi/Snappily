package com.rd.lib.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.Animation.AnimationListener;
import android.widget.RelativeLayout;

public class RotateRelativeLayout extends RelativeLayout implements Rotatable {
    private Matrix This = new Matrix();
    private Matrix thing = new Matrix();
    private RectF of = new RectF();
    private int darkness = 0;
    private int I;
    private Animation acknowledge;
    private Animation mine;

    public RotateRelativeLayout(Context var1) {
        super(var1);
    }

    public RotateRelativeLayout(Context var1, AttributeSet var2) {
        super(var1, var2);
    }

    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (VERSION.SDK_INT < 16) {
            this.dispatchSetPressed(this.isPressed());
        }

    }

    public void setSelected(boolean var1) {
    }

    public void dispatchSetSelected(boolean var1) {
        super.dispatchSetSelected(var1);
    }

    public void setSelectedEx(boolean var1) {
        super.setSelected(var1);
    }

    protected void dispatchDraw(Canvas var1) {
        if (this.isInEditMode()) {
            super.dispatchDraw(var1);
        } else {
            var1.save();
            var1.concat(this.This);
            super.dispatchDraw(var1);
            var1.restore();
        }

    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        MotionEvent var2 = MotionEvent.obtain(var1);
        float[] var3 = new float[]{var2.getX(), var2.getY()};
        this.thing.mapPoints(var3);
        var2.setLocation(var3[0], var3[1]);
        boolean var4 = super.dispatchTouchEvent(var2);
        var2.recycle();
        return var4;
    }

    public boolean dispatchTrackballEvent(MotionEvent var1) {
        return super.dispatchTrackballEvent(var1);
    }

    public ViewParent invalidateChildInParent(int[] var1, Rect var2) {
        var2.offset(var1[0], var1[1]);
        this.of.set(var2);
        this.This.mapRect(this.of);
        this.of.roundOut(var2);
        this.invalidate(var2);
        return super.invalidateChildInParent(var1, var2);
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        if (this.diffOrientationWithScreen_Inverse(this.darkness) % 2 > 0) {
            super.onLayout(var1, var3, var2, var5, var4);
        } else {
            super.onLayout(var1, var2, var3, var4, var5);
        }

    }

    protected void onMeasure(int var1, int var2) {
        if (this.diffOrientationWithScreen_Inverse(this.darkness) % 2 > 0) {
            super.onMeasure(var2, var1);
        } else {
            super.onMeasure(var1, var2);
        }

        this.rotateMeasureMent();
    }

    protected void rotateMeasureMent() {
        int var1 = this.diffOrientationWithScreen_Inverse(this.darkness);
        if (var1 % 2 > 0) {
            this.setMeasuredDimension(this.getMeasuredHeight(), this.getMeasuredWidth());
        }

        this.thing.reset();
        switch (var1) {
            case 0:
                this.thing.setRotate(0.0F);
                this.thing.postTranslate(0.0F, 0.0F);
                break;
            case 1:
                this.thing.setRotate(90.0F);
                this.thing.postTranslate((float) this.getMeasuredHeight(), 0.0F);
                break;
            case 2:
                this.thing.setRotate(180.0F);
                this.thing.postTranslate((float) this.getMeasuredWidth(), (float) this.getMeasuredHeight());
                break;
            case 3:
                this.thing.setRotate(270.0F);
                this.thing.postTranslate(0.0F, (float) this.getMeasuredWidth());
                break;
            default:
                this.thing.setRotate(0.0F);
                this.thing.postTranslate(0.0F, 0.0F);
        }

        this.This = new Matrix(this.thing);
        this.thing.invert(this.This);
    }

    @SuppressLint("ResourceType")
    public void setOrientation(int var1) {
        if (null != this.acknowledge) {
            this.acknowledge.cancel();
            this.acknowledge = null;
        }

        if (null != this.mine) {
            this.mine.cancel();
            this.mine = null;
        }

        var1 = Math.abs(-var1 + 360) % 360;
        byte var2;
        switch (var1) {
            case 0:
                var2 = 0;
                break;
            case 90:
                var2 = 1;
                break;
            case 180:
                var2 = 2;
                break;
            case 270:
                var2 = 3;
                break;
            default:
                var2 = 0;
        }

        this.I = var2;
        this.clearAnimation();
        this.mine = AnimationUtils.loadAnimation(this.getContext(), 17432577);
        this.mine.setAnimationListener(new AnimationListener() {
            public void onAnimationStart(Animation var1) {
            }

            public void onAnimationRepeat(Animation var1) {
            }

            public void onAnimationEnd(Animation var1) {
                RotateRelativeLayout.this.mine = null;
                RotateRelativeLayout.this.This(RotateRelativeLayout.this.I);
            }
        });
        this.startAnimation(this.mine);
    }

    @SuppressLint("ResourceType")
    private void This(final int var1) {
        this.acknowledge = AnimationUtils.loadAnimation(this.getContext(), 17432576);
        this.acknowledge.setAnimationListener(new AnimationListener() {
            public void onAnimationStart(Animation var1x) {
            }

            public void onAnimationRepeat(Animation var1x) {
            }

            public void onAnimationEnd(Animation var1x) {
                RotateRelativeLayout.this.acknowledge = null;
                RotateRelativeLayout.this.darkness = var1;
                RotateRelativeLayout.this.requestLayout();
                RotateRelativeLayout.this.invalidate();
            }
        });
        this.startAnimation(this.acknowledge);
    }

    public int diffOrientationWithScreen(int var1) {
        if (var1 < 0) {
            var1 += 4;
        }

        return var1;
    }

    public int diffOrientationWithScreen_Inverse(int var1) {
        return (4 - this.diffOrientationWithScreen(var1)) % 4;
    }
}
