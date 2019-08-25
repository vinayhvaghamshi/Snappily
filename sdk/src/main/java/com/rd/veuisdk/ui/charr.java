package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.string;
import com.rd.veuisdk.ifff.gotoo;
import com.rd.veuisdk.model.floatt;
import com.rd.veuisdk.model.intt;
import com.rd.veuisdk.model.superr;
import com.rd.veuisdk.newww.forr;
import com.rd.veuisdk.utils.casee;
import com.rd.veuisdk.utils.tryy;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

public class charr extends View {
    private float thing;
    private float of;
    private int darkness;
    private int I;
    public int This;
    private int acknowledge;
    private int mine;
    private int From;
    private int The;
    private int Tempest;
    private int V;
    private Matrix i;
    private Matrix Though;
    private int thiss;
    private PointF be;
    private PointF madness;
    private Bitmap yet;
    private Bitmap there;
    private Bitmap is;
    private Bitmap method;
    private Paint in;
    private Point t;
    private boolean Hamlet;
    private boolean II;
    private float ii;
    private float What;
    private int s;
    private int a;
    private Point name;
    private Point That;
    private Point which;
    private Point we;
    private Point call;
    private Point rose;
    private int By;
    private int any;
    private float other;
    private floatt word;
    private int would;
    private int smell;
    private int as;
    private String sweet;
    private DisplayMetrics Romeo;
    private TextPaint and;
    private Point Juliet;
    private boolean b;
    private int c;
    private boolean d;
    private String e;
    private Runnable f;
    private boolean g;
    private Handler h;
    private String j;
    private Point k;
    private HashMap<Long, Bitmap> l;
    private HashMap<Long, Bitmap> m;
    private charr.doo n;
    private Point o;
    private String p;
    private charr.iff q;

    public void This(boolean var1) {
        charr.this.g = false;
        charr.this.h.removeCallbacks(charr.this.f);
        charr.this.b = var1;
        charr.this.invalidate();
    }

    public charr(Context var1, float var2, String var3, int var4, String var5, float var6, Point var7, Point var8, int var9, int var10, floatt var11, String var12) {
        this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
    }

