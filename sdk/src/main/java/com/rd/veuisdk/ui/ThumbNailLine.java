package com.rd.veuisdk.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LruCache;
import android.view.MotionEvent;
import android.widget.HorizontalScrollView;
import com.rd.vecore.VirtualVideo;
import com.rd.veuisdk.elsee;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.ui.extrangseekbar.RangSeekBarBase;
import com.rd.veuisdk.utils.importt;
import com.rd.veuisdk.utils.staticc;
import com.rd.veuisdk.utils.switchh;
        import java.io.File;
        import java.io.FilenameFilter;
        import java.util.ArrayList;
        import java.util.Iterator;
        import java.util.Map;
        import java.util.Set;
        import java.util.Map.Entry;
        import java.util.concurrent.ExecutorService;
        import java.util.concurrent.Executors;

public class ThumbNailLine extends RangSeekBarBase {
    public  String This;
    private int thing;
    private boolean of;
    private boolean darkness;
    private Rect From;
    private Rect The;
    private Rect Tempest;
    private boolean V;
    private Rect i;
    private int Though;
    private boolean thiss;
    private boolean be;
    private boolean madness;
    private boolean yet;
    private float there;
    private int is;
    private int method;
    private boolean in;
    private  int t;
    private Paint Hamlet;
    private Paint II;
    private Paint ii;
    private Paint What;
    private Bitmap s;
    private Bitmap a;
    private Bitmap name;
    private Bitmap That;
    private int which;
    private int we;
    private int call;
    private int rose;
    private ArrayList<SubInfo> By;
    private Runnable any;
    private SubInfo other;
    private int word;
    private neww would;
    private VirtualVideo smell;
    private int as;
    private int[] sweet;
    private int Romeo;
    private boolean and;
    private  int Juliet;
    private Handler b;
    private LruCache<Integer, ThumbNailLine.doo> c;
    private ExecutorService d;
    private int e;
    private int f;
    private int g;
    private int h;
    private long j;
    private int k;
    private int l;
    private boolean m;

