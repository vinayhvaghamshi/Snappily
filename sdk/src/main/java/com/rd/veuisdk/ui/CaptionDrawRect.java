package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Paint.Style;
import androidx.annotation.Nullable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.rd.veuisdk.R.drawable;

import java.util.List;

public class CaptionDrawRect extends View {
    private final String This = "CaptionDrawRect";
    private Bitmap thing = null;
    private Bitmap of = null;
    private Bitmap darkness = null;
    private CaptionDrawRect.doo I;
    private PointF acknowledge = new PointF(0.0F, 0.0F);
    private RectF mine = new RectF();
    private RectF From = new RectF();
    private RectF The = new RectF();
    private RectF Tempest = new RectF();
    private List<PointF> V;
    private boolean i = false;
    private boolean Though = false;
    private boolean thiss = false;
    private CaptionDrawRect.iff be;
    private CaptionDrawRect.forr madness;
    private int yet = 1;
    private Paint there = new Paint();
    private boolean is = false;
    private PointF method = new PointF();
    private boolean in = false;
    private boolean t = false;

    public CaptionDrawRect(Context var1, @Nullable AttributeSet var2) {
        super(var1, var2);
    }

    public void This(List<PointF> var1) {
        CaptionDrawRect.this.V = var1;
        CaptionDrawRect.this.invalidate();
    }

    public List<PointF> This() {
        return CaptionDrawRect.this.V;
    }

    public void This(CaptionDrawRect.doo var1) {
        CaptionDrawRect.this.I = var1;
    }

    public void This(CaptionDrawRect.iff var1) {
        CaptionDrawRect.this.be = var1;
    }

    public void This(CaptionDrawRect.forr var1) {
        CaptionDrawRect.this.madness = var1;
    }

    public void This(boolean var1) {
        if (CaptionDrawRect.this.is != var1) {
            CaptionDrawRect.this.is = var1;
            CaptionDrawRect.this.invalidate();
        }

    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        if (CaptionDrawRect.this.is && null != CaptionDrawRect.this.V) {
            CaptionDrawRect.this.there.setColor(-65536);
            CaptionDrawRect.this.there.setAntiAlias(true);
            CaptionDrawRect.this.there.setStrokeWidth(4.0F);
            CaptionDrawRect.this.there.setStyle(Style.STROKE);
            var1.drawLine(((PointF) CaptionDrawRect.this.V.get(0)).x, ((PointF) CaptionDrawRect.this.V.get(0)).y, ((PointF) CaptionDrawRect.this.V.get(1)).x, ((PointF) CaptionDrawRect.this.V.get(1)).y, CaptionDrawRect.this.there);
            var1.drawLine(((PointF) CaptionDrawRect.this.V.get(1)).x, ((PointF) CaptionDrawRect.this.V.get(1)).y, ((PointF) CaptionDrawRect.this.V.get(2)).x, ((PointF) CaptionDrawRect.this.V.get(2)).y, CaptionDrawRect.this.there);
            var1.drawLine(((PointF) CaptionDrawRect.this.V.get(2)).x, ((PointF) CaptionDrawRect.this.V.get(2)).y, ((PointF) CaptionDrawRect.this.V.get(3)).x, ((PointF) CaptionDrawRect.this.V.get(3)).y, CaptionDrawRect.this.there);
            var1.drawLine(((PointF) CaptionDrawRect.this.V.get(3)).x, ((PointF) CaptionDrawRect.this.V.get(3)).y, ((PointF) CaptionDrawRect.this.V.get(0)).x, ((PointF) CaptionDrawRect.this.V.get(0)).y, CaptionDrawRect.this.there);
            PointF var2;
            if (null != CaptionDrawRect.this.darkness) {
                var2 = (PointF)CaptionDrawRect.this.V.get(1);
                var1.drawBitmap(CaptionDrawRect.this.darkness, var2.x - (float)(CaptionDrawRect.this.darkness.getHeight() / 2), var2.y - (float)(CaptionDrawRect.this.darkness.getWidth() / 2), CaptionDrawRect.this.there);
                CaptionDrawRect.this.The.set(var2.x - (float)(CaptionDrawRect.this.darkness.getWidth() / 2), var2.y - (float)(CaptionDrawRect.this.darkness.getHeight() / 2), var2.x - (float)(CaptionDrawRect.this.darkness.getWidth() / 2) + (float)CaptionDrawRect.this.darkness.getWidth(), var2.y - (float)(CaptionDrawRect.this.darkness.getWidth() / 2) + (float)CaptionDrawRect.this.darkness.getHeight());
            }

            if (null != CaptionDrawRect.this.of) {
                var2 = (PointF)CaptionDrawRect.this.V.get(3);
                var1.drawBitmap(CaptionDrawRect.this.of, var2.x - (float)(CaptionDrawRect.this.of.getHeight() / 2), var2.y - (float)(CaptionDrawRect.this.of.getWidth() / 2), CaptionDrawRect.this.there);
                CaptionDrawRect.this.From.set(var2.x - (float)(CaptionDrawRect.this.of.getWidth() / 2), var2.y - (float)(CaptionDrawRect.this.of.getHeight() / 2), var2.x - (float)(CaptionDrawRect.this.of.getWidth() / 2) + (float)CaptionDrawRect.this.of.getWidth(), var2.y - (float)(CaptionDrawRect.this.of.getWidth() / 2) + (float)CaptionDrawRect.this.of.getHeight());
            }

            if (null != CaptionDrawRect.this.thing) {
                var2 = (PointF)CaptionDrawRect.this.V.get(2);
                var1.drawBitmap(CaptionDrawRect.this.thing, var2.x - (float)(CaptionDrawRect.this.thing.getHeight() / 2), var2.y - (float)(CaptionDrawRect.this.thing.getWidth() / 2), CaptionDrawRect.this.there);
                CaptionDrawRect.this.mine.set(var2.x - (float)(CaptionDrawRect.this.thing.getWidth() / 2), var2.y - (float)(CaptionDrawRect.this.thing.getHeight() / 2), var2.x - (float)(CaptionDrawRect.this.thing.getWidth() / 2) + (float)CaptionDrawRect.this.thing.getWidth(), var2.y - (float)(CaptionDrawRect.this.thing.getWidth() / 2) + (float)CaptionDrawRect.this.thing.getHeight());
            }
        }

    }

