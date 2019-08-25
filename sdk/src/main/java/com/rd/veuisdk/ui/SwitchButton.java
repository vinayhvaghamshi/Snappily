package com.rd.veuisdk.ui;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.View.BaseSavedState;
import android.view.View.MeasureSpec;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;

import com.rd.veuisdk.R.styleable;

public class SwitchButton extends CompoundButton {
    public static final float DEFAULT_BACK_MEASURE_RATIO = 1.8F;
    public static final int DEFAULT_THUMB_SIZE_DP = 20;
    public static final int DEFAULT_THUMB_MARGIN_DP = 2;
    public static final int DEFAULT_TEXT_MARGIN_DP = 2;
    public static final int DEFAULT_ANIMATION_DURATION = 250;
    public static final int DEFAULT_TINT_COLOR = 3309506;
    private static int[] This = new int[]{16842912, 16842910, 16842919};
    private static int[] thing = new int[]{-16842912, 16842910, 16842919};
    private Drawable of;
    private Drawable darkness;
    private ColorStateList I;
    private ColorStateList acknowledge;
    private float mine;
    private float From;
    private RectF The;
    private float Tempest;
    private long V;
    private boolean i;
    private int Though;
    private PointF thiss;
    private int be;
    private int madness;
    private int yet;
    private int there;
    private int is;
    private Drawable method;
    private Drawable in;
    private RectF t;
    private RectF Hamlet;
    private RectF II;
    private RectF ii;
    private RectF What;
    private Paint s;
    private boolean a;
    private boolean name;
    private boolean That = false;
    private ObjectAnimator which;
    private float we;
    private RectF call;
    private float rose;
    private float By;
    private float any;
    private int other;
    private int word;
    private Paint would;
    private CharSequence smell;
    private CharSequence as;
    private TextPaint sweet;
    private Layout Romeo;
    private Layout and;
    private float Juliet;
    private float b;
    private float c;
    private boolean d = true;
    private OnCheckedChangeListener e;

    public SwitchButton(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        SwitchButton.this.This(var2);
    }

    public SwitchButton(Context var1, AttributeSet var2) {
        super(var1, var2);
        SwitchButton.this.This(var2);
    }

    public SwitchButton(Context var1) {
        super(var1);
        SwitchButton.this.This((AttributeSet) null);
    }