    public ThumbNailLine(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public ThumbNailLine(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        ThumbNailLine.this.This = "ThumbNailLine";
        ThumbNailLine.this.of = false;
        ThumbNailLine.this.darkness = false;
        ThumbNailLine.this.From = new Rect();
        ThumbNailLine.this.The = new Rect();
        ThumbNailLine.this.Tempest = new Rect();
        ThumbNailLine.this.V = false;
        ThumbNailLine.this.i = new Rect();
        ThumbNailLine.this.Though = 0;
        ThumbNailLine.this.thiss = false;
        ThumbNailLine.this.be = false;
        ThumbNailLine.this.madness = false;
        ThumbNailLine.this.yet = false;
        ThumbNailLine.this.is = 255;
        ThumbNailLine.this.in = false;
        ThumbNailLine.this.Hamlet = new Paint();
        ThumbNailLine.this.II = new Paint();
        ThumbNailLine.this.ii = new Paint();
        ThumbNailLine.this.What = new Paint();
        ThumbNailLine.this.which = 0;
        ThumbNailLine.this.we = 0;
        ThumbNailLine.this.call = -1;
        ThumbNailLine.this.rose = -1;
        ThumbNailLine.this.By = new ArrayList();
        ThumbNailLine.this.any = new Runnable() {
            public void run() {
                if (!ThumbNailLine.this.of) {
                    ThumbNailLine.this.in = true;
                } else {
                    ThumbNailLine.this.in = false;
                }

                Log.d("ThumbNailLine", "onLongListener....." + ThumbNailLine.this.in + "...." + ThumbNailLine.this.Though);
            }
        };
        ThumbNailLine.this.word = 1000;
        ThumbNailLine.this.sweet = new int[2];
        ThumbNailLine.this.Romeo = -1;
        ThumbNailLine.this.and = false;
        ThumbNailLine.this.Juliet = 6;
        ThumbNailLine.this.b = new Handler(Looper.getMainLooper()) {
            public void handleMessage(Message var1) {
                switch(var1.what) {
                    case 6:
                        ThumbNailLine.this.j = System.currentTimeMillis();
                        ThumbNailLine.this.invalidate();
                    default:
                }
            }
        };
        ThumbNailLine.this.d = null;
        ThumbNailLine.this.e = 40;
        ThumbNailLine.this.f = 100;
        ThumbNailLine.this.g = 10;
        ThumbNailLine.this.h = 10;
        ThumbNailLine.this.j = 0L;
        ThumbNailLine.this.k = 0;
        ThumbNailLine.this.l = ThumbNailLine.this.word;
        ThumbNailLine.this.m = false;
        ThumbNailLine.this.That = BitmapFactory.decodeResource(ThumbNailLine.this.getResources(), drawable.special_hand_right_p);
        ThumbNailLine.this.mine = Math.min(ThumbNailLine.this.That.getWidth() + 10, 50);
        ThumbNailLine.this.This(var1);
        ThumbNailLine.this.Hamlet.setColor(ThumbNailLine.this.getResources().getColor(color.main_orange_transparent_66));
        ThumbNailLine.this.Hamlet.setAntiAlias(true);
        ThumbNailLine.this.II.setColor(ThumbNailLine.this.getResources().getColor(color.white));
        ThumbNailLine.this.II.setStyle(Style.STROKE);
        ThumbNailLine.this.t = ThumbNailLine.this.getResources().getDimensionPixelSize(dimen.borderline_width2);
        ThumbNailLine.this.II.setStrokeWidth((float)ThumbNailLine.this.t);
        ThumbNailLine.this.II.setAntiAlias(true);
        ThumbNailLine.this.ii.setColor(-1);
        ThumbNailLine.this.ii.setAntiAlias(true);
        ThumbNailLine.this.ii.setTextSize((float)ThumbNailLine.this.getResources().getDimensionPixelSize(dimen.text_size_14));
        ThumbNailLine.this.s = BitmapFactory.decodeResource(ThumbNailLine.this.getResources(), drawable.special_hand_left);
        ThumbNailLine.this.a = BitmapFactory.decodeResource(ThumbNailLine.this.getResources(), drawable.special_hand_right);
        ThumbNailLine.this.name = BitmapFactory.decodeResource(ThumbNailLine.this.getResources(), drawable.special_hand_left_p);
        ThumbNailLine.this.What.setColor(-16777216);
        ThumbNailLine.this.What.setAntiAlias(true);
        ThumbNailLine.this.thing(true);
    }

    public void This(boolean var1) {
        ThumbNailLine.this.darkness = var1;
    }

    protected void onDraw(Canvas var1) {
        super.onDraw(var1);
        ThumbNailLine.this.thing = staticc.thing;
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        var1.drawRect(ThumbNailLine.this.i, ThumbNailLine.this.What);
        Map var2 = ThumbNailLine.this.c.snapshot();
        Set var3 = var2.entrySet();
        Iterator var4 = var3.iterator();

        while(var4.hasNext()) {
            Entry var5 = (Entry)var4.next();
            ThumbNailLine.doo var6 = (ThumbNailLine.doo)var5.getValue();
            if (ThumbNailLine.this.k <= var6.This && var6.This <= ThumbNailLine.this.l && (Integer)var5.getKey() != ThumbNailLine.this.Romeo && var6 != null && var6.of != null && !var6.of.isRecycled()) {
                var1.drawBitmap(var6.of, (Rect)null, var6.thing, (Paint)null);
            }
        }

        var3.clear();
        var2.clear();
        if (ThumbNailLine.this.Romeo > 0) {
            ThumbNailLine.doo var12 = (ThumbNailLine.doo)ThumbNailLine.this.c.get(ThumbNailLine.this.Romeo);
            if (var12 != null && var12.of != null && !var12.of.isRecycled()) {
                var1.drawBitmap(var12.of, ThumbNailLine.this.From, var12.thing, (Paint)null);
            }
        }

        int var13 = ThumbNailLine.this.By.size();

        for(int var14 = 0; var14 < var13; ++var14) {
            SubInfo var16 = (SubInfo)ThumbNailLine.this.By.get(var14);
            if (!ThumbNailLine.this.V || null == ThumbNailLine.this.other || ThumbNailLine.this.other.I() != var16.I()) {
                var1.drawRect(var16.acknowledge(), ThumbNailLine.this.Hamlet);
                ThumbNailLine.this.This(var16, var1);
            }
        }

        if (ThumbNailLine.this.V && null != ThumbNailLine.this.other) {
            Rect var15 = ThumbNailLine.this.other.acknowledge();
            if (null != var15) {
                int var17 = (int)((double)ThumbNailLine.this.t * 0.5D);
                var15 = new Rect(var15.left - var17, var15.top + var17, var15.right + var17, var15.bottom - var17);
                var1.drawRect(var15, ThumbNailLine.this.Hamlet);
                if (var15.width() < 30 && !ThumbNailLine.this.yet) {
                    var15.left -= 15;
                    var15.right += 15;
                }

                var1.drawRect(var15, ThumbNailLine.this.II);
                if (ThumbNailLine.this.madness) {
                    int var7 = ThumbNailLine.this.s.getWidth();
                    int var8 = ThumbNailLine.this.s.getHeight();
                    int var9 = var15.left - var7;
                    int var10 = var15.top + (var15.height() - var8) / 2;
                    ThumbNailLine.this.The.set(var9 - 5, var10 - 5, var9 + var7 + 5, var10 + var8 + 5);
                    if (ThumbNailLine.this.Though == 1 && ThumbNailLine.this.be) {
                        var1.drawBitmap(ThumbNailLine.this.name, (Rect)null, ThumbNailLine.this.The, (Paint)null);
                    } else {
                        var1.drawBitmap(ThumbNailLine.this.s, (Rect)null, ThumbNailLine.this.The, (Paint)null);
                    }

                    int var11 = var15.width();
                    ThumbNailLine.this.Tempest.set(ThumbNailLine.this.The.left + var11 + var7, ThumbNailLine.this.The.top, ThumbNailLine.this.The.right + var11 + var7, ThumbNailLine.this.The.bottom);
                    if (ThumbNailLine.this.Though == 2 && ThumbNailLine.this.be) {
                        var1.drawBitmap(ThumbNailLine.this.That, (Rect)null, ThumbNailLine.this.Tempest, (Paint)null);
                    } else {
                        var1.drawBitmap(ThumbNailLine.this.a, (Rect)null, ThumbNailLine.this.Tempest, (Paint)null);
                    }
                }
            }

            ThumbNailLine.this.This(ThumbNailLine.this.other, var1);
        }

    }

    private void This(SubInfo var1, Canvas var2) {
        if (!ThumbNailLine.this.darkness) {
            ThumbNailLine.this.ii.setTextSize((float)ThumbNailLine.this.getResources().getDimensionPixelSize(dimen.text_size_14));
            int var3 = (int)ThumbNailLine.this.ii.measureText(var1.darkness());
            FontMetrics var4 = ThumbNailLine.this.ii.getFontMetrics();
            int var5 = var1.thing() - var1.of();
            int var7;
            if (var3 > var5) {
                ThumbNailLine.this.ii.setTextSize((float)ThumbNailLine.this.getResources().getDimensionPixelSize(dimen.text_size_12));
                var3 = (int)ThumbNailLine.this.ii.measureText(var1.darkness());
                String var6 = var1.darkness();
                if (var5 * 2 < var3) {
                    var7 = (int)ThumbNailLine.this.ii.measureText("串");
                    int var8 = var5 * 2 / var7;
                    if (var8 > var6.length()) {
                        var8 = var6.length() - 1;
                    }

                    try {
                        var6 = var6.substring(0, var8);
                    } catch (Exception var12) {
                        var12.printStackTrace();
                        var6 = var1.darkness();
                    }
                }

                var7 = var6.length() / 2;

                for(int var9 = 0; var9 < 2; ++var9) {
                    String var14;
                    if (var9 == 1) {
                        var14 = var6.substring(var9 * var7, var6.length());
                    } else {
                        var14 = var6.substring(var9 * var7, var7 * (var9 + 1));
                    }

                    int var10 = var1.of() + (var1.thing() - var1.of() - (int)ThumbNailLine.this.ii.measureText(var14)) / 2;
                    int var11 = (int)((float)(0 + (var9 + 1) * ThumbNailLine.this.thing / 3) + Math.abs(var4.ascent) / 2.0F) - (int)Math.abs(var4.descent);
                    var2.drawText(var14, (float)var10, (float)var11, ThumbNailLine.this.ii);
                }
            } else {
                int var13 = var1.of() + (var5 - var3) / 2;
                var7 = (int)((float)(0 + ThumbNailLine.this.thing / 2) + Math.abs(var4.ascent) / 2.0F) - (int)Math.abs(var4.descent);
                var2.drawText(var1.darkness(), (float)var13, (float)var7, ThumbNailLine.this.ii);
            }
        }

    }

    public void This(int var1, int var2, String var3, int var4) {
        ThumbNailLine.this.yet = true;
        int var5 = ThumbNailLine.this.thing((long)var1);
        int var6 = ThumbNailLine.this.thing((long)var2);
        int var7 = ThumbNailLine.this.Tempest(var5);
        if (var6 >= var7) {
            var6 = var7;
        }

        SubInfo var8 = new SubInfo(var5, var6, staticc.thing, var3, var4);
        if (var2 > ThumbNailLine.this.word) {
            var2 = ThumbNailLine.this.word;
        }

        var8.This(var1, var2);
        ThumbNailLine.this.By.add(var8);
        ThumbNailLine.this.other = new SubInfo(var8, staticc.thing);
        ThumbNailLine.this.V = true;
        ThumbNailLine.this.invalidate();
    }

    public void This(int var1) {
        SubInfo var2 = ThumbNailLine.this.Though(ThumbNailLine.this.i(var1));
        ThumbNailLine.this.other = null;
        if (null != var2) {
            ThumbNailLine.this.other = new SubInfo(var2, staticc.thing);
            ThumbNailLine.this.V = true;
        }

        ThumbNailLine.this.invalidate();
    }

    public void This() {
        ThumbNailLine.this.V = false;
        ThumbNailLine.this.other = null;
        ThumbNailLine.this.invalidate();
    }

    public int This(boolean var1, int var2, float var3) {
        SubInfo var4 = null;
        SubInfo var5 = null;
        int var6 = ThumbNailLine.this.By.size();

        for(int var7 = 0; var7 < var6; ++var7) {
            var4 = (SubInfo)ThumbNailLine.this.By.get(var7);
            if ((null == ThumbNailLine.this.other || ThumbNailLine.this.other.I() != var4.I()) && var2 >= var4.of()) {
                if (null == var5) {
                    var5 = var4;
                } else if (var5.thing() < var4.thing()) {
                    var5 = var4;
                }
            }
        }

        if (null != var5) {
            if (var1) {
                return var5.thing();
            } else {
                return var5.thing();
            }
        } else {
            return ThumbNailLine.this.mine() + ThumbNailLine.this.The();
        }
    }

    private void From() {
        ThumbNailLine.this.rose = (int)((double)elsee.This().of() / ((double)ThumbNailLine.this.word + 0.0D) * (double)ThumbNailLine.this.sweet[0]);
        ThumbNailLine.this.call = (int)((double)elsee.This().darkness() / ((double)ThumbNailLine.this.word + 0.0D) * (double)ThumbNailLine.this.sweet[0]);
    }

    private int The() {
        return ThumbNailLine.this.rose;
    }

    private int Tempest() {
        return ThumbNailLine.this.call;
    }

    public boolean This(int var1, int var2, int var3, int var4, int var5) {
        double var6 = (double)(var2 / var3);
        var6 *= 10.0D;
        if (var4 >= 0) {
            ThumbNailLine.this.which = var4;
            ThumbNailLine.this.we = var5;
            var6 *= 2.0D;
        }

        int var8 = var1;
        SubInfo var9 = null;
        int var10 = ThumbNailLine.this.By.size();
        boolean var11 = true;
        if (var1 <= var2 && (double)var1 >= (double)var2 - (var4 < 0 ? (double)ThumbNailLine.this.we : var6)) {
            var11 = false;
        } else {
            for(int var12 = 0; var12 < var10; ++var12) {
                var9 = (SubInfo)ThumbNailLine.this.By.get(var12);
                int var13 = var9.mine();
                if (var8 <= var13 && (double)var8 >= (double)var13 - var6) {
                    var11 = false;
                    break;
                }
            }
        }

        return var11;
    }

    private int Tempest(int var1) {
        SubInfo var2 = null;
        SubInfo var3 = null;
        int var4 = ThumbNailLine.this.By.size();
        boolean var5 = null == ThumbNailLine.this.other;

        for(int var6 = 0; var6 < var4; ++var6) {
            var2 = (SubInfo)ThumbNailLine.this.By.get(var6);
            if ((var5 || ThumbNailLine.this.other.I() != var2.I()) && var1 < var2.of()) {
                if (null != var3) {
                    if (var3.of() > var2.of()) {
                        var3 = var2;
                    }
                } else {
                    var3 = var2;
                }
            }
        }

        if (null != var3) {
            return var3.of();
        } else {
            return ThumbNailLine.this.sweet[0] - ThumbNailLine.this.Tempest() + ThumbNailLine.this.mine();
        }
    }

    public int thing(int var1) {
        int var2 = ThumbNailLine.this.Tempest(var1);
        int var3 = ThumbNailLine.this.of(var2);
        return var3;
    }

    public int thing() {
        return null != ThumbNailLine.this.other && null != ThumbNailLine.this.other.acknowledge() ? ThumbNailLine.this.other.acknowledge().left : -1;
    }

    public void thing(boolean var1) {
        ThumbNailLine.this.thiss = var1;
    }

    public void of(boolean var1) {
        ThumbNailLine.this.madness = var1;
    }

    public void darkness(boolean var1) {
        ThumbNailLine.this.yet = var1;
    }

    private void This(float var1) {
        ThumbNailLine.this.Though = 0;
        if (ThumbNailLine.this.madness) {
            ThumbNailLine.this.Though = ThumbNailLine.this.thing(var1);
            if (ThumbNailLine.this.Though != 0) {
                ThumbNailLine.this.be = true;
            } else {
                ThumbNailLine.this.be = false;
            }
        } else {
            ThumbNailLine.this.be = false;
        }

        ThumbNailLine.this.invalidate();
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (!ThumbNailLine.this.thiss) {
            return false;
        } else {
            switch(var1.getAction()) {
                case 0:
                    ThumbNailLine.this.in = false;
                    ThumbNailLine.this.of = false;
                    ThumbNailLine.this.is = var1.getPointerId(var1.getPointerCount() - 1);
                    ThumbNailLine.this.method = var1.findPointerIndex(ThumbNailLine.this.is);
                    ThumbNailLine.this.there = var1.getX(ThumbNailLine.this.method);
                    ThumbNailLine.this.This(ThumbNailLine.this.there);
                    ThumbNailLine.this.postDelayed(ThumbNailLine.this.any, 300L);
                    break;
                case 1:
                case 3:
                    if (ThumbNailLine.this.be && ThumbNailLine.this.in && ThumbNailLine.this.Though != 0) {
                        ThumbNailLine.this.V();
                        ThumbNailLine.this.would.This();
                        ThumbNailLine.this.invalidate();
                    }

                    ThumbNailLine.this.be = false;
                    break;
                case 2:
                    ThumbNailLine.this.method = var1.findPointerIndex(ThumbNailLine.this.is);
                    if (ThumbNailLine.this.method < 0) {
                        return false;
                    }

                    int var2 = (int)var1.getX(ThumbNailLine.this.method);
                    int var3 = -((int)((float)var2 - ThumbNailLine.this.there));
                    HorizontalScrollView var4;
                    if (!ThumbNailLine.this.be) {
                        var4 = (HorizontalScrollView)ThumbNailLine.this.getParent().getParent();
                        var4.smoothScrollBy(var3, 0);
                        return false;
                    }

                    if (!ThumbNailLine.this.in && !ThumbNailLine.this.of) {
                        if (Math.abs(var3) >= 50) {
                            ThumbNailLine.this.of = true;
                            ThumbNailLine.this.removeCallbacks(ThumbNailLine.this.any);
                            ThumbNailLine.this.in = false;
                            return false;
                        }

                        ThumbNailLine.this.of = false;
                    }

                    if (ThumbNailLine.this.in) {
                        ThumbNailLine.this.be = ThumbNailLine.this.V(var2);
                        if (ThumbNailLine.this.be) {
                            ThumbNailLine.this.V();
                            ThumbNailLine.this.invalidate();
                        }
                    } else if (ThumbNailLine.this.of) {
                        var4 = (HorizontalScrollView)ThumbNailLine.this.getParent().getParent();
                        var4.smoothScrollBy(var3, 0);
                        return false;
                    }
                    break;
                default:
                    ThumbNailLine.this.be = false;
            }

            return ThumbNailLine.this.be;
        }
    }

    public int of(int var1) {
        return (int)((double)ThumbNailLine.this.word * ((double)(var1 - ThumbNailLine.this.mine()) / ((double)ThumbNailLine.this.sweet[0] + 0.0D)));
    }

    private boolean V(int var1) {
        if (ThumbNailLine.this.other == null) {
            return true;
        } else {
            int var2;
            int var3;
            SubInfo var6;
            if (1 == ThumbNailLine.this.Though) {
                if (var1 < ThumbNailLine.this.other.of()) {
                    var2 = ThumbNailLine.this.This(false, ThumbNailLine.this.other.thing(), (float)var1);
                    if (var1 < var2) {
                        if (ThumbNailLine.this.other.thing() - ThumbNailLine.this.other.of() < 5) {
                            var1 = ThumbNailLine.this.other.of();
                        } else {
                            var1 = var2;
                        }
                    }

                    var3 = ThumbNailLine.this.i(ThumbNailLine.this.other.I());
                    var6 = ThumbNailLine.this.Though(var3);
                    if (null != var6) {
                        var6.This(var1);
                        var6.This(ThumbNailLine.this.of(var1), var6.From());
                        ThumbNailLine.this.By.set(var3, var6);
                        ThumbNailLine.this.other.This(var1);
                        ThumbNailLine.this.other.This(ThumbNailLine.this.of(var1), ThumbNailLine.this.other.From());
                    }
                } else if (var1 > ThumbNailLine.this.other.of()) {
                    var2 = ThumbNailLine.this.other.thing() - 5;
                    if (ThumbNailLine.this.other.of() <= var2) {
                        if (var1 > var2) {
                            var1 = var2;
                        }

                        var3 = ThumbNailLine.this.i(ThumbNailLine.this.other.I());
                        var6 = ThumbNailLine.this.Though(var3);
                        if (null != var6) {
                            var6.This(var1);
                            var6.This(ThumbNailLine.this.of(var1), var6.From());
                            ThumbNailLine.this.By.set(var3, var6);
                            ThumbNailLine.this.other.This(var1);
                            ThumbNailLine.this.other.This(ThumbNailLine.this.of(var1), ThumbNailLine.this.other.From());
                        }
                    }
                }

                return true;
            } else if (2 == ThumbNailLine.this.Though) {
                if (var1 > ThumbNailLine.this.other.thing()) {
                    var2 = ThumbNailLine.this.other.of();
                    var3 = ThumbNailLine.this.Tempest(var2 + 0);
                    if (var3 > ThumbNailLine.this.other.of()) {
                        var1 = Math.min(var3, var1);
                    }

                    int var4 = ThumbNailLine.this.i(ThumbNailLine.this.other.I());
                    SubInfo var5 = ThumbNailLine.this.Though(var4);
                    if (null != var5) {
                        var5.thing(var1);
                        var5.This(var5.mine(), ThumbNailLine.this.of(var1));
                        ThumbNailLine.this.By.set(var4, var5);
                        ThumbNailLine.this.other.thing(var1);
                        ThumbNailLine.this.other.This(ThumbNailLine.this.other.mine(), ThumbNailLine.this.of(var1));
                    }
                } else if (var1 < ThumbNailLine.this.other.thing()) {
                    var2 = ThumbNailLine.this.other.thing() - ThumbNailLine.this.other.of();
                    if (var2 >= 5) {
                        var3 = ThumbNailLine.this.i(ThumbNailLine.this.other.I());
                        var6 = ThumbNailLine.this.Though(var3);
                        if (null != var6) {
                            int var7 = ThumbNailLine.this.other.of() + 5;
                            if (var1 < var7) {
                                var1 = var7;
                            }

                            var6.thing(var1);
                            var6.This(var6.mine(), ThumbNailLine.this.of(var1));
                            ThumbNailLine.this.By.set(var3, var6);
                            ThumbNailLine.this.other.thing(var1);
                            ThumbNailLine.this.other.This(ThumbNailLine.this.other.mine(), ThumbNailLine.this.of(var1));
                        }
                    }
                }

                return true;
            } else {
                return false;
            }
        }
    }

    private int thing(float var1) {
        byte var2 = 0;
        if (null != ThumbNailLine.this.other) {
            int var3 = (ThumbNailLine.this.other.thing() + ThumbNailLine.this.other.of()) / 2;
            boolean var4 = ThumbNailLine.this.This(var1, ThumbNailLine.this.other.of());
            boolean var5 = ThumbNailLine.this.This(var1, ThumbNailLine.this.other.thing());
            if (var4 && var5) {
                if (var1 < (float)var3) {
                    var2 = 1;
                } else {
                    var2 = 2;
                }
            } else if (var4) {
                var2 = 1;
            } else if (var5) {
                var2 = 2;
            }
        }

        return var2;
    }

    public void of() {
        ThumbNailLine.this.other = null;
        ThumbNailLine.this.V = false;
        ThumbNailLine.this.invalidate();
    }

    public void darkness() {
        ThumbNailLine.this.By.clear();
        ThumbNailLine.this.of();
    }

    public void This(ArrayList<SubInfo> var1) {
        ThumbNailLine.this.By.clear();

        SubInfo var3;
        for(Iterator var2 = var1.iterator(); var2.hasNext(); ThumbNailLine.this.By.add(var3)) {
            var3 = (SubInfo)var2.next();
            if (var3.From() != 0) {
                int var4 = ThumbNailLine.this.thing((long)var3.mine());
                int var5 = ThumbNailLine.this.thing((long)var3.From());
                var3.acknowledge().set(var4, 0, var5, staticc.thing);
            }
        }

        ThumbNailLine.this.invalidate();
    }

    public int[] darkness(int var1) {
        try {
            if (null != ThumbNailLine.this.other) {
                return new int[]{ThumbNailLine.this.of(ThumbNailLine.this.other.of()), ThumbNailLine.this.of(ThumbNailLine.this.other.thing())};
            } else {
                Rect var2 = ThumbNailLine.this.Though(ThumbNailLine.this.i(var1)).acknowledge();
                return new int[]{ThumbNailLine.this.of(var2.left), ThumbNailLine.this.of(var2.right)};
            }
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public int[] I(int var1) {
        try {
            if (null != ThumbNailLine.this.other) {
                return new int[]{ThumbNailLine.this.other.of(), ThumbNailLine.this.other.thing()};
            } else {
                Rect var2 = ThumbNailLine.this.Though(ThumbNailLine.this.i(var1)).acknowledge();
                return new int[]{var2.left, var2.right};
            }
        } catch (Exception var3) {
            var3.printStackTrace();
            return null;
        }
    }

    public void This(int var1, String var2) {
        int var3 = ThumbNailLine.this.i(var1);
        if (var3 > -1 && var3 <= ThumbNailLine.this.By.size() - 1) {
            SubInfo var4 = (SubInfo)ThumbNailLine.this.By.get(var3);
            var4.This(var2);
            ThumbNailLine.this.By.set(var3, var4);
        }

        if (null != ThumbNailLine.this.other) {
            ThumbNailLine.this.other.This(var2);
        }

        ThumbNailLine.this.invalidate();
    }

    public void This(int var1, int var2, int var3) {
        int var4 = ThumbNailLine.this.i(var1);
        int var5 = ThumbNailLine.this.thing((long)var2);
        int var6 = ThumbNailLine.this.thing((long)var3);
        if (var4 > -1 && var4 <= ThumbNailLine.this.By.size() - 1) {
            SubInfo var7 = (SubInfo)ThumbNailLine.this.By.get(var4);
            var7.This(var5);
            var7.thing(var6);
            var7.This(var2, var3);
            ThumbNailLine.this.By.set(var4, var7);
        }

        if (null != ThumbNailLine.this.other) {
            ThumbNailLine.this.other.This(var5);
            ThumbNailLine.this.other.thing(var6);
            ThumbNailLine.this.other.This(var2, var3);
        }

        ThumbNailLine.this.invalidate();
    }

    public SubInfo thing(int var1, int var2, int var3) {
        int var4 = ThumbNailLine.this.i(var1);
        int var5 = ThumbNailLine.this.thing((long)var2);
        int var6 = ThumbNailLine.this.thing((long)var3);
        SubInfo var7 = null;
        if (var4 > -1 && var4 <= ThumbNailLine.this.By.size() - 1) {
            var7 = (SubInfo)ThumbNailLine.this.By.get(var4);
            var7.This(var5);
            var7.thing(var6);
            var7.This(var2, var3);
            ThumbNailLine.this.By.set(var4, var7);
        }

        if (null != ThumbNailLine.this.other) {
            ThumbNailLine.this.other.This(var5);
            ThumbNailLine.this.other.thing(var6);
            ThumbNailLine.this.other.This(var2, var3);
        }

        ThumbNailLine.this.invalidate();
        return var7;
    }

    private synchronized int i(int var1) {
        int var2 = -1;
        int var3 = ThumbNailLine.this.By.size();

        for(int var5 = 0; var5 < var3; ++var5) {
            SubInfo var4 = (SubInfo)ThumbNailLine.this.By.get(var5);
            if (var1 == var4.I()) {
                var2 = var5;
                break;
            }
        }

        return var2;
    }

    public void acknowledge(int var1) {
        SubInfo var2 = ThumbNailLine.this.Though(ThumbNailLine.this.i(var1));
        if (null != var2) {
            ThumbNailLine.this.other = new SubInfo(var2, staticc.thing);
            if (null != ThumbNailLine.this.other) {
                ThumbNailLine.this.V = true;
                ThumbNailLine.this.invalidate();
            }
        } else {
            Log.e("ThumbNailLine", "editSub: 未找到原subInfo");
        }

    }

    private SubInfo Though(int var1) {
        return var1 >= 0 && var1 <= ThumbNailLine.this.By.size() - 1 ? (SubInfo)ThumbNailLine.this.By.get(var1) : null;
    }

    public void mine(int var1) {
        int var2 = ThumbNailLine.this.i(var1);
        if (-1 < var2 && var2 <= ThumbNailLine.this.By.size() - 1) {
            SubInfo var3 = (SubInfo)ThumbNailLine.this.By.remove(var2);
            if (null != var3 && null != ThumbNailLine.this.other && var3.I() == ThumbNailLine.this.other.I()) {
                ThumbNailLine.this.of();
            }
        }

        ThumbNailLine.this.invalidate();
    }

    private void V() {
        if (null != ThumbNailLine.this.other) {
            ThumbNailLine.this.would.This(ThumbNailLine.this.other.I(), ThumbNailLine.this.of(ThumbNailLine.this.other.of()), ThumbNailLine.this.of(ThumbNailLine.this.other.thing()));
        }

    }

    public void This(neww var1) {
        ThumbNailLine.this.would = var1;
    }

    public void This(VirtualVideo var1, boolean var2) {
        ThumbNailLine.this.and = var2;
        ThumbNailLine.this.smell = var1;
    }

    public void This(VirtualVideo var1) {
        ThumbNailLine.this.This(var1, false);
    }

    public int[] This(int var1, int var2) {
        ThumbNailLine.this.as = var2;
        ThumbNailLine.this.word = var1;
        ThumbNailLine.this.e = Math.max(1, Math.min(30, (int)((double)ThumbNailLine.this.word / 2000.0D)));
        ThumbNailLine.this.f = ThumbNailLine.this.word / ThumbNailLine.this.e;
        ThumbNailLine.this.sweet[0] = staticc.This * ThumbNailLine.this.e;
        ThumbNailLine.this.sweet[1] = staticc.thing;
        int var3 = ThumbNailLine.this.word % ThumbNailLine.this.f;
        if (var3 > 0) {
            ThumbNailLine.this.Romeo = ThumbNailLine.this.word - (int)((double)ThumbNailLine.this.f * 0.3D);
            ThumbNailLine.this.sweet[0] += staticc.This / 2;
        }

        ThumbNailLine.this.i.set(ThumbNailLine.this.mine(), 0, ThumbNailLine.this.sweet[0] + ThumbNailLine.this.mine(), staticc.thing);
        ThumbNailLine.this.From();
        ThumbNailLine.this.m = true;
        return ThumbNailLine.this.sweet;
    }

    private void This(Context var1) {
        int var2 = (int)Runtime.getRuntime().maxMemory();
        int var3 = var2 / 64;
        ThumbNailLine.this.c = new LruCache<Integer, ThumbNailLine.doo>(var3) {
        protected int This(Integer var1, ThumbNailLine.doo var2) {
            return null != var2 && null != var2.of && !var2.of.isRecycled() ? var2.of.getByteCount() : 0;
        }

        protected void This(boolean var1, Integer var2, ThumbNailLine.doo var3, ThumbNailLine.doo var4) {
            super.entryRemoved(var1, var2, var3, var4);
            if (null != var3) {
                var3.This();
            }

        }
        };
    }

    private ExecutorService i() {
        if (ThumbNailLine.this.d == null) {
            Class var1 = ExecutorService.class;
            synchronized(ExecutorService.class) {
                if (ThumbNailLine.this.d == null) {
                    ThumbNailLine.this.d = Executors.newFixedThreadPool(4);
                }
            }
        }

        return ThumbNailLine.this.d;
    }

    private void This(Integer var1, Rect var2, Bitmap var3) {
        if (ThumbNailLine.this.This(var1) == null && var3 != null) {
            ThumbNailLine.doo var4 = new ThumbNailLine.doo(var1, var2, var3);
            var4.darkness = false;
            ThumbNailLine.this.c.put(var1, var4);
        }

    }

    private Bitmap This(Integer var1) {
        ThumbNailLine.doo var2 = (ThumbNailLine.doo)ThumbNailLine.this.c.get(var1);
        return null != var2 ? var2.of : null;
    }

    public void From(int var1) {
        ThumbNailLine.this.g = (int)Math.ceil(((double)var1 + 0.0D) / (double)staticc.This) + 2;
    }

    public void The(int var1) {
        long var2 = System.currentTimeMillis();
        ThumbNailLine.this.h = (int)Math.ceil(((double)(var1 - ThumbNailLine.this.as) + 0.0D) / (double)staticc.This) - 2;
        ThumbNailLine.this.k = ThumbNailLine.this.h * ThumbNailLine.this.f;
        ThumbNailLine.this.l = (ThumbNailLine.this.h + ThumbNailLine.this.g) * ThumbNailLine.this.f;
        if (ThumbNailLine.this.j == 0L || var2 - ThumbNailLine.this.j > 800L) {
            Rect var4;
            int var6;
            int var7;
            if (ThumbNailLine.this.Romeo > 0) {
                ThumbNailLine.doo var5 = (ThumbNailLine.doo)ThumbNailLine.this.c.get(ThumbNailLine.this.Romeo);
                if (null == var5 || !var5.darkness) {
                    var6 = staticc.This / 2;
                    var7 = ThumbNailLine.this.sweet[0] - var6 + ThumbNailLine.this.mine();
                    var4 = new Rect(var7, 0, var7 + var6, staticc.thing);
                    ThumbNailLine.this.From.set(0, 0, var6, staticc.thing);
                    ThumbNailLine.this.This(ThumbNailLine.this.Romeo, var4);
                }
            }

            int var10 = ThumbNailLine.this.mine() + ThumbNailLine.this.h * staticc.This;

            for(var6 = 0; var6 < ThumbNailLine.this.g; ++var6) {
                var7 = (int)(((double)(ThumbNailLine.this.h + var6) + 0.5D) * (double)ThumbNailLine.this.f);
                if (0 < var7 && var7 <= ThumbNailLine.this.word) {
                    ThumbNailLine.doo var8 = (ThumbNailLine.doo)ThumbNailLine.this.c.get(var7);
                    if (null == var8 || null == var8.of || !var8.darkness) {
                        int var9 = var10 + var6 * staticc.This;
                        if (var9 <= ThumbNailLine.this.sweet[0]) {
                            var4 = new Rect(var9, 0, var9 + staticc.This, staticc.thing);
                            ThumbNailLine.this.This(var7, var4);
                        }
                    }
                }
            }

            ThumbNailLine.this.j = var2;
            ThumbNailLine.this.invalidate();
        }

    }

    private void This(final int var1, final Rect var2) {
        Bitmap var3 = ThumbNailLine.this.This((Integer) var1);
        boolean var4 = var3 != null && !var3.isRecycled();
        if (var4) {
            ThumbNailLine.this.b.sendEmptyMessage(6);
        } else if (ThumbNailLine.this.m && !var4) {
            ThumbNailLine.doo var5 = new ThumbNailLine.doo(var1, var2, (Bitmap)null);
            var5.darkness = true;
            ThumbNailLine.this.c.put(var1, var5);
            ThumbNailLine.this.i().execute(new Runnable() {
                public void run() {
                    if ((ThumbNailLine.this.k > var1 || var1 > ThumbNailLine.this.l) && var1 != ThumbNailLine.this.Romeo) {
                        ThumbNailLine.doo var3 = ThumbNailLine.this.new doo(var1, var2, (Bitmap)null);
                        var3.darkness = false;
                        ThumbNailLine.this.c.put(var1, var3);
                    } else {
                        Bitmap var1x = Bitmap.createBitmap(staticc.This, staticc.thing, Config.ARGB_8888);
                        if (ThumbNailLine.this.smell != null && ThumbNailLine.this.smell.getSnapshot(ThumbNailLine.this.getContext(), switchh.This(var1), var1x, ThumbNailLine.this.and)) {
                            ThumbNailLine.this.This(var1, var2, var1x);
                            ThumbNailLine.this.b.sendEmptyMessage(6);
                        } else {
                            ThumbNailLine.doo var2x = ThumbNailLine.this.new doo(var1, var2, (Bitmap)null);
                            var2x.darkness = false;
                            ThumbNailLine.this.c.put(var1, var2x);
                            var1x.recycle();
                        }
                    }

                }
            });
        }

    }

    public void I() {
        ThumbNailLine.this.I(false);
    }

    public void I(boolean var1) {
        ThumbNailLine.this.m = false;
        ThumbNailLine.this.j = 0L;
        if (var1) {
            ThumbNailLine.this.smell = null;
            if (null != ThumbNailLine.this.s && !ThumbNailLine.this.s.isRecycled()) {
                ThumbNailLine.this.s.recycle();
            }

            if (null != ThumbNailLine.this.a && !ThumbNailLine.this.a.isRecycled()) {
                ThumbNailLine.this.a.recycle();
            }

            if (null != ThumbNailLine.this.name && !ThumbNailLine.this.name.isRecycled()) {
                ThumbNailLine.this.name.recycle();
            }

            if (null != ThumbNailLine.this.That && !ThumbNailLine.this.That.isRecycled()) {
                ThumbNailLine.this.That.recycle();
            }
        }

        ThumbNailLine.this.c.evictAll();
        ThumbNailLine.this.k = 0;
        ThumbNailLine.this.l = 0;
        File var2 = new File(importt.be());
        File[] var3 = var2.listFiles(new FilenameFilter() {
            public boolean accept(File var1, String var2) {
                return var2.endsWith(".png");
            }
        });
        if (null != var3 && var3.length > 0) {
            for(int var4 = 0; var4 < var3.length; ++var4) {
                var3[var4].delete();
            }
        }

    }

    private int This(long var1) {
        return (int)(ThumbNailLine.this.acknowledge() * (double)var1 / (double)ThumbNailLine.this.word);
    }

    private int thing(long var1) {
        return ThumbNailLine.this.This(var1) + ThumbNailLine.this.mine();
    }

    public double acknowledge() {
        return (double)ThumbNailLine.this.sweet[0] + 0.0D;
    }

    private class doo {
        int This;
        Rect thing;
        Bitmap of;
        boolean darkness = false;

        public doo(int var2, Rect var3, Bitmap var4) {
            this.This = var2;
            this.thing = var3;
            this.of = var4;
        }

        public String toString() {
            return "ThumbInfo [nTime=" + this.This + ", rect=" + this.thing + ", bmp=" + (null != this.of ? this.of.getByteCount() : "null") + ", isloading=" + this.darkness + "]";
        }

        public void This() {
            if (null != this.of) {
                if (!this.of.isRecycled()) {
                    this.of.recycle();
                }

                this.of = null;
            }

        }
    }
}