    @SuppressLint("ClickableViewAccessibility")
    public boolean onTouchEvent(MotionEvent var1) {
        float var2 = var1.getX();
        float var3 = var1.getY();
        if (CaptionDrawRect.this.V != null) {
            switch (var1.getAction()) {
                case 0:
                    if (CaptionDrawRect.this.is) {
                        CaptionDrawRect.this.in = CaptionDrawRect.this.From.contains(var2, var3);
                        CaptionDrawRect.this.t = CaptionDrawRect.this.The.contains(var2, var3);
                        if (!CaptionDrawRect.this.in && !CaptionDrawRect.this.t) {
                            CaptionDrawRect.this.i = CaptionDrawRect.this.mine.contains(var2, var3);
                            RectF var15 = new RectF();
                            Path var16 = new Path();
                            var16.moveTo(((PointF) CaptionDrawRect.this.V.get(0)).x, ((PointF) CaptionDrawRect.this.V.get(0)).y);
                            var16.lineTo(((PointF) CaptionDrawRect.this.V.get(1)).x, ((PointF) CaptionDrawRect.this.V.get(1)).y);
                            var16.lineTo(((PointF) CaptionDrawRect.this.V.get(2)).x, ((PointF) CaptionDrawRect.this.V.get(2)).y);
                            var16.lineTo(((PointF) CaptionDrawRect.this.V.get(3)).x, ((PointF) CaptionDrawRect.this.V.get(3)).y);
                            var16.close();
                            var16.computeBounds(var15, true);
                            Region var17 = new Region();
                            var17.setPath(var16, new Region((int) var15.left, (int) var15.top, (int) var15.right, (int) var15.bottom));
                            CaptionDrawRect.this.Though = var17.contains((int) var2, (int) var3);
                            CaptionDrawRect.this.acknowledge.set(var2, var3);
                        }
                    }
                    break;
                case 1:
                    if (CaptionDrawRect.this.is) {
                        CaptionDrawRect.this.i = false;
                        CaptionDrawRect.this.Though = false;
                        if (CaptionDrawRect.this.in) {
                            if (null != CaptionDrawRect.this.be) {
                                CaptionDrawRect.this.be.This();
                            }

                            CaptionDrawRect.this.in = false;
                        }

                        if (CaptionDrawRect.this.t) {
                            if (null != CaptionDrawRect.this.be) {
                                ++CaptionDrawRect.this.yet;
                                if (CaptionDrawRect.this.yet > 2) {
                                    CaptionDrawRect.this.yet = 0;
                                }

                                if (CaptionDrawRect.this.yet == 0) {
                                    CaptionDrawRect.this.darkness = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_left_n);
                                } else if (CaptionDrawRect.this.yet == 1) {
                                    CaptionDrawRect.this.darkness = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_mid_n);
                                } else {
                                    CaptionDrawRect.this.darkness = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_right_n);
                                }

                                CaptionDrawRect.this.invalidate();
                                CaptionDrawRect.this.be.This(CaptionDrawRect.this.yet);
                            }

                            CaptionDrawRect.this.t = false;
                        }
                    } else if (null != CaptionDrawRect.this.madness) {
                        CaptionDrawRect.this.madness.This(var2, var3);
                    }
                    break;
                case 2:
                    if (CaptionDrawRect.this.is && !CaptionDrawRect.this.in) {
                        CaptionDrawRect.this.method.set((((PointF) CaptionDrawRect.this.V.get(0)).x + ((PointF) CaptionDrawRect.this.V.get(2)).x) / 2.0F, (((PointF) CaptionDrawRect.this.V.get(0)).y + ((PointF) CaptionDrawRect.this.V.get(2)).y) / 2.0F);
                        if (CaptionDrawRect.this.Though) {
                            if (null != CaptionDrawRect.this.I) {
                                CaptionDrawRect.this.I.This(CaptionDrawRect.this.acknowledge, new PointF(var2, var3));
                            }
                        } else if (CaptionDrawRect.this.i) {
                            float var4 = 1.0F;
                            float var5 = 0.0F;
                            double var6 = Math.pow((double) (CaptionDrawRect.this.acknowledge.x - CaptionDrawRect.this.method.x), 2.0D) + Math.pow((double) (CaptionDrawRect.this.acknowledge.y - CaptionDrawRect.this.method.y), 2.0D);
                            double var8 = Math.sqrt(var6);
                            double var10 = Math.pow((double) (var2 - CaptionDrawRect.this.method.x), 2.0D) + Math.pow((double) (var3 - CaptionDrawRect.this.method.y), 2.0D);
                            double var12 = Math.sqrt(var10);
                            var4 = (float) ((var12 - var8) / var8);
                            float var14 = (float) (Math.atan2((double) (var3 - CaptionDrawRect.this.method.y), (double) (var2 - CaptionDrawRect.this.method.x)) - Math.atan2((double) (CaptionDrawRect.this.acknowledge.y - CaptionDrawRect.this.method.y), (double) (CaptionDrawRect.this.acknowledge.x - CaptionDrawRect.this.method.x)));
                            var5 = (float) ((double) (var14 * 180.0F) / 3.141592653589793D);
                            if (null != CaptionDrawRect.this.I) {
                                CaptionDrawRect.this.I.This(var4, -var5);
                            }
                        }

                        CaptionDrawRect.this.acknowledge.set(var2, var3);
                    }
            }

            return true;
        } else {
            return super.onTouchEvent(var1);
        }
    }

    @SuppressLint("WrongConstant")
    public void thing() {
        CaptionDrawRect.this.setVisibility(8);
        if (null != CaptionDrawRect.this.of) {
            CaptionDrawRect.this.of.recycle();
            CaptionDrawRect.this.of = null;
        }

        if (null != CaptionDrawRect.this.thing) {
            CaptionDrawRect.this.thing.recycle();
            CaptionDrawRect.this.thing = null;
        }

        if (null != CaptionDrawRect.this.darkness) {
            CaptionDrawRect.this.darkness.recycle();
            CaptionDrawRect.this.darkness = null;
        }

    }

    @SuppressLint("WrongConstant")
    public void of() {
        CaptionDrawRect.this.thing = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_controller_n);
        CaptionDrawRect.this.of = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_delete_n);
        CaptionDrawRect.this.darkness = BitmapFactory.decodeResource(CaptionDrawRect.this.getResources(), drawable.subtitle_effect_mid_n);
        CaptionDrawRect.this.setVisibility(0);
    }

    public interface doo {
        void This(PointF var1, PointF var2);

        void This(float var1, float var2);
    }

    public interface forr {
        void This(float var1, float var2);
    }

    public interface iff {
        void This();

        void This(int var1);
    }
}
