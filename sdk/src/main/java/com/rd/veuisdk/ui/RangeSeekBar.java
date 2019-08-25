package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.View.MeasureSpec;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.styleable;
import com.rd.veuisdk.utils.charr;

public class RangeSeekBar extends View {
    private String acknowledge = "RangeSeekBar";
    private boolean mine = false;
    private final Paint From = new Paint(1);
    private Bitmap The;
    private Bitmap Tempest;
    private float V;
    private float i;
    private float Though;
    private float thiss;
    private float be;
    private int madness = 10000;
    private int yet;
    private int there;
    private int is;
    private RangeSeekBar.iff method;
    public boolean This;
    private RangeSeekBar.doo in;
    private int t;
    protected int thing;
    protected int of;
    protected int darkness;
    protected int I;
    private float Hamlet;
    private float II;
    private boolean ii;
    private float What;
    private int s;
    private int a;
    private boolean name;
    private Bitmap That;
    private Bitmap which;
    private int we;
    private boolean call;
    private boolean rose;
    private RectF By;
    private String any;
    private String other;
    private int word;
    private RectF would;
    private Paint smell;
    private Paint as;
    private boolean sweet;

    public RangeSeekBar(Context var1, AttributeSet var2) {
        super(var1, var2);
        RangeSeekBar.this.there = RangeSeekBar.this.madness;
        RangeSeekBar.this.method = null;
        RangeSeekBar.this.t = 1000;
        RangeSeekBar.this.thing = 0;
        RangeSeekBar.this.of = 0;
        RangeSeekBar.this.darkness = 0;
        RangeSeekBar.this.I = 0;
        RangeSeekBar.this.Hamlet = 0.0F;
        RangeSeekBar.this.II = 10.0F;
        RangeSeekBar.this.s = 255;
        RangeSeekBar.this.call = true;
        RangeSeekBar.this.rose = true;
        RangeSeekBar.this.By = new RectF();
        RangeSeekBar.this.word = RangeSeekBar.this.getResources().getDimensionPixelSize(dimen.state_width) / 2;
        RangeSeekBar.this.would = new RectF();
        RangeSeekBar.this.smell = new Paint();
        RangeSeekBar.this.as = new Paint();
        TypedArray var3 = var1.obtainStyledAttributes(var2, styleable.RangeSeekBar);
        RangeSeekBar.this.ii = var3.getBoolean(styleable.RangeSeekBar_isSide, false);
    }

    public void This(int var1) {
        RangeSeekBar.this.madness = var1;
        RangeSeekBar.this.there = var1;
        RangeSeekBar.this.t = Math.min(Math.max(1000, var1 / 100), 4000);
        RangeSeekBar.this.invalidate();
    }

    public void This(RangeSeekBar.doo var1) {
        RangeSeekBar.this.in = var1;
    }

    protected void This() {
        RangeSeekBar.this.smell.setColor(RangeSeekBar.this.I);
        RangeSeekBar.this.invalidate();
    }

    void This(int var1, int var2, Context var3) {
        RangeSeekBar.this.thing = RangeSeekBar.this.getResources().getColor(color.progress_n);
        RangeSeekBar.this.of = RangeSeekBar.this.getResources().getColor(color.progress_between);
        RangeSeekBar.this.darkness = RangeSeekBar.this.getResources().getColor(color.progress_progress);
        RangeSeekBar.this.I = RangeSeekBar.this.getResources().getColor(color.main_color);
        RangeSeekBar.this.smell.setColor(RangeSeekBar.this.I);
        RangeSeekBar.this.smell.setAntiAlias(true);
        RangeSeekBar.this.smell.setTextSize(RangeSeekBar.this.getResources().getDimension(dimen.text_size_rangseekbar));
        RangeSeekBar.this.smell.setTextAlign(Align.CENTER);
        RangeSeekBar.this.as.setAntiAlias(true);
        RangeSeekBar.this.as.setTextAlign(Align.CENTER);
        RangeSeekBar.this.as.setColor(-1);
        RangeSeekBar.this.as.setTextSize(RangeSeekBar.this.getResources().getDimension(dimen.text_size_rangseekbar_bigger));
        RangeSeekBar.this.thing(var1, var2);
        RangeSeekBar.this.This = false;
        RangeSeekBar.this.That = BitmapFactory.decodeResource(RangeSeekBar.this.getResources(), drawable.edit_music_seekbar_thumb);
        RangeSeekBar.this.which = BitmapFactory.decodeResource(RangeSeekBar.this.getResources(), drawable.rangseekbar_hint);
        RangeSeekBar.this.The = RangeSeekBar.this.That;
        RangeSeekBar.this.Tempest = RangeSeekBar.this.That;
        RangeSeekBar.this.V = (float) RangeSeekBar.this.The.getWidth();
        RangeSeekBar.this.i = 0.5F * RangeSeekBar.this.V;
        RangeSeekBar.this.Though = 0.4F * (float) RangeSeekBar.this.The.getHeight();
        RangeSeekBar.this.thiss = 0.05F * (float) RangeSeekBar.this.The.getHeight();
        RangeSeekBar.this.be = RangeSeekBar.this.V / 2.0F;
        RangeSeekBar.this.setFocusable(true);
        RangeSeekBar.this.setFocusableInTouchMode(true);
        RangeSeekBar.this.we = RangeSeekBar.this.which.getWidth();
        RangeSeekBar.this.mine();
    }

