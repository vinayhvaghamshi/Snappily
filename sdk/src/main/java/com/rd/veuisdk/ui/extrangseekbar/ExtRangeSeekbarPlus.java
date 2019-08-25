package com.rd.veuisdk.ui.extrangseekbar;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.utils.charr;

public class ExtRangeSeekbarPlus extends RangSeekBarBase {
    private final String From = ExtRangeSeekbarPlus.class.getName();
    public final int This = 1;
    public final int thing = 2;
    public final int of = 0;
    private Paint The = new Paint();
    private Paint Tempest = new Paint();
    private Paint V = new Paint();
    private Paint i = new Paint();
    private Paint Though = new Paint();
    private Rect thiss = new Rect();
    private Rect be = new Rect();
    private Rect madness = new Rect();
    private Rect yet = new Rect();
    private Rect there = new Rect();
    private Rect is = new Rect();
    private Rect method = new Rect();
    private Drawable in;
    private Drawable t;
    private Drawable Hamlet;
    private final int II = 0;
    private int ii = 10;
    private int What;
    private int s;
    private Resources a;
    public int darkness = 0;
    private int name = 10;
    private int That;
    private int which;
    private int we;
    private int call;
    private long rose;
    private long By;
    private long any;
    private int other = 20;
    private final int word = 1000;
    private int would = 1000;
    private int[] smell;
    private Paint as = new Paint();
    private Drawable sweet;
    private int Romeo;
    private int and;
    private boolean Juliet = false;
    private int b = 0;
    private boolean c = true;
    private int d = 0;
    private long e;
    private long f;
    private ExtRangeSeekbarPlus.doo g;
    private com.rd.veuisdk.ui.extrangseekbar.RangSeekBarBase.doo h;

