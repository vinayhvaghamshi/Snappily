package com.rd.veuisdk.crop;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;

public class CropView extends View {
    private RectF This = new RectF();
    private RectF thing = new RectF();
    private RectF of = new RectF();
    private RectF darkness = new RectF();
    private Paint I = new Paint();
    private Paint acknowledge = new Paint();
    private TextPaint mine = new TextPaint();
    private intt From = null;
    private Drawable[] The;
    private int Tempest;
    private int V = 0;
    private boolean i = false;
    private Matrix Though = null;
    private Matrix thiss = null;
    private boolean be = false;
    private float madness = 0.0F;
    private float yet = 0.0F;
    private float there = 0.0F;
    private float is = 0.0F;
    private boolean method = false;
    private int in = 32;
    private int t = -822083584;
    private int Hamlet = 1593835520;
    private int II = 2147483647;
    private int ii = 90;
    private int What = 40;
    private float s = 20.0F;
    private float a = 10.0F;
    private float name = 20.0F;
    private String That = "";
    private boolean which = true;
    private CropView.iff we;
    private int call;
    private int rose;
    private int By;
    private String any;
    private boolean other;
    private Bitmap word;
    private boolean would;
    private CropView.doo smell;

    public CropView(Context var1) {
        super(var1);
        CropView.this.we = CropView.iff.This;
        CropView.this.call = 0;
        CropView.this.rose = 0;
        CropView.this.By = 5;
        CropView.this.any = "CropView";
        CropView.this.other = false;
        CropView.this.would = true;
        CropView.this.This(var1);
    }

    public CropView(Context var1, AttributeSet var2) {
        super(var1, var2);
        CropView.this.we = CropView.iff.This;
        CropView.this.call = 0;
        CropView.this.rose = 0;
        CropView.this.By = 5;
        CropView.this.any = "CropView";
        CropView.this.other = false;
        CropView.this.would = true;
        CropView.this.This(var1);
    }

