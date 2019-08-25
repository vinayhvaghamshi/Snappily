package com.rd.veuisdk.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.Point;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.AdapterView.OnItemClickListener;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.models.Scene;

import java.util.ArrayList;
import java.util.Collections;

@SuppressLint({"WrongCall"})
public class DraggableGridView extends ViewGroup {
    private int acknowledge;
    private int mine;
    private int From;
    private int The;
    private int Tempest = 0;
    private float V = 0.0F;
    private Handler i = new Handler();
    private int Though = -1;
    private int thiss = -1;
    private int be = -1;
    private int madness = -1;
    private boolean yet = true;
    private boolean there = false;
    private boolean is = false;
    public static int This = 150;
    protected ArrayList<Integer> thing = new ArrayList();
    protected DraggableGridView.forr of;
    protected OnClickListener darkness;
    private OnItemClickListener method;
    private int in = 0;
    private DraggableGridView.doo t;
    private int Hamlet;
    private int II;
    private int ii = 0;
    private int What;
    private int s;
    private int a;
    private int name;
    private boolean That;
    private ArrayList<Scene> which;
    private DraggableGridView.intt we;
    protected Runnable I;
    private boolean call;
    private Runnable rose;
    private int By;
    private int any;

    public void This(DraggableGridView.intt var1) {
        DraggableGridView.this.we = var1;
    }

    public DraggableGridView(Context var1, AttributeSet var2) {
        super(var1, var2);
        DraggableGridView.this.I = new Runnable() {
            public void run() {
                if (DraggableGridView.this.Though != -1) {
                    int var1;
                    int var2;
                    int var3;
                    if (DraggableGridView.this.in == 1) {
                        var3 = DraggableGridView.this.be;
                        var1 = DraggableGridView.this.mine / 3;
                        var2 = DraggableGridView.this.getBottom() - DraggableGridView.this.getTop() - DraggableGridView.this.mine / 3;
                    } else {
                        var3 = DraggableGridView.this.thiss;
                        var1 = DraggableGridView.this.mine / 3;
                        var2 = DraggableGridView.this.getRight() - DraggableGridView.this.getLeft() - DraggableGridView.this.mine / 3;
                    }

                    if (var3 < var1 && DraggableGridView.this.Tempest > 0) {
                        DraggableGridView.this.Tempest = DraggableGridView.this.Tempest - 20;
                    } else if (var3 > var2 && DraggableGridView.this.Tempest < DraggableGridView.this.I()) {
                        DraggableGridView.this.Tempest = DraggableGridView.this.Tempest + 20;
                    }
                } else if (DraggableGridView.this.V != 0.0F && !DraggableGridView.this.there) {
                    DraggableGridView.this.Tempest = (int) ((float) DraggableGridView.this.Tempest + DraggableGridView.this.V);
                    DraggableGridView.this.V = (float) ((double) DraggableGridView.this.V * 0.5D);
                    if ((double) Math.abs(DraggableGridView.this.V) < 0.25D) {
                        DraggableGridView.this.V = 0.0F;
                    }
                }

                if (!DraggableGridView.this.darkness() && DraggableGridView.this.Though == -1) {
                    if (DraggableGridView.this.ii != 0) {
                        DraggableGridView.this.Tempest = DraggableGridView.this.ii;
                        DraggableGridView.this.ii = 0;
                        DraggableGridView.this.i.postDelayed(this, 25L);
                        return;
                    }
                } else {
                    DraggableGridView.this.i.postDelayed(this, 25L);
                }

                DraggableGridView.this.onLayout(true, DraggableGridView.this.getLeft(), DraggableGridView.this.getTop(), DraggableGridView.this.getRight(), DraggableGridView.this.getBottom());
            }
        };
        DraggableGridView.this.call = false;
        DraggableGridView.this.rose = new Runnable() {
            public void run() {
                DraggableGridView.this.call = true;
                DraggableGridView.this.thing();
                DraggableGridView.this.removeCallbacks(this);
            }
        };
        DraggableGridView.this.This();
        DraggableGridView.this.i.removeCallbacks(DraggableGridView.this.I);
        DraggableGridView.this.i.postAtTime(DraggableGridView.this.I, SystemClock.uptimeMillis() + 500L);
        DraggableGridView.this.setChildrenDrawingOrderEnabled(true);
        if (!DraggableGridView.this.isInEditMode()) {
            DisplayMetrics var3 = new DisplayMetrics();
            ((Activity) var1).getWindowManager().getDefaultDisplay().getMetrics(var3);
            DraggableGridView.this.The = var3.densityDpi;
        } else {
            DraggableGridView.this.The = 160;
        }

        DraggableGridView.this.mine = CoreUtils.dpToPixel(90.0F);
        DraggableGridView.this.From = CoreUtils.dpToPixel(5.0F);
        DraggableGridView.this.a = CoreUtils.dpToPixel(5.0F);
        DraggableGridView.this.name = CoreUtils.dpToPixel(5.0F);
    }