    private void This(AttributeSet var1) {
        SwitchButton.this.other = ViewConfiguration.get(SwitchButton.this.getContext()).getScaledTouchSlop();
        SwitchButton.this.word = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
        SwitchButton.this.s = new Paint(1);
        SwitchButton.this.would = new Paint(1);
        SwitchButton.this.would.setStyle(Style.STROKE);
        SwitchButton.this.would.setStrokeWidth(SwitchButton.this.getResources().getDisplayMetrics().density);
        SwitchButton.this.sweet = SwitchButton.this.getPaint();
        SwitchButton.this.t = new RectF();
        SwitchButton.this.Hamlet = new RectF();
        SwitchButton.this.II = new RectF();
        SwitchButton.this.thiss = new PointF();
        SwitchButton.this.The = new RectF();
        SwitchButton.this.ii = new RectF();
        SwitchButton.this.What = new RectF();
        SwitchButton.this.which = ObjectAnimator.ofFloat(SwitchButton.this, "process", new float[]{0.0F, 0.0F}).setDuration(250L);
        SwitchButton.this.which.setInterpolator(new AccelerateDecelerateInterpolator());
        SwitchButton.this.call = new RectF();
        Resources var2 = SwitchButton.this.getResources();
        float var3 = var2.getDisplayMetrics().density;
        Drawable var4 = null;
        ColorStateList var5 = null;
        float var6 = var3 * 2.0F;
        float var7 = 0.0F;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.0F;
        float var11 = var3 * 20.0F;
        float var12 = var3 * 20.0F;
        float var13 = var3 * 20.0F / 2.0F;
        float var14 = var13;
        Drawable var15 = null;
        ColorStateList var16 = null;
        float var17 = 1.8F;
        int var18 = 250;
        boolean var19 = true;
        int var20 = 0;
        String var21 = null;
        String var22 = null;
        float var23 = var3 * 2.0F;
        boolean var24 = true;
        TypedArray var25 = var1 == null ? null : SwitchButton.this.getContext().obtainStyledAttributes(var1, styleable.SwitchButton);
        if (var25 != null) {
            var4 = var25.getDrawable(styleable.SwitchButton_swThumbDrawable);
            var5 = var25.getColorStateList(styleable.SwitchButton_swThumbColor);
            var6 = var25.getDimension(styleable.SwitchButton_swThumbMargin, var6);
            var7 = var25.getDimension(styleable.SwitchButton_swThumbMarginLeft, var6);
            var8 = var25.getDimension(styleable.SwitchButton_swThumbMarginRight, var6);
            var9 = var25.getDimension(styleable.SwitchButton_swThumbMarginTop, var6);
            var10 = var25.getDimension(styleable.SwitchButton_swThumbMarginBottom, var6);
            var11 = var25.getDimension(styleable.SwitchButton_swThumbWidth, var11);
            var12 = var25.getDimension(styleable.SwitchButton_swThumbHeight, var12);
            var13 = var25.getDimension(styleable.SwitchButton_swThumbRadius, Math.min(var11, var12) / 2.0F);
            var14 = var25.getDimension(styleable.SwitchButton_swBackRadius, var13 + var3 * 2.0F);
            var15 = var25.getDrawable(styleable.SwitchButton_swBackDrawable);
            var16 = var25.getColorStateList(styleable.SwitchButton_swBackColor);
            var17 = var25.getFloat(styleable.SwitchButton_swBackMeasureRatio, var17);
            var18 = var25.getInteger(styleable.SwitchButton_swAnimationDuration, var18);
            var19 = var25.getBoolean(styleable.SwitchButton_swFadeBack, true);
            var20 = var25.getColor(styleable.SwitchButton_swTintColor, var20);
            var21 = var25.getString(styleable.SwitchButton_swTextOn);
            var22 = var25.getString(styleable.SwitchButton_swTextOff);
            var23 = Math.max(var23, var14 / 2.0F);
            var23 = var25.getDimension(styleable.SwitchButton_swTextMarginH, var23);
            var24 = var25.getBoolean(styleable.SwitchButton_swAutoAdjustTextPosition, var24);
            var25.recycle();
        }

        var25 = var1 == null ? null : SwitchButton.this.getContext().obtainStyledAttributes(var1, new int[]{16842970, 16842981});
        if (var25 != null) {
            boolean var26 = var25.getBoolean(0, true);
            @SuppressLint("ResourceType") boolean var27 = var25.getBoolean(1, var26);
            SwitchButton.this.setFocusable(var26);
            SwitchButton.this.setClickable(var27);
            var25.recycle();
        }

        SwitchButton.this.smell = var21;
        SwitchButton.this.as = var22;
        SwitchButton.this.c = var23;
        SwitchButton.this.d = var24;
        SwitchButton.this.of = var4;
        SwitchButton.this.acknowledge = var5;
        SwitchButton.this.a = SwitchButton.this.of != null;
        SwitchButton.this.Though = var20;
        if (SwitchButton.this.Though == 0) {
            new TypedValue();
        }

        if (!SwitchButton.this.a && SwitchButton.this.acknowledge == null) {
            SwitchButton.this.acknowledge = iff.This(SwitchButton.this.Though);
            SwitchButton.this.be = SwitchButton.this.acknowledge.getDefaultColor();
        }

        if (SwitchButton.this.a) {
            var11 = Math.max(var11, (float) SwitchButton.this.of.getMinimumWidth());
            var12 = Math.max(var12, (float) SwitchButton.this.of.getMinimumHeight());
        }

        SwitchButton.this.thiss.set(var11, var12);
        SwitchButton.this.darkness = var15;
        SwitchButton.this.I = var16;
        SwitchButton.this.name = SwitchButton.this.darkness != null;
        if (!SwitchButton.this.name && SwitchButton.this.I == null) {
            SwitchButton.this.I = iff.thing(SwitchButton.this.Though);
            SwitchButton.this.madness = SwitchButton.this.I.getDefaultColor();
            SwitchButton.this.yet = SwitchButton.this.I.getColorForState(This, SwitchButton.this.madness);
        }

        SwitchButton.this.The.set(var7, var9, var8, var10);
        SwitchButton.this.Tempest = SwitchButton.this.The.width() >= 0.0F ? Math.max(var17, 1.0F) : var17;
        SwitchButton.this.mine = var13;
        SwitchButton.this.From = var14;
        SwitchButton.this.V = (long) var18;
        SwitchButton.this.i = var19;
        SwitchButton.this.which.setDuration(SwitchButton.this.V);
        if (SwitchButton.this.isChecked()) {
            SwitchButton.this.setProcess(1.0F);
        }

    }

