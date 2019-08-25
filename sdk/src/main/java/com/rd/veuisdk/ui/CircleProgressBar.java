package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import com.rd.veuisdk.R.styleable;

public class CircleProgressBar extends View {
    private static final ColorFilter This = new LightingColorFilter(-12303292, 65793);
    private static int thing = 100;
    private int of = -1;
    private RectF darkness;
    private int I;
    private int acknowledge;
    private Bitmap mine;
    private Canvas From;
    private Paint The;
    private boolean Tempest;
    private Drawable V;
    private Drawable i;
    private Drawable Though;
    private boolean thiss;
    private Transformation be;
    private AlphaAnimation madness;
    private Interpolator yet;
    private boolean there;
    private long is;
    private boolean method;

    public CircleProgressBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        CircleProgressBar.this.acknowledge = thing;
        CircleProgressBar.this.This(var1, var2);
    }

    private void This(Context var1, AttributeSet var2) {
        if (var2 != null) {
            CircleProgressBar.this.method = true;
            TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.ExtCircleProgressBar);
            CircleProgressBar.this.i = var3.getDrawable(styleable.ExtCircleProgressBar_extprogressDrawable);
            if (CircleProgressBar.this.i != null) {
                CircleProgressBar.this.This(CircleProgressBar.this.i);
            }

            CircleProgressBar.this.V = var3.getDrawable(styleable.ExtCircleProgressBar_extindetermiateDrawable);
            if (CircleProgressBar.this.V != null) {
                if (CircleProgressBar.this.V instanceof BitmapDrawable) {
                    CircleProgressBar.this.V = new doo(doo.This(CircleProgressBar.this.V), CircleProgressBar.this.getResources());
                }

                CircleProgressBar.this.thing(CircleProgressBar.this.V);
            }

            CircleProgressBar.this.The = new Paint();
            CircleProgressBar.this.The.setStyle(Style.FILL);
            CircleProgressBar.this.The.setAntiAlias(true);
            CircleProgressBar.this.The.setColor(0);
            CircleProgressBar.this.The.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
            CircleProgressBar.this.This(var3.getBoolean(styleable.ExtCircleProgressBar_extindetermiate, false));
            CircleProgressBar.this.method = false;
            var3.recycle();
        }

    }

    public void This(Drawable var1) {
        if (var1 != null) {
            var1.setCallback(CircleProgressBar.this);
            CircleProgressBar.this.requestLayout();
        }

        CircleProgressBar.this.i = var1;
        if (!CircleProgressBar.this.Tempest) {
            CircleProgressBar.this.Though = var1;
            CircleProgressBar.this.postInvalidate();
        }

    }

    public void thing(Drawable var1) {
        if (var1 != null) {
            var1.setCallback(CircleProgressBar.this);
        }

        CircleProgressBar.this.V = var1;
        if (CircleProgressBar.this.Tempest) {
            CircleProgressBar.this.Though = var1;
            CircleProgressBar.this.postInvalidate();
        }

    }

    protected synchronized void onDraw(Canvas var1) {
        super.onDraw(var1);
        Drawable var2 = CircleProgressBar.this.Though;
        if (null != var2) {
            var1.save();
            var1.translate((float)CircleProgressBar.this.getPaddingLeft(), (float)CircleProgressBar.this.getPaddingTop());
            if (!CircleProgressBar.this.Tempest) {
                var2.setColorFilter(This);
                var2.draw(var1);
                var2.clearColorFilter();
                if (null != CircleProgressBar.this.mine) {
                    CircleProgressBar.this.mine.eraseColor(0);
                }

                if (null != var2) {
                    var2.draw(CircleProgressBar.this.From);
                }

                CircleProgressBar.this.From.drawArc(CircleProgressBar.this.darkness, (float)(270 - CircleProgressBar.this.of), (float)CircleProgressBar.this.of, true, CircleProgressBar.this.The);
                var1.drawBitmap(CircleProgressBar.this.mine, 0.0F, 0.0F, (Paint)null);
            } else {
                long var3 = CircleProgressBar.this.getDrawingTime();
                if (CircleProgressBar.this.madness != null) {
                    CircleProgressBar.this.madness.getTransformation(var3, CircleProgressBar.this.be);
                    float var5 = CircleProgressBar.this.be.getAlpha();

                    try {
                        CircleProgressBar.this.there = true;
                        var2.setLevel((int)(var5 * 10000.0F));
                    } finally {
                        CircleProgressBar.this.there = false;
                    }

                    if (SystemClock.uptimeMillis() - CircleProgressBar.this.is >= 200L) {
                        CircleProgressBar.this.is = SystemClock.uptimeMillis();
                        CircleProgressBar.this.postInvalidateDelayed(200L);
                    }
                }

                var2.draw(var1);
            }

            var1.restore();
            if (CircleProgressBar.this.thiss && var2 instanceof Animatable) {
                ((Animatable)var2).start();
                CircleProgressBar.this.thiss = false;
            }
        }

    }

    protected void onMeasure(int var1, int var2) {
        Drawable var3 = CircleProgressBar.this.Though;
        if (var3 != null) {
            int var4 = 0;
            int var5 = 0;
            if (var3 != null) {
                var4 = Math.max(50, var3.getIntrinsicWidth());
                var5 = Math.max(50, var3.getIntrinsicHeight());
            }

            var4 += CircleProgressBar.this.getPaddingLeft() + CircleProgressBar.this.getPaddingRight();
            var5 += CircleProgressBar.this.getPaddingTop() + CircleProgressBar.this.getPaddingBottom();
            CircleProgressBar.this.setMeasuredDimension(resolveSize(var4, var1), resolveSize(var5, var2));
        }

    }

    public synchronized void This(int var1) {
        if (var1 > 0 && CircleProgressBar.this.acknowledge != var1) {
            CircleProgressBar.this.acknowledge = var1;
            CircleProgressBar.this.thing(CircleProgressBar.this.I);
        }

    }

    public synchronized void thing(int var1) {
        CircleProgressBar.this.I = var1;
        if (CircleProgressBar.this.I > CircleProgressBar.this.acknowledge) {
            CircleProgressBar.this.I = CircleProgressBar.this.acknowledge;
        } else if (CircleProgressBar.this.I < 0) {
            CircleProgressBar.this.I = 0;
        }

        int var2 = CircleProgressBar.this.acknowledge - CircleProgressBar.this.I;
        int var3 = 360 * var2 / CircleProgressBar.this.acknowledge;
        if (var3 != CircleProgressBar.this.of) {
            CircleProgressBar.this.of = var3;
            CircleProgressBar.this.invalidate();
        }

    }

    public synchronized void This(boolean var1) {
        if (var1 != CircleProgressBar.this.Tempest) {
            CircleProgressBar.this.Tempest = var1;
            if (var1) {
                CircleProgressBar.this.Though = CircleProgressBar.this.V;
                CircleProgressBar.this.This();
            } else {
                CircleProgressBar.this.Though = CircleProgressBar.this.i;
                if (null != CircleProgressBar.this.mine) {
                    CircleProgressBar.this.mine.recycle();
                    CircleProgressBar.this.mine = null;
                }

                CircleProgressBar.this.mine = Bitmap.createBitmap(CircleProgressBar.this.Though.getIntrinsicWidth(), CircleProgressBar.this.Though.getIntrinsicHeight(), Config.ARGB_8888);
                CircleProgressBar.this.From = new Canvas(CircleProgressBar.this.mine);
                CircleProgressBar.this.darkness = new RectF(0.0F, 0.0F, (float)CircleProgressBar.this.mine.getWidth(), (float)CircleProgressBar.this.mine.getHeight());
                CircleProgressBar.this.thing();
            }
        }

    }

    public void setVisibility(int var1) {
        if (CircleProgressBar.this.getVisibility() != var1) {
            super.setVisibility(var1);
            if (CircleProgressBar.this.Tempest) {
                if (var1 != 8 && var1 != 4) {
                    CircleProgressBar.this.This();
                } else {
                    CircleProgressBar.this.thing();
                }
            }
        }

    }

    public void postInvalidate() {
        if (!CircleProgressBar.this.method) {
            super.postInvalidate();
        }

    }

    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (CircleProgressBar.this.Tempest) {
            CircleProgressBar.this.This();
        }

    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (CircleProgressBar.this.Tempest) {
            CircleProgressBar.this.thing();
        }

    }

    public void invalidateDrawable(Drawable var1) {
        if (!CircleProgressBar.this.there) {
            if (CircleProgressBar.this.verifyDrawable(var1)) {
                Rect var2 = var1.getBounds();
                int var3 = CircleProgressBar.this.getScrollX() + CircleProgressBar.this.getPaddingLeft();
                int var4 = CircleProgressBar.this.getScrollY() + CircleProgressBar.this.getPaddingTop();
                CircleProgressBar.this.invalidate(var2.left + var3, var2.top + var4, var2.right + var3, var2.bottom + var4);
            } else {
                super.invalidateDrawable(var1);
            }
        }

    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        int[] var1 = CircleProgressBar.this.getDrawableState();
        if (CircleProgressBar.this.i != null && CircleProgressBar.this.i.isStateful()) {
            CircleProgressBar.this.i.setState(var1);
        }

        if (CircleProgressBar.this.V != null && CircleProgressBar.this.V.isStateful()) {
            CircleProgressBar.this.V.setState(var1);
        }

    }

    protected boolean verifyDrawable(Drawable var1) {
        return var1 == CircleProgressBar.this.i || var1 == CircleProgressBar.this.V || super.verifyDrawable(var1);
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        int var5 = var1 - CircleProgressBar.this.getPaddingRight() - CircleProgressBar.this.getPaddingLeft();
        int var6 = var2 - CircleProgressBar.this.getPaddingBottom() - CircleProgressBar.this.getPaddingTop();
        if (CircleProgressBar.this.V != null) {
            CircleProgressBar.this.V.setBounds(0, 0, var5, var6);
        }

        if (CircleProgressBar.this.i != null) {
            CircleProgressBar.this.i.setBounds(0, 0, var5, var6);
        }

    }

    @SuppressLint("WrongConstant")
    void This() {
        if (CircleProgressBar.this.getVisibility() == 0) {
            if (CircleProgressBar.this.V instanceof Animatable) {
                CircleProgressBar.this.thiss = true;
                CircleProgressBar.this.invalidate();
            } else {
                if (CircleProgressBar.this.yet == null) {
                    CircleProgressBar.this.yet = new LinearInterpolator();
                }

                if (CircleProgressBar.this.be != null) {
                    CircleProgressBar.this.be.clear();
                }

                if (null != CircleProgressBar.this.madness) {
                    CircleProgressBar.this.madness.reset();
                    CircleProgressBar.this.madness = null;
                }

                CircleProgressBar.this.be = new Transformation();
                CircleProgressBar.this.madness = new AlphaAnimation(0.0F, 1.0F);
                CircleProgressBar.this.madness.setRepeatMode(1);
                CircleProgressBar.this.madness.setRepeatCount(-1);
                CircleProgressBar.this.madness.setDuration(4000L);
                CircleProgressBar.this.madness.setInterpolator(CircleProgressBar.this.yet);
                CircleProgressBar.this.madness.setStartTime(-1L);
                CircleProgressBar.this.postInvalidate();
            }

        }
    }

    private void thing() {
        CircleProgressBar.this.madness = null;
        CircleProgressBar.this.be = null;
        if (CircleProgressBar.this.V instanceof Animatable) {
            ((Animatable)CircleProgressBar.this.V).stop();
            CircleProgressBar.this.thiss = false;
        }

    }
}