    public void This(int var1, int var2) {
        DraggableGridView.this.What = Math.round(DraggableGridView.this.getResources().getDimension(var1));
        DraggableGridView.this.s = Math.round(DraggableGridView.this.getResources().getDimension(var2));
        DraggableGridView.this.mine = Math.max(DraggableGridView.this.What, DraggableGridView.this.s);
    }

    protected void This() {
    }

    public void setOnClickListener(OnClickListener var1) {
        DraggableGridView.this.darkness = var1;
    }

    public void addView(View var1) {
        super.addView(var1);
        DraggableGridView.this.thing.add(-1);
    }

    public void removeViewAt(int var1) {
        super.removeViewAt(var1);
        DraggableGridView.this.thing.remove(var1);
    }

    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        if (null != DraggableGridView.this.of) {
            if (DraggableGridView.this.II == DraggableGridView.this.Hamlet) {
                try {
                    for (int var15 = 0; var15 < DraggableGridView.this.Hamlet; ++var15) {
                        if (var15 != DraggableGridView.this.Though) {
                            Point var14 = DraggableGridView.this.thing(var15);
                            View var16 = DraggableGridView.this.getChildAt(var15);
                            if (DraggableGridView.this.in == 0) {
                                var16.layout(var14.x, var14.y - DraggableGridView.this.From, var14.x + DraggableGridView.this.What + DraggableGridView.this.From, var14.y + DraggableGridView.this.s);
                            } else {
                                var16.layout(var14.x, var14.y, var14.x + DraggableGridView.this.What + DraggableGridView.this.From, var14.y + DraggableGridView.this.s + DraggableGridView.this.From);
                            }
                        }
                    }
                } catch (Exception var13) {
                }
            } else {
                DraggableGridView.iff var6;
                for (; DraggableGridView.this.Hamlet < DraggableGridView.this.getChildCount(); DraggableGridView.this.removeViewAt(DraggableGridView.this.getChildCount() - 1)) {
                    var6 = (DraggableGridView.iff) DraggableGridView.this.getChildAt(DraggableGridView.this.getChildCount() - 1);
                    if (null != var6) {
                        var6.removeAllViews();
                        var6 = null;
                    }
                }

                if (DraggableGridView.this.in == 0) {
                    DraggableGridView.this.acknowledge = DraggableGridView.this.Hamlet;
                }

                for (int var8 = 0; var8 < DraggableGridView.this.Hamlet; ++var8) {
                    if (var8 < DraggableGridView.this.getChildCount()) {
                        var6 = (DraggableGridView.iff) DraggableGridView.this.getChildAt(var8);
                    } else {
                        var6 = null;
                    }

                    View var7 = DraggableGridView.this.of.getView(var8, var6, DraggableGridView.this);
                    if (var6 == null) {
                        var6 = new DraggableGridView.iff(DraggableGridView.this.getContext(), var7);
                        DraggableGridView.this.addView(var6);
                    } else {
                        var7 = var6.This();
                    }

                    LayoutParams var9 = var7.getLayoutParams();
                    var9.width = DraggableGridView.this.What;
                    var9.height = DraggableGridView.this.s;
                    var7.setLayoutParams(var9);
                    @SuppressLint("WrongConstant") int var10 = getChildMeasureSpec(MeasureSpec.makeMeasureSpec(DraggableGridView.this.What, 1073741824), 0, var9.width);
                    @SuppressLint("WrongConstant") int var11 = getChildMeasureSpec(MeasureSpec.makeMeasureSpec(DraggableGridView.this.s, 1073741824), 0, var9.height);
                    var7.measure(var10, var11);
                    Point var12 = DraggableGridView.this.thing(var8);
                    if (DraggableGridView.this.in == 0) {
                        var6.layout(var12.x, var12.y - DraggableGridView.this.From, var12.x + DraggableGridView.this.What + DraggableGridView.this.From, var12.y + DraggableGridView.this.s);
                    } else {
                        var6.layout(var12.x, var12.y, var12.x + DraggableGridView.this.What + DraggableGridView.this.From, var12.y + DraggableGridView.this.s + DraggableGridView.this.From);
                    }
                }

                DraggableGridView.this.II = DraggableGridView.this.Hamlet;
                DraggableGridView.this.i.postDelayed(DraggableGridView.this.I, 25L);
            }
        }

    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        int var3 = DraggableGridView.this.What;
        if (0 != MeasureSpec.getMode(var1)) {
            var3 = MeasureSpec.getSize(var1);
        }

