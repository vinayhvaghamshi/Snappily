package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView.ScaleType;

import com.facebook.drawee.view.SimpleDraweeView;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.styleable;

public class CircleAnimationView extends SimpleDraweeView {
    private static final ScaleType This;
    private static final Config thing;
    private RectF of;
    private RectF darkness;
    private Matrix I;
    private Paint acknowledge;
    private Paint mine;
    private Paint From;
    private int The;
    private int Tempest;
    private Bitmap V;
    private BitmapShader i;
    private int Though;
    private int thiss;
    private float be;
    private float madness;
    private Drawable yet;
    private Drawable there;
    private boolean is;
    private boolean method;
    private boolean in;
    private boolean t;
    private boolean Hamlet;
    private int II;
    private int ii;
    private int What;

    public CircleAnimationView(Context var1) {
        super(var1);
        CircleAnimationView.this.of = new RectF();
        CircleAnimationView.this.darkness = new RectF();
        CircleAnimationView.this.I = new Matrix();
        CircleAnimationView.this.acknowledge = new Paint();
        CircleAnimationView.this.mine = new Paint();
        CircleAnimationView.this.The = -16777216;
        CircleAnimationView.this.Tempest = 0;
        CircleAnimationView.this.t = false;
        CircleAnimationView.this.Hamlet = false;
        CircleAnimationView.this.What = 0;
    }

