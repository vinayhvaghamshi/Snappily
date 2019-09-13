package com.rd.vecore.ifff;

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
import android.graphics.drawable.Drawable;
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
import android.util.SparseArray;
import android.view.View;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.RdVECore;
import com.rd.vecore.models.caption.FrameInfo;
import com.rd.vecore.models.caption.TimeArray;
import com.rd.vecore.models.caption.CaptionObject.CaptionType;
import com.rd.vecore.utils.dooo.neww;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

@SuppressLint("ViewConstructor")
public class doo extends View {
    private final float acknowledge = 2.8F;
    private final float mine = 0.8F;
    private final int From = 125;
    public static final int This = "aatext_sample".hashCode();
    private int The;
    private int Tempest;
    private int V;
    private int i;
    private int Though;
    private int thiss;
    private Matrix be;
    private Matrix madness;
    private int yet = 0;
    private PointF there = new PointF();
    private PointF is = new PointF();
    private Bitmap method;
    private Bitmap in;
    private Paint t = new Paint();
    private Point Hamlet = new Point(0, 0);
    private boolean II;
    private boolean ii;
    private float What;
    private float s = 1.0F;
    private int a;
    private int name;
    private Point That;
    private Point which;
    private Point we;
    private Point call;
    private Point rose;
    private Point By;
    private int any;
    private int other;
    private float word = 28.0F;
    private int would = 1000;
    private int smell = 0;
    private int as = 0;
    private String sweet = "Add captions";
    private DisplayMetrics Romeo;
    private TextPaint and = new TextPaint();
//    private AdvTextView and = new AdvTextView();
    private Point Juliet;
    private boolean b = false;
    private final int c = -2147483648;
    private int d;
    private int e = 255;
    private int f = 255;
    private ArrayList<PointF> g = new ArrayList<>();
    private CaptionType h;
    private float j;
    private int k = 0;
    private boolean l = false;
    private boolean m = false;
    private boolean n = false;
    private float o = -0.3F;
    private com.rd.vecore.ifff.doo.dooo p;
    private Alignment q;
    private RectF r;
    public SparseArray<FrameInfo> thing;
    public ArrayList<TimeArray> of;
    private int u;
    private int v;
    private float w;
    public boolean darkness;
    public boolean I;
    private String x;
    private Runnable y;
    private boolean z;
    private Handler A;
    private String B;
    private Paint C;
    private Point D;
    private HashMap<Long, Bitmap> E;
    private HashMap<Long, Bitmap> F;
    private int G;
    private int H;
    private Point J;
    private Rect K;
    private int L;
    private PointF M;
    private Rect N;
    private int O;
    private String P;

    public List<PointF> This() {
        doo.this.g.clear();
        PointF var1 = new PointF(doo.this.we);
        int var2 = doo.this.Though;
        int var3 = doo.this.thiss;
        var1.offset((float) var2, (float) var3);
        PointF var4 = new PointF(doo.this.By);
        var4.offset((float) var2, (float) var3);
        PointF var5 = new PointF(doo.this.rose);
        var5.offset((float) var2, (float) var3);
        PointF var6 = new PointF(doo.this.call);
        var6.offset((float) var2, (float) var3);
        doo.this.g.add(var1);
        doo.this.g.add(var4);
        doo.this.g.add(var5);
        doo.this.g.add(var6);
        return doo.this.g;
    }

    public void This(com.rd.vecore.ifff.doo.dooo var1) {
        doo.this.p = var1;
    }

    public doo(Context var1, float var2, String var3, int var4, String var5, float var6, Point var7, Point var8, int var9, int var10, String var11, int var12, RectF var13, boolean var14, boolean var15, SparseArray<FrameInfo> var16, ArrayList<TimeArray> var17, CaptionType var18, PointF var19, Rect var20, int var21, Rect var22, int var23, Alignment var24, Rect var25, int var26, int var27, float var28, boolean var29, boolean var30, boolean var31) {
        super(var1);
        doo.this.p = com.rd.vecore.ifff.doo.dooo.STATE_PREVIEW;
        doo.this.q = Alignment.ALIGN_CENTER;
        doo.this.r = new RectF(0.01F, 0.01F, 0.99F, 0.99F);
        doo.this.thing = new SparseArray<>();
        doo.this.of = new ArrayList<>();
        doo.this.v = 1000;
        doo.this.w = 1.0F;
        doo.this.darkness = false;
        doo.this.I = false;
        doo.this.x = com.rd.vecore.ifff.doo.class.getName();
        doo.this.y = new Runnable() {
            public void run() {
                doo.this.A.removeCallbacks(this);
                doo.this.smell = doo.this.smell + doo.this.as;
                if (null != doo.this.of) {
                    int var1 = doo.this.as;
                    int var2 = doo.this.smell;
                    int var3 = var2;
                    int var4 = doo.this.of.size();
                    int var5;
                    int var7;
                    int var9;
                    TimeArray var13;
                    int var14;
                    if (var4 == 2) {
                        var5 = ((TimeArray) doo.this.of.get(0)).getDuration();
                        if (var2 > var5) {
                            var13 = (TimeArray) doo.this.of.get(1);
                            var7 = var13.getDuration();
                            var14 = 0;
                            boolean var15 = false;

                            while (true) {
                                var9 = var2 - var7 * var14;
                                if (var9 <= var7) {
                                    var3 = var9 + var5;
                                    if (var3 >= doo.this.v) {
                                        var3 %= doo.this.v;
                                    }
                                    break;
                                }

                                ++var14;
                            }
                        }
                    } else if (var4 == 3) {
                        var5 = ((TimeArray) doo.this.of.get(0)).getDuration();
                        var13 = (TimeArray) doo.this.of.get(2);
                        if (var2 > var5) {
                            var7 = doo.this.would - var13.getDuration();
                            if (var2 > var7) {
                                var14 = var2 - var7;
                                var3 = var13.getBegin() + var14;
                            } else {
                                TimeArray var8 = (TimeArray) doo.this.of.get(1);
                                var9 = var8.getDuration();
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
                    } else if (var2 > doo.this.v) {
                        var5 = 1;
                        int var6 = doo.this.v + var1;

                        while (true) {
                            var6 = var2 - doo.this.v * var5;
                            if (var6 <= doo.this.v) {
                                var3 = var6;
                                break;
                            }

                            ++var5;
                        }
                    }

                    FrameInfo var12 = neww.This(var3, doo.this.thing, doo.this.of, true, 0);
                    if (null != var12) {
                        doo.this.A.removeMessages(125);
                        doo.this.A.obtainMessage(125, var12.path).sendToTarget();
                    }
                }

            }
        };
        doo.this.z = false;
        doo.this.A = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                switch (var1.what) {
                    case 125:
                        doo.this.This((String) var1.obj, true);
                        doo.this.A.removeCallbacks(doo.this.y);
                        doo.this.z = true;
                        doo.this.A.postDelayed(doo.this.y, (long) doo.this.as);
                    default:
                }
            }
        };
        doo.this.B = null;
        doo.this.C = new Paint();
        doo.this.D = new Point();
        doo.this.E = new HashMap();
        doo.this.F = new HashMap();
        doo.this.G = 100;
        doo.this.H = 50;
        doo.this.K = new Rect(2, 2, 100, 100);
        doo.this.L = 10;
        doo.this.M = null;
        doo.this.N = new Rect();
        doo.this.O = 0;
        doo.this.P = null;
        doo.this.darkness = var14;
        doo.this.I = var15;
        doo.this.q = var24;
        doo.this.h = var18;
        doo.this.Romeo = CoreUtils.getMetrics();
        doo.this.k = var10;
        doo.this.Juliet = var7;
        doo.this.s = var6;
        doo.this.d = var4;
        doo.this.e = var26;
        doo.this.f = var27;
        doo.this.j = var28;
        doo.this.l = var29;
        doo.this.m = var30;
        doo.this.n = var31;
        doo.this.and.setTextSize((float) var9);
        doo.this.and.setAntiAlias(true);
        doo.this.t.setAntiAlias(true);
        doo.this.a = 0;
        doo.this.name = 0;
        doo.this.This(true, var12, var13, var16, var17, var14, var15, var19, var20, var21, var22, var23, var25, var6);
        doo.this.darkness(var11);
        doo.this.thing(var5, false);
        doo.this.This(var8);
        doo.this.This(doo.this.method, doo.this.Hamlet, doo.this.What, doo.this.s);
        doo.this.This(var2);
        doo.this.ii = false;
        doo.this.thing(var3);
        doo.this.ii = true;
    }