        int var4 = DraggableGridView.this.s;
        if (0 != MeasureSpec.getMode(var2)) {
            var4 = MeasureSpec.getSize(var2);
        }

        if (DraggableGridView.this.in != 0) {
            float var5 = (float) var3 / ((float) DraggableGridView.this.The / 160.0F);
            DraggableGridView.this.acknowledge = 2;
            int var6 = 120;

            for (var5 -= 140.0F; var5 > 0.0F; var6 += 20) {
                ++DraggableGridView.this.acknowledge;
                var5 -= (float) var6;
            }

            DraggableGridView.this.mine = var3 / DraggableGridView.this.acknowledge;
            DraggableGridView.this.mine = Math.round((float) DraggableGridView.this.mine * 0.9F);
            DraggableGridView.this.From = (var3 - DraggableGridView.this.mine * DraggableGridView.this.acknowledge) / (DraggableGridView.this.acknowledge + 1);
        } else {
            var4 = DraggableGridView.this.From * 2 + DraggableGridView.this.s;
        }

        DraggableGridView.this.setMeasuredDimension(var3, var4);
    }

    protected int getChildDrawingOrder(int var1, int var2) {
        if (DraggableGridView.this.Though == -1) {
            return var2;
        } else if (var2 == var1 - 1) {
            return DraggableGridView.this.Though;
        } else {
            return var2 >= DraggableGridView.this.Though ? var2 + 1 : var2;
        }
    }

    public int thing(int var1, int var2) {
        int var3;
        int var4;
        if (DraggableGridView.this.in == 1) {
            var3 = DraggableGridView.this.This(var1);
            var4 = DraggableGridView.this.This(var2 + DraggableGridView.this.Tempest);
            if (var3 > 4) {
                var3 = 4;
            }
        } else {
            var3 = DraggableGridView.this.This(var1 + DraggableGridView.this.Tempest);
            var4 = DraggableGridView.this.This(var2);
        }

        if (var3 != -1 && var4 != -1) {
            int var5 = var4 * DraggableGridView.this.acknowledge + var3;
            return var5 >= DraggableGridView.this.getChildCount() ? -1 : var5;
        } else {
            return -1;
        }
    }

    protected int This(int var1) {
        var1 -= DraggableGridView.this.From;

        for (int var2 = 0; var1 >= 0; ++var2) {
            if (var1 < DraggableGridView.this.mine) {
                return var2;
            }

            var1 -= DraggableGridView.this.mine;
        }

        return -1;
    }

    protected int of(int var1, int var2) {
        if (DraggableGridView.this.This(var2 + DraggableGridView.this.Tempest) == -1) {
            return -1;
        } else {
            int var3 = DraggableGridView.this.thing(var1 - DraggableGridView.this.mine / 4, var2);
            int var4 = DraggableGridView.this.thing(var1 + DraggableGridView.this.mine / 4, var2);
            if (var3 == -1 && var4 == -1) {
                return -1;
            } else if (var3 == var4) {
                return -1;
            } else {
                int var5 = -1;
                if (var4 > -1) {
                    var5 = var4;
                } else if (var3 > -1) {
                    var5 = var3 + 1;
                }

                return DraggableGridView.this.Though < var5 ? var5 - 1 : var5;
            }
        }
    }

    protected Point thing(int var1) {
        int var2 = 0;
        int var3 = 0;
        if (DraggableGridView.this.acknowledge <= 0) {
            var2 = var1;
            var3 = var1;
        } else {
            try {
                var2 = var1 % DraggableGridView.this.acknowledge;
                var3 = var1 / DraggableGridView.this.acknowledge;
            } catch (Exception var5) {
                var5.printStackTrace();
            }
        }

        return DraggableGridView.this.in == 1 ? new Point(DraggableGridView.this.From + (DraggableGridView.this.mine + DraggableGridView.this.From) * var2, DraggableGridView.this.mine * var3 - DraggableGridView.this.Tempest) : new Point(DraggableGridView.this.mine * var1 - DraggableGridView.this.Tempest, DraggableGridView.this.From);
    }

    public int This(View var1) {
        for (int var2 = 0; var2 < DraggableGridView.this.getChildCount(); ++var2) {
            if (DraggableGridView.this.getChildAt(var2) == var1) {
                return var2;
            }
        }

        return -1;
    }

    public void thing(View var1) {
        if (var1 instanceof DraggableGridView.iff) {
            int var2 = DraggableGridView.this.This(var1);
            if (var2 >= 0 && DraggableGridView.this.method != null) {
                DraggableGridView.iff var3 = (DraggableGridView.iff) var1;
                DraggableGridView.this.method.onItemClick((AdapterView) null, var3.This(), var2, -1L);
            }
        }

    }

    protected boolean thing() {
        if (!DraggableGridView.this.yet) {
            return false;
        } else {
            int var1 = DraggableGridView.this.acknowledge();
            if (var1 != -1) {
                DraggableGridView.this.Though = var1;
                View var2 = DraggableGridView.this.This(true);
                if (DraggableGridView.this.we != null) {
                    DraggableGridView.this.we.This(DraggableGridView.this.Though, var2);
                }

                return true;
            } else {
                return false;
            }
        }
    }

    public boolean onTouchEvent(MotionEvent var1) {
        int var2 = var1.getAction();
        switch (var2) {
            case 0:
                DraggableGridView.this.call = false;
                DraggableGridView.this.yet = true;
                DraggableGridView.this.thiss = (int) var1.getX();
                DraggableGridView.this.be = (int) var1.getY();
                DraggableGridView.this.there = true;
                DraggableGridView.this.is = false;
                DraggableGridView.this.Though = -1;
                DraggableGridView.this.darkness(true);
                if (DraggableGridView.this.getChildCount() > 1 && (!DraggableGridView.this.That || DraggableGridView.this.acknowledge() != DraggableGridView.this.Hamlet - 1)) {
                    DraggableGridView.this.postDelayed(DraggableGridView.this.rose, (long) ViewConfiguration.getLongPressTimeout());
                }
                break;
            case 1:
            case 3:
                if (-1 != DraggableGridView.this.Though) {
                    DraggableGridView.this.This(false);
                }

                if (DraggableGridView.this.call) {
                    if (null != DraggableGridView.this.we) {
                        DraggableGridView.this.we.This();
                    }
                } else {
                    if (!DraggableGridView.this.is) {
                        DraggableGridView.this.thing(DraggableGridView.this.mine());
                    }

                    DraggableGridView.this.of(false);
                    DraggableGridView.this.removeCallbacks(DraggableGridView.this.rose);
                }

                DraggableGridView.this.call = false;
                DraggableGridView.this.Though = -1;
                DraggableGridView.this.invalidate();
                break;
            case 2:
                if (Math.abs(var1.getX() - (float) DraggableGridView.this.thiss) > 20.0F || Math.abs(var1.getY() - (float) DraggableGridView.this.be) > 15.0F) {
                    DraggableGridView.this.call = false;
                    DraggableGridView.this.is = true;
                    DraggableGridView.this.removeCallbacks(DraggableGridView.this.rose);
                }

                if (!DraggableGridView.this.call) {
                    DraggableGridView.this.darkness((int) var1.getX(), (int) var1.getY());
                }
        }

        return true;
    }

    public void darkness(int var1, int var2) {
        int var3;
        if (DraggableGridView.this.in == 1) {
            var3 = DraggableGridView.this.be - var2;
        } else {
            var3 = DraggableGridView.this.thiss - var1;
        }

        if (DraggableGridView.this.Though != -1) {
            int var6 = var1 - DraggableGridView.this.By;
            byte var7 = 0;
            DraggableGridView.this.getChildAt(DraggableGridView.this.Though).layout(var6, var7, var6 + DraggableGridView.this.mine, var7 + DraggableGridView.this.mine);
            int var8 = DraggableGridView.this.of(var1, var2);
            if (DraggableGridView.this.madness != var8 && var8 != -1) {
                if (DraggableGridView.this.That && var8 == DraggableGridView.this.Hamlet - 1) {
                    DraggableGridView.this.of(var8 - 1);
                    DraggableGridView.this.madness = var8 - 1;
                } else {
                    DraggableGridView.this.of(var8);
                    DraggableGridView.this.madness = var8;
                }
            }

            DraggableGridView.this.i.removeCallbacks(DraggableGridView.this.I);
            DraggableGridView.this.i.post(DraggableGridView.this.I);
        } else {
            DraggableGridView.this.Tempest += var3;
            DraggableGridView.this.darkness();
            if (Math.abs(var3) > 2) {
                DraggableGridView.this.yet = false;
            }

            DraggableGridView.this.onLayout(true, DraggableGridView.this.getLeft(), DraggableGridView.this.getTop(), DraggableGridView.this.getRight(), DraggableGridView.this.getBottom());
        }

        DraggableGridView.this.thiss = var1;
        DraggableGridView.this.be = var2;
        DraggableGridView.this.V = (float) var3;
        if (DraggableGridView.this.V != 0.0F) {
            DraggableGridView.this.darkness(false);
        }

    }

    private void of(boolean var1) {
        if (DraggableGridView.this.Though != -1) {
            View var2 = DraggableGridView.this.getChildAt(DraggableGridView.this.Though);
            if (DraggableGridView.this.madness != -1) {
                DraggableGridView.this.of();
            } else {
                Point var3 = DraggableGridView.this.thing(DraggableGridView.this.Though);
                var2.layout(var3.x, var3.y, var3.x + DraggableGridView.this.mine, var3.y + DraggableGridView.this.mine);
            }

            var2.clearAnimation();
            if (var2 instanceof ImageView) {
                ((ImageView) var2).setAlpha(255);
            }

            if (DraggableGridView.this.of != null) {
                DraggableGridView.this.of.This(DraggableGridView.this.Though);
            }

            if (var1) {
                DraggableGridView.this.thing(var2);
                var1 = false;
            }
        }

        DraggableGridView.this.there = false;
        DraggableGridView.this.yet = false;
        DraggableGridView.this.madness = -1;
        DraggableGridView.this.Though = -1;
        DraggableGridView.this.i.removeCallbacks(DraggableGridView.this.I);
        DraggableGridView.this.i.post(DraggableGridView.this.I);
        DraggableGridView.this.darkness(false);
    }

    private void darkness(boolean var1) {
        View var2 = DraggableGridView.this.mine();
        if (null != var2) {
            var2.setPressed(var1);
        }

    }

    protected View This(boolean var1) {
        View var2 = DraggableGridView.this.getChildAt(DraggableGridView.this.Though);
        Point var3 = DraggableGridView.this.thing(DraggableGridView.this.Though);
        DraggableGridView.this.By = DraggableGridView.this.thiss - var3.x - 5;
        DraggableGridView.this.any = DraggableGridView.this.be - var3.y - 5;
        int var4 = DraggableGridView.this.thiss - DraggableGridView.this.By;
        int var5 = DraggableGridView.this.be - DraggableGridView.this.any;
        var2.layout(var4, var5, var4 + DraggableGridView.this.mine, var5 + DraggableGridView.this.mine);
        AlphaAnimation var6 = null;
        if (var1) {
            var6 = new AlphaAnimation(1.0F, 0.0F);
        } else {
            var6 = new AlphaAnimation(1.0F, 1.0F);
        }

        var6.setDuration((long) This);
        var6.setFillEnabled(true);
        var6.setFillAfter(true);
        var2.clearAnimation();
        var2.startAnimation(var6);
        var2.setPressed(false);
        return var2;
    }

    protected void of(int var1) {
        for (int var2 = 0; var2 < DraggableGridView.this.getChildCount(); ++var2) {
            View var3 = DraggableGridView.this.getChildAt(var2);
            if (var2 != DraggableGridView.this.Though) {
                int var4 = var2;
                if (DraggableGridView.this.Though < var1 && var2 >= DraggableGridView.this.Though + 1 && var2 <= var1) {
                    var4 = var2 - 1;
                } else if (var1 < DraggableGridView.this.Though && var2 >= var1 && var2 < DraggableGridView.this.Though) {
                    var4 = var2 + 1;
                }

                int var5 = var2;
                if ((Integer) DraggableGridView.this.thing.get(var2) != -1) {
                    var5 = (Integer) DraggableGridView.this.thing.get(var2);
                }

                if (var5 != var4) {
                    Point var6 = DraggableGridView.this.thing(var5);
                    Point var7 = DraggableGridView.this.thing(var4);
                    Point var8 = new Point(var6.x - var3.getLeft(), var6.y - var3.getTop());
                    Point var9 = new Point(var7.x - var3.getLeft(), var7.y - var3.getTop());
                    AlphaAnimation var10 = new AlphaAnimation(1.0F, 1.0F);
                    var10.setDuration((long) This);
                    AnimationSet var11 = new AnimationSet(true);
                    var11.setFillEnabled(true);
                    var11.setFillAfter(true);
                    TranslateAnimation var12 = new TranslateAnimation(0, (float) var8.x, 0, (float) var9.x, 0, (float) var8.y, 0, (float) var9.y);
                    var12.setDuration((long) This);
                    var11.addAnimation(var10);
                    var11.addAnimation(var12);
                    var3.clearAnimation();
                    var3.startAnimation(var11);
                    DraggableGridView.this.thing.set(var2, var4);
                }
            }
        }

    }

    protected void of() {
        if (DraggableGridView.this.of != null) {
            DraggableGridView.this.of.This(DraggableGridView.this.Though, DraggableGridView.this.madness);
        }

        ArrayList var1 = new ArrayList();

        int var2;
        for (var2 = 0; var2 < DraggableGridView.this.getChildCount(); ++var2) {
            DraggableGridView.this.getChildAt(var2).clearAnimation();
            var1.add(DraggableGridView.this.getChildAt(var2));
        }

        DraggableGridView.this.removeAllViews();

        while (DraggableGridView.this.Though != DraggableGridView.this.madness) {
            if (DraggableGridView.this.madness == var1.size()) {
                var1.add(var1.remove(DraggableGridView.this.Though));
                DraggableGridView.this.Though = DraggableGridView.this.madness;
            } else if (DraggableGridView.this.Though < DraggableGridView.this.madness) {
                Collections.swap(var1, DraggableGridView.this.Though, DraggableGridView.this.Though + 1);
                Collections.swap(DraggableGridView.this.which, DraggableGridView.this.Though, DraggableGridView.this.Though + 1);
                ++DraggableGridView.this.Though;
            } else if (DraggableGridView.this.Though > DraggableGridView.this.madness) {
                Collections.swap(var1, DraggableGridView.this.Though, DraggableGridView.this.Though - 1);
                Collections.swap(DraggableGridView.this.which, DraggableGridView.this.Though, DraggableGridView.this.Though - 1);
                --DraggableGridView.this.Though;
            }
        }

        for (var2 = 0; var2 < var1.size(); ++var2) {
            DraggableGridView.this.thing.set(var2, -1);
            DraggableGridView.this.addView((View) var1.get(var2));
            DraggableGridView.this.of.getView(var2, (View) var1.get(var2), DraggableGridView.this);
        }

        DraggableGridView.this.onLayout(true, DraggableGridView.this.getLeft(), DraggableGridView.this.getTop(), DraggableGridView.this.getRight(), DraggableGridView.this.getBottom());
    }

    protected boolean darkness() {
        byte var1 = 3;
        int var2 = DraggableGridView.this.in == 1 ? DraggableGridView.this.getHeight() / 2 : DraggableGridView.this.getWidth() / 2;
        int var3 = DraggableGridView.this.I();
        var3 = Math.max(var3, 0);
        int var4 = DraggableGridView.this.Tempest;
        if (DraggableGridView.this.Tempest < -var2) {
            DraggableGridView.this.Tempest = -var2;
            DraggableGridView.this.V = 0.0F;
        } else if (DraggableGridView.this.Tempest > var3 + var2) {
            DraggableGridView.this.Tempest = var3 + var2;
            DraggableGridView.this.V = 0.0F;
        } else if (DraggableGridView.this.Tempest < 0) {
            if (DraggableGridView.this.Tempest >= -var1) {
                DraggableGridView.this.Tempest = 0;
            } else if (!DraggableGridView.this.there) {
                DraggableGridView.this.Tempest -= DraggableGridView.this.Tempest / var1;
            }
        } else if (DraggableGridView.this.Tempest > var3) {
            if (DraggableGridView.this.Tempest <= var3 + var1) {
                DraggableGridView.this.Tempest = var3;
            } else if (!DraggableGridView.this.there) {
                DraggableGridView.this.Tempest += (var3 - DraggableGridView.this.Tempest) / var1;
            }
        }

        return var4 != DraggableGridView.this.Tempest;
    }

    protected int I() {
        int var1;
        int var2;
        if (DraggableGridView.this.in == 1) {
            var2 = (int) Math.ceil((double) DraggableGridView.this.getChildCount() / (double) DraggableGridView.this.acknowledge);
            var1 = var2 * DraggableGridView.this.mine - DraggableGridView.this.getHeight() + 2 * DraggableGridView.this.From;
        } else {
            var2 = DraggableGridView.this.getChildCount();
            var1 = var2 * DraggableGridView.this.mine - DraggableGridView.this.getWidth() + 2 * DraggableGridView.this.From;
        }

        return var1;
    }

    public int acknowledge() {
        return DraggableGridView.this.thing(DraggableGridView.this.thiss, DraggableGridView.this.be);
    }

    public View mine() {
        int var1 = DraggableGridView.this.acknowledge();
        return DraggableGridView.this.getChildAt(var1);
    }

    public void This(DraggableGridView.forr var1) {
        if (DraggableGridView.this.of != null && DraggableGridView.this.t != null) {
            DraggableGridView.this.of.unregisterDataSetObserver(DraggableGridView.this.t);
            DraggableGridView.this.t = null;
        }

        DraggableGridView.this.removeAllViewsInLayout();
        DraggableGridView.this.invalidate();
        DraggableGridView.this.II = 0;
        DraggableGridView.this.of = var1;
        if (DraggableGridView.this.of != null) {
            DraggableGridView.this.II = DraggableGridView.this.Hamlet;
            DraggableGridView.this.Hamlet = DraggableGridView.this.of.getCount();
            DraggableGridView.this.t = new DraggableGridView.doo();
            DraggableGridView.this.of.registerDataSetObserver(DraggableGridView.this.t);
        }

        DraggableGridView.this.requestLayout();
    }

    public void This(OnItemClickListener var1) {
        DraggableGridView.this.method = var1;
    }

    public void From() {
        DraggableGridView.this.of(true);
    }

    public void This(ArrayList<Scene> var1) {
        DraggableGridView.this.which = var1;
    }

    public void darkness(int var1) {
        DraggableGridView.this.in = var1;
    }

    public void thing(boolean var1) {
        DraggableGridView.this.That = var1;
    }

    private class iff extends ViewGroup {
        private View thing;

        public iff(Context var2, View var3) {
            super(var2);
            this.thing = var3;
            this.addView(this.thing);
        }

        public View This() {
            return this.thing;
        }

        protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
            this.thing.layout(DraggableGridView.this.a, DraggableGridView.this.name, DraggableGridView.this.What + DraggableGridView.this.a, DraggableGridView.this.s + DraggableGridView.this.name);
        }

        public boolean onTouchEvent(MotionEvent var1) {
            int var2 = var1.getAction();
            switch (var2) {
                case 0:
                case 1:
                case 2:
                case 3:
                default:
                    return false;
            }
        }
    }

    class doo extends DataSetObserver {
        doo() {
        }

        public void onChanged() {
            DraggableGridView.this.II = 0;
            DraggableGridView.this.Hamlet = DraggableGridView.this.of.getCount();
            DraggableGridView.this.requestLayout();
        }

        public void onInvalidated() {
            DraggableGridView.this.II = 0;
            DraggableGridView.this.requestLayout();
        }
    }

    public interface intt {
        void This(int var1, View var2);

        void This();
    }

    public interface forr extends ListAdapter {
        void This(int var1, int var2);

        void This(int var1);

        int thing();
    }
}
