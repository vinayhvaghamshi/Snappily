package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Display;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.view.WindowManager;
import android.widget.HorizontalScrollView;

import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.dimen;
import com.rd.veuisdk.videoeditor.widgets.doo;
import com.rd.veuisdk.videoeditor.widgets.iff;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TimeLine extends HorizontalScrollView {
    private List<iff> thing;
    private Handler of;
    private int darkness;
    private ScaleGestureDetector I;
    private int acknowledge;
    private boolean mine;
    private boolean From;
    private boolean The;
    private int Tempest;
    private boolean V;
    private Rect i;
    private Rect Though;
    private Paint thiss;
    private int be;
    private boolean madness;
    private boolean yet;
    private int there;
    private Runnable is;
    private int method;
    private int in;
    private Paint t;
    private String Hamlet;
    private int II;
    private Runnable ii;
    public doo This;

    public TimeLine(Context var1) {
        this(var1, (AttributeSet) null, 0);
    }

    public TimeLine(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public TimeLine(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        TimeLine.this.Tempest = 0;
        TimeLine.this.V = false;
        TimeLine.this.Though = new Rect();
        TimeLine.this.thiss = new Paint();
        TimeLine.this.t = new Paint();
        TimeLine.this.II = 0;
        TimeLine.this.ii = new Runnable() {
            public void run() {
                TimeLine.this.mine = false;
                Iterator var1 = TimeLine.this.thing.iterator();

                while (var1.hasNext()) {
                    iff var2 = (iff) var1.next();
                    var2.thing(TimeLine.this, TimeLine.this.getScrollX(), TimeLine.this.getScrollY(), TimeLine.this.From);
                }

                TimeLine.this.From = false;
            }
        };
        TimeLine.this.thiss.setAntiAlias(true);
        TimeLine.this.thiss.setColor(TimeLine.this.getResources().getColor(color.main_orange));
        TimeLine.this.The = true;
        TimeLine.this.thing = new ArrayList();
        TimeLine.this.of = new Handler();
        @SuppressLint("WrongConstant") WindowManager var4 = (WindowManager) var1.getSystemService("window");
        Display var5 = var4.getDefaultDisplay();
        TimeLine.this.darkness = var5.getWidth() / 2;
        TimeLine.this.be = TimeLine.this.darkness - 2;
        TimeLine.this.is = new Runnable() {
            public void run() {
                TimeLine.this.there--;
                if (TimeLine.this.there <= 0 && !TimeLine.this.yet && !TimeLine.this.madness) {
                    TimeLine.this.performLongClick();
                }
            }
        };
    }

    public int This() {
        return TimeLine.this.be;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (null != TimeLine.this.This) {
            int var2 = var1.getAction();
            if (var2 == 0) {
                TimeLine.this.V = true;
                TimeLine.this.Tempest = (int) var1.getX();
                TimeLine.this.This.This();
                TimeLine.this.From = false;
            } else if (var2 == 2) {
                TimeLine.this.V = true;
                TimeLine.this.Tempest = (int) var1.getX();
                TimeLine.this.This.thing();
                TimeLine.this.From = false;
            } else if (var2 == 3 || var2 == 1) {
                TimeLine.this.This.of();
                TimeLine.this.V = false;
                TimeLine.this.Tempest = (int) var1.getX();
                TimeLine.this.From = true;
            }
        }

        if (TimeLine.this.The) {
            if (null != TimeLine.this.I) {
                TimeLine.this.I.onTouchEvent(var1);
            }

            return super.onTouchEvent(var1);
        } else {
            if (TimeLine.this.I.isInProgress()) {
                MotionEvent var3 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0F, 0.0F, 0);
                if (null != TimeLine.this.I) {
                    TimeLine.this.I.onTouchEvent(var3);
                }

                var3.recycle();
            }

            return true;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        if (null != TimeLine.this.I) {
            TimeLine.this.I.onTouchEvent(var1);
        }

        if (null != TimeLine.this.This && var1.getAction() == 0) {
            TimeLine.this.V = true;
            TimeLine.this.This.This();
        }

        return false;
    }

    public void This(iff var1) {
        TimeLine.this.thing.add(var1);
    }

    public void thing(iff var1) {
        TimeLine.this.thing.remove(var1);
    }

    public void This(int var1, boolean var2) {
        if (TimeLine.this.getScrollX() != var1) {
            TimeLine.this.From = true;
            if (var2) {
                TimeLine.this.smoothScrollTo(var1, 0);
            } else {
                TimeLine.this.scrollTo(var1, 0);
            }

        }
    }

    public void computeScroll() {
        super.computeScroll();
        int var1 = TimeLine.this.getScrollX();
        if (TimeLine.this.acknowledge != var1) {
            TimeLine.this.acknowledge = var1;
            if (!TimeLine.this.madness && Math.abs(TimeLine.this.Tempest - var1) > 10) {
                TimeLine.this.madness = true;
            }

            TimeLine.this.of.removeCallbacks(TimeLine.this.ii);
            if (!TimeLine.this.V) {
                TimeLine.this.of.postDelayed(TimeLine.this.ii, 400L);
                int var2 = TimeLine.this.getScrollY();
                Iterator var3;
                iff var4;
                if (TimeLine.this.mine) {
                    var3 = TimeLine.this.thing.iterator();

                    while (var3.hasNext()) {
                        var4 = (iff) var3.next();
                        var4.This(TimeLine.this, var1, var2, TimeLine.this.From);
                    }
                } else {
                    TimeLine.this.mine = true;
                    var3 = TimeLine.this.thing.iterator();

                    while (var3.hasNext()) {
                        var4 = (iff) var3.next();
                        var4.of(TimeLine.this, var1, var2, TimeLine.this.From);
                    }
                }
            }
        }

    }

    protected void dispatchDraw(Canvas var1) {
        super.dispatchDraw(var1);
        var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        if (null != TimeLine.this.i) {
            TimeLine.this.Though.set(TimeLine.this.getScrollX() + TimeLine.this.i.left, TimeLine.this.i.top, TimeLine.this.i.right + TimeLine.this.getScrollX(), TimeLine.this.i.bottom);
            var1.drawRect(TimeLine.this.Though, TimeLine.this.thiss);
            if (!TextUtils.isEmpty(TimeLine.this.Hamlet)) {
                var1.drawText(TimeLine.this.Hamlet, (float) (TimeLine.this.Though.left - TimeLine.this.II / 2), (float) (TimeLine.this.i.bottom - 150), TimeLine.this.t);
            }
        }

    }

    public void This(String var1) {
        TimeLine.this.t.setAntiAlias(true);
        TimeLine.this.t.setTextSize((float) TimeLine.this.getResources().getDimensionPixelSize(dimen.text_size_18));
        TimeLine.this.t.setColor(TimeLine.this.getResources().getColor(color.main_orange));
        TimeLine.this.Hamlet = var1;
        TimeLine.this.II = (int) TimeLine.this.t.measureText(var1);
    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        TimeLine.this.method = (int) var1.getX();
        TimeLine.this.in = (int) var1.getY();
        if (var1.getAction() == 0) {
            ++TimeLine.this.there;
            TimeLine.this.yet = false;
            TimeLine.this.madness = false;
            TimeLine.this.postDelayed(TimeLine.this.is, (long) ViewConfiguration.getLongPressTimeout());
        } else if (var1.getAction() == 1 || var1.getAction() == 3) {
            TimeLine.this.yet = true;
        }

        return super.dispatchTouchEvent(var1);
    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        TimeLine.this.i = new Rect(TimeLine.this.be, 0, TimeLine.this.be + 4, TimeLine.this.getHeight() - 80);
    }
}