    private Layout This(CharSequence var1) {
        return new StaticLayout(var1, SwitchButton.this.sweet, (int) Math.ceil((double) Layout.getDesiredWidth(var1, SwitchButton.this.sweet)), Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
    }

    protected void onMeasure(int var1, int var2) {
        if (SwitchButton.this.Romeo == null && SwitchButton.this.smell != null) {
            SwitchButton.this.Romeo = SwitchButton.this.This(SwitchButton.this.smell);
        }

        if (SwitchButton.this.and == null && SwitchButton.this.as != null) {
            SwitchButton.this.and = SwitchButton.this.This(SwitchButton.this.as);
        }

        SwitchButton.this.setMeasuredDimension(SwitchButton.this.This(var1), SwitchButton.this.thing(var2));
    }

    private int This(int var1) {
        int var2 = MeasureSpec.getSize(var1);
        int var3 = MeasureSpec.getMode(var1);
        int var5 = SwitchButton.this.This((double) (SwitchButton.this.thiss.x * SwitchButton.this.Tempest));
        if (SwitchButton.this.name) {
            var5 = Math.max(var5, SwitchButton.this.darkness.getMinimumWidth());
        }

        float var6 = SwitchButton.this.Romeo != null ? (float) SwitchButton.this.Romeo.getWidth() : 0.0F;
        float var7 = SwitchButton.this.and != null ? (float) SwitchButton.this.and.getWidth() : 0.0F;
        if (var6 == 0.0F && var7 == 0.0F) {
            SwitchButton.this.Juliet = 0.0F;
        } else {
            SwitchButton.this.Juliet = Math.max(var6, var7) + SwitchButton.this.c * 2.0F;
            float var8 = (float) var5 - SwitchButton.this.thiss.x;
            if (var8 < SwitchButton.this.Juliet) {
                var5 = (int) ((float) var5 + (SwitchButton.this.Juliet - var8));
            }
        }

        var5 = Math.max(var5, SwitchButton.this.This((double) ((float) var5 + SwitchButton.this.The.left + SwitchButton.this.The.right)));
        var5 = Math.max(var5, var5 + SwitchButton.this.getPaddingLeft() + SwitchButton.this.getPaddingRight());
        var5 = Math.max(var5, SwitchButton.this.getSuggestedMinimumWidth());
        int var4;
        if (var3 == 1073741824) {
            var4 = Math.max(var5, var2);
        } else {
            var4 = var5;
            if (var3 == -2147483648) {
                var4 = Math.min(var5, var2);
            }
        }

        return var4;
    }

    private int thing(int var1) {
        int var2 = MeasureSpec.getMode(var1);
        int var3 = MeasureSpec.getSize(var1);
        int var5 = SwitchButton.this.This((double) Math.max(SwitchButton.this.thiss.y, SwitchButton.this.thiss.y + SwitchButton.this.The.top + SwitchButton.this.The.right));
        float var6 = SwitchButton.this.Romeo != null ? (float) SwitchButton.this.Romeo.getHeight() : 0.0F;
        float var7 = SwitchButton.this.and != null ? (float) SwitchButton.this.and.getHeight() : 0.0F;
        if (var6 == 0.0F && var7 == 0.0F) {
            SwitchButton.this.b = 0.0F;
        } else {
            SwitchButton.this.b = Math.max(var6, var7);
            var5 = SwitchButton.this.This((double) Math.max((float) var5, SwitchButton.this.b));
        }

        var5 = Math.max(var5, SwitchButton.this.getSuggestedMinimumHeight());
        var5 = Math.max(var5, var5 + SwitchButton.this.getPaddingTop() + SwitchButton.this.getPaddingBottom());
        int var4;
        if (var2 == 1073741824) {
            var4 = Math.max(var5, var3);
        } else {
            var4 = var5;
            if (var2 == -2147483648) {
                var4 = Math.min(var5, var3);
            }
        }

        return var4;
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        if (var1 != var3 || var2 != var4) {
            SwitchButton.this.This();
        }

    }

    private int This(double var1) {
        return (int) Math.ceil(var1);
    }

    private void This() {
        float var1 = (float) SwitchButton.this.getPaddingTop() + Math.max(0.0F, SwitchButton.this.The.top);
        float var2 = (float) SwitchButton.this.getPaddingLeft() + Math.max(0.0F, SwitchButton.this.The.left);
        float var3;
        if (SwitchButton.this.Romeo != null && SwitchButton.this.and != null && SwitchButton.this.The.top + SwitchButton.this.The.bottom > 0.0F) {
            var3 = ((float) (SwitchButton.this.getMeasuredHeight() - SwitchButton.this.getPaddingBottom() - SwitchButton.this.getPaddingTop()) - SwitchButton.this.thiss.y - SwitchButton.this.The.top - SwitchButton.this.The.bottom) / 2.0F;
            var1 += var3;
        }

        if (SwitchButton.this.a) {
            SwitchButton.this.thiss.x = Math.max(SwitchButton.this.thiss.x, (float) SwitchButton.this.of.getMinimumWidth());
            SwitchButton.this.thiss.y = Math.max(SwitchButton.this.thiss.y, (float) SwitchButton.this.of.getMinimumHeight());
        }

        SwitchButton.this.t.set(var2, var1, var2 + SwitchButton.this.thiss.x, var1 + SwitchButton.this.thiss.y);
        var3 = SwitchButton.this.t.left - SwitchButton.this.The.left;
        float var4 = Math.min(0.0F, (Math.max(SwitchButton.this.thiss.x * SwitchButton.this.Tempest, SwitchButton.this.thiss.x + SwitchButton.this.Juliet) - SwitchButton.this.t.width() - SwitchButton.this.Juliet) / 2.0F);
        float var5 = Math.min(0.0F, (SwitchButton.this.t.height() + SwitchButton.this.The.top + SwitchButton.this.The.bottom - SwitchButton.this.b) / 2.0F);
        SwitchButton.this.Hamlet.set(var3 + var4, SwitchButton.this.t.top - SwitchButton.this.The.top + var5, var3 + SwitchButton.this.The.left + Math.max(SwitchButton.this.thiss.x * SwitchButton.this.Tempest, SwitchButton.this.thiss.x + SwitchButton.this.Juliet) + SwitchButton.this.The.right - var4, SwitchButton.this.t.bottom + SwitchButton.this.The.bottom - var5);
        SwitchButton.this.II.set(SwitchButton.this.t.left, 0.0F, SwitchButton.this.Hamlet.right - SwitchButton.this.The.right - SwitchButton.this.t.width(), 0.0F);
        float var6 = Math.min(SwitchButton.this.Hamlet.width(), SwitchButton.this.Hamlet.height()) / 2.0F;
        SwitchButton.this.From = Math.min(var6, SwitchButton.this.From);
        if (SwitchButton.this.darkness != null) {
            SwitchButton.this.darkness.setBounds((int) SwitchButton.this.Hamlet.left, (int) SwitchButton.this.Hamlet.top, SwitchButton.this.This((double) SwitchButton.this.Hamlet.right), SwitchButton.this.This((double) SwitchButton.this.Hamlet.bottom));
        }

        float var7;
        float var8;
        if (SwitchButton.this.Romeo != null) {
            var7 = SwitchButton.this.Hamlet.left + (SwitchButton.this.Hamlet.width() - SwitchButton.this.t.width() - SwitchButton.this.The.right - (float) SwitchButton.this.Romeo.getWidth()) / 2.0F + (SwitchButton.this.The.left < 0.0F ? SwitchButton.this.The.left * -0.5F : 0.0F);
            if (!SwitchButton.this.name && SwitchButton.this.d) {
                var7 += SwitchButton.this.From / 4.0F;
            }

            var8 = SwitchButton.this.Hamlet.top + (SwitchButton.this.Hamlet.height() - (float) SwitchButton.this.Romeo.getHeight()) / 2.0F;
            SwitchButton.this.ii.set(var7, var8, var7 + (float) SwitchButton.this.Romeo.getWidth(), var8 + (float) SwitchButton.this.Romeo.getHeight());
        }

        if (SwitchButton.this.and != null) {
            var7 = SwitchButton.this.Hamlet.right - (SwitchButton.this.Hamlet.width() - SwitchButton.this.t.width() - SwitchButton.this.The.left - (float) SwitchButton.this.and.getWidth()) / 2.0F - (float) SwitchButton.this.and.getWidth() + (SwitchButton.this.The.right < 0.0F ? SwitchButton.this.The.right * 0.5F : 0.0F);
            if (!SwitchButton.this.name && SwitchButton.this.d) {
                var7 -= SwitchButton.this.From / 4.0F;
            }

            var8 = SwitchButton.this.Hamlet.top + (SwitchButton.this.Hamlet.height() - (float) SwitchButton.this.and.getHeight()) / 2.0F;
            SwitchButton.this.What.set(var7, var8, var7 + (float) SwitchButton.this.and.getWidth(), var8 + (float) SwitchButton.this.and.getHeight());
        }

    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        int var2;
        if (SwitchButton.this.name) {
            if (SwitchButton.this.i && SwitchButton.this.method != null && SwitchButton.this.in != null) {
                var2 = (int) (255.0F * (SwitchButton.this.isChecked() ? SwitchButton.this.getProcess() : 1.0F - SwitchButton.this.getProcess()));
                SwitchButton.this.method.setAlpha(var2);
                SwitchButton.this.method.draw(var1);
                var2 = 255 - var2;
                SwitchButton.this.in.setAlpha(var2);
                SwitchButton.this.in.draw(var1);
            } else {
                SwitchButton.this.darkness.setAlpha(255);
                SwitchButton.this.darkness.draw(var1);
            }
        } else if (SwitchButton.this.i) {
            var2 = (int) (255.0F * (SwitchButton.this.isChecked() ? SwitchButton.this.getProcess() : 1.0F - SwitchButton.this.getProcess()));
            int var3 = Color.alpha(SwitchButton.this.madness);
            var3 = var3 * var2 / 255;
            SwitchButton.this.s.setARGB(var3, Color.red(SwitchButton.this.madness), Color.green(SwitchButton.this.madness), Color.blue(SwitchButton.this.madness));
            var1.drawRoundRect(SwitchButton.this.Hamlet, SwitchButton.this.From, SwitchButton.this.From, SwitchButton.this.s);
            var2 = 255 - var2;
            var3 = Color.alpha(SwitchButton.this.yet);
            var3 = var3 * var2 / 255;
            SwitchButton.this.s.setARGB(var3, Color.red(SwitchButton.this.yet), Color.green(SwitchButton.this.yet), Color.blue(SwitchButton.this.yet));
            var1.drawRoundRect(SwitchButton.this.Hamlet, SwitchButton.this.From, SwitchButton.this.From, SwitchButton.this.s);
            SwitchButton.this.s.setAlpha(255);
        } else {
            SwitchButton.this.s.setColor(SwitchButton.this.madness);
            var1.drawRoundRect(SwitchButton.this.Hamlet, SwitchButton.this.From, SwitchButton.this.From, SwitchButton.this.s);
        }

        Layout var7 = (double) SwitchButton.this.getProcess() > 0.5D ? SwitchButton.this.Romeo : SwitchButton.this.and;
        RectF var8 = (double) SwitchButton.this.getProcess() > 0.5D ? SwitchButton.this.ii : SwitchButton.this.What;
        if (var7 != null && var8 != null) {
            int var4 = (int) (255.0F * ((double) SwitchButton.this.getProcess() >= 0.75D ? SwitchButton.this.getProcess() * 4.0F - 3.0F : ((double) SwitchButton.this.getProcess() < 0.25D ? 1.0F - SwitchButton.this.getProcess() * 4.0F : 0.0F)));
            int var5 = (double) SwitchButton.this.getProcess() > 0.5D ? SwitchButton.this.there : SwitchButton.this.is;
            int var6 = Color.alpha(var5);
            var6 = var6 * var4 / 255;
            var7.getPaint().setARGB(var6, Color.red(var5), Color.green(var5), Color.blue(var5));
            var1.save();
            var1.translate(var8.left, var8.top);
            var7.draw(var1);
            var1.restore();
        }

        SwitchButton.this.call.set(SwitchButton.this.t);
        SwitchButton.this.call.offset(SwitchButton.this.we * SwitchButton.this.II.width(), 0.0F);
        if (SwitchButton.this.a) {
            SwitchButton.this.of.setBounds((int) SwitchButton.this.call.left, (int) SwitchButton.this.call.top, SwitchButton.this.This((double) SwitchButton.this.call.right), SwitchButton.this.This((double) SwitchButton.this.call.bottom));
            SwitchButton.this.of.draw(var1);
        } else {
            SwitchButton.this.s.setColor(SwitchButton.this.be);
            var1.drawRoundRect(SwitchButton.this.call, SwitchButton.this.mine, SwitchButton.this.mine, SwitchButton.this.s);
        }

        if (SwitchButton.this.That) {
            SwitchButton.this.would.setColor(Color.parseColor("#AA0000"));
            var1.drawRect(SwitchButton.this.Hamlet, SwitchButton.this.would);
            SwitchButton.this.would.setColor(Color.parseColor("#0000FF"));
            var1.drawRect(SwitchButton.this.call, SwitchButton.this.would);
            SwitchButton.this.would.setColor(Color.parseColor("#00CC00"));
            var1.drawRect((double) SwitchButton.this.getProcess() > 0.5D ? SwitchButton.this.ii : SwitchButton.this.What, SwitchButton.this.would);
        }

    }

    protected void drawableStateChanged() {
        super.drawableStateChanged();
        if (!SwitchButton.this.a && SwitchButton.this.acknowledge != null) {
            SwitchButton.this.be = SwitchButton.this.acknowledge.getColorForState(SwitchButton.this.getDrawableState(), SwitchButton.this.be);
        } else {
            SwitchButton.this.This(SwitchButton.this.of);
        }

        int[] var1 = SwitchButton.this.isChecked() ? thing : This;
        ColorStateList var2 = SwitchButton.this.getTextColors();
        if (var2 != null) {
            int var3 = var2.getDefaultColor();
            SwitchButton.this.there = var2.getColorForState(This, var3);
            SwitchButton.this.is = var2.getColorForState(thing, var3);
        }

        if (!SwitchButton.this.name && SwitchButton.this.I != null) {
            SwitchButton.this.madness = SwitchButton.this.I.getColorForState(SwitchButton.this.getDrawableState(), SwitchButton.this.madness);
            SwitchButton.this.yet = SwitchButton.this.I.getColorForState(var1, SwitchButton.this.madness);
        } else {
            if (SwitchButton.this.darkness instanceof StateListDrawable && SwitchButton.this.i) {
                SwitchButton.this.darkness.setState(var1);
                SwitchButton.this.in = SwitchButton.this.darkness.getCurrent().mutate();
            } else {
                SwitchButton.this.in = null;
            }

            SwitchButton.this.This(SwitchButton.this.darkness);
            if (SwitchButton.this.darkness != null) {
                SwitchButton.this.method = SwitchButton.this.darkness.getCurrent().mutate();
            }
        }

    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (SwitchButton.this.isEnabled() && SwitchButton.this.isClickable() && SwitchButton.this.isFocusable()) {
            int var2 = var1.getAction();
            float var3 = var1.getX() - SwitchButton.this.rose;
            float var4 = var1.getY() - SwitchButton.this.By;
            switch (var2) {
                case 0:
                    SwitchButton.this.of();
                    SwitchButton.this.rose = var1.getX();
                    SwitchButton.this.By = var1.getY();
                    SwitchButton.this.any = SwitchButton.this.rose;
                    SwitchButton.this.setPressed(true);
                    break;
                case 1:
                case 3:
                    SwitchButton.this.setPressed(false);
                    boolean var5 = SwitchButton.this.thing();
                    float var7 = (float) (var1.getEventTime() - var1.getDownTime());
                    if (var3 < (float) SwitchButton.this.other && var4 < (float) SwitchButton.this.other && var7 < (float) SwitchButton.this.word) {
                        SwitchButton.this.performClick();
                    } else if (var5 != SwitchButton.this.isChecked()) {
                        SwitchButton.this.playSoundEffect(0);
                        SwitchButton.this.setChecked(var5);
                    } else {
                        SwitchButton.this.This(var5);
                    }
                    break;
                case 2:
                    float var6 = var1.getX();
                    SwitchButton.this.setProcess(SwitchButton.this.getProcess() + (var6 - SwitchButton.this.any) / SwitchButton.this.II.width());
                    SwitchButton.this.any = var6;
            }

            return true;
        } else {
            return false;
        }
    }

    private boolean thing() {
        return SwitchButton.this.getProcess() > 0.5F;
    }

    public final float getProcess() {
        return SwitchButton.this.we;
    }

    public final void setProcess(float var1) {
        float var2 = var1;
        if (var1 > 1.0F) {
            var2 = 1.0F;
        } else if (var1 < 0.0F) {
            var2 = 0.0F;
        }

        SwitchButton.this.we = var2;
        SwitchButton.this.invalidate();
    }

    public boolean performClick() {
        return super.performClick();
    }

    protected void This(boolean var1) {
        if (SwitchButton.this.which != null) {
            if (SwitchButton.this.which.isRunning()) {
                SwitchButton.this.which.cancel();
            }

            SwitchButton.this.which.setDuration(SwitchButton.this.V);
            if (var1) {
                SwitchButton.this.which.setFloatValues(new float[]{SwitchButton.this.we, 1.0F});
            } else {
                SwitchButton.this.which.setFloatValues(new float[]{SwitchButton.this.we, 0.0F});
            }

            SwitchButton.this.which.start();
        }
    }

    private void of() {
        ViewParent var1 = SwitchButton.this.getParent();
        if (var1 != null) {
            var1.requestDisallowInterceptTouchEvent(true);
        }

    }

    public void setChecked(boolean var1) {
        if (SwitchButton.this.isChecked() != var1) {
            SwitchButton.this.This(var1);
        }

        super.setChecked(var1);
    }

    public void setCheckedNoEvent(boolean var1) {
        if (SwitchButton.this.e == null) {
            SwitchButton.this.setChecked(var1);
        } else {
            super.setOnCheckedChangeListener((OnCheckedChangeListener) null);
            SwitchButton.this.setChecked(var1);
            SwitchButton.this.setOnCheckedChangeListener(SwitchButton.this.e);
        }

    }

    public void setCheckedImmediatelyNoEvent(boolean var1) {
        if (SwitchButton.this.e == null) {
            SwitchButton.this.setCheckedImmediately(var1);
        } else {
            super.setOnCheckedChangeListener((OnCheckedChangeListener) null);
            SwitchButton.this.setCheckedImmediately(var1);
            SwitchButton.this.setOnCheckedChangeListener(SwitchButton.this.e);
        }

    }

    public void toggleNoEvent() {
        if (SwitchButton.this.e == null) {
            SwitchButton.this.toggle();
        } else {
            super.setOnCheckedChangeListener((OnCheckedChangeListener) null);
            SwitchButton.this.toggle();
            SwitchButton.this.setOnCheckedChangeListener(SwitchButton.this.e);
        }

    }

    public void toggleImmediatelyNoEvent() {
        if (SwitchButton.this.e == null) {
            SwitchButton.this.toggleImmediately();
        } else {
            super.setOnCheckedChangeListener((OnCheckedChangeListener) null);
            SwitchButton.this.toggleImmediately();
            SwitchButton.this.setOnCheckedChangeListener(SwitchButton.this.e);
        }

    }

    public void setOnCheckedChangeListener(OnCheckedChangeListener var1) {
        super.setOnCheckedChangeListener(var1);
        SwitchButton.this.e = var1;
    }

    public void setCheckedImmediately(boolean var1) {
        super.setChecked(var1);
        if (SwitchButton.this.which != null && SwitchButton.this.which.isRunning()) {
            SwitchButton.this.which.cancel();
        }

        SwitchButton.this.setProcess(var1 ? 1.0F : 0.0F);
        SwitchButton.this.invalidate();
    }

    public void toggleImmediately() {
        SwitchButton.this.setCheckedImmediately(!SwitchButton.this.isChecked());
    }

    private void This(Drawable var1) {
        if (var1 != null) {
            int[] var2 = SwitchButton.this.getDrawableState();
            var1.setState(var2);
            SwitchButton.this.invalidate();
        }

    }

    public boolean isDrawDebugRect() {
        return SwitchButton.this.That;
    }

    public void setDrawDebugRect(boolean var1) {
        SwitchButton.this.That = var1;
        SwitchButton.this.invalidate();
    }

    public long getAnimationDuration() {
        return SwitchButton.this.V;
    }

    public void setAnimationDuration(long var1) {
        SwitchButton.this.V = var1;
    }

    public Drawable getThumbDrawable() {
        return SwitchButton.this.of;
    }

    public void setThumbDrawable(Drawable var1) {
        SwitchButton.this.of = var1;
        SwitchButton.this.a = SwitchButton.this.of != null;
        SwitchButton.this.This();
        SwitchButton.this.refreshDrawableState();
        SwitchButton.this.requestLayout();
        SwitchButton.this.invalidate();
    }

    public void setThumbDrawableRes(int var1) {
        SwitchButton.this.setThumbDrawable(SwitchButton.this.getResources().getDrawable(var1));
    }

    public Drawable getBackDrawable() {
        return SwitchButton.this.darkness;
    }

    public void setBackDrawable(Drawable var1) {
        SwitchButton.this.darkness = var1;
        SwitchButton.this.name = SwitchButton.this.darkness != null;
        SwitchButton.this.This();
        SwitchButton.this.refreshDrawableState();
        SwitchButton.this.requestLayout();
        SwitchButton.this.invalidate();
    }

    public void setBackDrawableRes(int var1) {
        SwitchButton.this.setBackDrawable(SwitchButton.this.getResources().getDrawable(var1));
    }

    public ColorStateList getBackColor() {
        return SwitchButton.this.I;
    }

    public void setBackColor(ColorStateList var1) {
        SwitchButton.this.I = var1;
        if (SwitchButton.this.I != null) {
            SwitchButton.this.setBackDrawable((Drawable) null);
        }

        SwitchButton.this.invalidate();
    }

    public void setBackColorRes(int var1) {
        SwitchButton.this.setBackColor(SwitchButton.this.getResources().getColorStateList(var1));
    }

    public ColorStateList getThumbColor() {
        return SwitchButton.this.acknowledge;
    }

    public void setThumbColor(ColorStateList var1) {
        SwitchButton.this.acknowledge = var1;
        if (SwitchButton.this.acknowledge != null) {
            SwitchButton.this.setThumbDrawable((Drawable) null);
        }

    }

    public void setThumbColorRes(int var1) {
        SwitchButton.this.setThumbColor(SwitchButton.this.getResources().getColorStateList(var1));
    }

    public float getBackMeasureRatio() {
        return SwitchButton.this.Tempest;
    }

    public void setBackMeasureRatio(float var1) {
        SwitchButton.this.Tempest = var1;
        SwitchButton.this.requestLayout();
    }

    public RectF getThumbMargin() {
        return SwitchButton.this.The;
    }

    public void setThumbMargin(RectF var1) {
        if (var1 == null) {
            SwitchButton.this.setThumbMargin(0.0F, 0.0F, 0.0F, 0.0F);
        } else {
            SwitchButton.this.setThumbMargin(var1.left, var1.top, var1.right, var1.bottom);
        }

    }

    public void setThumbMargin(float var1, float var2, float var3, float var4) {
        SwitchButton.this.The.set(var1, var2, var3, var4);
        SwitchButton.this.requestLayout();
    }

    public void setThumbSize(float var1, float var2) {
        SwitchButton.this.thiss.set(var1, var2);
        SwitchButton.this.This();
        SwitchButton.this.requestLayout();
    }

    public float getThumbWidth() {
        return SwitchButton.this.thiss.x;
    }

    public float getThumbHeight() {
        return SwitchButton.this.thiss.y;
    }

    public void setThumbSize(PointF var1) {
        if (var1 == null) {
            float var2 = SwitchButton.this.getResources().getDisplayMetrics().density * 20.0F;
            SwitchButton.this.setThumbSize(var2, var2);
        } else {
            SwitchButton.this.setThumbSize(var1.x, var1.y);
        }

    }

    public PointF getThumbSizeF() {
        return SwitchButton.this.thiss;
    }

    public float getThumbRadius() {
        return SwitchButton.this.mine;
    }

    public void setThumbRadius(float var1) {
        SwitchButton.this.mine = var1;
        if (!SwitchButton.this.a) {
            SwitchButton.this.invalidate();
        }

    }

    public PointF getBackSizeF() {
        return new PointF(SwitchButton.this.Hamlet.width(), SwitchButton.this.Hamlet.height());
    }

    public float getBackRadius() {
        return SwitchButton.this.From;
    }

    public void setBackRadius(float var1) {
        SwitchButton.this.From = var1;
        if (!SwitchButton.this.name) {
            SwitchButton.this.invalidate();
        }

    }

    public boolean isFadeBack() {
        return SwitchButton.this.i;
    }

    public void setFadeBack(boolean var1) {
        SwitchButton.this.i = var1;
    }

    public int getTintColor() {
        return SwitchButton.this.Though;
    }

    public void setTintColor(int var1) {
        SwitchButton.this.Though = var1;
        SwitchButton.this.acknowledge = iff.This(SwitchButton.this.Though);
        SwitchButton.this.I = iff.thing(SwitchButton.this.Though);
        SwitchButton.this.name = false;
        SwitchButton.this.a = false;
        SwitchButton.this.refreshDrawableState();
        SwitchButton.this.invalidate();
    }

    public void setText(CharSequence var1, CharSequence var2) {
        SwitchButton.this.smell = var1;
        SwitchButton.this.as = var2;
        SwitchButton.this.Romeo = null;
        SwitchButton.this.and = null;
        SwitchButton.this.requestLayout();
        SwitchButton.this.invalidate();
    }

    public Parcelable onSaveInstanceState() {
        Parcelable var1 = super.onSaveInstanceState();
        SwitchButton.SavedState var2 = new SwitchButton.SavedState(var1);
        var2.This = SwitchButton.this.smell;
        var2.thing = SwitchButton.this.as;
        return var2;
    }

    public void onRestoreInstanceState(Parcelable var1) {
        SwitchButton.SavedState var2 = (SwitchButton.SavedState) var1;
        SwitchButton.this.setText(var2.This, var2.thing);
        super.onRestoreInstanceState(var2.getSuperState());
    }

    static class SavedState extends BaseSavedState {
        CharSequence This;
        CharSequence thing;
        public static final Creator<SwitchButton.SavedState> CREATOR = new Creator<SwitchButton.SavedState>() {
            public SwitchButton.SavedState createFromParcel(Parcel var1) {
                return new SwitchButton.SavedState(var1);
            }

            public SwitchButton.SavedState[] newArray(int var1) {
                return new SwitchButton.SavedState[var1];
            }
        };

        SavedState(Parcelable var1) {
            super(var1);
        }

        private SavedState(Parcel var1) {
            super(var1);
            this.This = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
            this.thing = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
        }

        public void writeToParcel(Parcel var1, int var2) {
            super.writeToParcel(var1, var2);
            TextUtils.writeToParcel(this.This, var1, var2);
            TextUtils.writeToParcel(this.thing, var1, var2);
        }
    }
}