    public void This(Point var1) {
        if (!var1.equals(doo.this.Hamlet.x, doo.this.Hamlet.y)) {
            doo.this.Hamlet = var1;
        }

    }

    public void This(int var1, int var2) {
        doo.this.Hamlet.offset(var1, var2);
        doo.this.I(true);
    }

    public void thing(Point var1) {
        doo.this.Hamlet = var1;
        doo.this.I(true);
    }

    private void I(float var1) {
        if (doo.this.What != var1) {
            doo.this.What = var1;
        }

    }

    public void This(Alignment var1) {
        doo.this.q = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void This(boolean var1) {
        doo.this.n = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void thing(boolean var1) {
        doo.this.m = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void of(boolean var1) {
        doo.this.l = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void This(float var1) {
        doo.this.I(var1);
        doo.this.This(doo.this.method, doo.this.Hamlet, doo.this.What, doo.this.s);
        doo.this.invalidate();
    }

    public void This(boolean var1, int var2, RectF var3, SparseArray<FrameInfo> var4, ArrayList<TimeArray> var5, boolean var6, boolean var7, PointF var8, Rect var9, int var10, Rect var11, int var12, Rect var13, float var14) {
        doo.this.w = var14;
        doo.this.O = var12;
        doo.this.darkness = var6;
        doo.this.I = var7;
        doo.this.u = var2;
        doo.this.M = var8;
        doo.this.r = var3;
        doo.this.K = var9;
        doo.this.L = var10;
        doo.this.N = var11;
        doo.this.G = var13.width();
        doo.this.H = var13.height();
        if (null == doo.this.thing) {
            doo.this.thing = new SparseArray<>();
        } else {
            doo.this.thing.clear();
        }

        int var15;
        int var16;
        if (null != var4) {
            var15 = var4.size();

            for (var16 = 0; var16 < var15; ++var16) {
                doo.this.thing.append(var16, var4.valueAt(var16));
            }
        }

        if (null == doo.this.of) {
            doo.this.of = new ArrayList<>();
        } else {
            doo.this.of.clear();
        }

        if (null != var5) {
            var15 = var5.size();

            for (var16 = 0; var16 < var15; ++var16) {
                doo.this.of.add(var5.get(var16));
            }
        }

        if (null != var5 && var5.size() > 0) {
            doo.this.v = ((TimeArray) var5.get(var5.size() - 1)).getEnd();
        } else {
            doo.this.v = 0;
        }

        if (!var1) {
            if (null != doo.this.thing && doo.this.thing.size() > 0) {
                doo.this.This(((FrameInfo) doo.this.thing.valueAt(0)).path, true);
            }

            doo.this.z = false;
            doo.this.A.removeCallbacks(doo.this.y);
        }

        doo.this.smell = 0;
        boolean var18 = true;
        if (doo.this.h == CaptionType.special) {
            doo.this.I(var18);

            try {
                doo.this.as = ((FrameInfo) var4.valueAt(1)).time - ((FrameInfo) var4.valueAt(0)).time;
            } catch (Exception var17) {
                var17.printStackTrace();
                doo.this.as = 100;
            }

            if (var18) {
                doo.this.A.obtainMessage(125, ((FrameInfo) var4.valueAt(0)).path).sendToTarget();
            }
        } else if (var4.size() > 0) {
            if (var6) {
                doo.this.darkness(((FrameInfo) var4.valueAt(0)).path);
            } else {
                doo.this.This(((FrameInfo) var4.valueAt(0)).path, var18);
            }
        }

    }

    public void This(int var1, RectF var2, SparseArray<FrameInfo> var3, ArrayList<TimeArray> var4, boolean var5, boolean var6, PointF var7, Rect var8, int var9, Rect var10, int var11, Rect var12, float var13) {
        doo.this.This(false, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
    }

    private void darkness(String var1) {
        if (!TextUtils.equals(doo.this.B, var1) || TextUtils.isEmpty(doo.this.B)) {
            doo.this.B = var1;
            if (null != doo.this.method && !doo.this.method.isRecycled()) {
                doo.this.method.recycle();
                doo.this.method = null;
                if (null != doo.this.in && !doo.this.in.isRecycled()) {
                    doo.this.in.recycle();
                    doo.this.in = null;
                }
            }

            if (!TextUtils.isEmpty(var1)) {
                doo.this.method = BitmapFactory.decodeFile(var1);
            } else {
                Log.e(doo.this.x, "drawFrame pic is null");
            }

            if (null == doo.this.method) {
                GradientDrawable var2 = new GradientDrawable();
                var2.setColor(0);
                var2.setCornerRadius(5.0F);
                if (doo.this.b) {
                    var2.setStroke(5, Color.parseColor("#85B0E9"));
                } else {
                    var2.setStroke(5, 0);
                }

                doo.this.method = doo.this.This(var2, 400, 60);
            }

            doo.this.in = Bitmap.createBitmap(doo.this.method);
        }

    }

    private Bitmap This(Drawable var1, int var2, int var3) {
        @SuppressLint("WrongConstant") Bitmap var4 = Bitmap.createBitmap(var2, var3, var1.getOpacity() != -1 ? Config.ARGB_8888 : Config.RGB_565);
        Canvas var5 = new Canvas(var4);
        var1.setBounds(0, 0, var2, var3);
        var1.draw(var5);
        return var4;
    }

    protected void onDraw(Canvas var1) {
        doo.this.This(var1);
    }

    private boolean mine() {
        return doo.this.darkness;
    }

    @SuppressLint("ResourceType")
    private void This(Canvas var1) {
        doo.this.From();
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        doo.this.t.setARGB(255, 138, 43, 226);
        doo.this.t.setStrokeWidth(1.0F);
        doo.this.t.setColor(-1);
        if (doo.this.b && doo.this.O == This) {
            var1.drawLine((float) doo.this.we.x, (float) doo.this.we.y, (float) doo.this.call.x, (float) doo.this.call.y, doo.this.t);
            var1.drawLine((float) doo.this.call.x, (float) doo.this.call.y, (float) doo.this.rose.x, (float) doo.this.rose.y, doo.this.t);
            var1.drawLine((float) doo.this.rose.x, (float) doo.this.rose.y, (float) doo.this.By.x, (float) doo.this.By.y, doo.this.t);
            var1.drawLine((float) doo.this.By.x, (float) doo.this.By.y, (float) doo.this.we.x, (float) doo.this.we.y, doo.this.t);
        }

        if (null != doo.this.method && !doo.this.method.isRecycled()) {
            boolean var2 = true;
            boolean var3 = true;
            boolean var4 = doo.this.mine();
            int var39;
            int var40;
            if (var4) {
                var39 = doo.this.method.getWidth();
                var40 = doo.this.method.getHeight();
            } else {
                var39 = doo.this.G;
                var40 = doo.this.H;
            }

            Bitmap var5 = Bitmap.createBitmap(var39, var40, Config.ARGB_8888);
            Canvas var6 = new Canvas();
            var6.setBitmap(var5);
            var6.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            var6.drawBitmap(doo.this.method, new Rect(0, 0, doo.this.method.getWidth(), doo.this.method.getHeight()), new Rect(50, 0, var39-10, var40), (Paint) null);
            RectF var7 = doo.this.r;
            if (null != var7) {
                int var8 = (int) ((float) var39 * var7.left);
                int var9 = (int) ((float) var40 * var7.top);
                int var10 = (int) ((float) var39 * var7.right);
                int var11 = (int) ((float) var40 * var7.bottom);
                Point var12 = new Point(var8, var9);
                Point var13 = new Point(var10, var9);
                Point var14 = new Point(var10, var11);
                Point var15 = new Point(var8, var11);
                Point var16 = doo.this.This(var15, var13, var12, var14);
                var6.translate((float) var16.x, (float) var16.y);
                doo.this.This(doo.this.The, doo.this.Tempest, doo.this.Hamlet.x - doo.this.The / 2, doo.this.Hamlet.y - doo.this.Tempest / 2);
                var1.drawBitmap(var5, doo.this.be, doo.this.t);
                doo.this.E.put(System.currentTimeMillis(), var5);
                if (!TextUtils.isEmpty(doo.this.sweet) && !doo.this.darkness) {
                    byte var17 = 5;
                    var8 = (int) ((float) var8 * doo.this.s) - var17;
                    var10 = (int) ((float) var10 * doo.this.s) + var17;
                    var9 = (int) ((float) var9 * doo.this.s) - var17;
                    var11 = (int) ((float) var11 * doo.this.s) + var17;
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
                    var27.drawColor(doo.this.getResources().getColor(17170432));
                    var27.setBitmap(var26);
                    var16 = doo.this.This(var23, var20, var19, var22);
                    int var28 = var20.x - var19.x;
                    int var29 = var22.y - var20.y;
                    int var30 = var17 + var19.y;
                    boolean var31;
                    if (doo.this.O != This) {
                        if (!doo.this.D.equals(var23.x, var23.y)) {
                            doo.this.D.set(var23.x, var23.y);
                            doo.this.thing(var28, var29);
                        }

                        var31 = false;
                        boolean var32 = false;
                        StaticLayout var33;
                        if (doo.this.h == CaptionType.special) {
                            if (doo.this.j > 0.0F) {
                                doo.this.and.setColor(doo.this.k);
                                doo.this.and.setStrokeWidth(doo.this.j);
                                doo.this.and.setStyle(Style.FILL_AND_STROKE);
                                doo.this.and.setFakeBoldText(true);
                                var33 = new StaticLayout(doo.this.sweet, doo.this.and, var28, doo.this.q, 1.0F, 0.0F, false);
                                var27.translate(0.0F, (float) ((var29 - var33.getHeight()) / 2));
                                var33.draw(var27);
                                var31 = true;
                            }
                        } else {
                            if (doo.this.n) {
                                var32 = true;
                                doo.this.and.setColor(-2147483648);
                                doo.this.and.setStyle(Style.FILL_AND_STROKE);
                                if (doo.this.m) {
                                    doo.this.and.setTextSkewX(doo.this.o);
                                } else {
                                    doo.this.and.setTextSkewX(0.0F);
                                }

                                if (doo.this.k != 0) {
                                    if (doo.this.l) {
                                        doo.this.and.setStrokeWidth(doo.this.j + 1.0F);
                                    } else {
                                        doo.this.and.setStrokeWidth(doo.this.j);
                                    }
                                } else if (doo.this.l) {
                                    doo.this.and.setStrokeWidth(1.0F);
                                } else {
                                    doo.this.and.setStyle(Style.FILL);
                                    doo.this.and.setStrokeWidth(0.0F);
                                }

                                var33 = new StaticLayout(doo.this.sweet, doo.this.and, var28, doo.this.q, 1.0F, 0.0F, false);
                                var27.translate(2.0F, (float) ((var29 - var33.getHeight()) / 2 + 2));
                                var33.draw(var27);
                            }

                            if (doo.this.k != 0) {
                                doo.this.and.setColor(doo.this.k);
                                doo.this.and.setAlpha(doo.this.f);
                                if (doo.this.m) {
                                    doo.this.and.setTextSkewX(doo.this.o);
                                } else {
                                    doo.this.and.setTextSkewX(0.0F);
                                }

                                if (doo.this.l) {
                                    doo.this.and.setStrokeWidth(doo.this.j + 1.0F);
                                } else {
                                    doo.this.and.setStrokeWidth(doo.this.j);
                                }

                                doo.this.and.setFakeBoldText(true);
                                doo.this.and.setStyle(Style.STROKE);
                                var33 = new StaticLayout(doo.this.sweet, doo.this.and, var28, doo.this.q, 1.0F, 0.0F, false);
                                if (var32) {
                                    var27.translate(-2.0F, -2.0F);
                                } else {
                                    var27.translate(0.0F, (float) ((var29 - var33.getHeight()) / 2));
                                }

                                var33.draw(var27);
                                var31 = true;
                            }
                        }

                        if (doo.this.l) {
                            doo.this.and.setStrokeWidth(1.0F);
                            doo.this.and.setStyle(Style.FILL_AND_STROKE);
                        } else {
                            doo.this.and.setStrokeWidth(0.0F);
                            doo.this.and.setStyle(Style.FILL);
                        }

                        doo.this.and.setColor(doo.this.d);
                        doo.this.and.setAlpha(doo.this.e);
                        if (doo.this.m) {
                            doo.this.and.setTextSkewX(doo.this.o);
                        } else {
                            doo.this.and.setTextSkewX(0.0F);
                        }

                        doo.this.and.setFakeBoldText(true);
                        var33 = new StaticLayout(doo.this.sweet, doo.this.and, var28, doo.this.q, 1.0F, 0.0F, false);
                        if (var32) {
                            if (!var31) {
                                var27.translate(-2.0F, -2.0F);
                            }
                        } else if (!var31) {
                            var27.translate(0.0F, (float) ((var29 - var33.getHeight()) / 2));
                        }

                        var33.draw(var27);
                    } else {
                        if (!doo.this.D.equals(var23.x, var23.y)) {
                            doo.this.D.set(var23.x, var23.y);
                            doo.this.word = (float) doo.this.This(doo.this.sweet, doo.this.and, var28, var29);
                        }

                        doo.this.and.setTextSize(doo.this.word);
                        FontMetrics var41 = doo.this.and.getFontMetrics();
                        float var42 = Math.abs(var41.ascent) + Math.abs(var41.descent);
                        float var43 = 0.5F + Math.abs(var41.descent) / var42;
                        int var34 = (int) ((float) var29 * var43);
                        int var35 = var29 / 2;
                        int var36 = (int) ((float) var34 + Math.abs(var41.descent) - var42 / 2.0F);
                        int var37 = (int) ((float) var16.x - doo.this.and.measureText(doo.this.sweet) / 2.0F);
                        int var38 = var30 + var34 - (var36 - var35);
                        if (doo.this.n) {
                            doo.this.and.setColor(-2147483648);
                            doo.this.and.setStyle(Style.FILL_AND_STROKE);
                            if (doo.this.k != 0) {
                                if (doo.this.l) {
                                    doo.this.and.setStrokeWidth(doo.this.j + 1.0F);
                                } else {
                                    doo.this.and.setStrokeWidth(doo.this.j);
                                }
                            } else if (doo.this.l) {
                                doo.this.and.setStrokeWidth(1.0F);
                            } else {
                                doo.this.and.setStyle(Style.FILL);
                                doo.this.and.setStrokeWidth(0.0F);
                            }

                            var27.drawText(doo.this.sweet, (float) (var37 + 2), (float) (var38 + 2), doo.this.and);
                        }

                        if (doo.this.k != 0) {
                            doo.this.and.setColor(doo.this.k);
                            doo.this.and.setAlpha(doo.this.f);
                            if (doo.this.m) {
                                doo.this.and.setTextSkewX(doo.this.o);
                            } else {
                                doo.this.and.setTextSkewX(0.0F);
                            }

                            if (doo.this.l) {
                                doo.this.and.setStrokeWidth(doo.this.j + 1.0F);
                            } else {
                                doo.this.and.setStrokeWidth(doo.this.j);
                            }

                            doo.this.and.setStyle(Style.STROKE);
                            doo.this.and.setFakeBoldText(true);
                            if (doo.this.j > 0.0F) {
                                var27.drawText(doo.this.sweet, (float) var37, (float) var38, doo.this.and);
                            }
                        } else if (doo.this.j > 0.0F) {
                            doo.this.and.setColor(doo.this.k);
                            doo.this.and.setAlpha(doo.this.f);
                            if (doo.this.m) {
                                doo.this.and.setTextSkewX(doo.this.o);
                            } else {
                                doo.this.and.setTextSkewX(0.0F);
                            }

                            if (doo.this.l) {
                                doo.this.and.setStrokeWidth(doo.this.j + 1.0F);
                            } else {
                                doo.this.and.setStrokeWidth(doo.this.j);
                            }

                            doo.this.and.setStyle(Style.STROKE);
                            doo.this.and.setFakeBoldText(true);
                            var27.drawText(doo.this.sweet, (float) var37, (float) var38, doo.this.and);
                        }

                        if (doo.this.l) {
                            doo.this.and.setStrokeWidth(1.0F);
                            doo.this.and.setStyle(Style.FILL_AND_STROKE);
                        } else {
                            doo.this.and.setStrokeWidth(0.0F);
                            doo.this.and.setStyle(Style.FILL);
                        }

                        doo.this.and.setColor(doo.this.d);
                        doo.this.and.setAlpha(doo.this.e);
                        if (doo.this.m) {
                            doo.this.and.setTextSkewX(doo.this.o);
                        } else {
                            doo.this.and.setTextSkewX(0.0F);
                        }

                        doo.this.and.setFakeBoldText(true);
                        var27.drawText(doo.this.sweet, (float) var37, (float) var38, doo.this.and);
                    }

                    var27.save();
                    doo.this.madness = new Matrix();
                    doo.this.madness.setScale(1.0F, 1.0F);
                    doo.this.madness.postTranslate((float) (doo.this.any + doo.this.a + var8), (float) (doo.this.other + doo.this.name + var9));
                    doo.this.madness.postRotate(doo.this.What % 360.0F, (float) (doo.this.getWidth() / 2), (float) (doo.this.getHeight() / 2));
                    var31 = doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_PREVIEW || doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_SAVE_TEXT;
                    if (var31) {
                        var1.drawBitmap(var26, doo.this.madness, doo.this.t);
                    }

                    doo.this.F.put(System.currentTimeMillis() - (long) var26.hashCode(), var26);
                }
            }

        } else {
            Log.e("mOriginalBitmap...", "no has mOriginalBitmap.... ");
        }
    }

    private void thing(int var1, int var2) {
        int var3 = (int) (doo.this.word + 100.0F);

        for (StaticLayout var4 = null; var3 > 3; var3 -= 2) {
            doo.this.and.setTextSize((float) var3);
            var4 = new StaticLayout(doo.this.sweet, doo.this.and, var1, Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
            if (var4.getHeight() <= var2) {
                break;
            }
        }

        doo.this.word = (float) var3;
    }

    private void From() {
        Iterator var1;
        Entry var2;
        Bitmap var3;
        if (doo.this.E.size() > 0) {
            for (var1 = doo.this.E.entrySet().iterator(); var1.hasNext(); doo.this.E.remove(var2.getKey())) {
                var2 = (Entry) var1.next();
                var3 = (Bitmap) var2.getValue();
                if (null != var3) {
                    if (!var3.isRecycled()) {
                        var3.recycle();
                    }

                    var3 = null;
                }
            }

            doo.this.E.clear();
        }

        if (doo.this.F.size() > 0) {
            for (var1 = doo.this.F.entrySet().iterator(); var1.hasNext(); doo.this.F.remove(var2.getKey())) {
                var2 = (Entry) var1.next();
                var3 = (Bitmap) var2.getValue();
                if (null != var3) {
                    if (!var3.isRecycled()) {
                        var3.recycle();
                    }

                    var3 = null;
                }
            }

            doo.this.F.clear();
        }

    }

    private int This(String var1, Paint var2, int var3, int var4) {
        int var5 = 150;
        doo.this.and.setAntiAlias(true);

        while (var5 > 3) {
            doo.this.and.setTextSize((float) var5);
            FontMetrics var6 = doo.this.and.getFontMetrics();
            int var7 = (int) (Math.abs(var6.ascent) + Math.abs(var6.descent));
            if (doo.this.and.measureText(var1) + 10.0F < (float) var3 && var7 < var4 || var5 <= 3) {
                break;
            }

            var5 -= 3;
        }

        return var5;
    }

    public void This(String var1) {
        Bitmap var2 = Bitmap.createBitmap(doo.this.getWidth(), doo.this.getHeight(), Config.ARGB_8888);
        Canvas var3 = new Canvas(var2);
        doo.this.This(var3);
        neww.This(var2, var1, true);
        var2.recycle();
        var2 = null;
    }

    public String thing() {
        return doo.this.sweet;
    }

    private void This(int var1, int var2, int var3, int var4) {
        int var5 = var1 + doo.this.a * 2;
        int var6 = var2 + doo.this.name * 2;
        int var7 = var3 - doo.this.a;
        int var8 = var4 - doo.this.name;
        doo.this.V = var5;
        doo.this.i = var6;
        doo.this.Though = var7;
        doo.this.thiss = var8;
        int var9 = doo.this.a;
        int var10 = doo.this.name;
        int var11 = doo.this.Though + doo.this.V;
        int var12 = doo.this.thiss + doo.this.i;
        if (null != doo.this.Juliet) {
            if (var11 < var9) {
                doo.this.Though = var9 - doo.this.V;
            }

            if (var12 < var10) {
                doo.this.thiss = var12 - doo.this.i;
            }

            if (doo.this.Though > doo.this.Juliet.x - var9) {
                doo.this.Though = doo.this.Juliet.x - var9;
            }

            if (doo.this.thiss > doo.this.Juliet.y - var10) {
                doo.this.thiss = doo.this.Juliet.y - var10;
            }
        }

        doo.this.Hamlet.x = doo.this.Though + doo.this.V / 2;
        doo.this.Hamlet.y = doo.this.thiss + doo.this.i / 2;
        doo.this.layout(doo.this.Though, doo.this.thiss, doo.this.Though + doo.this.V, doo.this.thiss + doo.this.i);
    }

    private void This(Bitmap var1, Point var2, float var3, float var4) {
        doo.this.method = var1;
        doo.this.Hamlet = var2;
        doo.this.What = var3;
        boolean var5 = true;
        boolean var6 = true;

        int var9;
        int var10;
        try {
            if (doo.this.mine()) {
                var9 = (int) ((float) doo.this.method.getWidth() * var4);
                var10 = (int) ((float) doo.this.method.getHeight() * var4);
            } else {
                var9 = (int) ((float) doo.this.G * var4);
                var10 = (int) ((float) doo.this.H * var4);
            }
        } catch (Exception var8) {
            var9 = 100;
            var10 = 50;
        }

        doo.this.This(0, 0, var9, var10, var3);
        doo.this.be = new Matrix();
        doo.this.be.setScale(var4, var4);
        doo.this.be.postRotate(var3 % 360.0F, (float) (var9 / 2), (float) (var10 / 2));
        doo.this.be.postTranslate((float) (doo.this.any + doo.this.a), (float) (doo.this.other + doo.this.name));
        doo.this.This(doo.this.The, doo.this.Tempest, doo.this.Hamlet.x - doo.this.The / 2, doo.this.Hamlet.y - doo.this.Tempest / 2);
    }

    private void This(int var1, int var2, int var3, int var4, float var5) {
        Point var6 = new Point(var1, var2);
        Point var7 = new Point(var3, var2);
        Point var8 = new Point(var3, var4);
        Point var9 = new Point(var1, var4);
        doo.this.J = new Point((var1 + var3) / 2, (var2 + var4) / 2);
        doo.this.we = doo.this.This(doo.this.J, var6, var5);
        doo.this.call = doo.this.This(doo.this.J, var7, var5);
        doo.this.rose = doo.this.This(doo.this.J, var8, var5);
        doo.this.By = doo.this.This(doo.this.J, var9, var5);
        boolean var10 = false;
        boolean var11 = false;
        int var12 = doo.this.we.x;
        int var13 = doo.this.we.x;
        if (doo.this.call.x > var12) {
            var12 = doo.this.call.x;
        }

        if (doo.this.rose.x > var12) {
            var12 = doo.this.rose.x;
        }

        if (doo.this.By.x > var12) {
            var12 = doo.this.By.x;
        }

        if (doo.this.call.x < var13) {
            var13 = doo.this.call.x;
        }

        if (doo.this.rose.x < var13) {
            var13 = doo.this.rose.x;
        }

        if (doo.this.By.x < var13) {
            var13 = doo.this.By.x;
        }

        int var17 = var12 - var13;
        int var14 = doo.this.we.y;
        int var15 = doo.this.we.y;
        if (doo.this.call.y > var14) {
            var14 = doo.this.call.y;
        }

        if (doo.this.rose.y > var14) {
            var14 = doo.this.rose.y;
        }

        if (doo.this.By.y > var14) {
            var14 = doo.this.By.y;
        }

        if (doo.this.call.y < var15) {
            var15 = doo.this.call.y;
        }

        if (doo.this.rose.y < var15) {
            var15 = doo.this.rose.y;
        }

        if (doo.this.By.y < var15) {
            var15 = doo.this.By.y;
        }

        int var18 = var14 - var15;
        Point var16 = doo.this.This(doo.this.By, doo.this.call, doo.this.we, doo.this.rose);
        doo.this.any = var17 / 2 - var16.x;
        doo.this.other = var18 / 2 - var16.y;
        doo.this.we.x = doo.this.we.x + doo.this.any + doo.this.a;
        doo.this.call.x = doo.this.call.x + doo.this.any + doo.this.a;
        doo.this.rose.x = doo.this.rose.x + doo.this.any + doo.this.a;
        doo.this.By.x = doo.this.By.x + doo.this.any + doo.this.a;
        doo.this.we.y = doo.this.we.y + doo.this.other + doo.this.name;
        doo.this.call.y = doo.this.call.y + doo.this.other + doo.this.name;
        doo.this.rose.y = doo.this.rose.y + doo.this.other + doo.this.name;
        doo.this.By.y = doo.this.By.y + doo.this.other + doo.this.name;
        doo.this.The = var17;
        doo.this.Tempest = var18;
        doo.this.That = doo.this.we;
        doo.this.which = doo.this.rose;
    }

    private Point This(Point var1, Point var2, Point var3, Point var4) {
        Point var5 = new Point(0, 0);
        double var6 = (double) ((var2.y - var1.y) * (var1.x - var3.x) - (var2.x - var1.x) * (var1.y - var3.y));
        double var8 = (double) ((var2.y - var1.y) * (var4.x - var3.x) - (var2.x - var1.x) * (var4.y - var3.y));
        var5.x = (int) ((double) var3.x + (double) (var4.x - var3.x) * var6 / var8);
        var5.y = (int) ((double) var3.y + (double) (var4.y - var3.y) * var6 / var8);
        return var5;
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

            var4 = doo.this.This(var4);
            var6 = var4 + (double) var3;
            var6 = doo.this.thing(var6);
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

    public void This(String var1, boolean var2) {
        doo.this.darkness(var1);
        doo.this.I(var2);
    }

    private void I(boolean var1) {
        doo.this.This(doo.this.method, doo.this.Hamlet, doo.this.What, doo.this.s);
        if (var1) {
            doo.this.invalidate();
        }

    }

    public void thing(float var1) {
        if (var1 <= 0.8F) {
            var1 = 0.8F;
        } else if (var1 >= 2.8F && doo.this.O != This) {
            var1 = 2.8F;
        }

        if (doo.this.s != var1) {
            doo.this.s = var1;
            doo.this.I(true);
        }

    }

    public void of(float var1) {
        if (0.0F != var1) {
            doo.this.thing(doo.this.s + doo.this.s * var1);
        }

    }

    private void The() {
        doo.this.acknowledge(false);
    }

    private void acknowledge(boolean var1) {
        int var2 = doo.this.K.top;
        int var3 = doo.this.K.bottom;
        if (doo.this.L > 40) {
            var2 = doo.this.K.top + (doo.this.L - 40) / 2;
            var3 = doo.this.K.bottom + (doo.this.L - 40 - (doo.this.L - 40) / 2);
        }

        int var4 = doo.this.Juliet.x - doo.this.K.left - doo.this.K.right - 56;
        int var5 = (int) ((float) var4 / doo.this.w);
        int var6 = doo.this.in.getWidth();
        int var7 = doo.this.in.getHeight();
        int var8 = var6 - doo.this.K.left - doo.this.K.right;
        int var9 = var7 - var2 - var3;
        byte var10 = 0;
        if (var9 < 33) {
            var10 = 33;
        }

        TextPaint var11 = new TextPaint();
        var11.setTypeface(doo.this.and.getTypeface());
        var11.setColor(doo.this.d);
        var11.setAlpha(doo.this.e);
        if (doo.this.m) {
            var11.setTextSkewX(doo.this.o);
        } else {
            var11.setTextSkewX(0.0F);
        }

        var11.setStrokeWidth(0.0F);
        var11.setStyle(Style.FILL);
        var11.setFakeBoldText(false);
        if (doo.this.k != 0 && doo.this.k != doo.this.d) {
            var11.setColor(doo.this.k);
            var11.setAlpha(doo.this.f);
            if (doo.this.m) {
                var11.setTextSkewX(doo.this.o);
            } else {
                var11.setTextSkewX(0.0F);
            }

            var11.setStyle(Style.STROKE);
            var11.setStrokeWidth(doo.this.j);
            var11.setFakeBoldText(true);
        }

        Rect var12 = new Rect();
        int var13 = var10 == 0 ? var9 : var10;
        doo.this.This(var11, var13, var12);
        HashMap var14 = new HashMap();
        int var15 = 1;
        int var16 = 0;
        int var17 = 0;
        String var18 = doo.this.thing();
        int var19;
        if (!TextUtils.isEmpty(var18)) {
            var19 = var18.length();

            for (int var20 = 1; var20 <= var19; ++var20) {
                Rect var21 = new Rect();
                var11.getTextBounds(var18, var17, var20, var21);
                if (var21.width() > var5) {
                    var17 = var20 - 1;
                    var14.put("" + var15, var18.substring(var16, var17));
                    var16 = var17;
                    --var20;
                    ++var15;
                }

                if (var20 == var19) {
                    var14.put("" + var15, var18.substring(var16));
                }
            }
        }

        var19 = 0;
        Rect var61 = new Rect();

        int var62;
        for (var62 = 0; var62 < var14.size(); ++var62) {
            String var22 = (String) var14.get(Integer.toString(var62 + 1));
            if (var22 == null) {
                var22 = "";
            }

            var11.getTextBounds(var22, 0, var22.length(), var61);
            if (var61.width() > var19) {
                var19 = var61.width();
            }
        }

        boolean var63 = false;
        boolean var64 = false;
        int var65;
        if (doo.this.I) {
            Rect var23 = new Rect();
            var11.getTextBounds(doo.this.thing(), 0, doo.this.thing().length(), var23);
            var19 = var23.width();
            var62 = var19 > var8 ? var19 - var8 : 0;
            var65 = var23.height() > var9 ? var23.height() - var9 : 0;
        } else {
            var62 = var19 > var8 ? var19 - var8 : 0;
            var65 = var12.height() * var15 > var9 ? var12.height() * var15 - var9 : 0;
        }

        Bitmap var66 = Bitmap.createBitmap(var6, var7, Config.ARGB_8888);
        Canvas var24 = new Canvas();
        var24.setBitmap(var66);
        var24.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_PREVIEW || doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_SAVE_BG) {
            var24.drawBitmap(doo.this.in, new Rect(0, 0, doo.this.in.getWidth(), doo.this.in.getHeight()), new Rect(0, 0, var6, var7), (Paint) null);
        }

        Bitmap var25 = Bitmap.createBitmap(var66, 0, 0, doo.this.N.left, doo.this.N.top);
        Bitmap var26 = Bitmap.createBitmap(var66, doo.this.N.left, 0, var6 - doo.this.N.left - doo.this.N.right, doo.this.N.top);
        Bitmap var27 = Bitmap.createBitmap(var66, var6 - doo.this.N.right, 0, doo.this.N.right, doo.this.N.top);
        Bitmap var28 = Bitmap.createBitmap(var66, 0, doo.this.N.top, doo.this.N.left, var7 - doo.this.N.top - doo.this.N.bottom);
        Bitmap var29 = Bitmap.createBitmap(var66, doo.this.N.left, doo.this.N.top, var6 - doo.this.N.left - doo.this.N.right, var7 - doo.this.N.top - doo.this.N.bottom);
        Bitmap var30 = Bitmap.createBitmap(var66, var6 - doo.this.N.right, doo.this.N.top, doo.this.N.right, var7 - doo.this.N.top - doo.this.N.bottom);
        Bitmap var31 = Bitmap.createBitmap(var66, 0, var7 - doo.this.N.bottom, doo.this.N.left, doo.this.N.bottom);
        Bitmap var32 = Bitmap.createBitmap(var66, doo.this.N.left, var7 - doo.this.N.bottom, var6 - doo.this.N.left - doo.this.N.right, doo.this.N.bottom);
        Bitmap var33 = Bitmap.createBitmap(var66, var6 - doo.this.N.right, var7 - doo.this.N.bottom, doo.this.N.right, doo.this.N.bottom);
        var24 = null;
        var66.recycle();
        int var34 = (var26.getWidth() + var62) / var26.getWidth() + 1;
        int var35 = var26.getHeight() / var26.getHeight();
        int var36 = var26.getWidth() + var62;
        int var37 = var26.getHeight();
        Bitmap var38 = Bitmap.createBitmap(var36, var37, Config.ARGB_8888);
        Canvas var39 = new Canvas(var38);

        for (int var40 = 0; var40 < var34; ++var40) {
            var39.drawBitmap(var26, (float) (var40 * var26.getWidth()), 0.0F, (Paint) null);
        }

        var39 = null;
        var26.recycle();
        var34 = var28.getWidth() / var28.getWidth();
        var35 = (var28.getHeight() + var65) / var28.getHeight() + 1;
        var36 = var28.getWidth();
        var37 = var28.getHeight() + var65;
        Bitmap var67 = Bitmap.createBitmap(var36, var37, Config.ARGB_8888);
        Canvas var41 = new Canvas(var67);

        for (int var42 = 0; var42 < var34; ++var42) {
            for (int var43 = 0; var43 < var35; ++var43) {
                var41.drawBitmap(var28, (float) (var42 * var28.getWidth()), (float) (var43 * var28.getHeight()), (Paint) null);
            }
        }

        var41 = null;
        var28.recycle();
        var34 = var30.getWidth() / var30.getWidth() + 1;
        var35 = (var30.getHeight() + var65) / var30.getHeight() + 1;
        var36 = var30.getWidth();
        var37 = var30.getHeight() + var65;
        Bitmap var68 = Bitmap.createBitmap(var36, var37, Config.ARGB_8888);
        Canvas var69 = new Canvas(var68);

        for (int var44 = 0; var44 < var34; ++var44) {
            for (int var45 = 0; var45 < var35; ++var45) {
                var69.drawBitmap(var30, (float) (var44 * var30.getWidth()), (float) (var45 * var30.getHeight()), (Paint) null);
            }
        }

        var69 = null;
        var30.recycle();
        var34 = (var29.getWidth() + var62) / var29.getWidth() + 1;
        var35 = (var29.getHeight() + var65) / var29.getHeight() + 1;
        var36 = var29.getWidth() + var62;
        var37 = var29.getHeight() + var65;
        Bitmap var70 = Bitmap.createBitmap(var36, var37, Config.ARGB_8888);
        Canvas var71 = new Canvas(var70);

        for (int var46 = 0; var46 < var34; ++var46) {
            for (int var47 = 0; var47 < var35; ++var47) {
                var71.drawBitmap(var29, (float) (var46 * var29.getWidth()), (float) (var47 * var29.getHeight()), (Paint) null);
            }
        }

        var71 = null;
        var29.recycle();
        var34 = (var32.getWidth() + var62) / var32.getWidth() + 1;
        var35 = var32.getHeight() / var32.getHeight();
        var36 = var32.getWidth() + var62;
        var37 = var32.getHeight();
        Bitmap var72 = Bitmap.createBitmap(var36, var37, Config.ARGB_8888);
        Canvas var73 = new Canvas(var72);

        int var48;
        for (var48 = 0; var48 < var34; ++var48) {
            var73.drawBitmap(var32, (float) (var48 * var32.getWidth()), 0.0F, (Paint) null);
        }

        var73 = null;
        var32.recycle();
        var48 = var25.getWidth() + var38.getWidth() + var27.getWidth();
        int var49 = var25.getHeight() + var67.getHeight() + var31.getHeight();
        Bitmap var50 = Bitmap.createBitmap(var48, var49, Config.ARGB_8888);
        Canvas var51 = new Canvas(var50);
        var51.drawBitmap(var70, (float) var25.getWidth(), (float) var25.getHeight(), (Paint) null);
        var51.drawBitmap(var38, (float) var25.getWidth(), 0.0F, (Paint) null);
        var51.drawBitmap(var67, 0.0F, (float) var25.getHeight(), (Paint) null);
        var51.drawBitmap(var68, (float) (var25.getWidth() + var38.getWidth()), (float) var25.getHeight(), (Paint) null);
        var51.drawBitmap(var72, (float) var25.getWidth(), (float) (var25.getHeight() + var67.getHeight()), (Paint) null);
        var51.drawBitmap(var25, 0.0F, 0.0F, (Paint) null);
        var51.drawBitmap(var27, (float) (var25.getWidth() + var38.getWidth()), 0.0F, (Paint) null);
        var51.drawBitmap(var31, 0.0F, (float) (var25.getHeight() + var67.getHeight()), (Paint) null);
        var51.drawBitmap(var33, (float) (var25.getWidth() + var38.getWidth()), (float) (var25.getHeight() + var67.getHeight()), (Paint) null);
        var48 = var50.getWidth();
        var49 = var50.getHeight();
        Rect var52 = new Rect();
        var52.left = 0 + doo.this.K.left;
        var52.top = 0 + var2;
        var52.right = var48 - doo.this.K.right;
        var52.bottom = var49 - var3;
        if (doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_PREVIEW || doo.this.p == com.rd.vecore.ifff.doo.dooo.STATE_SAVE_TEXT) {
            Canvas var53 = new Canvas(var50);
            var53.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            FontMetrics var54 = var11.getFontMetrics();
            float var55 = var54.bottom - var54.top;
            float var56 = var55 / 2.0F - var54.bottom;
            float var57 = (float) var52.top + var56 * 2.0F + 4.0F;
            if (doo.this.I) {
                String var75 = doo.this.thing();
                if (var75 == null) {
                    var75 = "";
                }

                var11.getTextBounds(var75, 0, var75.length(), var61);
                int var76 = (var19 > var8 ? var19 : var8) / 2 - var61.width() / 2;
                if (doo.this.n) {
                    var11.setColor(-2147483648);
                    var11.setStyle(Style.FILL_AND_STROKE);
                    if (doo.this.k != 0) {
                        if (doo.this.l) {
                            var11.setStrokeWidth(doo.this.j + 1.0F);
                        } else {
                            var11.setStrokeWidth(doo.this.j);
                        }
                    } else if (doo.this.l) {
                        var11.setStrokeWidth(1.0F);
                    } else {
                        var11.setStyle(Style.FILL);
                        var11.setStrokeWidth(0.0F);
                    }

                    var53.drawText(var75, (float) (var52.left + var76 + 2), var57 + 2.0F, var11);
                }

                if (doo.this.k != 0) {
                    var11.setColor(doo.this.k);
                    var11.setAlpha(doo.this.f);
                    if (doo.this.m) {
                        var11.setTextSkewX(doo.this.o);
                    } else {
                        var11.setTextSkewX(0.0F);
                    }

                    var11.setStrokeWidth(doo.this.j);
                    var11.setStyle(Style.STROKE);
                    var11.setFakeBoldText(true);
                    if (doo.this.j > 0.0F) {
                        var53.drawText(var75, (float) (var52.left + var76), var57, var11);
                    }
                }

                if (doo.this.l) {
                    var11.setStrokeWidth(1.0F);
                    var11.setStyle(Style.FILL_AND_STROKE);
                } else {
                    var11.setStrokeWidth(0.0F);
                    var11.setStyle(Style.FILL);
                }

                var11.setColor(doo.this.d);
                var11.setAlpha(doo.this.e);
                if (doo.this.d == 0) {
                    var11.setAlpha(0);
                }

                if (doo.this.m) {
                    var11.setTextSkewX(doo.this.o);
                } else {
                    var11.setTextSkewX(0.0F);
                }

                var11.setFakeBoldText(false);
                var53.drawText(var75, (float) (var52.left + var76), var57, var11);
            } else {
                for (int var58 = 0; var58 < var14.size(); ++var58) {
                    String var59 = (String) var14.get(Integer.toString(var58 + 1));
                    if (var59 == null) {
                        var59 = "";
                    }

                    var11.getTextBounds(var59, 0, var59.length(), var61);
                    int var60 = (var19 > var8 ? var19 : var8) / 2 - var61.width() / 2;
                    if (doo.this.q == Alignment.ALIGN_NORMAL) {
                        if (var58 > 0) {
                            var60 = 0;
                        }
                    } else if (doo.this.q == Alignment.ALIGN_OPPOSITE && var58 > 0) {
                        var60 = (var19 > var8 ? var19 : var8) - var61.width();
                    }

                    if (doo.this.n) {
                        var11.setColor(-2147483648);
                        var11.setStyle(Style.FILL_AND_STROKE);
                        if (doo.this.k != 0) {
                            if (doo.this.l) {
                                var11.setStrokeWidth(doo.this.j + 1.0F);
                            } else {
                                var11.setStrokeWidth(doo.this.j);
                            }
                        } else if (doo.this.l) {
                            var11.setStrokeWidth(1.0F);
                        } else {
                            var11.setStyle(Style.FILL);
                            var11.setStrokeWidth(0.0F);
                        }

                        var53.drawText(var59, (float) (var52.left + var60 + 2), var57 + (float) (var58 * var12.height()) + 2.0F, var11);
                    }

                    if (doo.this.k != 0) {
                        var11.setColor(doo.this.k);
                        var11.setAlpha(doo.this.f);
                        if (doo.this.m) {
                            var11.setTextSkewX(doo.this.o);
                        } else {
                            var11.setTextSkewX(0.0F);
                        }

                        if (doo.this.l) {
                            var11.setStrokeWidth(doo.this.j + 1.0F);
                        } else {
                            var11.setStrokeWidth(doo.this.j);
                        }

                        var11.setStyle(Style.STROKE);
                        var11.setFakeBoldText(true);
                        if (doo.this.j > 0.0F) {
                            var53.drawText(var59, (float) (var52.left + var60), var57 + (float) (var58 * var12.height()), var11);
                        }
                    }

                    if (doo.this.l) {
                        var11.setStrokeWidth(1.0F);
                        var11.setStyle(Style.FILL_AND_STROKE);
                    } else {
                        var11.setStrokeWidth(0.0F);
                        var11.setStyle(Style.FILL);
                    }

                    var11.setColor(doo.this.d);
                    var11.setAlpha(doo.this.e);
                    if (doo.this.d == 0) {
                        var11.setAlpha(0);
                    }

                    if (doo.this.m) {
                        var11.setTextSkewX(doo.this.o);
                    } else {
                        var11.setTextSkewX(0.0F);
                    }

                    var11.setFakeBoldText(false);
                    var53.drawText(var59, (float) (var52.left + var60), var57 + (float) (var58 * var12.height()), var11);
                }
            }

            var51 = null;
            var53 = null;
        }

        doo.this.method = Bitmap.createBitmap(var50);
        var25.recycle();
        var38.recycle();
        var27.recycle();
        var67.recycle();
        var70.recycle();
        var68.recycle();
        var31.recycle();
        var72.recycle();
        var33.recycle();
        var50.recycle();
        doo.this.This(0, 0, (int) ((float) var48 * doo.this.s), (int) ((float) var49 * doo.this.s), doo.this.What);
        if (doo.this.II) {
            doo.this.Hamlet.x = (int) ((float) doo.this.Juliet.x * doo.this.M.x + (float) (doo.this.The / 2));
            doo.this.Hamlet.y = (int) ((float) doo.this.Juliet.y * doo.this.M.y);
            doo.this.II = false;
        }

        if (var1) {
            byte var74 = 5;
            if (doo.this.The / 2 + CoreUtils.dpToPixel(14.0F) > doo.this.Hamlet.x) {
                doo.this.Hamlet.x = doo.this.The / 2 + CoreUtils.dpToPixel(14.0F);
            }

            if (doo.this.Tempest / 2 > doo.this.Hamlet.y) {
                doo.this.Hamlet.y = doo.this.Tempest / 2 + var74;
            }

            if (!doo.this.I) {
                if (doo.this.Hamlet.x + doo.this.The / 2 > doo.this.Juliet.x) {
                    doo.this.Hamlet.x = doo.this.Juliet.x - doo.this.The / 2 - var74;
                }

                if (doo.this.Hamlet.y + doo.this.Tempest / 2 > doo.this.Juliet.y) {
                    doo.this.Hamlet.y = doo.this.Juliet.y - doo.this.Tempest / 2 - var74;
                }
            } else if (doo.this.Hamlet.x - doo.this.The / 2 > doo.this.Juliet.x) {
            }
        }

        doo.this.This(doo.this.method, doo.this.Hamlet, doo.this.What, doo.this.s);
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
                doo.this.word = var4;
                return var4;
            }

            ++var4;
        }
    }

    public void thing(String var1) {
        doo.this.sweet = var1;
        doo.this.D.set(0, 0);
        if (doo.this.O == This) {
            doo.this.and.setTextSize(24.0F);
            int var2 = (int) doo.this.and.measureText(var1);
            int var3 = (int) ((float) doo.this.method.getWidth() * doo.this.r.width());
            int var4 = (int) ((float) var3 * doo.this.s);
            float var5 = doo.this.s;
            int var6 = var2 + 50;
            if (var4 <= var6) {
                float var7 = (float) (((double) doo.this.Romeo.widthPixels - 100.0D) / (double) var3);

                for (int var8 = var4; var8 < var6; var8 = (int) ((float) var3 * var5)) {
                    var5 += 0.2F;
                    if (var5 >= var7) {
                        var5 = var7;
                        break;
                    }
                }

                doo.this.thing(var5);
            }
        } else if (doo.this.darkness) {
            doo.this.acknowledge(doo.this.ii);
        }

        doo.this.invalidate();
    }

    public void This(int var1) {
        doo.this.d = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void thing(int var1) {
        doo.this.e = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void of(int var1) {
        doo.this.f = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void darkness(float var1) {
        doo.this.j = var1;
        if (doo.this.darkness) {
            doo.this.The();
        }

        doo.this.invalidate();
    }

    public void darkness(int var1) {
        doo.this.This(var1, true);
    }

    private void This(int var1, boolean var2) {
        if (doo.this.k != var1) {
            doo.this.k = var1;
        }

        if (doo.this.darkness) {
            doo.this.The();
        }

        if (var2) {
            doo.this.invalidate();
        }

    }

    @SuppressLint("WrongConstant")
    private void thing(String var1, boolean var2) {
        try {
            doo.this.P = var1;
            Typeface var3 = RdVECore.getTTFace(var1);
            if (null != var3) {
                doo.this.and.setTypeface(var3);
            } else {
                doo.this.P = null;
                doo.this.and.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            }

            if (var2) {
                if (doo.this.darkness) {
                    doo.this.The();
                }

                doo.this.invalidate();
            }
        } catch (Exception var4) {
            doo.this.P = null;
            doo.this.darkness(var2);
            var4.printStackTrace();
        }

    }

    public void of(String var1) {
        doo.this.thing(var1, true);
    }

    @SuppressLint("WrongConstant")
    public void darkness(boolean var1) {
        doo.this.P = null;
        doo.this.and.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
        if (var1) {
            if (doo.this.darkness) {
                doo.this.The();
            }

            doo.this.invalidate();
        }

    }

    public String of() {
        return doo.this.P;
    }

    public float darkness() {
        return doo.this.s;
    }

    public int I() {
        return doo.this.k;
    }

    public void acknowledge() {
        doo.this.z = false;
        doo.this.A.removeCallbacks(doo.this.y);
        doo.this.Tempest();
        if (null != doo.this.and) {
            doo.this.and.reset();
        }

    }

    private void Tempest() {
        doo.this.From();
    }

    public static enum dooo {
        STATE_PREVIEW,
        STATE_SAVE_BG,
        STATE_SAVE_TEXT;

        private dooo() {
        }
    }
}