    public CircleAnimationView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public CircleAnimationView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        CircleAnimationView.this.of = new RectF();
        CircleAnimationView.this.darkness = new RectF();
        CircleAnimationView.this.I = new Matrix();
        CircleAnimationView.this.acknowledge = new Paint();
        CircleAnimationView.this.mine = new Paint();
        CircleAnimationView.this.The = -16777216;
        CircleAnimationView.this.Tempest = 0;
        CircleAnimationView.this.t = false;
        CircleAnimationView.this.Hamlet = false;
        CircleAnimationView.this.What = 0;
        super.setScaleType(This);
        TypedArray var4 = var1.obtainStyledAttributes(var2, styleable.CircleAnimationView, var3, 0);
        CircleAnimationView.this.Tempest = 0;
        CircleAnimationView.this.The = -16777216;
        CircleAnimationView.this.there = var4.getDrawable(styleable.CircleAnimationView_loadingSrc);
        var4.recycle();
        CircleAnimationView.this.II = (int) CircleAnimationView.this.getResources().getDimension(dimen.dimen_40);
        CircleAnimationView.this.ii = (int) CircleAnimationView.this.getResources().getDimension(dimen.dimen_40);
        CircleAnimationView.this.is = true;
        CircleAnimationView.this.yet = CircleAnimationView.this.getResources().getDrawable(drawable.effect_time_selected);
        if (CircleAnimationView.this.method) {
            CircleAnimationView.this.thing();
            CircleAnimationView.this.method = false;
        }

    }

    public ScaleType getScaleType() {
        return This;
    }

    public void setScaleType(ScaleType var1) {
        if (var1 != This) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", var1));
        }
    }

    protected void onDraw(Canvas var1) {
        if (CircleAnimationView.this.getTopLevelDrawable() != null) {
            int var2 = CircleAnimationView.this.II - CircleAnimationView.this.yet.getIntrinsicWidth();
            int var3 = CircleAnimationView.this.ii - CircleAnimationView.this.yet.getIntrinsicHeight();
            CircleAnimationView.this.V = CircleAnimationView.this.This(CircleAnimationView.this.getTopLevelDrawable());
            if (CircleAnimationView.this.V != null) {
                CircleAnimationView.this.thing();
            }

            var1.drawCircle((float) (CircleAnimationView.this.getWidth() / 2), (float) (CircleAnimationView.this.getHeight() / 2), CircleAnimationView.this.be, CircleAnimationView.this.acknowledge);
            if (CircleAnimationView.this.Hamlet && CircleAnimationView.this.From != null) {
                var1.drawCircle((float) (CircleAnimationView.this.getWidth() / 2), (float) (CircleAnimationView.this.getHeight() / 2), CircleAnimationView.this.be, CircleAnimationView.this.From);
            }

            if (CircleAnimationView.this.t && CircleAnimationView.this.there != null) {
                int var4 = (CircleAnimationView.this.II - CircleAnimationView.this.there.getIntrinsicWidth()) / 2;
                int var5 = (CircleAnimationView.this.ii - CircleAnimationView.this.there.getIntrinsicHeight()) / 2;
                CircleAnimationView.this.there.setBounds(var4, var5, var4 + CircleAnimationView.this.there.getIntrinsicWidth(), var5 + CircleAnimationView.this.there.getIntrinsicHeight());
                CircleAnimationView.this.there.draw(var1);
                CircleAnimationView.this.there.setLevel(CircleAnimationView.this.What += 100);
            } else if (CircleAnimationView.this.This()) {
                CircleAnimationView.this.yet.setBounds(var2, var3, var2 + CircleAnimationView.this.yet.getIntrinsicWidth(), var3 + CircleAnimationView.this.yet.getIntrinsicHeight());
                CircleAnimationView.this.yet.draw(var1);
            }

        }
    }

    public void This(boolean var1) {
        CircleAnimationView.this.in = var1;
    }

    public boolean This() {
        return CircleAnimationView.this.in;
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        CircleAnimationView.this.thing();
    }

    public void setImageBitmap(Bitmap var1) {
        super.setImageBitmap(var1);
        CircleAnimationView.this.V = var1;
        CircleAnimationView.this.thing();
    }

    public void setImageDrawable(Drawable var1) {
        super.setImageDrawable(var1);
        CircleAnimationView.this.V = CircleAnimationView.this.This(var1);
        CircleAnimationView.this.thing();
    }

    public void setImageResource(int var1) {
        super.setImageResource(var1);
        CircleAnimationView.this.V = CircleAnimationView.this.This(CircleAnimationView.this.getDrawable());
        CircleAnimationView.this.thing();
    }

    @SuppressLint("WrongConstant")
    private Bitmap This(Drawable var1) {
        if (var1 == null) {
            return null;
        } else if (var1 instanceof BitmapDrawable) {
            return ((BitmapDrawable) var1).getBitmap();
        } else {
            try {
                Bitmap var2;
                if (var1 instanceof ColorDrawable) {
                    var2 = Bitmap.createBitmap(1, 1, thing);
                } else {
                    var2 = Bitmap.createBitmap(CircleAnimationView.this.II, CircleAnimationView.this.ii, var1.getOpacity() != -1 ? Config.ARGB_8888 : Config.RGB_565);
                }

                Canvas var3 = new Canvas(var2);
                var1.setBounds(0, 0, CircleAnimationView.this.II, CircleAnimationView.this.ii);
                var1.draw(var3);
                return var2;
            } catch (OutOfMemoryError var4) {
                return null;
            }
        }
    }

    private void thing() {
        if (!CircleAnimationView.this.is) {
            CircleAnimationView.this.method = true;
        } else if (CircleAnimationView.this.V != null) {
            CircleAnimationView.this.i = new BitmapShader(CircleAnimationView.this.V, TileMode.CLAMP, TileMode.CLAMP);
            CircleAnimationView.this.acknowledge.setAntiAlias(true);
            CircleAnimationView.this.acknowledge.setShader(CircleAnimationView.this.i);
            CircleAnimationView.this.mine.setStyle(Style.STROKE);
            CircleAnimationView.this.mine.setAntiAlias(true);
            CircleAnimationView.this.mine.setColor(CircleAnimationView.this.The);
            CircleAnimationView.this.mine.setStrokeWidth((float) CircleAnimationView.this.Tempest);
            CircleAnimationView.this.thiss = CircleAnimationView.this.V.getHeight();
            CircleAnimationView.this.Though = CircleAnimationView.this.V.getWidth();
            CircleAnimationView.this.darkness.set(0.0F, 0.0F, (float) CircleAnimationView.this.getWidth(), (float) CircleAnimationView.this.getHeight());
            CircleAnimationView.this.madness = Math.min((CircleAnimationView.this.darkness.height() - (float) CircleAnimationView.this.Tempest) / 2.0F, (CircleAnimationView.this.darkness.width() - (float) CircleAnimationView.this.Tempest) / 2.0F);
            CircleAnimationView.this.of.set((float) CircleAnimationView.this.Tempest, (float) CircleAnimationView.this.Tempest, CircleAnimationView.this.darkness.width() - (float) CircleAnimationView.this.Tempest, CircleAnimationView.this.darkness.height() - (float) CircleAnimationView.this.Tempest);
            CircleAnimationView.this.be = Math.min(CircleAnimationView.this.of.height() / 2.0F, CircleAnimationView.this.of.width() / 2.0F);
            CircleAnimationView.this.of();
            CircleAnimationView.this.invalidate();
        }
    }

    private void of() {
        float var2 = 0.0F;
        float var3 = 0.0F;
        CircleAnimationView.this.I.set((Matrix) null);
        float var1;
        if ((float) CircleAnimationView.this.Though * CircleAnimationView.this.of.height() > CircleAnimationView.this.of.width() * (float) CircleAnimationView.this.thiss) {
            var1 = CircleAnimationView.this.of.height() / (float) CircleAnimationView.this.thiss;
            var2 = (CircleAnimationView.this.of.width() - (float) CircleAnimationView.this.Though * var1) * 0.5F;
        } else {
            var1 = CircleAnimationView.this.of.width() / (float) CircleAnimationView.this.Though;
            var3 = (CircleAnimationView.this.of.height() - (float) CircleAnimationView.this.thiss * var1) * 0.5F;
        }

        CircleAnimationView.this.I.setScale(var1, var1);
        CircleAnimationView.this.I.postTranslate((float) ((int) (var2 + 0.5F) + CircleAnimationView.this.Tempest), (float) ((int) (var3 + 0.5F) + CircleAnimationView.this.Tempest));
        CircleAnimationView.this.i.setLocalMatrix(CircleAnimationView.this.I);
    }

    static {
        This = ScaleType.CENTER_CROP;
        thing = Config.ARGB_8888;
    }
}