    private void thing(int var1, int var2) {
        RangeSeekBar.this.yet = var1;
        RangeSeekBar.this.there = var2;
        RangeSeekBar.this.is = 0;
        RangeSeekBar.this.invalidate();
    }

    private void mine() {
        RangeSeekBar.this.a = ViewConfiguration.get(RangeSeekBar.this.getContext()).getScaledTouchSlop();
    }

    public int thing() {
        return RangeSeekBar.this.yet;
    }

    public int of() {
        return RangeSeekBar.this.there;
    }

    public void This(int var1, int var2) {
        RangeSeekBar.this.yet = var1;
        RangeSeekBar.this.there = var2;
        RangeSeekBar.this.invalidate();
    }

    public boolean onTouchEvent(MotionEvent var1) {
        int var3 = var1.getAction();
        int var2;
        switch (var3) {
            case 0:
                RangeSeekBar.this.s = var1.getPointerId(var1.getPointerCount() - 1);
                var2 = var1.findPointerIndex(RangeSeekBar.this.s);
                RangeSeekBar.this.What = var1.getX(var2);
                RangeSeekBar.this.method = RangeSeekBar.this.This(RangeSeekBar.this.What, var1.getY(var2));
                if (RangeSeekBar.this.method == null) {
                    RangeSeekBar.this.getParent().requestDisallowInterceptTouchEvent(false);
                    RangeSeekBar.this.invalidate();
                    return super.onTouchEvent(var1);
                }

                RangeSeekBar.this.getParent().requestDisallowInterceptTouchEvent(true);
                RangeSeekBar.this.call = false;
                RangeSeekBar.this.setPressed(true);
                RangeSeekBar.this.invalidate();
                RangeSeekBar.this.The();
                RangeSeekBar.this.thing(var1);
                RangeSeekBar.this.From();
                if (null != RangeSeekBar.this.in) {
                    RangeSeekBar.this.in.thing(RangeSeekBar.this.is);
                }

                RangeSeekBar.this.invalidate();
                break;
            case 1:
                RangeSeekBar.this.getParent().requestDisallowInterceptTouchEvent(false);
                RangeSeekBar.this.call = true;
                if (RangeSeekBar.this.method == null) {
                    return super.onTouchEvent(var1);
                }

                RangeSeekBar.this.is = RangeSeekBar.this.yet;
                if (RangeSeekBar.this.name) {
                    RangeSeekBar.this.thing(var1);
                    RangeSeekBar.this.Tempest();
                    RangeSeekBar.this.setPressed(false);
                } else {
                    RangeSeekBar.this.The();
                    RangeSeekBar.this.thing(var1);
                    RangeSeekBar.this.Tempest();
                }

                RangeSeekBar.this.method = null;
                if (RangeSeekBar.this.in != null) {
                    RangeSeekBar.this.in.This(RangeSeekBar.this.is);
                }

                RangeSeekBar.this.invalidate();
                break;
            case 2:
                RangeSeekBar.this.call = false;
                if (RangeSeekBar.this.method == null) {
                    RangeSeekBar.this.invalidate();
                    return super.onTouchEvent(var1);
                }

                RangeSeekBar.this.is = RangeSeekBar.this.yet;
                if (RangeSeekBar.this.name) {
                    RangeSeekBar.this.thing(var1);
                } else {
                    var2 = var1.findPointerIndex(RangeSeekBar.this.s);
                    float var5 = var1.getX(var2);
                    if (Math.abs(var5 - RangeSeekBar.this.What) > (float) RangeSeekBar.this.a) {
                        RangeSeekBar.this.setPressed(true);
                        RangeSeekBar.this.invalidate();
                        RangeSeekBar.this.The();
                        RangeSeekBar.this.thing(var1);
                        RangeSeekBar.this.From();
                    }
                }

                RangeSeekBar.this.any = charr.This((long) RangeSeekBar.this.thing());
                if (RangeSeekBar.this.in != null) {
                    RangeSeekBar.this.in.This(RangeSeekBar.this, RangeSeekBar.this.thing(), RangeSeekBar.this.of());
                }

                RangeSeekBar.this.invalidate();
                break;
            case 3:
                RangeSeekBar.this.getParent().requestDisallowInterceptTouchEvent(false);
                RangeSeekBar.this.call = true;
                if (RangeSeekBar.this.name) {
                    RangeSeekBar.this.Tempest();
                    RangeSeekBar.this.setPressed(false);
                }

                RangeSeekBar.this.invalidate();
                RangeSeekBar.this.postDelayed(new Runnable() {
                    public void run() {
                        RangeSeekBar.this.setFocusable(false);
                    }
                }, 300L);
                break;
            case 4:
            default:
                RangeSeekBar.this.call = true;
                break;
            case 5:
                RangeSeekBar.this.call = false;
                int var4 = var1.getPointerCount() - 1;
                RangeSeekBar.this.What = var1.getX(var4);
                RangeSeekBar.this.s = var1.getPointerId(var4);
                RangeSeekBar.this.invalidate();
                break;
            case 6:
                RangeSeekBar.this.call = true;
                RangeSeekBar.this.This(var1);
                RangeSeekBar.this.invalidate();
        }

        return true;
    }