    public ExtRangeSeekbarPlus(Context var1, AttributeSet var2) {
        super(var1, var2);
        ExtRangeSeekbarPlus.this.a = ExtRangeSeekbarPlus.this.getResources();
        ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left);
        ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right);
        ExtRangeSeekbarPlus.this.Hamlet = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.edit_duration_bg);
        ExtRangeSeekbarPlus.this.The.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.Tempest.setColor(ExtRangeSeekbarPlus.this.a.getColor(color.white));
        ExtRangeSeekbarPlus.this.Tempest.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.V.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.V.setColor(ExtRangeSeekbarPlus.this.a.getColor(color.white));
        ExtRangeSeekbarPlus.this.V.setStrokeWidth(3.0F);
        ExtRangeSeekbarPlus.this.Though.setColor(ExtRangeSeekbarPlus.this.a.getColor(color.white));
        ExtRangeSeekbarPlus.this.Though.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.i.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.i.setStyle(Style.FILL);
        ExtRangeSeekbarPlus.this.i.setColor(ExtRangeSeekbarPlus.this.a.getColor(color.transparent_black80));
        ExtRangeSeekbarPlus.this.other = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.handWidth);
        ExtRangeSeekbarPlus.this.ii = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.progressbarWidth);
        ExtRangeSeekbarPlus.this.s = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.preview_rangseekbarplus_height);
        ExtRangeSeekbarPlus.this.What = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.preview_rangseekbarplus_height);
        ExtRangeSeekbarPlus.this.which = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.preview_intercept_margintop);
        double var3 = (double) ExtRangeSeekbarPlus.this.which / 52.0D;
        ExtRangeSeekbarPlus.this.we = (int) (var3 * 84.0D);
        ExtRangeSeekbarPlus.this.call = (int) (var3 * 52.0D);
        int var5 = (int) (var3 * 18.0D);
        ExtRangeSeekbarPlus.this.Though.setTextSize((float) var5);
        ExtRangeSeekbarPlus.this.as.setAntiAlias(true);
        ExtRangeSeekbarPlus.this.as.setStyle(Style.FILL);
        ExtRangeSeekbarPlus.this.as.setColor(ExtRangeSeekbarPlus.this.a.getColor(color.trim_point_color));
        ExtRangeSeekbarPlus.this.name = ExtRangeSeekbarPlus.this.a.getDimensionPixelSize(dimen.point_width);
        ExtRangeSeekbarPlus.this.That = ExtRangeSeekbarPlus.this.a.getColor(color.transparent);
    }

    public void This(long var1) {
        ExtRangeSeekbarPlus.this.rose = var1;
        ExtRangeSeekbarPlus.this.any = ExtRangeSeekbarPlus.this.rose;
        ExtRangeSeekbarPlus.this.invalidate();
    }

    public void thing(long var1) {
        if (ExtRangeSeekbarPlus.this.and == 0) {
            ExtRangeSeekbarPlus.this.darkness();
        }

        if (var1 > ExtRangeSeekbarPlus.this.any || var1 < 0L) {
            var1 = 0L;
        }

        ExtRangeSeekbarPlus.this.By = var1;
        int var3 = (int) (ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.By / (double) ExtRangeSeekbarPlus.this.rose);
        ExtRangeSeekbarPlus.this.thiss.set(var3, ExtRangeSeekbarPlus.this.Romeo, var3 + ExtRangeSeekbarPlus.this.other, ExtRangeSeekbarPlus.this.and);
        ExtRangeSeekbarPlus.this.is.set(ExtRangeSeekbarPlus.this.thiss.left, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.is.right, ExtRangeSeekbarPlus.this.and);
        ExtRangeSeekbarPlus.this.darkness(ExtRangeSeekbarPlus.this.By);
    }

    public void This(long var1, long var3) {
        ExtRangeSeekbarPlus.this.of(var3);
        ExtRangeSeekbarPlus.this.thing(var1);
    }

    public void of(long var1) {
        if (var1 > ExtRangeSeekbarPlus.this.rose) {
            var1 = ExtRangeSeekbarPlus.this.rose;
        }

        ExtRangeSeekbarPlus.this.any = var1;
        int var3 = (int) ((double) ExtRangeSeekbarPlus.this.other + ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.any / (double) ExtRangeSeekbarPlus.this.rose);
        ExtRangeSeekbarPlus.this.be.set(var3, ExtRangeSeekbarPlus.this.Romeo, var3 + ExtRangeSeekbarPlus.this.other, ExtRangeSeekbarPlus.this.and);
        ExtRangeSeekbarPlus.this.is.set(ExtRangeSeekbarPlus.this.is.left, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.be.right, ExtRangeSeekbarPlus.this.and);
        ExtRangeSeekbarPlus.this.darkness(ExtRangeSeekbarPlus.this.By);
    }

    public long This() {
        return ExtRangeSeekbarPlus.this.By;
    }

    public long thing() {
        return ExtRangeSeekbarPlus.this.any;
    }

    public void darkness(long var1) {
        if (ExtRangeSeekbarPlus.this.rose > 0L) {
            boolean var3 = false;
            int var4;
            if (ExtRangeSeekbarPlus.this.c) {
                var4 = (int) ((double) ExtRangeSeekbarPlus.this.other + ((double) var1 + 0.0D) / (double) ExtRangeSeekbarPlus.this.rose * ExtRangeSeekbarPlus.this.of());
            } else {
                var4 = (int) ((double) (ExtRangeSeekbarPlus.this.other / 2) + ((double) var1 + 0.0D) / (double) ExtRangeSeekbarPlus.this.rose * ExtRangeSeekbarPlus.this.of());
            }

            ExtRangeSeekbarPlus.this.madness.set(var4, ExtRangeSeekbarPlus.this.Romeo, var4 + ExtRangeSeekbarPlus.this.ii, ExtRangeSeekbarPlus.this.and);
        }

        ExtRangeSeekbarPlus.this.invalidate();
    }

    private double of() {
        return (double) (ExtRangeSeekbarPlus.this.getWidth() - 2 * ExtRangeSeekbarPlus.this.other) + 0.0D;
    }

    public void This(int[] var1) {
        ExtRangeSeekbarPlus.this.smell = var1;
        ExtRangeSeekbarPlus.this.invalidate();
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        super.onLayout(var1, var2, var3, var4, var5);
        ExtRangeSeekbarPlus.this.darkness();
    }

    private void darkness() {
        ExtRangeSeekbarPlus.this.Romeo = ExtRangeSeekbarPlus.this.What - ExtRangeSeekbarPlus.this.s + 0;
        ExtRangeSeekbarPlus.this.and = ExtRangeSeekbarPlus.this.getBottom() - 0;
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        ExtRangeSeekbarPlus.this.darkness();
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Rect var2 = new Rect(ExtRangeSeekbarPlus.this.thiss.right - 10, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.be.left + 10, ExtRangeSeekbarPlus.this.and);
        LinearGradient var3 = new LinearGradient(0.0F, 0.0F, (float) var2.width(), (float) var2.height(), ExtRangeSeekbarPlus.this.That, ExtRangeSeekbarPlus.this.That, TileMode.MIRROR);
        ExtRangeSeekbarPlus.this.The.setShader(var3);
        int var4 = (int) (ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.By / (double) ExtRangeSeekbarPlus.this.rose);
        int var5 = (int) ((double) ExtRangeSeekbarPlus.this.other + ExtRangeSeekbarPlus.this.of() / (double) ExtRangeSeekbarPlus.this.rose * (double) ExtRangeSeekbarPlus.this.any);
        int var6 = CoreUtils.dpToPixel(10.0F);
        ExtRangeSeekbarPlus.this.yet.set(var6 + ExtRangeSeekbarPlus.this.getLeft(), ExtRangeSeekbarPlus.this.Romeo, var4 + ExtRangeSeekbarPlus.this.other, ExtRangeSeekbarPlus.this.and);
        ExtRangeSeekbarPlus.this.there.set(var5, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.getRight() - var6, ExtRangeSeekbarPlus.this.and);
        var1.drawRect(ExtRangeSeekbarPlus.this.yet, ExtRangeSeekbarPlus.this.i);
        var1.drawRect(ExtRangeSeekbarPlus.this.there, ExtRangeSeekbarPlus.this.i);
        var1.drawRect(var2, ExtRangeSeekbarPlus.this.The);
        boolean var7 = false;
        int var8;
        int var9;
        if (null != ExtRangeSeekbarPlus.this.smell) {
            int var14 = ExtRangeSeekbarPlus.this.smell.length;
            var8 = ExtRangeSeekbarPlus.this.Romeo + ExtRangeSeekbarPlus.this.thiss.height() / 2;

            for (var9 = 0; var9 < var14; ++var9) {
                int var10 = (int) ((double) (ExtRangeSeekbarPlus.this.other / 2) + ((double) ExtRangeSeekbarPlus.this.smell[var9] + 0.0D) / (double) ExtRangeSeekbarPlus.this.rose * ExtRangeSeekbarPlus.this.of());
                var1.drawCircle((float) var10, (float) var8, (float) ExtRangeSeekbarPlus.this.name, ExtRangeSeekbarPlus.this.as);
            }
        }

        if (ExtRangeSeekbarPlus.this.c) {
            ExtRangeSeekbarPlus.this.in.setBounds(ExtRangeSeekbarPlus.this.thiss);
            ExtRangeSeekbarPlus.this.in.draw(var1);
            ExtRangeSeekbarPlus.this.t.setBounds(ExtRangeSeekbarPlus.this.be);
            ExtRangeSeekbarPlus.this.t.draw(var1);
            if (ExtRangeSeekbarPlus.this.madness.left < ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other) {
                ExtRangeSeekbarPlus.this.madness.set(ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other + ExtRangeSeekbarPlus.this.ii, ExtRangeSeekbarPlus.this.and);
            }
        } else {
            ExtRangeSeekbarPlus.this.sweet.setBounds(ExtRangeSeekbarPlus.this.is);
            ExtRangeSeekbarPlus.this.sweet.draw(var1);
            if (ExtRangeSeekbarPlus.this.madness.left < ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other / 2) {
                ExtRangeSeekbarPlus.this.madness.set(ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other / 2, ExtRangeSeekbarPlus.this.Romeo, ExtRangeSeekbarPlus.this.thiss.left + ExtRangeSeekbarPlus.this.other / 2 + ExtRangeSeekbarPlus.this.ii, ExtRangeSeekbarPlus.this.and);
            }
        }

        var1.drawRect(ExtRangeSeekbarPlus.this.madness, ExtRangeSeekbarPlus.this.Tempest);
        if (ExtRangeSeekbarPlus.this.Juliet) {
            var8 = ExtRangeSeekbarPlus.this.madness.left + ExtRangeSeekbarPlus.this.madness.width() / 2;
            var9 = var8 - ExtRangeSeekbarPlus.this.we / 2;
            ExtRangeSeekbarPlus.this.method.set(var9, ExtRangeSeekbarPlus.this.getTop(), var9 + ExtRangeSeekbarPlus.this.we, ExtRangeSeekbarPlus.this.getTop() + ExtRangeSeekbarPlus.this.call);
            ExtRangeSeekbarPlus.this.Hamlet.setBounds(ExtRangeSeekbarPlus.this.method);
            ExtRangeSeekbarPlus.this.Hamlet.draw(var1);
            long var15 = (long) ((double) (ExtRangeSeekbarPlus.this.madness.left + ExtRangeSeekbarPlus.this.madness.width() / 2 - ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
            String var12 = ExtRangeSeekbarPlus.this.of((int) Math.max(0L, Math.min(ExtRangeSeekbarPlus.this.any - ExtRangeSeekbarPlus.this.By, var15 - ExtRangeSeekbarPlus.this.By)));
            int var13 = (int) ExtRangeSeekbarPlus.this.Though.measureText(var12);
            var1.drawText(var12, (float) (ExtRangeSeekbarPlus.this.method.left + ExtRangeSeekbarPlus.this.method.width() / 2 - var13 / 2), (float) (ExtRangeSeekbarPlus.this.method.top + ExtRangeSeekbarPlus.this.method.height() / 2), ExtRangeSeekbarPlus.this.Though);
        }

    }

    private String of(int var1) {
        return charr.This((long) var1, true, true);
    }

    public void This(boolean var1) {
        ExtRangeSeekbarPlus.this.c = var1;
        if (!ExtRangeSeekbarPlus.this.c) {
            ExtRangeSeekbarPlus.this.sweet = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.trim_line);
        }

        ExtRangeSeekbarPlus.this.darkness();
    }

    public void This(int var1) {
        ExtRangeSeekbarPlus.this.d = Math.max(0, var1);
        long var2 = ExtRangeSeekbarPlus.this.This();
        int var4 = (int) (var2 + (long) ExtRangeSeekbarPlus.this.d);
        if ((long) var4 <= ExtRangeSeekbarPlus.this.rose) {
            ExtRangeSeekbarPlus.this.This(var2, (long) var4);
        } else {
            ExtRangeSeekbarPlus.this.This(ExtRangeSeekbarPlus.this.rose - (long) ExtRangeSeekbarPlus.this.d, ExtRangeSeekbarPlus.this.rose);
        }

    }

    public boolean onTouchEvent(MotionEvent var1) {
        long var2;
        long var4;
        long var6;
        switch (var1.getAction()) {
            case 0:
                ExtRangeSeekbarPlus.this.e = (long) ((int) var1.getX());
                if (ExtRangeSeekbarPlus.this.c) {
                    ExtRangeSeekbarPlus.this.b = ExtRangeSeekbarPlus.this.This((float) ExtRangeSeekbarPlus.this.e);
                    if (ExtRangeSeekbarPlus.this.b == 0 && ((long) ExtRangeSeekbarPlus.this.thiss.right >= ExtRangeSeekbarPlus.this.e || ExtRangeSeekbarPlus.this.e >= (long) ExtRangeSeekbarPlus.this.be.left)) {
                        if (ExtRangeSeekbarPlus.this.e < (long) ExtRangeSeekbarPlus.this.thiss.left) {
                            ExtRangeSeekbarPlus.this.b = 1;
                        } else {
                            if (ExtRangeSeekbarPlus.this.e <= (long) ExtRangeSeekbarPlus.this.be.right) {
                                ExtRangeSeekbarPlus.this.Juliet = false;
                                return false;
                            }

                            ExtRangeSeekbarPlus.this.b = 2;
                        }
                    }

                    if (1 == ExtRangeSeekbarPlus.this.b) {
                        if (ExtRangeSeekbarPlus.this.darkness == 1) {
                            ExtRangeSeekbarPlus.this.thing(0);
                        } else {
                            ExtRangeSeekbarPlus.this.thing(1);
                        }
                    } else if (2 == ExtRangeSeekbarPlus.this.b) {
                        if (ExtRangeSeekbarPlus.this.darkness == 2) {
                            ExtRangeSeekbarPlus.this.thing(0);
                        } else {
                            ExtRangeSeekbarPlus.this.thing(2);
                        }
                    } else if (3 == ExtRangeSeekbarPlus.this.b) {
                        ExtRangeSeekbarPlus.this.Juliet = true;
                        ExtRangeSeekbarPlus.this.thing(0);
                    }

                    ExtRangeSeekbarPlus.this.h.This(ExtRangeSeekbarPlus.this.b);
                } else {
                    ExtRangeSeekbarPlus.this.b = ExtRangeSeekbarPlus.this.This((float) ExtRangeSeekbarPlus.this.e);
                    if (ExtRangeSeekbarPlus.this.b == 0) {
                        if ((long) ExtRangeSeekbarPlus.this.thiss.right >= ExtRangeSeekbarPlus.this.e || ExtRangeSeekbarPlus.this.e >= (long) ExtRangeSeekbarPlus.this.be.left) {
                            if (ExtRangeSeekbarPlus.this.e < (long) ExtRangeSeekbarPlus.this.thiss.left) {
                                ExtRangeSeekbarPlus.this.b = 1;
                            } else {
                                if (ExtRangeSeekbarPlus.this.e <= (long) ExtRangeSeekbarPlus.this.be.right) {
                                    ExtRangeSeekbarPlus.this.Juliet = false;
                                    return false;
                                }

                                ExtRangeSeekbarPlus.this.b = 2;
                            }
                        }
                    } else if (ExtRangeSeekbarPlus.this.b == 3) {
                        ExtRangeSeekbarPlus.this.Juliet = true;
                    }

                    ExtRangeSeekbarPlus.this.f = ExtRangeSeekbarPlus.this.any;
                    ExtRangeSeekbarPlus.this.I();
                    if (null != ExtRangeSeekbarPlus.this.g) {
                        ExtRangeSeekbarPlus.this.g.This((int) ExtRangeSeekbarPlus.this.By);
                    }

                    ExtRangeSeekbarPlus.this.invalidate();
                }
                break;
            case 1:
            case 3:
                ExtRangeSeekbarPlus.this.Juliet = false;
                if (ExtRangeSeekbarPlus.this.c) {
                    if (ExtRangeSeekbarPlus.this.b != 0) {
                        var2 = (long) ((double) ExtRangeSeekbarPlus.this.thiss.left / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        var4 = (long) ((double) (ExtRangeSeekbarPlus.this.be.left - ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        var6 = (long) ((double) (ExtRangeSeekbarPlus.this.madness.left - ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        ExtRangeSeekbarPlus.this.h.This(var2, var4, var6);
                    }
                } else {
                    ExtRangeSeekbarPlus.this.acknowledge();
                    if (null != ExtRangeSeekbarPlus.this.g && ExtRangeSeekbarPlus.this.b != 3) {
                        var2 = (long) ((double) (ExtRangeSeekbarPlus.this.be.left - ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        if (var2 <= ExtRangeSeekbarPlus.this.rose) {
                            ExtRangeSeekbarPlus.this.By = var2 - (long) ExtRangeSeekbarPlus.this.d;
                            ExtRangeSeekbarPlus.this.g.This(ExtRangeSeekbarPlus.this.By, var2);
                        }
                    }
                }

                ExtRangeSeekbarPlus.this.invalidate();
                ExtRangeSeekbarPlus.this.b = 0;
                break;
            case 2:
                if (var1.getY() > (float) ExtRangeSeekbarPlus.this.getHeight() || 0.0F > var1.getY() || var1.getX() < (float) ExtRangeSeekbarPlus.this.getLeft() || var1.getX() > (float) ExtRangeSeekbarPlus.this.getRight()) {
                    if (null != ExtRangeSeekbarPlus.this.g) {
                        var2 = (long) ((double) (ExtRangeSeekbarPlus.this.be.left - ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        if (var2 <= ExtRangeSeekbarPlus.this.rose) {
                            ExtRangeSeekbarPlus.this.By = var2 - (long) ExtRangeSeekbarPlus.this.d;
                            ExtRangeSeekbarPlus.this.g.This(ExtRangeSeekbarPlus.this.By, var2);
                        }
                    }

                    ExtRangeSeekbarPlus.this.invalidate();
                    ExtRangeSeekbarPlus.this.Juliet = false;
                    return false;
                }

                if (ExtRangeSeekbarPlus.this.c) {
                    if (ExtRangeSeekbarPlus.this.b != 0) {
                        var2 = (long) ((double) (var1.getX() - (float) ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                        if (1 == ExtRangeSeekbarPlus.this.b) {
                            var4 = ExtRangeSeekbarPlus.this.any - (long) ExtRangeSeekbarPlus.this.would;
                            if (var2 > var4) {
                                var2 = var4;
                            }

                            ExtRangeSeekbarPlus.this.thing(1);
                            ExtRangeSeekbarPlus.this.thing(var2);
                            ExtRangeSeekbarPlus.this.h.This(var2);
                        } else if (2 == ExtRangeSeekbarPlus.this.b) {
                            var4 = ExtRangeSeekbarPlus.this.By + (long) ExtRangeSeekbarPlus.this.would;
                            if (var2 < var4) {
                                var2 = var4;
                            }

                            ExtRangeSeekbarPlus.this.thing(2);
                            ExtRangeSeekbarPlus.this.of(var2);
                            ExtRangeSeekbarPlus.this.h.This(var2);
                        } else if (3 == ExtRangeSeekbarPlus.this.b && ExtRangeSeekbarPlus.this.By < var2 && var2 < ExtRangeSeekbarPlus.this.any) {
                            ExtRangeSeekbarPlus.this.darkness(var2);
                            ExtRangeSeekbarPlus.this.h.This(var2);
                        }
                    }
                } else {
                    ExtRangeSeekbarPlus.this.I();
                    if (null != ExtRangeSeekbarPlus.this.g) {
                        if (ExtRangeSeekbarPlus.this.b == 3) {
                            var2 = (long) ((double) (var1.getX() - (float) ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                            if (ExtRangeSeekbarPlus.this.By < var2 && var2 < ExtRangeSeekbarPlus.this.any) {
                                ExtRangeSeekbarPlus.this.darkness(var2);
                                ExtRangeSeekbarPlus.this.g.This(var2);
                            } else if (var2 > ExtRangeSeekbarPlus.this.any) {
                                ExtRangeSeekbarPlus.this.darkness(ExtRangeSeekbarPlus.this.any);
                                ExtRangeSeekbarPlus.this.g.This(ExtRangeSeekbarPlus.this.any);
                            }
                        } else {
                            var2 = (long) ((double) (var1.getX() - (float) ExtRangeSeekbarPlus.this.e - (float) ExtRangeSeekbarPlus.this.other) / ExtRangeSeekbarPlus.this.of() * (double) ExtRangeSeekbarPlus.this.rose);
                            var4 = ExtRangeSeekbarPlus.this.f + var2;
                            var6 = var4 - (long) ExtRangeSeekbarPlus.this.d;
                            if (var6 < 0L) {
                                var6 = 0L;
                                var4 = (long) ExtRangeSeekbarPlus.this.d;
                            } else if (var4 > ExtRangeSeekbarPlus.this.rose) {
                                var4 = ExtRangeSeekbarPlus.this.rose;
                                var6 = var4 - (long) ExtRangeSeekbarPlus.this.d;
                            }

                            ExtRangeSeekbarPlus.this.This(var6, var4);
                            ExtRangeSeekbarPlus.this.g.thing(var6, var4);
                        }
                    }
                }
        }

        return true;
    }

    private int This(float var1) {
        int var2 = 0;
        boolean var3 = ExtRangeSeekbarPlus.this.This(var1, ExtRangeSeekbarPlus.this.thiss);
        boolean var4 = ExtRangeSeekbarPlus.this.This(var1, ExtRangeSeekbarPlus.this.be);
        boolean var5 = ExtRangeSeekbarPlus.this.This(var1, ExtRangeSeekbarPlus.this.madness);
        if (var3 && var4) {
            var2 = var1 / (float) ExtRangeSeekbarPlus.this.getWidth() > 0.5F ? 1 : 2;
        } else if (var3) {
            var2 = 1;
        } else if (var4) {
            var2 = 2;
        } else if (var5) {
            var2 = 3;
        } else if ((float) ExtRangeSeekbarPlus.this.thiss.right < var1 && var1 < (float) ExtRangeSeekbarPlus.this.be.left) {
            var2 = 3;
        }

        return var2;
    }

    private boolean This(float var1, Rect var2) {
        return var1 > (float) (var2.left - ExtRangeSeekbarPlus.this.other) && var1 < (float) (var2.right + ExtRangeSeekbarPlus.this.other);
    }

    public void This(ExtRangeSeekbarPlus.doo var1) {
        ExtRangeSeekbarPlus.this.g = var1;
    }

    public void This(com.rd.veuisdk.ui.extrangseekbar.RangSeekBarBase.doo var1) {
        ExtRangeSeekbarPlus.this.h = var1;
    }

    public void thing(int var1) {
        if (ExtRangeSeekbarPlus.this.darkness != var1) {
            ExtRangeSeekbarPlus.this.darkness = var1;
            if (var1 == 1) {
                ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right);
                ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left_selected);
            } else if (var1 == 2) {
                ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right_selected);
                ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left);
            } else {
                ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right);
                ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left);
            }

        }
    }

    private void I() {
        ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left_selected);
        ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right_selected);
    }

    private void acknowledge() {
        ExtRangeSeekbarPlus.this.in = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_left);
        ExtRangeSeekbarPlus.this.t = ExtRangeSeekbarPlus.this.a.getDrawable(drawable.seekbar_hand_right);
    }

    public interface doo {
        void This(int var1);

        void This(long var1, long var3);

        void thing(long var1, long var3);

        void This(long var1);
    }
}
