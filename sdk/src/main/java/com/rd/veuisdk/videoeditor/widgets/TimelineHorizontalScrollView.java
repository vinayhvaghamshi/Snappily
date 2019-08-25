package com.rd.veuisdk.videoeditor.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.Rect;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewConfiguration;
import android.widget.HorizontalScrollView;

import com.rd.lib.utils.CoreUtils;
import com.rd.veuisdk.R.color;
import com.rd.veuisdk.R.drawable;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TimelineHorizontalScrollView extends HorizontalScrollView {
    private List<iff> thing;
    private Handler of;
    private int darkness;
    private ScaleGestureDetector I;
    private int acknowledge;
    private boolean mine;
    private boolean From;
    private boolean The;
    private String Tempest;
    private Runnable V;
    private Drawable i;
    private int Though;
    private boolean thiss;
    private boolean be;
    private boolean madness;
    private Rect yet;
    private Rect there;
    private Paint is;
    private boolean method;
    public com.rd.veuisdk.videoeditor.widgets.doo This;
    private TimelineHorizontalScrollView.doo in;
    private boolean t;
    private boolean Hamlet;
    private int II;
    private Runnable ii;
    private int What;
    private int s;
    private int a;
    private double name;

    public int This() {
        return TimelineHorizontalScrollView.this.darkness;
    }

    public void This(int var1) {
        TimelineHorizontalScrollView.this.darkness = var1;
        TimelineHorizontalScrollView.this.yet = new Rect(TimelineHorizontalScrollView.this.darkness - 5, 0, TimelineHorizontalScrollView.this.darkness + 5, TimelineHorizontalScrollView.this.getHeight());
        TimelineHorizontalScrollView.this.invalidate();
    }

    public TimelineHorizontalScrollView(Context var1, AttributeSet var2, int var3) {
        super(var1, var2, var3);
        TimelineHorizontalScrollView.this.Tempest = "TimelineHorizontalScrollView";
        TimelineHorizontalScrollView.this.V = new Runnable() {
            public void run() {
                TimelineHorizontalScrollView.this.mine = false;
                Iterator var1 = TimelineHorizontalScrollView.this.thing.iterator();

                while (var1.hasNext()) {
                    iff var2 = (iff) var1.next();
                    var2.thing(TimelineHorizontalScrollView.this, TimelineHorizontalScrollView.this.getScrollX(), TimelineHorizontalScrollView.this.getScrollY(), TimelineHorizontalScrollView.this.From);
                }

                TimelineHorizontalScrollView.this.From = true;
            }
        };
        TimelineHorizontalScrollView.this.Though = 0;
        TimelineHorizontalScrollView.this.thiss = false;
        TimelineHorizontalScrollView.this.be = false;
        TimelineHorizontalScrollView.this.madness = true;
        TimelineHorizontalScrollView.this.there = new Rect();
        TimelineHorizontalScrollView.this.is = new Paint();
        TimelineHorizontalScrollView.this.method = false;
        TimelineHorizontalScrollView.this.a = 0;
        TimelineHorizontalScrollView.this.name = 1.0D;
        TimelineHorizontalScrollView.this.The = true;
        TimelineHorizontalScrollView.this.madness = true;
        TimelineHorizontalScrollView.this.thing = new ArrayList();
        TimelineHorizontalScrollView.this.of = new Handler();
        if (!TimelineHorizontalScrollView.this.isInEditMode()) {
            try {
                TimelineHorizontalScrollView.this.This(CoreUtils.getMetrics().widthPixels / 2);
            } catch (Exception var5) {
                throw new RuntimeException("Xpk SDK not initialized!");
            }
        }

        TimelineHorizontalScrollView.this.is.setColor(TimelineHorizontalScrollView.this.getResources().getColor(color.white));
        TimelineHorizontalScrollView.this.is.setStyle(Style.FILL);
        TimelineHorizontalScrollView.this.is.setAntiAlias(true);
        TimelineHorizontalScrollView.this.i = TimelineHorizontalScrollView.this.getResources().getDrawable(drawable.line_hand);
        TimelineHorizontalScrollView.this.ii = new Runnable() {
            public void run() {
                TimelineHorizontalScrollView.this.be = false;
                TimelineHorizontalScrollView.this.II--;
                if (TimelineHorizontalScrollView.this.II <= 0 && !TimelineHorizontalScrollView.this.Hamlet && !TimelineHorizontalScrollView.this.t) {
                    if (null != TimelineHorizontalScrollView.this.in) {
                        TimelineHorizontalScrollView.this.in.This(TimelineHorizontalScrollView.this.What, TimelineHorizontalScrollView.this.s);
                        TimelineHorizontalScrollView.this.performLongClick();
                        TimelineHorizontalScrollView.this.of.postDelayed(new Runnable() {
                            public void run() {
                                TimelineHorizontalScrollView.this.thiss = false;
                                TimelineHorizontalScrollView.this.From = true;
                            }
                        }, 400L);
                    }

                }
            }
        };
    }

    public TimelineHorizontalScrollView(Context var1, AttributeSet var2) {
        this(var1, var2, 0);
    }

    public TimelineHorizontalScrollView(Context var1) {
        this(var1, (AttributeSet) null, 0);
    }

    public void This(boolean var1) {
        TimelineHorizontalScrollView.this.The = var1;
    }

    public void thing(boolean var1) {
        TimelineHorizontalScrollView.this.madness = var1;
    }

    public boolean onTouchEvent(MotionEvent var1) {
        if (!TimelineHorizontalScrollView.this.madness) {
            return true;
        } else {
            int var2 = var1.getAction();
            if (null != TimelineHorizontalScrollView.this.This) {
                if (var2 == 0) {
                    TimelineHorizontalScrollView.this.thiss = true;
                    TimelineHorizontalScrollView.this.Though = (int) var1.getX();
                    TimelineHorizontalScrollView.this.This.This();
                    TimelineHorizontalScrollView.this.From = false;
                    TimelineHorizontalScrollView.this.be = true;
                } else if (var2 == 2 && TimelineHorizontalScrollView.this.thiss) {
                    TimelineHorizontalScrollView.this.thiss = true;
                    TimelineHorizontalScrollView.this.Though = (int) var1.getX();
                    TimelineHorizontalScrollView.this.This.thing();
                    TimelineHorizontalScrollView.this.From = false;
                    TimelineHorizontalScrollView.this.be = true;
                } else if ((var2 == 1 || var2 == 3) && TimelineHorizontalScrollView.this.thiss) {
                    if (TimelineHorizontalScrollView.this.be) {
                        TimelineHorizontalScrollView.this.This.of();
                    }

                    TimelineHorizontalScrollView.this.Though = (int) var1.getX();
                }
            }

            if (var2 == 0) {
                Iterator var3 = TimelineHorizontalScrollView.this.thing.iterator();

                while (var3.hasNext()) {
                    iff var4 = (iff) var3.next();
                    var4.of(TimelineHorizontalScrollView.this, TimelineHorizontalScrollView.this.getScrollX(), TimelineHorizontalScrollView.this.getScrollY(), false);
                }
            }

            if (TimelineHorizontalScrollView.this.The) {
                if (null != TimelineHorizontalScrollView.this.I) {
                    TimelineHorizontalScrollView.this.I.onTouchEvent(var1);
                }

                return super.onTouchEvent(var1);
            } else {
                if (TimelineHorizontalScrollView.this.I.isInProgress()) {
                    MotionEvent var5 = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 3, 0.0F, 0.0F, 0);
                    if (null != TimelineHorizontalScrollView.this.I) {
                        TimelineHorizontalScrollView.this.I.onTouchEvent(var5);
                    }

                    var5.recycle();
                }

                return true;
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent var1) {
        if (null != TimelineHorizontalScrollView.this.I) {
            TimelineHorizontalScrollView.this.I.onTouchEvent(var1);
        }

        return false;
    }

    public void This(iff var1) {
        TimelineHorizontalScrollView.this.thing.add(var1);
    }

    public void thing(iff var1) {
        TimelineHorizontalScrollView.this.thing.remove(var1);
    }

    public void This(int var1, boolean var2) {
        if (TimelineHorizontalScrollView.this.getScrollX() != var1) {
            TimelineHorizontalScrollView.this.From = true;
            if (var2) {
                TimelineHorizontalScrollView.this.smoothScrollTo(var1, 0);
            } else {
                TimelineHorizontalScrollView.this.scrollTo(var1, 0);
            }
        }

    }

    public void thing(int var1, boolean var2) {
        TimelineHorizontalScrollView.this.From = true;
        if (var2) {
            TimelineHorizontalScrollView.this.smoothScrollBy(var1, 0);
        } else {
            TimelineHorizontalScrollView.this.scrollBy(var1, 0);
        }

    }

    public void thing() {
        TimelineHorizontalScrollView.this.thiss = false;
        TimelineHorizontalScrollView.this.invalidate();
    }

    public void computeScroll() {
        super.computeScroll();
        if (TimelineHorizontalScrollView.this.madness) {
            int var1 = TimelineHorizontalScrollView.this.getScrollX();
            if (TimelineHorizontalScrollView.this.acknowledge != var1) {
                TimelineHorizontalScrollView.this.acknowledge = var1;
                if (!TimelineHorizontalScrollView.this.t && Math.abs(TimelineHorizontalScrollView.this.Though - var1) > 10) {
                    TimelineHorizontalScrollView.this.t = true;
                }

                TimelineHorizontalScrollView.this.of.removeCallbacks(TimelineHorizontalScrollView.this.V);
                if (!TimelineHorizontalScrollView.this.thiss) {
                    TimelineHorizontalScrollView.this.of.postDelayed(TimelineHorizontalScrollView.this.V, 400L);
                    int var2 = TimelineHorizontalScrollView.this.getScrollY();
                    if (TimelineHorizontalScrollView.this.mine) {
                        Iterator var3 = TimelineHorizontalScrollView.this.thing.iterator();

                        while (var3.hasNext()) {
                            iff var4 = (iff) var3.next();
                            var4.This(TimelineHorizontalScrollView.this, var1, var2, TimelineHorizontalScrollView.this.From);
                        }
                    } else {
                        TimelineHorizontalScrollView.this.mine = true;
                    }
                }
            }
        }

    }

    protected void onSizeChanged(int var1, int var2, int var3, int var4) {
        super.onSizeChanged(var1, var2, var3, var4);
        TimelineHorizontalScrollView.this.yet = new Rect(TimelineHorizontalScrollView.this.darkness - 5, 0, TimelineHorizontalScrollView.this.darkness + 5, TimelineHorizontalScrollView.this.getHeight());
    }

    public void of(boolean var1) {
        TimelineHorizontalScrollView.this.method = var1;
    }

    protected void dispatchDraw(Canvas var1) {
        super.dispatchDraw(var1);
        if (null != TimelineHorizontalScrollView.this.yet) {
            var1.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
            int var2 = TimelineHorizontalScrollView.this.getScrollX();
            int var3 = TimelineHorizontalScrollView.this.getScrollX() + TimelineHorizontalScrollView.this.darkness;
            if (TimelineHorizontalScrollView.this.method) {
                var2 = var3 - 5;
                TimelineHorizontalScrollView.this.there.set(var2, TimelineHorizontalScrollView.this.yet.top, var2 + 10, TimelineHorizontalScrollView.this.yet.bottom);
                TimelineHorizontalScrollView.this.i.setBounds(TimelineHorizontalScrollView.this.there);
            } else {
                var2 = var3 - 2;
                TimelineHorizontalScrollView.this.there.set(var2, TimelineHorizontalScrollView.this.yet.top, var2 + 4, TimelineHorizontalScrollView.this.yet.bottom);
                var1.drawRect(TimelineHorizontalScrollView.this.there, TimelineHorizontalScrollView.this.is);
            }
        }

    }

    public void This(com.rd.veuisdk.videoeditor.widgets.doo var1) {
        TimelineHorizontalScrollView.this.This = var1;
    }

    public void This(TimelineHorizontalScrollView.doo var1) {
        TimelineHorizontalScrollView.this.in = var1;
    }

    public boolean dispatchTouchEvent(MotionEvent var1) {
        TimelineHorizontalScrollView.this.What = (int) var1.getX();
        TimelineHorizontalScrollView.this.s = (int) var1.getY();
        if (var1.getAction() == 0) {
            ++TimelineHorizontalScrollView.this.II;
            TimelineHorizontalScrollView.this.Hamlet = false;
            TimelineHorizontalScrollView.this.t = false;
            TimelineHorizontalScrollView.this.postDelayed(TimelineHorizontalScrollView.this.ii, (long) ViewConfiguration.getLongPressTimeout());
        } else if (var1.getAction() == 1 || var1.getAction() == 3) {
            TimelineHorizontalScrollView.this.Hamlet = true;
        }

        return super.dispatchTouchEvent(var1);
    }

    public void thing(int var1) {
        TimelineHorizontalScrollView.this.a = var1;
    }

    public void of(int var1) {
        int var2 = (int) ((double) var1 * TimelineHorizontalScrollView.this.name / (double) TimelineHorizontalScrollView.this.a);
        TimelineHorizontalScrollView.this.This(var2, true);
    }

    public void darkness(int var1) {
        TimelineHorizontalScrollView.this.name = (double) var1 + 0.0D;
    }

    public int of() {
        int var1 = (int) ((double) TimelineHorizontalScrollView.this.getScrollX() * ((double) TimelineHorizontalScrollView.this.a / TimelineHorizontalScrollView.this.name));
        return var1;
    }

    public interface doo {
        void This(int var1, int var2);
    }
}