    private final void This(MotionEvent var1) {
        int var2 = (var1.getAction() & '\uff00') >> 8;
        int var3 = var1.getPointerId(var2);
        if (var3 == RangeSeekBar.this.s) {
            int var4 = var2 == 0 ? 1 : 0;
            RangeSeekBar.this.What = var1.getX(var4);
            RangeSeekBar.this.s = var1.getPointerId(var4);
        }

    }

    public void thing(int var1) {
        RangeSeekBar.this.is = var1;
        RangeSeekBar.this.invalidate();
    }

    public void darkness() {
        RangeSeekBar.this.call = true;
    }

    public void I() {
        RangeSeekBar.this.is = RangeSeekBar.this.yet;
        RangeSeekBar.this.invalidate();
    }

    private void thing(MotionEvent var1) {
        int var2 = var1.findPointerIndex(RangeSeekBar.this.s);
        float var3 = var1.getX(var2);
        int var4;
        if (RangeSeekBar.iff.This.equals(RangeSeekBar.this.method)) {
            var4 = RangeSeekBar.this.This(var3);
            if (RangeSeekBar.this.there - var4 < RangeSeekBar.this.t) {
                var4 = RangeSeekBar.this.there - RangeSeekBar.this.t;
            }

            RangeSeekBar.this.rose = true;
            RangeSeekBar.this.yet = var4;
        } else if (RangeSeekBar.iff.thing.equals(RangeSeekBar.this.method) && RangeSeekBar.this.mine) {
            var4 = RangeSeekBar.this.This(var3);
            if (var4 - RangeSeekBar.this.yet < RangeSeekBar.this.t) {
                var4 = RangeSeekBar.this.yet + RangeSeekBar.this.t;
            }

            RangeSeekBar.this.rose = false;
            RangeSeekBar.this.there = var4;
        }

    }

    private void From() {
        if (RangeSeekBar.this.getParent() != null) {
            RangeSeekBar.this.getParent().requestDisallowInterceptTouchEvent(true);
        }

    }

    private void The() {
        RangeSeekBar.this.name = true;
    }