    public charr(Context var1, float var2, String var3, int var4, String var5, float var6, Point var7, Point var8, int var9, int var10, floatt var11, String var12, boolean var13) {
        super(var1);
        charr.this.thing = 2.5F;
        charr.this.of = 1.0F;
        charr.this.darkness = 125;
        charr.this.I = "aatext_sample".hashCode();
        charr.this.This = 0;
        charr.this.thiss = 0;
        charr.this.be = new PointF();
        charr.this.madness = new PointF();
        charr.this.in = new Paint();
        charr.this.t = new Point(0, 0);
        charr.this.What = 1.0F;
        charr.this.other = 28.0F;
        charr.this.would = 1000;
        charr.this.smell = 0;
        charr.this.as = 0;
        charr.this.sweet = charr.this.getResources().getString(string.add_subtitle);
        charr.this.and = new TextPaint();
        charr.this.b = false;
        charr.this.d = false;
        charr.this.e = char.class.getName();
        charr.this.f = new Runnable() {
            public void run() {
                charr.this.h.removeCallbacks(this);
                charr.this.smell = charr.this.smell + charr.this.as;
                if (null != charr.this.word) {
                    int var1 = charr.this.as;
                    int var2 = charr.this.smell;
                    int var3 = var2;
                    int var4 = charr.this.word.we.size();
                    int var5;
                    int var7;
                    int var9;
                    superr var13;
                    int var14;
                    if (var4 == 2) {
                        var5 = ((superr) charr.this.word.we.get(0)).of();
                        if (var2 > var5) {
                            var13 = (superr) charr.this.word.we.get(1);
                            var7 = var13.of();
                            var14 = 0;
                            boolean var15 = false;

                            while (true) {
                                var9 = var2 - var7 * var14;
                                if (var9 <= var7) {
                                    var3 = var9 + var5;
                                    if (var3 >= charr.this.word.Hamlet) {
                                        var3 %= charr.this.word.Hamlet;
                                    }
                                    break;
                                }

                                ++var14;
                            }
                        }
                    } else if (var4 == 3) {
                        var5 = ((superr) charr.this.word.we.get(0)).of();
                        var13 = (superr) charr.this.word.we.get(2);
                        if (var2 > var5) {
                            var7 = charr.this.would - var13.of();
                            if (var2 > var7) {
                                var14 = var2 - var7;
                                var3 = var13.This() + var14;
                            } else {
                                superr var8 = (superr) charr.this.word.we.get(1);
                                var9 = var8.of();
                                int var10 = 0;
                                boolean var11 = false;
                                var2 -= var5;

                                while (true) {
                                    int var16 = var2 - var9 * var10;
                                    if (var16 <= var9) {
                                        var3 = var16 + var5;
                                        break;
                                    }

                                    ++var10;
                                }
                            }
                        }
                    } else if (var2 > charr.this.word.Hamlet) {
                        var5 = 1;
                        int var10000 = charr.this.word.Hamlet + var1;

                        while (true) {
                            int var6 = var2 - charr.this.word.Hamlet * var5;
                            if (var6 <= charr.this.word.Hamlet) {
                                var3 = var6;
                                break;
                            }

                            ++var5;
                        }
                    }

                    intt var12 = casee.This(var3, charr.this.word.darkness(), charr.this.word.which, charr.this.word.we, true, 0);
                    if (null != var12) {
                        charr.this.h.removeMessages(125);
                        if (charr.this.d && !TextUtils.isEmpty(charr.this.word.any)) {
                            charr.this.h.obtainMessage(125, charr.this.word.any).sendToTarget();
                        } else {
                            charr.this.h.obtainMessage(125, var12.stickerPicture).sendToTarget();
                        }
                    }
                }

            }
        };
        charr.this.g = false;
        charr.this.h = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 125:
                        charr.this.This((String) var1.obj, true);
                        charr.this.h.removeCallbacks(charr.this.f);
                        charr.this.g = true;
                        if (charr.this.word.I()) {
                            charr.this.h.postDelayed(charr.this.f, (long) charr.this.as);
                        }
                    default:
                }
            }
        };
        charr.this.j = "";
        charr.this.k = new Point();
        charr.this.l = new HashMap();
        charr.this.m = new HashMap();
        charr.this.p = null;
        charr.this.d = var13;
        charr.this.Romeo = CoreUtils.getMetrics();
        charr.this.This = var10;
        charr.this.Juliet = var7;
        charr.this.ii = var2;
        charr.this.What = var6;
        charr.this.c = var4;
        charr.this.and.setTextSize((float) var9);
        charr.this.and.setAntiAlias(true);
        charr.this.in.setAntiAlias(true);
        charr.this.is = BitmapFactory.decodeResource(charr.this.getResources(), drawable.edit_del);
        charr.this.method = BitmapFactory.decodeResource(charr.this.getResources(), drawable.edit_control);
        charr.this.s = charr.this.is.getWidth() / 2;
        charr.this.a = charr.this.is.getHeight() / 2;
        charr.this.darkness(var12);
        charr.this.thing(var5, false);
        charr.this.This(var8);
        charr.this.This(false, var11, 1000, false, charr.this.What);
        charr.this.II = false;
        charr.this.thing(var3);
        charr.this.II = true;
        charr.this.thing(var6);
    }

    public void This(Point var1) {
        if (!var1.equals(charr.this.t.x, charr.this.t.y)) {
            charr.this.t = var1;
        }

    }

    public void This(float var1) {
        if (charr.this.ii != var1) {
            charr.this.ii = var1;
        }

    }

    public void This(boolean var1, floatt var2, int var3, boolean var4, float var5) {
        charr.this.would = var3;
        charr.this.word = var2;
        if (!TextUtils.isEmpty(charr.this.word.That)) {
            String var6 = gotoo.This().This(charr.this.word.That);
            if (null != var6) {
                charr.this.thing(var6, false);
            }
        }

        if (var1) {
            charr.this.g = false;
            charr.this.h.removeCallbacks(charr.this.f);
            charr.this.c = charr.this.word.mine();
            if (charr.this.word.madness) {
                charr.this.This = charr.this.word.rose;
            } else {
                charr.this.This = 0;
            }
        }

        charr.this.What = var5;
        charr.this.smell = 0;
        if (charr.this.word.would == com.rd.veuisdk.utils.casee.doo.thing) {
            charr.this.of(var4);
            charr.this.as = charr.this.word.darkness();
            if (var4) {
                if (charr.this.d && !TextUtils.isEmpty(charr.this.word.other)) {
                    charr.this.h.obtainMessage(125, charr.this.word.other).sendToTarget();
                } else {
                    charr.this.h.obtainMessage(125, ((intt) charr.this.word.which.valueAt(0)).stickerPicture).sendToTarget();
                }
            }
        } else if (charr.this.word.which.size() > 0) {
            if (charr.this.word.thiss) {
                charr.this.darkness(((intt) charr.this.word.which.valueAt(0)).stickerPicture);
            } else {
                charr.this.This(((intt) charr.this.word.which.valueAt(0)).stickerPicture, var4);
            }
        }

    }

    public void This() {
        try {
            charr.this.smell = 0;
            charr.this.h.removeMessages(125);
            charr.this.h.obtainMessage(125, ((intt) charr.this.word.which.valueAt(0)).stickerPicture).sendToTarget();
        } catch (Exception ignored) {

        }
    }

    public void thing() {
        charr.this.h.removeCallbacks(charr.this.f);
    }

    public void of() {
        if (charr.this.g) {
            charr.this.h.removeCallbacks(charr.this.f);
            charr.this.h.post(charr.this.f);
        }

    }

    private void darkness(String var1) {
        if (!TextUtils.equals(charr.this.j, var1)) {
            charr.this.j = var1;
            if (null != charr.this.yet && !charr.this.yet.isRecycled()) {
                charr.this.yet.recycle();
                charr.this.yet = null;
                if (null != charr.this.there && !charr.this.there.isRecycled()) {
                    charr.this.there.recycle();
                    charr.this.there = null;
                }
            }

            if (!TextUtils.isEmpty(var1)) {
                charr.this.yet = BitmapFactory.decodeFile(var1);
            } else {
                Log.e(charr.this.e, "drawFrame pic is null");
            }

            if (null == charr.this.yet) {
                GradientDrawable var2 = new GradientDrawable();
                var2.setColor(0);
                var2.setCornerRadius(5.0F);
                if (charr.this.b) {
                    var2.setStroke(5, Color.parseColor("#85B0E9"));
                } else {
                    var2.setStroke(5, 0);
                }

                charr.this.yet = tryy.This(var2, 400, 60);
            }

            charr.this.there = Bitmap.createBitmap(charr.this.yet);
        }

    }

    protected void onDraw(Canvas var1) {
        try {
            charr.this.This(var1);
        } catch (Exception ignored) {

        }
    }

    private boolean Though() {
        return charr.this.word.thiss;
    }

    private void This(Canvas var1) {
        charr.this.thisss();
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        charr.this.in.setARGB(255, 138, 43, 226);
        charr.this.in.setStrokeWidth(1.0F);
        charr.this.in.setColor(-1);
        if (charr.this.b && charr.this.word.i == charr.this.I) {
            var1.drawLine((float) charr.this.which.x, (float) charr.this.which.y, (float) charr.this.we.x, (float) charr.this.we.y, charr.this.in);
            var1.drawLine((float) charr.this.we.x, (float) charr.this.we.y, (float) charr.this.call.x, (float) charr.this.call.y, charr.this.in);
            var1.drawLine((float) charr.this.call.x, (float) charr.this.call.y, (float) charr.this.rose.x, (float) charr.this.rose.y, charr.this.in);
            var1.drawLine((float) charr.this.rose.x, (float) charr.this.rose.y, (float) charr.this.which.x, (float) charr.this.which.y, charr.this.in);
        }

        if (null != charr.this.yet && !charr.this.yet.isRecycled()) {
            boolean var2 = true;
            boolean var3 = true;
            boolean var4 = charr.this.Though();
            int var39;
            int var40;
            if (var4) {
                var39 = charr.this.yet.getWidth();
                var40 = charr.this.yet.getHeight();
            } else {
                var39 = (int) charr.this.word.method;
                var40 = (int) charr.this.word.in;
            }

            Bitmap var5 = Bitmap.createBitmap(var39, var40, Config.ARGB_8888);
            Canvas var6 = new Canvas();
            var6.setBitmap(var5);
            var6.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            var6.drawBitmap(charr.this.yet, new Rect(0, 0, charr.this.yet.getWidth(), charr.this.yet.getHeight()), new Rect(0, 0, var39, var40), (Paint) null);
            RectF var7 = charr.this.word.From();
            if (null != var7) {
                int var8 = (int) ((float) var39 * var7.left);
                int var9 = (int) ((float) var40 * var7.top);
                int var10 = (int) ((float) var39 * var7.right);
                int var11 = (int) ((float) var40 * var7.bottom);
                Point var12 = new Point(var8, var9);
                Point var13 = new Point(var10, var9);
                Point var14 = new Point(var10, var11);
                Point var15 = new Point(var8, var11);
                Point var16 = charr.this.This(var15, var13, var12, var14);
                var6.translate((float) var16.x, (float) var16.y);
                charr.this.This(charr.this.acknowledge, charr.this.mine, charr.this.t.x - charr.this.acknowledge / 2, charr.this.t.y - charr.this.mine / 2);
                var1.drawBitmap(var5, charr.this.i, charr.this.in);
                charr.this.l.put(System.currentTimeMillis(), var5);
                if (!TextUtils.isEmpty(charr.this.sweet) && !charr.this.word.thiss) {
                    byte var17 = 5;
                    var8 = (int) ((float) var8 * charr.this.What) - var17;
                    var10 = (int) ((float) var10 * charr.this.What) + var17;
                    var9 = (int) ((float) var9 * charr.this.What) - var17;
                    var11 = (int) ((float) var11 * charr.this.What) + var17;
                    byte var18 = 0;
                    Point var19 = new Point(var18, var18);
                    Point var20 = new Point(var10 - var8 - var18, var18);
                    int var21 = var11 - var9 - var18;
                    Point var22 = new Point(var20.x, var21);
                    Point var23 = new Point(var18, var21);
                    int var24 = var10 - var8;
                    int var25 = var11 - var9;
                    Bitmap var26 = Bitmap.createBitmap(var24, var25, Config.ARGB_8888);
                    Canvas var27 = new Canvas();
                    var27.setBitmap(var26);
                    var16 = charr.this.This(var23, var20, var19, var22);
                    int var28 = var20.x - var19.x;
                    int var29 = var22.y - var20.y;
                    int var30 = var17 + var19.y;
                    if (charr.this.word.i != charr.this.I) {
                        if (!charr.this.k.equals(var23.x, var23.y)) {
                            charr.this.k.set(var23.x, var23.y);
                            charr.this.This(var28, var29);
                        }

                        boolean var31 = false;
                        StaticLayout var32;
                        if (charr.this.word.would == com.rd.veuisdk.utils.casee.doo.thing) {
                            if (charr.this.word.By > 0) {
                                charr.this.and.setColor(charr.this.word.rose);
                                charr.this.and.setStrokeWidth((float) charr.this.word.By);
                                charr.this.and.setStyle(Style.FILL_AND_STROKE);
                                charr.this.and.setFakeBoldText(true);
                                var32 = new StaticLayout(charr.this.sweet, charr.this.and, var28, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
                                var27.translate(0.0F, (float) ((var29 - var32.getHeight()) / 2));
                                var32.draw(var27);
                                var31 = true;
                            }
                        } else if (charr.this.This != 0) {
                            charr.this.and.setColor(charr.this.This);
                            charr.this.and.setStrokeWidth(2.0F);
                            charr.this.and.setFakeBoldText(true);
                            charr.this.and.setStyle(Style.FILL_AND_STROKE);
                            var32 = new StaticLayout(charr.this.sweet, charr.this.and, var28, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
                            var27.translate(0.0F, (float) ((var29 - var32.getHeight()) / 2));
                            var32.draw(var27);
                            var31 = true;
                        }

                        charr.this.and.setColor(charr.this.c);
                        charr.this.and.setStrokeWidth(0.0F);
                        charr.this.and.setStyle(Style.FILL);
                        charr.this.and.setFakeBoldText(false);
                        var32 = new StaticLayout(charr.this.sweet, charr.this.and, var28, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
                        if (!var31) {
                            var27.translate(0.0F, (float) ((var29 - var32.getHeight()) / 2));
                        }

                        var32.draw(var27);
                    } else {
                        if (!charr.this.k.equals(var23.x, var23.y)) {
                            charr.this.k.set(var23.x, var23.y);
                            charr.this.other = (float) charr.this.This(charr.this.sweet, charr.this.and, var28, var29);
                        }

                        charr.this.and.setTextSize(charr.this.other);
                        FontMetrics var41 = charr.this.and.getFontMetrics();
                        float var42 = Math.abs(var41.ascent) + Math.abs(var41.descent);
                        float var33 = 0.5F + Math.abs(var41.descent) / var42;
                        int var34 = (int) ((float) var29 * var33);
                        int var35 = var29 / 2;
                        int var36 = (int) ((float) var34 + Math.abs(var41.descent) - var42 / 2.0F);
                        int var37 = (int) ((float) var16.x - charr.this.and.measureText(charr.this.sweet) / 2.0F);
                        int var38 = var30 + var34 - (var36 - var35);
                        if (charr.this.This != 0) {
                            if (charr.this.This != charr.this.c) {
                                charr.this.and.setColor(charr.this.This);
                                charr.this.and.setStrokeWidth(2.0F);
                                charr.this.and.setStyle(Style.FILL_AND_STROKE);
                                charr.this.and.setFakeBoldText(true);
                                var27.drawText(charr.this.sweet, (float) var37, (float) var38, charr.this.and);
                            }
                        } else if (null != charr.this.word && charr.this.word.By > 0 && charr.this.word.rose != charr.this.c) {
                            charr.this.and.setColor(charr.this.word.rose);
                            charr.this.and.setStrokeWidth((float) charr.this.word.By);
                            charr.this.and.setStyle(Style.FILL_AND_STROKE);
                            charr.this.and.setFakeBoldText(true);
                            var27.drawText(charr.this.sweet, (float) var37, (float) var38, charr.this.and);
                        }

                        charr.this.and.setColor(charr.this.c);
                        charr.this.and.setStrokeWidth(0.0F);
                        charr.this.and.setStyle(Style.FILL_AND_STROKE);
                        charr.this.and.setFakeBoldText(false);
                        var27.drawText(charr.this.sweet, (float) var37, (float) var38, charr.this.and);
                    }

                    var27.save();
                    charr.this.Though = new Matrix();
                    charr.this.Though.setScale(1.0F, 1.0F);
                    charr.this.Though.postTranslate((float) (charr.this.By + charr.this.s + var8), (float) (charr.this.any + charr.this.a + var9));
                    charr.this.Though.postRotate(charr.this.ii % 360.0F, (float) (charr.this.getWidth() / 2), (float) (charr.this.getHeight() / 2));
                    var1.drawBitmap(var26, charr.this.Though, charr.this.in);
                    charr.this.m.put(System.currentTimeMillis(), var26);
                }
            }

            if (charr.this.b) {
                if (null != charr.this.method && !charr.this.method.isRecycled()) {
                    var1.drawBitmap(charr.this.method, (float) (charr.this.That.x - charr.this.s), (float) (charr.this.That.y - charr.this.a), charr.this.in);
                }

                if (null != charr.this.is && !charr.this.is.isRecycled()) {
                    var1.drawBitmap(charr.this.is, (float) (charr.this.name.x - charr.this.s), (float) (charr.this.name.y - charr.this.a), charr.this.in);
                }
            }

        } else {
            Log.e("mOriginalBitmap...", "no has mOriginalBitmap.... ");
        }
    }

    private void This(int var1, int var2) {
        int var3 = (int) (charr.this.other + 100.0F);

        for (StaticLayout var4 = null; var3 > 3; var3 -= 2) {
            charr.this.and.setTextSize((float) var3);
            var4 = new StaticLayout(charr.this.sweet, charr.this.and, var1, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
            if (var4.getHeight() <= var2) {
                break;
            }
        }

        charr.this.other = (float) var3;
    }

    private void thisss() {
        Iterator var1;
        Entry var2;
        Bitmap var3;
        if (charr.this.l.size() > 0) {
            for (var1 = charr.this.l.entrySet().iterator(); var1.hasNext(); charr.this.l.remove(var2.getKey())) {
                var2 = (Entry) var1.next();
                var3 = (Bitmap) var2.getValue();
                if (null != var3) {
                    if (!var3.isRecycled()) {
                        var3.recycle();
                    }

                    var3 = null;
                }
            }

            charr.this.l.clear();
        }

        if (charr.this.m.size() > 0) {
            for (var1 = charr.this.m.entrySet().iterator(); var1.hasNext(); charr.this.m.remove(var2.getKey())) {
                var2 = (Entry) var1.next();
                var3 = (Bitmap) var2.getValue();
                if (null != var3) {
                    if (!var3.isRecycled()) {
                        var3.recycle();
                    }

                    var3 = null;
                }
            }

            charr.this.m.clear();
        }

    }

    private int This(String var1, Paint var2, int var3, int var4) {
        int var5 = 150;
        charr.this.and.setAntiAlias(true);

        while (var5 > 3) {
            charr.this.and.setTextSize((float) var5);
            FontMetrics var6 = charr.this.and.getFontMetrics();
            int var7 = (int) (Math.abs(var6.ascent) + Math.abs(var6.descent));
            if (charr.this.and.measureText(var1) + 10.0F < (float) var3 && var7 < var4 || var5 <= 3) {
                break;
            }

            var5 -= 3;
        }

        return var5;
    }

    public void This(String var1) {
        int var2 = charr.this.getWidth();
        int var3 = charr.this.getHeight();
        Bitmap var4 = Bitmap.createBitmap(charr.this.getWidth(), charr.this.getHeight(), Config.ARGB_8888);
        Canvas var5 = new Canvas(var4);
        charr.this.This(var5);
        tryy.This(var4, var1, true);
        var4.recycle();
        var4 = null;
    }

    public String darkness() {
        return charr.this.sweet;
    }

    public float I() {
        if (null != charr.this.and) {
            try {
                return charr.this.and.getTextSize();
            } catch (Exception var2) {
                var2.printStackTrace();
                return 28.0F;
            }
        } else {
            return 28.0F;
        }
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (!charr.this.b) {
            if (var1.getAction() == 0 && null != charr.this.n) {
                charr.this.n.This(charr.this);
            }

            return false;
        } else {
            switch (var1.getAction()) {
                case 0:
                    charr.this.be.set(var1.getX() + (float) charr.this.Tempest, var1.getY() + (float) charr.this.V);
                    int var2 = charr.this.thing((int) var1.getX(), (int) var1.getY());
                    if (var2 == 0 && null != charr.this.n) {
                        charr.this.n.This(charr.this);
                    }

                    if (!charr.this.b) {
                        return false;
                    }

                    if (var2 == 1) {
                        if (null != charr.this.q) {
                            charr.this.q.This(charr.this);
                        }
                    } else if (var2 == 2) {
                        charr.this.thiss = 4;
                    } else {
                        charr.this.thiss = 1;
                    }
                    break;
                case 1:
                    charr.this.thiss = 0;
                    break;
                case 2:
                    if (charr.this.thiss == 4) {
                        if (charr.this.word.i != charr.this.I) {
                            charr.this.What = 2.5F;
                        }

                        charr.this.madness.set(var1.getX() + (float) charr.this.Tempest, var1.getY() + (float) charr.this.V);
                        boolean var3 = false;
                        int var4;
                        int var22;
                        if (charr.this.Though()) {
                            var22 = charr.this.yet.getWidth();
                            var4 = charr.this.yet.getHeight();
                        } else {
                            var22 = (int) charr.this.word.method;
                            var4 = (int) charr.this.word.in;
                        }

                        float var5 = (float) Math.sqrt((double) ((float) (var22 * var22 + var4 * var4) / 4.0F));
                        float var6 = (float) Math.sqrt((double) ((charr.this.madness.x - (float) charr.this.t.x) * (charr.this.madness.x - (float) charr.this.t.x) + (charr.this.madness.y - (float) charr.this.t.y) * (charr.this.madness.y - (float) charr.this.t.y)));
                        charr.this.What = var6 / var5;
                        double var7 = charr.this.This(charr.this.be.x, charr.this.be.y, (float) charr.this.t.x, (float) charr.this.t.y);
                        double var9 = charr.this.This(charr.this.be.x, charr.this.be.y, charr.this.madness.x, charr.this.madness.y);
                        double var11 = charr.this.This(charr.this.madness.x, charr.this.madness.y, (float) charr.this.t.x, (float) charr.this.t.y);
                        double var13 = (var7 * var7 + var11 * var11 - var9 * var9) / (2.0D * var7 * var11);
                        if (var13 > 1.0D) {
                            var13 = 1.0D;
                        }

                        double var15 = Math.acos(var13);
                        float var17 = (float) (var15 / 3.141592653589793D * 180.0D);
                        float var18 = charr.this.be.x - (float) charr.this.t.x;
                        float var19 = charr.this.madness.x - (float) charr.this.t.x;
                        float var20 = charr.this.be.y - (float) charr.this.t.y;
                        float var21 = charr.this.madness.y - (float) charr.this.t.y;
                        if (var18 == 0.0F) {
                            if (var19 > 0.0F && var20 >= 0.0F && var21 >= 0.0F) {
                                var17 = -var17;
                            } else if (var19 < 0.0F && var20 < 0.0F && var21 < 0.0F) {
                                var17 = -var17;
                            }
                        } else if (var19 == 0.0F) {
                            if (var18 < 0.0F && var20 >= 0.0F && var21 >= 0.0F) {
                                var17 = -var17;
                            } else if (var18 > 0.0F && var20 < 0.0F && var21 < 0.0F) {
                                var17 = -var17;
                            }
                        } else if (var18 != 0.0F && var19 != 0.0F && var20 / var18 < var21 / var19) {
                            if (var18 < 0.0F && var19 > 0.0F && var20 >= 0.0F && var21 >= 0.0F) {
                                var17 = -var17;
                            } else if (var19 < 0.0F && var18 > 0.0F && var20 < 0.0F && var21 < 0.0F) {
                                var17 = -var17;
                            }
                        } else if ((var19 >= 0.0F || var18 <= 0.0F || var20 < 0.0F || var21 < 0.0F) && (var19 <= 0.0F || var18 >= 0.0F || var20 >= 0.0F || var21 >= 0.0F)) {
                            var17 = -var17;
                        }

                        charr.this.be.x = charr.this.madness.x;
                        charr.this.be.y = charr.this.madness.y;
                        if (charr.this.What <= 1.0F) {
                            charr.this.What = 1.0F;
                        } else if (charr.this.What >= 2.5F && charr.this.word.i != charr.this.I) {
                            charr.this.What = 2.5F;
                        }

                        charr.this.This(charr.this.yet, charr.this.t, charr.this.ii + var17, charr.this.What);
                    } else if (charr.this.thiss == 1) {
                        charr.this.madness.set(var1.getX() + (float) charr.this.Tempest, var1.getY() + (float) charr.this.V);
                        Point var10000 = charr.this.t;
                        var10000.x = (int) ((float) var10000.x + (charr.this.madness.x - charr.this.be.x));
                        var10000 = charr.this.t;
                        var10000.y = (int) ((float) var10000.y + (charr.this.madness.y - charr.this.be.y));
                        charr.this.be.x = charr.this.madness.x;
                        charr.this.be.y = charr.this.madness.y;
                        charr.this.thing(charr.this.t);
                    }
            }

            return true;
        }
    }

    public void This(charr.doo var1) {
        charr.this.n = var1;
    }

    private void This(int var1, int var2, int var3, int var4) {
        int var5 = var1 + charr.this.s * 2;
        int var6 = var2 + charr.this.a * 2;
        int var7 = var3 - charr.this.s;
        int var8 = var4 - charr.this.a;
        charr.this.From = var5;
        charr.this.The = var6;
        charr.this.Tempest = var7;
        charr.this.V = var8;
        int var9 = charr.this.s;
        int var10 = charr.this.a;
        int var11 = charr.this.Tempest + charr.this.From;
        int var12 = charr.this.V + charr.this.The;
        if (null != charr.this.Juliet) {
            if (var11 < var9) {
                charr.this.Tempest = var9 - charr.this.From;
            }

            if (var12 < var10) {
                charr.this.V = var12 - charr.this.The;
            }

            if (charr.this.Tempest > charr.this.Juliet.x - var9) {
                charr.this.Tempest = charr.this.Juliet.x - var9;
            }

            if (charr.this.V > charr.this.Juliet.y - var10) {
                charr.this.V = charr.this.Juliet.y - var10;
            }
        }

        charr.this.t.x = charr.this.Tempest + charr.this.From / 2;
        charr.this.t.y = charr.this.V + charr.this.The / 2;
        charr.this.layout(charr.this.Tempest, charr.this.V, charr.this.Tempest + charr.this.From, charr.this.V + charr.this.The);
    }

    private void thing(Point var1) {
        charr.this.t = var1;
        charr.this.This(charr.this.acknowledge, charr.this.mine, charr.this.t.x - charr.this.acknowledge / 2, charr.this.t.y - charr.this.mine / 2);
    }

    private void This(Bitmap var1, Point var2, float var3, float var4) {
        charr.this.yet = var1;
        charr.this.t = var2;
        charr.this.ii = var3;
        boolean var5 = true;
        boolean var6 = true;

        int var9;
        int var10;
        try {
            if (charr.this.Though()) {
                var9 = (int) ((float) charr.this.yet.getWidth() * var4);
                var10 = (int) ((float) charr.this.yet.getHeight() * var4);
            } else {
                var9 = (int) (charr.this.word.method * (double) var4);
                var10 = (int) (charr.this.word.in * (double) var4);
            }
        } catch (Exception var8) {
            var9 = 100;
            var10 = 100;
        }

        charr.this.This(0, 0, var9, var10, var3);
        charr.this.i = new Matrix();
        charr.this.i.setScale(var4, var4);
        charr.this.i.postRotate(var3 % 360.0F, (float) (var9 / 2), (float) (var10 / 2));
        charr.this.i.postTranslate((float) (charr.this.By + charr.this.s), (float) (charr.this.any + charr.this.a));
        charr.this.This(charr.this.acknowledge, charr.this.mine, charr.this.t.x - charr.this.acknowledge / 2, charr.this.t.y - charr.this.mine / 2);
    }

    private void This(int var1, int var2, int var3, int var4, float var5) {
        Point var6 = new Point(var1, var2);
        Point var7 = new Point(var3, var2);
        Point var8 = new Point(var3, var4);
        Point var9 = new Point(var1, var4);
        charr.this.o = new Point((var1 + var3) / 2, (var2 + var4) / 2);
        charr.this.which = charr.this.This(charr.this.o, var6, var5);
        charr.this.we = charr.this.This(charr.this.o, var7, var5);
        charr.this.call = charr.this.This(charr.this.o, var8, var5);
        charr.this.rose = charr.this.This(charr.this.o, var9, var5);
        boolean var10 = false;
        boolean var11 = false;
        int var12 = charr.this.which.x;
        int var13 = charr.this.which.x;
        if (charr.this.we.x > var12) {
            var12 = charr.this.we.x;
        }

        if (charr.this.call.x > var12) {
            var12 = charr.this.call.x;
        }

        if (charr.this.rose.x > var12) {
            var12 = charr.this.rose.x;
        }

        if (charr.this.we.x < var13) {
            var13 = charr.this.we.x;
        }

        if (charr.this.call.x < var13) {
            var13 = charr.this.call.x;
        }

        if (charr.this.rose.x < var13) {
            var13 = charr.this.rose.x;
        }

        int var17 = var12 - var13;
        int var14 = charr.this.which.y;
        int var15 = charr.this.which.y;
        if (charr.this.we.y > var14) {
            var14 = charr.this.we.y;
        }

        if (charr.this.call.y > var14) {
            var14 = charr.this.call.y;
        }

        if (charr.this.rose.y > var14) {
            var14 = charr.this.rose.y;
        }

        if (charr.this.we.y < var15) {
            var15 = charr.this.we.y;
        }

        if (charr.this.call.y < var15) {
            var15 = charr.this.call.y;
        }

        if (charr.this.rose.y < var15) {
            var15 = charr.this.rose.y;
        }

        int var18 = var14 - var15;
        Point var16 = charr.this.This(charr.this.rose, charr.this.we, charr.this.which, charr.this.call);
        charr.this.By = var17 / 2 - var16.x;
        charr.this.any = var18 / 2 - var16.y;
        charr.this.which.x = charr.this.which.x + charr.this.By + charr.this.s;
        charr.this.we.x = charr.this.we.x + charr.this.By + charr.this.s;
        charr.this.call.x = charr.this.call.x + charr.this.By + charr.this.s;
        charr.this.rose.x = charr.this.rose.x + charr.this.By + charr.this.s;
        charr.this.which.y = charr.this.which.y + charr.this.any + charr.this.a;
        charr.this.we.y = charr.this.we.y + charr.this.any + charr.this.a;
        charr.this.call.y = charr.this.call.y + charr.this.any + charr.this.a;
        charr.this.rose.y = charr.this.rose.y + charr.this.any + charr.this.a;
        charr.this.acknowledge = var17;
        charr.this.mine = var18;
        charr.this.name = charr.this.which;
        charr.this.That = charr.this.call;
    }

    private Point This(Point var1, Point var2, Point var3, Point var4) {
        Point var5 = new Point(0, 0);
        double var6 = (double) ((var2.y - var1.y) * (var1.x - var3.x) - (var2.x - var1.x) * (var1.y - var3.y));
        double var8 = (double) ((var2.y - var1.y) * (var4.x - var3.x) - (var2.x - var1.x) * (var4.y - var3.y));
        var5.x = (int) ((double) var3.x + (double) (var4.x - var3.x) * var6 / var8);
        var5.y = (int) ((double) var3.y + (double) (var4.y - var3.y) * var6 / var8);
        return var5;
    }

    private int thing(int var1, int var2) {
        int var5 = (var1 - charr.this.name.x) * (var1 - charr.this.name.x) + (var2 - charr.this.name.y) * (var2 - charr.this.name.y);
        int var6 = (var1 - charr.this.That.x) * (var1 - charr.this.That.x) + (var2 - charr.this.That.y) * (var2 - charr.this.That.y);
        if (var5 < charr.this.s * charr.this.s) {
            return 1;
        } else {
            return var6 < charr.this.s * charr.this.s ? 2 : 0;
        }
    }

    private Point This(Point var1, Point var2, float var3) {
        var2.x -= var1.x;
        var2.y -= var1.y;
        double var4 = 0.0D;
        double var6 = 0.0D;
        Point var8 = new Point();
        double var9 = Math.sqrt((double) (var2.x * var2.x + var2.y * var2.y));
        if (var2.x == 0 && var2.y == 0) {
            return var1;
        } else {
            if (var2.x >= 0 && var2.y >= 0) {
                var4 = Math.asin((double) var2.y / var9);
            } else if (var2.x <= 0 && var2.y >= 0) {
                var4 = Math.asin((double) Math.abs(var2.x) / var9);
                ++var4;
            } else if (var2.x <= 0 && var2.y <= 0) {
                var4 = Math.asin((double) Math.abs(var2.y) / var9);
                var4 += 3.141592653589793D;
            } else if (var2.x >= 0 && var2.y <= 0) {
                var4 = Math.asin((double) var2.x / var9);
                var4 += 4.71238898038469D;
            }

            var4 = charr.this.This(var4);
            var6 = var4 + (double) var3;
            var6 = charr.this.thing(var6);
            var8.x = (int) Math.round(var9 * Math.cos(var6));
            var8.y = (int) Math.round(var9 * Math.sin(var6));
            var8.x += var1.x;
            var8.y += var1.y;
            return var8;
        }
    }

    private double This(double var1) {
        return var1 * 180.0D / 3.141592653589793D;
    }

    private double thing(double var1) {
        return var1 * 3.141592653589793D / 180.0D;
    }

    private double This(float var1, float var2, float var3, float var4) {
        float var5 = var1 - var3;
        float var6 = var2 - var4;
        return Math.sqrt((double) (var5 * var5 + var6 * var6));
    }

    public void This(floatt var1) {
        charr.this.word = var1;
        charr.this.and.setColor(charr.this.word.mine());
        if (TextUtils.isEmpty(charr.this.sweet)) {
            charr.this.sweet = charr.this.word.acknowledge();
        }

        charr.this.of(true);
    }

    public void This(String var1, boolean var2) {
        charr.this.darkness(var1);
        charr.this.of(var2);
    }

    private void of(boolean var1) {
        charr.this.This(charr.this.yet, charr.this.t, charr.this.ii, charr.this.What);
        if (var1) {
            charr.this.invalidate();
        }

    }

    public void thing(float var1) {
        if (var1 <= 1.0F) {
            var1 = 1.0F;
        } else if (var1 >= 2.5F && charr.this.word.i != charr.this.I) {
            var1 = 2.5F;
        }

        if (charr.this.What != var1) {
            charr.this.What = var1;
            charr.this.of(true);
        }

    }

    private void be() {
        charr.this.darkness(false);
    }

    private void darkness(boolean var1) {
        int var2 = charr.this.word.ii;
        int var3 = charr.this.word.name;
        if (charr.this.word.s > 40) {
            var2 = charr.this.word.ii + (charr.this.word.s - 40) / 2;
            var3 = charr.this.word.name + (charr.this.word.s - 40 - (charr.this.word.s - 40) / 2);
        }

        int var4 = charr.this.Juliet.x - charr.this.word.II - charr.this.word.a - charr.this.is.getWidth() / 2 - charr.this.method.getWidth() / 2;
        var4 = (int) ((float) var4 / charr.this.What);
        int var5 = charr.this.there.getWidth();
        int var6 = charr.this.there.getHeight();
        int var7 = var5 - charr.this.word.II - charr.this.word.a;
        int var8 = var6 - var2 - var3;
        byte var9 = 0;
        if (var8 < 33) {
            var9 = 33;
        }

        TextPaint var10 = new TextPaint();
        var10.setTypeface(charr.this.and.getTypeface());
        var10.setColor(charr.this.c);
        var10.setStrokeWidth(0.0F);
        var10.setStyle(Style.FILL);
        var10.setFakeBoldText(false);
        if (charr.this.This != 0 && charr.this.This != charr.this.c) {
            var10.setColor(charr.this.This);
            var10.setStyle(Style.STROKE);
            var10.setStrokeWidth((float) charr.this.word.By);
            var10.setFakeBoldText(true);
        }

        Rect var11 = new Rect();
        charr.this.This(var10, var9 == 0 ? var8 : var9, var11);
        HashMap var12 = new HashMap();
        int var13 = 1;
        int var14 = 0;
        int var15 = 0;

        int var16;
        Rect var17;
        for (var16 = 1; var16 <= charr.this.darkness().length(); ++var16) {
            var17 = new Rect();
            var10.getTextBounds(charr.this.darkness(), var15, var16, var17);
            if (var17.width() > var4) {
                var15 = var16 - 1;
                var12.put("" + var13, charr.this.darkness().substring(var14, var15));
                var14 = var15;
                --var16;
                ++var13;
            }

            if (var16 == charr.this.darkness().length()) {
                var12.put("" + var13, charr.this.darkness().substring(var14));
            }
        }

        var16 = 0;
        var17 = new Rect();

        int var18;
        for (var18 = 0; var18 < var12.size(); ++var18) {
            String var19 = (String) var12.get(Integer.toString(var18 + 1));
            if (var19 == null) {
                var19 = "";
            }

            var10.getTextBounds(var19, 0, var19.length(), var17);
            if (var17.width() > var16) {
                var16 = var17.width();
            }
        }

        boolean var58 = false;
        boolean var59 = false;
        int var60;
        if (charr.this.word.be) {
            Rect var20 = new Rect();
            var10.getTextBounds(charr.this.darkness(), 0, charr.this.darkness().length(), var20);
            var16 = var20.width();
            var18 = var16 > var7 ? var16 - var7 : 0;
            var60 = var20.height() > var8 ? var20.height() - var8 : 0;
        } else {
            var18 = var16 > var7 ? var16 - var7 : 0;
            var60 = var11.height() * var13 > var8 ? var11.height() * var13 - var8 : 0;
        }

        Bitmap var61 = Bitmap.createBitmap(var5, var6, Config.ARGB_8888);
        Canvas var21 = new Canvas();
        var21.drawColor(-16776961);
        var21.setBitmap(var61);
        var21.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        var21.drawBitmap(charr.this.there, new Rect(0, 0, charr.this.there.getWidth(), charr.this.there.getHeight()), new Rect(0, 0, var5, var6), (Paint) null);
        Bitmap var22 = Bitmap.createBitmap(var61, 0, 0, (int) charr.this.word.From, (int) charr.this.word.The);
        Bitmap var23 = Bitmap.createBitmap(var61, (int) charr.this.word.From, 0, var5 - (int) charr.this.word.From - (int) charr.this.word.Tempest, (int) charr.this.word.The);
        Bitmap var24 = Bitmap.createBitmap(var61, var5 - (int) charr.this.word.Tempest, 0, (int) charr.this.word.Tempest, (int) charr.this.word.The);
        Bitmap var25 = Bitmap.createBitmap(var61, 0, (int) charr.this.word.The, (int) charr.this.word.From, var6 - (int) charr.this.word.The - (int) charr.this.word.V);
        Bitmap var26 = Bitmap.createBitmap(var61, (int) charr.this.word.From, (int) charr.this.word.The, var5 - (int) charr.this.word.From - (int) charr.this.word.Tempest, var6 - (int) charr.this.word.The - (int) charr.this.word.V);
        Bitmap var27 = Bitmap.createBitmap(var61, var5 - (int) charr.this.word.Tempest, (int) charr.this.word.The, (int) charr.this.word.Tempest, var6 - (int) charr.this.word.The - (int) charr.this.word.V);
        Bitmap var28 = Bitmap.createBitmap(var61, 0, var6 - (int) charr.this.word.V, (int) charr.this.word.From, (int) charr.this.word.V);
        Bitmap var29 = Bitmap.createBitmap(var61, (int) charr.this.word.From, var6 - (int) charr.this.word.V, var5 - (int) charr.this.word.From - (int) charr.this.word.Tempest, (int) charr.this.word.V);
        Bitmap var30 = Bitmap.createBitmap(var61, var5 - (int) charr.this.word.Tempest, var6 - (int) charr.this.word.V, (int) charr.this.word.Tempest, (int) charr.this.word.V);
        var21 = null;
        var61.recycle();
        int var31 = (var23.getWidth() + var18) / var23.getWidth() + 1;
        int var32 = var23.getHeight() / var23.getHeight();
        int var33 = var23.getWidth() + var18;
        int var34 = var23.getHeight();
        Bitmap var35 = Bitmap.createBitmap(var33, var34, Config.ARGB_8888);
        Canvas var36 = new Canvas(var35);

        for (int var37 = 0; var37 < var31; ++var37) {
            var36.drawBitmap(var23, (float) (var37 * var23.getWidth()), 0.0F, (Paint) null);
        }

        var36 = null;
        var23.recycle();
        var31 = var25.getWidth() / var25.getWidth();
        var32 = (var25.getHeight() + var60) / var25.getHeight() + 1;
        var33 = var25.getWidth();
        var34 = var25.getHeight() + var60;
        Bitmap var62 = Bitmap.createBitmap(var33, var34, Config.ARGB_8888);
        Canvas var38 = new Canvas(var62);

        for (int var39 = 0; var39 < var31; ++var39) {
            for (int var40 = 0; var40 < var32; ++var40) {
                var38.drawBitmap(var25, (float) (var39 * var25.getWidth()), (float) (var40 * var25.getHeight()), (Paint) null);
            }
        }

        var38 = null;
        var25.recycle();
        var31 = var27.getWidth() / var27.getWidth() + 1;
        var32 = (var27.getHeight() + var60) / var27.getHeight() + 1;
        var33 = var27.getWidth();
        var34 = var27.getHeight() + var60;
        Bitmap var63 = Bitmap.createBitmap(var33, var34, Config.ARGB_8888);
        Canvas var64 = new Canvas(var63);

        for (int var41 = 0; var41 < var31; ++var41) {
            for (int var42 = 0; var42 < var32; ++var42) {
                var64.drawBitmap(var27, (float) (var41 * var27.getWidth()), (float) (var42 * var27.getHeight()), (Paint) null);
            }
        }

        var64 = null;
        var27.recycle();
        var31 = (var26.getWidth() + var18) / var26.getWidth() + 1;
        var32 = (var26.getHeight() + var60) / var26.getHeight() + 1;
        var33 = var26.getWidth() + var18;
        var34 = var26.getHeight() + var60;
        Bitmap var65 = Bitmap.createBitmap(var33, var34, Config.ARGB_8888);
        Canvas var66 = new Canvas(var65);

        for (int var43 = 0; var43 < var31; ++var43) {
            for (int var44 = 0; var44 < var32; ++var44) {
                var66.drawBitmap(var26, (float) (var43 * var26.getWidth()), (float) (var44 * var26.getHeight()), (Paint) null);
            }
        }

        var66 = null;
        var26.recycle();
        var31 = (var29.getWidth() + var18) / var29.getWidth() + 1;
        var32 = var29.getHeight() / var29.getHeight();
        var33 = var29.getWidth() + var18;
        var34 = var29.getHeight();
        Bitmap var67 = Bitmap.createBitmap(var33, var34, Config.ARGB_8888);
        Canvas var68 = new Canvas(var67);

        int var45;
        for (var45 = 0; var45 < var31; ++var45) {
            var68.drawBitmap(var29, (float) (var45 * var29.getWidth()), 0.0F, (Paint) null);
        }

        var68 = null;
        var29.recycle();
        var45 = var22.getWidth() + var35.getWidth() + var24.getWidth();
        int var46 = var22.getHeight() + var62.getHeight() + var28.getHeight();
        Bitmap var47 = Bitmap.createBitmap(var45, var46, Config.ARGB_8888);
        Canvas var48 = new Canvas(var47);
        var48.drawBitmap(var65, (float) var22.getWidth(), (float) var22.getHeight(), (Paint) null);
        var48.drawBitmap(var35, (float) var22.getWidth(), 0.0F, (Paint) null);
        var48.drawBitmap(var62, 0.0F, (float) var22.getHeight(), (Paint) null);
        var48.drawBitmap(var63, (float) (var22.getWidth() + var35.getWidth()), (float) var22.getHeight(), (Paint) null);
        var48.drawBitmap(var67, (float) var22.getWidth(), (float) (var22.getHeight() + var62.getHeight()), (Paint) null);
        var48.drawBitmap(var22, 0.0F, 0.0F, (Paint) null);
        var48.drawBitmap(var24, (float) (var22.getWidth() + var35.getWidth()), 0.0F, (Paint) null);
        var48.drawBitmap(var28, 0.0F, (float) (var22.getHeight() + var62.getHeight()), (Paint) null);
        var48.drawBitmap(var30, (float) (var22.getWidth() + var35.getWidth()), (float) (var22.getHeight() + var62.getHeight()), (Paint) null);
        var45 = var47.getWidth();
        var46 = var47.getHeight();
        Rect var49 = new Rect();
        var49.left = 0 + charr.this.word.II;
        var49.top = 0 + var2;
        var49.right = var45 - charr.this.word.a;
        var49.bottom = var46 - var3;
        Canvas var50 = new Canvas(var47);
        var50.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        FontMetrics var51 = var10.getFontMetrics();
        float var52 = var51.bottom - var51.top;
        float var53 = var52 / 2.0F - var51.bottom;
        float var54 = (float) var49.top + var53 * 2.0F + 4.0F;
        if (charr.this.word.be) {
            String var55 = charr.this.darkness();
            if (var55 == null) {
                var55 = "";
            }

            var10.getTextBounds(var55, 0, var55.length(), var17);
            int var56 = (var16 > var7 ? var16 : var7) / 2 - var17.width() / 2;
            if (charr.this.This != 0 && charr.this.This != charr.this.c) {
                var10.setColor(charr.this.This);
                var10.setStrokeWidth((float) charr.this.word.By);
                var10.setStyle(Style.STROKE);
                var10.setFakeBoldText(true);
                var50.drawText(var55, (float) (var49.left + var56), var54, var10);
            }

            var10.setColor(charr.this.c);
            var10.setStrokeWidth(0.0F);
            var10.setStyle(Style.FILL);
            var10.setFakeBoldText(false);
            var50.drawText(var55, (float) (var49.left + var56), var54, var10);
        } else {
            for (int var69 = 0; var69 < var12.size(); ++var69) {
                String var70 = (String) var12.get(Integer.toString(var69 + 1));
                if (var70 == null) {
                    var70 = "";
                }

                var10.getTextBounds(var70, 0, var70.length(), var17);
                int var57 = (var16 > var7 ? var16 : var7) / 2 - var17.width() / 2;
                if (charr.this.This != 0 && charr.this.This != charr.this.c) {
                    var10.setColor(charr.this.This);
                    var10.setStrokeWidth((float) charr.this.word.By);
                    var10.setStyle(Style.STROKE);
                    var10.setFakeBoldText(true);
                    var50.drawText(var70, (float) (var49.left + var57), var54 + (float) (var69 * var11.height()), var10);
                }

                var10.setColor(charr.this.c);
                var10.setStrokeWidth(0.0F);
                var10.setStyle(Style.FILL);
                var10.setFakeBoldText(false);
                var50.drawText(var70, (float) (var49.left + var57), var54 + (float) (var69 * var11.height()), var10);
            }
        }

        var48 = null;
        var50 = null;
        charr.this.yet = Bitmap.createBitmap(var47);
        var22.recycle();
        var35.recycle();
        var24.recycle();
        var62.recycle();
        var65.recycle();
        var63.recycle();
        var28.recycle();
        var67.recycle();
        var30.recycle();
        var47.recycle();
        charr.this.This(0, 0, (int) ((float) var45 * charr.this.What), (int) ((float) var46 * charr.this.What), charr.this.ii);
        if (charr.this.Hamlet) {
            charr.this.t.y = (int) ((float) charr.this.Juliet.y * charr.this.word.word[1]);
            charr.this.t.x = (int) ((float) charr.this.Juliet.x * charr.this.word.word[0] + (float) (charr.this.acknowledge / 2));
            charr.this.Hamlet = false;
        }

        if (var1) {
            byte var71 = 5;
            if (charr.this.acknowledge / 2 > charr.this.t.x) {
                charr.this.t.x = charr.this.acknowledge / 2;
            }

            if (charr.this.mine / 2 > charr.this.t.y) {
                charr.this.t.y = charr.this.mine / 2 + var71;
            }

            if (!charr.this.word.be) {
                if (charr.this.t.x + charr.this.acknowledge / 2 > charr.this.Juliet.x) {
                    charr.this.t.x = charr.this.Juliet.x - charr.this.acknowledge / 2 - var71;
                }

                if (charr.this.t.y + charr.this.mine / 2 > charr.this.Juliet.y) {
                    charr.this.t.y = charr.this.Juliet.y - charr.this.mine / 2 - var71;
                }
            } else if (charr.this.t.x - charr.this.acknowledge / 2 > charr.this.Juliet.x) {
            }
        }

        charr.this.This(charr.this.yet, charr.this.t, charr.this.ii, charr.this.What);
    }

    private float This(TextPaint var1, int var2, Rect var3) {
        float var4 = 0.0F;
        boolean var5 = false;
        String var6 = "旁j";

        while (true) {
            var1.setTextSize(var4);
            var1.getTextBounds(var6, 0, var6.length(), var3);
            int var7 = var3.height();
            if (var7 > var2) {
                --var4;
                var1.setTextSize(var4);
                var1.getTextBounds(var6, 0, var6.length(), var3);
                charr.this.other = var4;
                return var4;
            }

            ++var4;
        }
    }

    public void thing(String var1) {
        charr.this.sweet = var1;
        charr.this.k.set(0, 0);
        if (charr.this.word.i == charr.this.I) {
            charr.this.and.setTextSize(24.0F);
            int var2 = (int) charr.this.and.measureText(var1);
            int var3 = (int) ((float) charr.this.yet.getWidth() * charr.this.word.From().width());
            int var4 = (int) ((float) var3 * charr.this.What);
            float var5 = charr.this.What;
            int var6 = var2 + 50;
            if (var4 <= var6) {
                float var7 = (float) (((double) charr.this.Romeo.widthPixels - 100.0D) / (double) var3);

                for (int var8 = var4; var8 < var6; var8 = (int) ((float) var3 * var5)) {
                    var5 += 0.2F;
                    if (var5 >= var7) {
                        var5 = var7;
                        break;
                    }
                }

                charr.this.thing(var5);
            }
        } else if (charr.this.word.thiss) {
            charr.this.darkness(charr.this.II);
        }

        charr.this.invalidate();
    }

    public float acknowledge() {
        return charr.this.ii;
    }

    @SuppressLint("WrongConstant")
    private void thing(String var1, boolean var2) {
        charr.this.k.set(0, 0);

        try {
            charr.this.p = var1;
            Typeface var3 = forr.This(var1);
            if (null != var3) {
                charr.this.and.setTypeface(var3);
            } else {
                charr.this.p = null;
                charr.this.and.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            }

            if (var2) {
                if (charr.this.word.thiss) {
                    charr.this.be();
                }

                charr.this.invalidate();
            }
        } catch (Exception var4) {
            charr.this.p = null;
            charr.this.thing(var2);
            var4.printStackTrace();
        }

    }

    public void of(String var1) {
        charr.this.thing(var1, true);
    }

    @SuppressLint("WrongConstant")
    public void thing(boolean var1) {
        charr.this.p = null;
        charr.this.and.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        if (var1) {
            if (charr.this.word.thiss) {
                charr.this.be();
            }

            charr.this.invalidate();
        }

    }

    public String mine() {
        return charr.this.p;
    }

    public int From() {
        return charr.this.c;
    }

    public Point The() {
        return charr.this.t;
    }

    public float Tempest() {
        return charr.this.What;
    }

    public int V() {
        return charr.this.This;
    }

    public void i() {
        charr.this.g = false;
        charr.this.h.removeCallbacks(charr.this.f);
        charr.this.madness();
        if (null != charr.this.and) {
            charr.this.and.reset();
        }

    }

    private void madness() {
        charr.this.thisss();
    }

    public void This(charr.iff var1) {
        charr.this.q = var1;
    }

    public interface iff {
        void This(charr var1);
    }

    public interface doo {
        void This(charr var1);
    }
}