    public CropView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        CropView.this.we = CropView.iff.This;
        CropView.this.call = 0;
        CropView.this.rose = 0;
        CropView.this.By = 5;
        CropView.this.any = "CropView";
        CropView.this.other = false;
        CropView.this.would = true;
        CropView.this.This(var1);
    }

    private void This(Context var1) {
        if (!CropView.this.isInEditMode()) {
            Resources var2 = var1.getResources();
            CropView.this.The = new Drawable[]{var2.getDrawable(drawable.video_crop_top_left), var2.getDrawable(drawable.video_crop_top_right), var2.getDrawable(drawable.video_crop_bottom_left), var2.getDrawable(drawable.video_crop_bottom_right), var2.getDrawable(drawable.video_crop_move_left_right), var2.getDrawable(drawable.video_crop_move_top_bottom)};
            CropView.this.Tempest = (int) var2.getDimension(dimen.crop_indicator_size);
            CropView.this.in = (int) var2.getDimension(dimen.preview_margin);
            CropView.this.ii = (int) var2.getDimension(dimen.crop_min_side);
            CropView.this.What = (int) var2.getDimension(dimen.crop_touch_tolerance);
            CropView.this.t = var2.getColor(color.crop_shadow_color);
            CropView.this.Hamlet = var2.getColor(color.crop_shadow_wp_color);
            CropView.this.II = var2.getColor(color.crop_wp_markers);
            CropView.this.s = var2.getDimension(dimen.wp_selector_dash_length);
            CropView.this.a = var2.getDimension(dimen.wp_selector_off_length);
            CropView.this.name = var2.getDimension(dimen.crop_aspect_text_size);
        }
    }

    public void This(RectF var1, RectF var2, int var3) {
        CropView.this.This.set(var2);
        if (CropView.this.From != null) {
            RectF var4 = CropView.this.From.This();
            RectF var5 = CropView.this.From.thing();
            if (var4 != var1 || var5 != var2 || CropView.this.V != var3) {
                CropView.this.V = var3;
                CropView.this.From.This(var1, var2);
                CropView.this.mine();
            }
        } else {
            CropView.this.V = var3;
            CropView.this.From = new intt(var2, var1, 0);
            CropView.this.mine();
        }

    }

    public RectF This() {
        return CropView.this.From == null ? null : CropView.this.From.This();
    }

    public void This(boolean var1) {
        CropView.this.other = var1;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        float var2 = var1.getX();
        float var3 = var1.getY();
        if (CropView.this.Though != null && CropView.this.thiss != null) {
            float[] var4 = new float[]{var2, var3};
            CropView.this.thiss.mapPoints(var4);
            var2 = var4[0];
            var3 = var4[1];
            switch (var1.getActionMasked()) {
                case 0:
                    CropView.this.call = (int) var1.getX();
                    CropView.this.rose = (int) var1.getY();
                    if (null != CropView.this.smell && !CropView.this.which) {
                        return false;
                    }

                    if (CropView.this.we == CropView.iff.This) {
                        if (!CropView.this.From.thing(var2, var3)) {
                            CropView.this.i = CropView.this.From.I(16);
                        }

                        if (CropView.this.other) {
                            CropView.this.i = CropView.this.From.I(16);
                        }

                        CropView.this.madness = var2;
                        CropView.this.yet = var3;
                        CropView.this.we = CropView.iff.thing;
                    }
                    break;
                case 1:
                    if (null != CropView.this.smell) {
                        if (Math.abs(var1.getY() - (float) CropView.this.rose) <= 5.0F && Math.abs(var1.getX() - (float) CropView.this.call) <= 5.0F) {
                            if (Math.abs(var1.getY() - (float) CropView.this.rose) < 5.0F && Math.abs(var1.getX() - (float) CropView.this.call) < 5.0F) {
                                CropView.this.smell.This();
                            }
                        } else {
                            CropView.this.From.I(0);
                            CropView.this.i = false;
                            CropView.this.madness = var2;
                            CropView.this.yet = var3;
                        }
                    } else if (CropView.this.we == CropView.iff.thing) {
                        CropView.this.From.I(0);
                        CropView.this.i = false;
                        CropView.this.madness = var2;
                        CropView.this.yet = var3;
                    }

                    CropView.this.we = CropView.iff.This;
                    break;
                case 2:
                    if (CropView.this.we == CropView.iff.thing) {
                        CropView.this.smell.thing();
                        float var5 = var2 - CropView.this.madness;
                        float var6 = var3 - CropView.this.yet;
                        CropView.this.From.of(var5, var6);
                        CropView.this.madness = var2;
                        CropView.this.yet = var3;
                    }
            }

            CropView.this.invalidate();
            return true;
        } else {
            return true;
        }
    }

    private void acknowledge() {
        Log.w("CropView", "crop reset called");
        CropView.this.we = CropView.iff.This;
        CropView.this.From = null;
        CropView.this.other = false;
        CropView.this.V = 0;
        CropView.this.i = false;
        CropView.this.mine();
    }

    private void mine() {
        CropView.this.Though = null;
        CropView.this.thiss = null;
        CropView.this.invalidate();
    }

    protected void thing() {
        CropView.this.be = true;
    }

    public void of() {
        CropView.this.From.I();
        CropView.this.invalidate();
    }

    public void This(String var1) {
        CropView.this.That = var1;
        CropView.this.invalidate();
    }

    public void darkness() {
        CropView.this.This(1.0F, 1.0F);
    }

    public void This(float var1, float var2) {
        if (var1 > 0.0F && var2 > 0.0F) {
            if ((CropView.this.V < 0 ? -CropView.this.V : CropView.this.V) % 180 == 90) {
                float var3 = var1;
                var1 = var2;
                var2 = var3;
            }

            if (!CropView.this.From.This(var1, var2)) {
                Log.w("CropView", "failed to set aspect ratio");
            }

            CropView.this.invalidate();
        } else {
            throw new IllegalArgumentException("Bad arguments to applyAspect");
        }
    }

    private int This(int var1, int var2, int var3) {
        int var4 = (1 << var3) - 1;
        int var5 = var1 & var4;
        var2 %= var3;
        int var6 = var5 >> var3 - var2;
        int var7 = var5 << var2 & var4;
        int var8 = var1 & ~var4;
        var8 |= var7;
        var8 |= var6;
        return var8;
    }

    private int This(int var1, float var2) {
        int var3 = forr.This(var2);
        switch (var3) {
            case 90:
                return CropView.this.This(var1, 1, 4);
            case 180:
                return CropView.this.This(var1, 2, 4);
            case 270:
                return CropView.this.This(var1, 3, 4);
            default:
                return var1;
        }
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        if (var1) {
            CropView.this.thing();
        }

    }

    public void onDraw(Canvas var1) {
        if (CropView.this.be) {
            CropView.this.be = false;
            CropView.this.mine();
        }

        CropView.this.thing.set(0.0F, 0.0F, (float) var1.getWidth(), (float) var1.getHeight());
        CropView.this.thing.inset((float) CropView.this.in, (float) CropView.this.in);
        if (CropView.this.From == null) {
            CropView.this.acknowledge();
            CropView.this.From = new intt(CropView.this.This, CropView.this.This, 0);
        }

        if (CropView.this.Though == null || CropView.this.thiss == null) {
            CropView.this.Though = new Matrix();
            CropView.this.Though.reset();
            if (!com.rd.veuisdk.crop.iff.
                    This(CropView.this.Though, CropView.this.This, CropView.this.thing, CropView.this.V)) {
                Log.w("CropView", "failed to get screen matrix");
                CropView.this.Though = null;
                return;
            }

            CropView.this.thiss = new Matrix();
            CropView.this.thiss.reset();
            if (!CropView.this.Though.invert(CropView.this.thiss)) {
                Log.w("CropView", "could not invert display matrix");
                CropView.this.thiss = null;
                return;
            }

            CropView.this.From.thing(CropView.this.thiss.mapRadius((float) CropView.this.ii));
            CropView.this.From.This(CropView.this.thiss.mapRadius((float) CropView.this.What));
        }

        CropView.this.of.set(0.0F, 0.0F, (float) var1.getWidth(), (float) var1.getHeight());
        CropView.this.I.setAntiAlias(true);
        CropView.this.I.setFilterBitmap(true);
        CropView.this.From.This(CropView.this.darkness);
        if (CropView.this.Though.mapRect(CropView.this.darkness)) {
            CropView.this.acknowledge.setColor(CropView.this.t);
            CropView.this.acknowledge.setStyle(Style.FILL);
            com.rd.veuisdk.crop.iff.
                    This(var1, CropView.this.acknowledge, CropView.this.darkness, CropView.this.of);
            com.rd.veuisdk.crop.iff.thing(var1, CropView.this.darkness);
            CropView.this.mine.setAntiAlias(true);
            CropView.this.mine.setColor(-1);
            CropView.this.mine.setTextSize(CropView.this.name);
            CropView.this.mine.setShadowLayer(5.0F, 1.0F, 1.0F, -16777216);
            if (CropView.this.would) {
                CropView.this.mine.setAntiAlias(true);
                CropView.this.mine.setColor(-1);
                CropView.this.mine.setTextSize(CropView.this.name);
                CropView.this.mine.setShadowLayer(5.0F, 1.0F, 1.0F, -16777216);
            } else if (null != CropView.this.word && !CropView.this.word.isRecycled()) {
                var1.drawBitmap(CropView.this.word, CropView.this.darkness.left + (CropView.this.darkness.width() - (float) CropView.this.word.getWidth()) / 2.0F, CropView.this.darkness.top + (CropView.this.darkness.height() - (float) CropView.this.word.getHeight()) / 2.0F, (Paint) null);
            }

            if (!CropView.this.method) {
                com.rd.veuisdk.crop.iff.This(var1, CropView.this.darkness);
            } else {
                Paint var2 = new Paint();
                var2.setColor(CropView.this.II);
                var2.setStrokeWidth(3.0F);
                var2.setStyle(Style.STROKE);
                var2.setPathEffect(new DashPathEffect(new float[]{CropView.this.s, CropView.this.s + CropView.this.a}, 0.0F));
                CropView.this.acknowledge.setColor(CropView.this.Hamlet);
                com.rd.veuisdk.crop.iff.
                        This(var1, CropView.this.darkness, CropView.this.there, CropView.this.is, var2, CropView.this.acknowledge);
            }

            com.rd.veuisdk.crop.iff.
                    This(var1, CropView.this.The, CropView.this.Tempest, CropView.this.darkness, CropView.this.From.darkness(), CropView.this.This(CropView.this.From.of(), (float) CropView.this.V));
        }

    }

    public void This(Bitmap var1) {
        if (null != CropView.this.word) {
            CropView.this.word.recycle();
        }

        CropView.this.word = var1;
        CropView.this.invalidate();
    }

    public void thing(boolean var1) {
        CropView.this.which = var1;
    }

    public void I() {
        CropView.this.would = false;
    }

    public void This(CropView.doo var1) {
        CropView.this.smell = var1;
    }

    public interface doo {
        void This();

        void thing();
    }

    private static enum iff {
        This,
        thing;

        private iff() {
        }
    }
}