    private void Tempest() {
        RangeSeekBar.this.name = false;
    }

    @SuppressLint("WrongConstant")
    protected synchronized void onMeasure(int var1, int var2) {
        int var3 = 200;
        if (0 != MeasureSpec.getMode(var1)) {
            var3 = MeasureSpec.getSize(var1);
        }

        int var4 = 0;
        if (RangeSeekBar.this.The != null) {
            var4 = RangeSeekBar.this.The.getHeight();
        }

        if (0 != MeasureSpec.getMode(var2)) {
            Math.min(var4, MeasureSpec.getSize(var2));
        }

        RangeSeekBar.this.setMeasuredDimension(var3, (int) RangeSeekBar.this.getResources().getDimension(dimen.rangeseekbar_height));
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        int var6;
        if (RangeSeekBar.this.ii) {
            var6 = RangeSeekBar.this.getHeight() / 2;
        } else {
            var6 = RangeSeekBar.this.getHeight() - RangeSeekBar.this.word - 2;
        }

        RangeSeekBar.this.would.set(RangeSeekBar.this.be, (float) var6, (float) RangeSeekBar.this.getWidth() - RangeSeekBar.this.be, (float) (var6 + 4));
    }

    protected synchronized void onDraw(Canvas var1) {
        super.onDraw(var1);
        RangeSeekBar.this.From.setStyle(Style.FILL);
        RangeSeekBar.this.From.setAntiAlias(true);
        RangeSeekBar.this.By.set(RangeSeekBar.this.would);
        RangeSeekBar.this.From.setColor(RangeSeekBar.this.thing);
        var1.drawRect(RangeSeekBar.this.By, RangeSeekBar.this.From);
        if (RangeSeekBar.this.mine) {
            RangeSeekBar.this.By.left = (float) RangeSeekBar.this.of(RangeSeekBar.this.yet);
        } else {
            RangeSeekBar.this.By.left = (float) RangeSeekBar.this.of(0);
        }

        RangeSeekBar.this.By.right = (float) RangeSeekBar.this.of(RangeSeekBar.this.there);
        RangeSeekBar.this.From.setColor(RangeSeekBar.this.of);
        RangeSeekBar.this.Hamlet = RangeSeekBar.this.By.right - RangeSeekBar.this.By.left + (float) RangeSeekBar.this.we;
        var1.drawRect(RangeSeekBar.this.By, RangeSeekBar.this.From);
        if (RangeSeekBar.this.mine) {
            RangeSeekBar.this.By.left = (float) RangeSeekBar.this.of(RangeSeekBar.this.yet);
        } else {
            RangeSeekBar.this.By.left = (float) RangeSeekBar.this.of(0);
        }

        RangeSeekBar.this.By.right = (float) RangeSeekBar.this.of(RangeSeekBar.this.is);
        RangeSeekBar.this.From.setColor(RangeSeekBar.this.darkness);
        var1.drawRect(RangeSeekBar.this.By, RangeSeekBar.this.From);
        if (RangeSeekBar.this.mine) {
            RangeSeekBar.this.any = charr.This((long) RangeSeekBar.this.thing());
        } else {
            RangeSeekBar.this.any = charr.This((long) RangeSeekBar.this.is);
        }

        RangeSeekBar.this.other = charr.This((long) RangeSeekBar.this.there);
        float var2 = RangeSeekBar.this.Hamlet - RangeSeekBar.this.smell.measureText(RangeSeekBar.this.any) - RangeSeekBar.this.II;
        if (var2 >= 0.0F) {
            var2 = 0.0F;
        }

        int var3 = 0;
        if (RangeSeekBar.this.sweet) {
            var3 = (int) (var2 < 0.0F ? var2 : -var2);
        }

        if (RangeSeekBar.this.call) {
            RangeSeekBar.this.V();
            if (RangeSeekBar.this.mine) {
                RangeSeekBar.this.This(RangeSeekBar.this.The, (float) RangeSeekBar.this.of(RangeSeekBar.this.yet) + var2 / 2.0F + (float) var3, var1);
                RangeSeekBar.this.i();
                RangeSeekBar.this.This(RangeSeekBar.this.Tempest, (float) RangeSeekBar.this.of(RangeSeekBar.this.there), var1);
            } else {
                RangeSeekBar.this.This(RangeSeekBar.this.The, (float) RangeSeekBar.this.of(RangeSeekBar.this.is), var1);
            }
        } else if (RangeSeekBar.this.rose) {
            RangeSeekBar.this.V();
            var1.drawBitmap(RangeSeekBar.this.The, RangeSeekBar.this.By.right - RangeSeekBar.this.i + var2 / 2.0F + (float) var3, (RangeSeekBar.this.By.bottom + RangeSeekBar.this.By.top - (float) RangeSeekBar.this.The.getHeight()) / 2.0F, RangeSeekBar.this.From);
            if (RangeSeekBar.this.mine) {
                RangeSeekBar.this.i();
                RangeSeekBar.this.This(RangeSeekBar.this.Tempest, (float) RangeSeekBar.this.of(RangeSeekBar.this.there), var1);
            }
        } else if (RangeSeekBar.this.mine) {
            RangeSeekBar.this.V();
            RangeSeekBar.this.This(RangeSeekBar.this.The, (float) RangeSeekBar.this.of(RangeSeekBar.this.yet) + var2 / 2.0F + (float) var3, var1);
            RangeSeekBar.this.i();
            var1.drawBitmap(RangeSeekBar.this.Tempest, (float) RangeSeekBar.this.of(RangeSeekBar.this.there) - RangeSeekBar.this.i, (RangeSeekBar.this.By.bottom + RangeSeekBar.this.By.top - (float) RangeSeekBar.this.The.getHeight()) / 2.0F, RangeSeekBar.this.From);
        }

    }

    protected Parcelable onSaveInstanceState() {
        Bundle var1 = new Bundle();
        var1.putParcelable("SUPER", super.onSaveInstanceState());
        var1.putInt("MIN", RangeSeekBar.this.yet);
        var1.putInt("MAX", RangeSeekBar.this.there);
        return var1;
    }

    protected void onRestoreInstanceState(Parcelable var1) {
        Bundle var2 = (Bundle) var1;
        super.onRestoreInstanceState(var2.getParcelable("SUPER"));
        RangeSeekBar.this.yet = var2.getInt("MIN");
        RangeSeekBar.this.there = var2.getInt("MAX");
    }

    private void This(Bitmap var1, float var2, Canvas var3) {
        if (var1 != null) {
            var3.drawBitmap(var1, var2 - RangeSeekBar.this.i, (RangeSeekBar.this.By.bottom + RangeSeekBar.this.By.top - (float) var1.getHeight()) / 2.0F, RangeSeekBar.this.From);
            System.gc();
        }

    }

    private void V() {
        RangeSeekBar.this.The = RangeSeekBar.this.This(RangeSeekBar.this.any, true);
        System.gc();
    }

    private void i() {
        RangeSeekBar.this.Tempest = RangeSeekBar.this.This(RangeSeekBar.this.other, false);
        System.gc();
    }

    private Bitmap This(String var1, boolean var2) {
        Bitmap var3 = null;
        if (RangeSeekBar.this.That != null) {
            float var4 = RangeSeekBar.this.Hamlet - RangeSeekBar.this.smell.measureText(var1) - RangeSeekBar.this.II;
            if (RangeSeekBar.this.ii) {
                var3 = Bitmap.createBitmap(RangeSeekBar.this.That.getWidth(), RangeSeekBar.this.That.getHeight(), Config.ARGB_8888);
            } else if (var4 < 0.0F) {
                var3 = Bitmap.createBitmap(RangeSeekBar.this.That.getWidth() - (int) var4, RangeSeekBar.this.That.getHeight() + 45, Config.ARGB_8888);
            } else {
                var3 = Bitmap.createBitmap(RangeSeekBar.this.That.getWidth(), RangeSeekBar.this.That.getHeight() + 45, Config.ARGB_8888);
            }

            if (var3 != null) {
                Canvas var5 = new Canvas(var3);
                float var6 = (float) (RangeSeekBar.this.we / 2);
                if (var2) {
                    var6 = -var6;
                }

                if (RangeSeekBar.this.ii) {
                    var5.drawBitmap(RangeSeekBar.this.That, var6, 0.0F, RangeSeekBar.this.From);
                } else if (var4 < 0.0F) {
                    float var7 = (float) (var3.getWidth() / 2 - RangeSeekBar.this.of(RangeSeekBar.this.yet));
                    float var8 = (float) (var3.getWidth() / 2 - (RangeSeekBar.this.getWidth() - RangeSeekBar.this.of(RangeSeekBar.this.there)));
                    RangeSeekBar.this.sweet = false;
                    float var9;
                    if (var7 > var8) {
                        var9 = var7;
                        if (var7 < 0.0F) {
                            var9 = 0.0F;
                        }
                    } else if (var8 < 0.0F) {
                        var9 = 0.0F;
                    } else {
                        RangeSeekBar.this.sweet = true;
                        var9 = -var8;
                    }

                    if (var2) {
                        var4 = -var4;
                        int var10 = 0;
                        if (RangeSeekBar.this.sweet) {
                            var10 = (int) (var4 > 0.0F ? var4 : -var4);
                        }

                        var5.drawBitmap(RangeSeekBar.this.That, var6 + var4 / 2.0F + (float) var10, 25.0F, RangeSeekBar.this.From);
                        var5.drawText(var1, var6 + (float) (var3.getWidth() / 2) - var4 / 2.0F + var9 + (float) var10, 30.0F, RangeSeekBar.this.smell);
                    } else {
                        var5.drawBitmap(RangeSeekBar.this.That, var6, 25.0F, RangeSeekBar.this.From);
                        var5.drawText(var1, var6 + (float) (RangeSeekBar.this.That.getWidth() / 2) - var4 / 2.0F + var9, 30.0F, RangeSeekBar.this.smell);
                    }
                } else {
                    var5.drawText(var1, var6 + (float) (var3.getWidth() / 2), 30.0F, RangeSeekBar.this.smell);
                    var5.drawBitmap(RangeSeekBar.this.That, var6, 25.0F, RangeSeekBar.this.From);
                }

//                var5.save(31);
                var5.save();
                var5.restore();
            }
        }

        return var3;
    }

    private RangeSeekBar.iff This(float var1, float var2) {
        RangeSeekBar.iff var3 = null;
        boolean var4 = RangeSeekBar.this.This(var2, var1, RangeSeekBar.this.yet);
        if (RangeSeekBar.this.mine) {
            boolean var5 = RangeSeekBar.this.This(var2, var1, RangeSeekBar.this.there);
            if (var4 && var5) {
                var3 = var1 / (float) RangeSeekBar.this.getWidth() > 0.5F ? RangeSeekBar.iff.This : RangeSeekBar.iff.thing;
            } else if (var4) {
                var3 = RangeSeekBar.iff.This;
            } else if (var5) {
                var3 = RangeSeekBar.iff.thing;
            }
        } else {
            var3 = var4 ? RangeSeekBar.iff.This : null;
        }

        return var3;
    }

    private boolean This(float var1, float var2, int var3) {
        return Math.abs(var2 - (float) RangeSeekBar.this.of(var3)) <= RangeSeekBar.this.i && Math.abs(var1 - (RangeSeekBar.this.would.top + RangeSeekBar.this.would.height() / 2.0F)) < 35.0F;
    }

    private int of(int var1) {
        return (int) (RangeSeekBar.this.be + ((float) var1 + 0.0F) / (float) RangeSeekBar.this.madness * ((float) RangeSeekBar.this.getWidth() - 2.0F * RangeSeekBar.this.be));
    }

    private int This(float var1) {
        int var2 = RangeSeekBar.this.getWidth();
        if ((float) var2 <= 2.0F * RangeSeekBar.this.be) {
            return 0;
        } else {
            double var3 = (double) Math.min(1.0F, Math.max(0.0F, (var1 - RangeSeekBar.this.be + 0.0F) / ((float) var2 - 2.0F * RangeSeekBar.this.be)));
            int var5 = (int) ((double) RangeSeekBar.this.madness * var3);
            return var5;
        }
    }

    public void acknowledge() {
        RangeSeekBar.this.mine = true;
    }

    private static enum iff {
        This,
        thing;

        private iff() {
        }
    }

    public interface doo {
        void This(RangeSeekBar var1, int var2, int var3);

        void This(int var1);

        void thing(int var1);
    }
}
