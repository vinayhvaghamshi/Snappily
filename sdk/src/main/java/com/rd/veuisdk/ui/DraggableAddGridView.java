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
import android.view.LayoutInflater;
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
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;

import com.rd.lib.utils.CoreUtils;
import com.rd.vecore.models.Scene;
import com.rd.vecore.models.Transition;
import com.rd.veuisdk.R.drawable;
import com.rd.veuisdk.R.id;
import com.rd.veuisdk.R.layout;
import com.rd.veuisdk.R.string;

import java.util.ArrayList;
import java.util.Collections;

@SuppressLint({"WrongCall"})
public class DraggableAddGridView extends ViewGroup {
    private int i;
    private int Though;
    private int thiss;
    private int be;
    private int madness = 0;
    protected float This = 0.0F;
    protected Handler thing = new Handler();
    protected int of = -1;
    protected int darkness = -1;
    protected int I = -1;
    protected int acknowledge = -1;
    private int yet = -1;
    private int there = -1;
    private boolean is = true;
    private boolean method = false;
    private boolean in = false;
    public static int mine = 150;
    protected ArrayList<Integer> From = new ArrayList();
    protected com.rd.veuisdk.ui.DraggableGridView.forr The;
    protected OnClickListener Tempest;
    private OnItemClickListener t;
    private int Hamlet = 0;
    private DraggableAddGridView.doo II;
    private int ii;
    private int What;
    private int s = 0;
    private int a;
    private int name;
    private int That;
    private int which;
    private int we;
    private DraggableAddGridView.iff call;
    private boolean rose;
    private boolean By;
    private boolean any;
    private boolean other;
    private com.rd.veuisdk.ui.DraggableGridView.intt word;
    private ArrayList<Scene> would;
    protected Runnable V;
    private boolean smell;
    private Runnable as;
    private int sweet;
    private int Romeo;

    public void This(com.rd.veuisdk.ui.DraggableGridView.intt var1) {
        DraggableAddGridView.this.word = var1;
    }

    public DraggableAddGridView(Context var1, AttributeSet var2) {
        super(var1, var2);
        DraggableAddGridView.this.V = new Runnable() {
            public void run() {
                if (DraggableAddGridView.this.of != -1) {
                    int var1;
                    int var2;
                    int var3;
                    if (DraggableAddGridView.this.Hamlet == 1) {
                        var3 = DraggableAddGridView.this.I;
                        var1 = DraggableAddGridView.this.Though / 3;
                        var2 = DraggableAddGridView.this.getBottom() - DraggableAddGridView.this.getTop() - DraggableAddGridView.this.Though / 3;
                    } else {
                        var3 = DraggableAddGridView.this.darkness;
                        var1 = DraggableAddGridView.this.Though / 3;
                        var2 = DraggableAddGridView.this.getRight() - DraggableAddGridView.this.getLeft() - DraggableAddGridView.this.Though / 3;
                    }

                    if (var3 < var1 && DraggableAddGridView.this.madness > 0) {
                        DraggableAddGridView.this.madness = DraggableAddGridView.this.madness - 20;
                    } else if (var3 > var2 && DraggableAddGridView.this.madness < DraggableAddGridView.this.acknowledge()) {
                        DraggableAddGridView.this.madness = DraggableAddGridView.this.madness + 20;
                    }
                } else if (DraggableAddGridView.this.This != 0.0F && !DraggableAddGridView.this.method) {
                    DraggableAddGridView.this.madness = (int) ((float) DraggableAddGridView.this.madness + DraggableAddGridView.this.This);
                    DraggableAddGridView var10000 = DraggableAddGridView.this;
                    var10000.This = (float) ((double) var10000.This * 0.5D);
                    if ((double) Math.abs(DraggableAddGridView.this.This) < 0.25D) {
                        DraggableAddGridView.this.This = 0.0F;
                    }
                }

                if (!DraggableAddGridView.this.I() && DraggableAddGridView.this.of == -1) {
                    if (DraggableAddGridView.this.s != 0) {
                        DraggableAddGridView.this.madness = DraggableAddGridView.this.s;
                        DraggableAddGridView.this.s = 0;
                        DraggableAddGridView.this.thing.postDelayed(this, 25L);
                        return;
                    }
                } else {
                    DraggableAddGridView.this.thing.postDelayed(this, 25L);
                }

                DraggableAddGridView.this.onLayout(true, DraggableAddGridView.this.getLeft(), DraggableAddGridView.this.getTop(), DraggableAddGridView.this.getRight(), DraggableAddGridView.this.getBottom());
            }
        };
        DraggableAddGridView.this.smell = false;
        DraggableAddGridView.this.as = new Runnable() {
            public void run() {
                DraggableAddGridView.this.smell = true;
                DraggableAddGridView.this.any = true;
                DraggableAddGridView.this.This();
                DraggableAddGridView.this.rose = true;
                DraggableAddGridView.this.removeCallbacks(this);
            }
        };
        DraggableAddGridView.this.thing.removeCallbacks(DraggableAddGridView.this.V);
        DraggableAddGridView.this.thing.postAtTime(DraggableAddGridView.this.V, SystemClock.uptimeMillis() + 500L);
        DraggableAddGridView.this.setChildrenDrawingOrderEnabled(true);
        DisplayMetrics var3 = new DisplayMetrics();
        if (!DraggableAddGridView.this.isInEditMode()) {
            ((Activity) var1).getWindowManager().getDefaultDisplay().getMetrics(var3);
            DraggableAddGridView.this.be = var3.densityDpi;
        } else {
            DraggableAddGridView.this.be = 160;
        }

        DraggableAddGridView.this.Though = CoreUtils.dpToPixel(90.0F);
        DraggableAddGridView.this.thiss = CoreUtils.dpToPixel(5.0F);
        DraggableAddGridView.this.we = 4 * DraggableAddGridView.this.thiss;
        DraggableAddGridView.this.That = CoreUtils.dpToPixel(5.0F);
        DraggableAddGridView.this.which = CoreUtils.dpToPixel(5.0F);
    }

    public void This(boolean var1) {
        DraggableAddGridView.this.By = var1;
    }

    public void This(int var1, int var2) {
        DraggableAddGridView.this.a = Math.round(DraggableAddGridView.this.getResources().getDimension(var1));
        DraggableAddGridView.this.name = Math.round(DraggableAddGridView.this.getResources().getDimension(var2));
        DraggableAddGridView.this.Though = Math.max(DraggableAddGridView.this.a, DraggableAddGridView.this.name);
    }

    public void setOnClickListener(OnClickListener var1) {
        DraggableAddGridView.this.Tempest = var1;
    }

    public void addView(View var1) {
        super.addView(var1);
        DraggableAddGridView.this.From.add(-1);
    }

    public void removeViewAt(int var1) {
        super.removeViewAt(var1);
        DraggableAddGridView.this.From.remove(var1);
    }

    @SuppressLint("WrongConstant")
    protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
        if (null != DraggableAddGridView.this.The) {
            View var8;
            if (DraggableAddGridView.this.What != DraggableAddGridView.this.ii) {
                if (DraggableAddGridView.this.Hamlet == 0) {
                    DraggableAddGridView.this.i = DraggableAddGridView.this.ii;
                }

                int var9;
                for (var9 = 0; var9 < DraggableAddGridView.this.ii; ++var9) {
                    DraggableAddGridView.intt var7;
                    if (var9 < DraggableAddGridView.this.getChildCount()) {
                        if (DraggableAddGridView.this.getChildAt(var9) instanceof DraggableAddGridView.forr) {
                            continue;
                        }

                        var7 = (DraggableAddGridView.intt) DraggableAddGridView.this.getChildAt(var9);
                    } else {
                        var7 = null;
                    }

                    var8 = DraggableAddGridView.this.The.getView(var9, var7, DraggableAddGridView.this);
                    if (var7 == null) {
                        var7 = new DraggableAddGridView.intt(DraggableAddGridView.this.getContext(), var8);
                        DraggableAddGridView.this.addView(var7);
                    } else {
                        var8 = var7.This();
                    }

                    LayoutParams var10 = var8.getLayoutParams();
                    var10.width = DraggableAddGridView.this.a;
                    var10.height = DraggableAddGridView.this.name;
                    var8.setLayoutParams(var10);
                    int var11 = getChildMeasureSpec(MeasureSpec.makeMeasureSpec(DraggableAddGridView.this.a, 1073741824), 0, var10.width);
                    int var12 = getChildMeasureSpec(MeasureSpec.makeMeasureSpec(DraggableAddGridView.this.name, 1073741824), 0, var10.height);
                    var8.measure(var11, var12);
                    Point var13 = DraggableAddGridView.this.darkness(var9);
                    if (DraggableAddGridView.this.Hamlet == 0) {
                        var7.layout(var13.x, var13.y - DraggableAddGridView.this.thiss, var13.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var13.y + DraggableAddGridView.this.name);
                    } else {
                        var7.layout(var13.x, var13.y, var13.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var13.y + DraggableAddGridView.this.name + DraggableAddGridView.this.thiss);
                    }
                }

                if (!DraggableAddGridView.this.rose) {
                    for (var9 = 0; var9 <= DraggableAddGridView.this.ii; ++var9) {
                        if (!DraggableAddGridView.this.other || var9 != DraggableAddGridView.this.ii) {
                            DraggableAddGridView.forr var6;
                            if (var9 < DraggableAddGridView.this.getChildCount()) {
                                var6 = (DraggableAddGridView.forr)
                                        DraggableAddGridView.this.getChildAt(DraggableAddGridView.this.ii + var9);
                            } else {
                                var6 = null;
                            }

                            LayoutInflater var17 = LayoutInflater.from(DraggableAddGridView.this.getContext());
                            View var19 = var17.inflate(layout.item_add_view, var6);
                            if (var6 == null) {
                                if (var9 == DraggableAddGridView.this.ii - 1) {
                                    var6 = new DraggableAddGridView.forr(DraggableAddGridView.this.getContext(), var19, 1);
                                } else if (var9 == DraggableAddGridView.this.ii) {
                                    var6 = new DraggableAddGridView.forr(DraggableAddGridView.this.getContext(), var19, 2);
                                } else {
                                    var6 = new DraggableAddGridView.forr(DraggableAddGridView.this.getContext(), var19, 0);
                                }

                                DraggableAddGridView.this.addView(var6);
                            } else {
                                var8 = var6.This();
                            }

                            LayoutParams var20;
                            if (var9 != DraggableAddGridView.this.ii - 1 && var9 != DraggableAddGridView.this.ii) {
                                if (var9 < DraggableAddGridView.this.would.size()) {
                                    Transition var21 = ((Scene) DraggableAddGridView.this.would.get(var9)).getTransition();
                                    if (var21 != null) {
                                        if (DraggableAddGridView.this.mine(var9 + 1)) {
                                            var6.This(var21.getTitle());
                                        } else {
                                            var6.This(DraggableAddGridView.this.getResources().getString(string.none));
                                        }
                                    } else {
                                        var6.This(DraggableAddGridView.this.getResources().getString(string.none));
                                    }
                                }

                                var20 = new LayoutParams(DraggableAddGridView.this.we, DraggableAddGridView.this.name);
                                var19.setLayoutParams(var20);
                                var19.measure(DraggableAddGridView.this.we, DraggableAddGridView.this.name);
                            } else {
                                var20 = new LayoutParams(DraggableAddGridView.this.a, DraggableAddGridView.this.name);
                                var19.setLayoutParams(var20);
                                var19.measure(DraggableAddGridView.this.a, DraggableAddGridView.this.name);
                            }

                            Point var22 = DraggableAddGridView.this.darkness(var9);
                            if (var9 == DraggableAddGridView.this.ii - 1) {
                                var6.layout(var22.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var22.y - DraggableAddGridView.this.thiss, var22.x + 2 * DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var22.y + DraggableAddGridView.this.name);
                            } else if (var9 == DraggableAddGridView.this.ii) {
                                var6.layout(var22.x + DraggableAddGridView.this.a - DraggableAddGridView.this.we + DraggableAddGridView.this.thiss, var22.y - DraggableAddGridView.this.thiss, var22.x + 2 * DraggableAddGridView.this.a - DraggableAddGridView.this.we + DraggableAddGridView.this.thiss, var22.y + DraggableAddGridView.this.name);
                            } else {
                                var6.layout(var22.x + DraggableAddGridView.this.a - CoreUtils.dpToPixel(5.0F), var22.y - DraggableAddGridView.this.thiss, var22.x + DraggableAddGridView.this.a + DraggableAddGridView.this.we + CoreUtils.dpToPixel(8.0F), var22.y + DraggableAddGridView.this.name);
                            }

                            if (DraggableAddGridView.this.By) {
                                var6.setEnabled(false);
                                var6.setClickable(false);
                            }
                        }
                    }
                }

                DraggableAddGridView.this.What = DraggableAddGridView.this.ii;
                DraggableAddGridView.this.thing.postDelayed(DraggableAddGridView.this.V, 25L);
            } else {
                try {
                    Point var15;
                    int var18;
                    for (var18 = 0; var18 < DraggableAddGridView.this.ii; ++var18) {
                        if (var18 != DraggableAddGridView.this.of) {
                            var15 = DraggableAddGridView.this.darkness(var18);
                            var8 = DraggableAddGridView.this.getChildAt(var18);
                            if (DraggableAddGridView.this.Hamlet == 0) {
                                var8.layout(var15.x, var15.y - DraggableAddGridView.this.thiss, var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y + DraggableAddGridView.this.name);
                            } else {
                                var8.layout(var15.x, var15.y, var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y + DraggableAddGridView.this.name + DraggableAddGridView.this.thiss);
                            }
                        }
                    }

                    if (!DraggableAddGridView.this.rose) {
                        for (var18 = DraggableAddGridView.this.ii; var18 < DraggableAddGridView.this.getChildCount(); ++var18) {
                            var15 = DraggableAddGridView.this.darkness(var18 - DraggableAddGridView.this.ii);
                            var8 = DraggableAddGridView.this.getChildAt(var18);
                            var8.setVisibility(0);
                            if (DraggableAddGridView.this.other) {
                                if (var18 == DraggableAddGridView.this.getChildCount() - 1) {
                                    var8.layout(var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y - DraggableAddGridView.this.thiss, var15.x + 2 * DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y + DraggableAddGridView.this.name);
                                } else {
                                    var8.layout(var15.x + DraggableAddGridView.this.a - DraggableAddGridView.this.thiss / 2, var15.y - DraggableAddGridView.this.thiss, (int) ((double) (var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.we) + 1.5D * (double) DraggableAddGridView.this.thiss), var15.y + DraggableAddGridView.this.name);
                                }
                            } else if (var18 == DraggableAddGridView.this.getChildCount() - 2) {
                                var8.layout(var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y - DraggableAddGridView.this.thiss, var15.x + 2 * DraggableAddGridView.this.a + DraggableAddGridView.this.thiss, var15.y + DraggableAddGridView.this.name);
                            } else if (var18 == DraggableAddGridView.this.getChildCount() - 1) {
                                var8.layout(var15.x + DraggableAddGridView.this.a - DraggableAddGridView.this.we + DraggableAddGridView.this.thiss, var15.y - DraggableAddGridView.this.thiss, var15.x + 2 * DraggableAddGridView.this.a - DraggableAddGridView.this.we + DraggableAddGridView.this.thiss, var15.y + DraggableAddGridView.this.name);
                            } else {
                                var8.layout(var15.x + DraggableAddGridView.this.a - CoreUtils.dpToPixel(5.0F), var15.y - DraggableAddGridView.this.thiss, var15.x + DraggableAddGridView.this.a + DraggableAddGridView.this.we + CoreUtils.dpToPixel(8.0F), var15.y + DraggableAddGridView.this.name);
                            }
                        }
                    } else {
                        for (var18 = DraggableAddGridView.this.ii; var18 < DraggableAddGridView.this.getChildCount(); ++var18) {
                            View var16 = DraggableAddGridView.this.getChildAt(var18);
                            var16.setVisibility(8);
                        }
                    }
                } catch (Exception var14) {
                }
            }
        }

    }

    @SuppressLint("WrongConstant")
    protected void onMeasure(int var1, int var2) {
        if (DraggableAddGridView.this.any) {
            DraggableAddGridView.this.of();
        }

        DraggableAddGridView.this.any = false;
        int var3 = DraggableAddGridView.this.a;
        if (0 != MeasureSpec.getMode(var1)) {
            var3 = MeasureSpec.getSize(var1);
        }

        int var4 = DraggableAddGridView.this.name;
        if (0 != MeasureSpec.getMode(var2)) {
            var4 = MeasureSpec.getSize(var2);
        }

        if (DraggableAddGridView.this.Hamlet != 0) {
            float var5 = (float) var3 / ((float) DraggableAddGridView.this.be / 160.0F);
            DraggableAddGridView.this.i = 2;
            int var6 = 120;

            for (var5 -= 140.0F; var5 > 0.0F; var6 += 20) {
                ++DraggableAddGridView.this.i;
                var5 -= (float) var6;
            }

            DraggableAddGridView.this.Though = var3 / DraggableAddGridView.this.i;
            DraggableAddGridView.this.Though = Math.round((float) DraggableAddGridView.this.Though * 0.9F);
            DraggableAddGridView.this.thiss = (var3 - DraggableAddGridView.this.Though * DraggableAddGridView.this.i) / (DraggableAddGridView.this.i + 1);
        } else {
            var4 = DraggableAddGridView.this.thiss * 2 + DraggableAddGridView.this.name;
        }

        DraggableAddGridView.this.setMeasuredDimension(var3, var4);
    }

    protected int getChildDrawingOrder(int var1, int var2) {
        if (DraggableAddGridView.this.of == -1) {
            return var2;
        } else if (var2 == var1 - 1) {
            return DraggableAddGridView.this.of;
        } else {
            return var2 >= DraggableAddGridView.this.of ? var2 + 1 : var2;
        }
    }

    public int thing(int var1, int var2) {
        int var3;
        int var4;
        if (DraggableAddGridView.this.Hamlet == 1) {
            var3 = DraggableAddGridView.this.thing(var1);
            var4 = DraggableAddGridView.this.of(var2 + DraggableAddGridView.this.madness);
            if (var3 > 3) {
                var3 = 3;
            }
        } else {
            if (DraggableAddGridView.this.rose) {
                var3 = DraggableAddGridView.this.This(var1 + DraggableAddGridView.this.madness);
            } else {
                var3 = DraggableAddGridView.this.thing(var1 + DraggableAddGridView.this.madness);
            }

            var4 = DraggableAddGridView.this.of(var2);
        }

        if (var3 != -1 && var4 != -1) {
            int var5 = var4 * DraggableAddGridView.this.i + var3;
            return var5 >= DraggableAddGridView.this.getChildCount() ? -1 : var5;
        } else {
            return -1;
        }
    }

    protected int This(int var1) {
        var1 -= DraggableAddGridView.this.thiss;

        for (int var2 = 0; var1 >= 0; ++var2) {
            if (var1 < DraggableAddGridView.this.a) {
                return var2;
            }

            var1 -= DraggableAddGridView.this.a;
        }

        return -1;
    }

    protected int thing(int var1) {
        var1 -= DraggableAddGridView.this.thiss;

        for (int var2 = 0; DraggableAddGridView.this.a >= 0; ++var2) {
            if (var1 < DraggableAddGridView.this.a) {
                if (var2 >= DraggableAddGridView.this.ii) {
                    return -1;
                }

                return var2;
            }

            if (var1 < DraggableAddGridView.this.we + DraggableAddGridView.this.a) {
                if (var2 + DraggableAddGridView.this.ii == DraggableAddGridView.this.getChildCount() - 1) {
                    return -1;
                }

                return var2 + DraggableAddGridView.this.ii;
            }

            var1 -= DraggableAddGridView.this.a + DraggableAddGridView.this.we;
        }

        return -1;
    }

    protected int of(int var1) {
        var1 -= DraggableAddGridView.this.thiss;

        for (int var2 = 0; var1 >= 0; ++var2) {
            if (var1 < DraggableAddGridView.this.Though) {
                return var2;
            }

            var1 -= DraggableAddGridView.this.Though;
        }

        return -1;
    }

    protected int of(int var1, int var2) {
        if (DraggableAddGridView.this.of(var2 + DraggableAddGridView.this.madness) == -1) {
            return -1;
        } else {
            int var3 = DraggableAddGridView.this.thing(var1 - DraggableAddGridView.this.a / 4, var2);
            int var4 = DraggableAddGridView.this.thing(var1 + DraggableAddGridView.this.a / 4, var2);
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

                return DraggableAddGridView.this.of < var5 ? var5 - 1 : var5;
            }
        }
    }

    protected Point darkness(int var1) {
        int var2 = var1 % DraggableAddGridView.this.i;
        int var3 = var1 / DraggableAddGridView.this.i;
        if (DraggableAddGridView.this.rose) {
            return new Point(DraggableAddGridView.this.a * var1 - DraggableAddGridView.this.madness, DraggableAddGridView.this.thiss);
        } else {
            return DraggableAddGridView.this.Hamlet == 1 ? new Point(DraggableAddGridView.this.thiss + (DraggableAddGridView.this.Though + DraggableAddGridView.this.thiss) * var2, DraggableAddGridView.this.Though * var3 - DraggableAddGridView.this.madness) : new Point((DraggableAddGridView.this.a + DraggableAddGridView.this.we) * var1 - DraggableAddGridView.this.madness, DraggableAddGridView.this.thiss);
        }
    }

    public int This(View var1) {
        for (int var2 = 0; var2 < DraggableAddGridView.this.getChildCount(); ++var2) {
            if (DraggableAddGridView.this.getChildAt(var2) == var1) {
                return var2;
            }
        }

        return -1;
    }

    public void thing(View var1) {
        int var2;
        if (var1 instanceof DraggableAddGridView.intt) {
            var2 = DraggableAddGridView.this.This(var1);
            if (var2 >= 0 && DraggableAddGridView.this.t != null) {
                DraggableAddGridView.intt var3 = (DraggableAddGridView.intt) var1;
                DraggableAddGridView.this.t.onItemClick((AdapterView) null, var3.This(), var2, -1L);
            }
        } else if (var1 instanceof DraggableAddGridView.forr && !DraggableAddGridView.this.By) {
            var2 = DraggableAddGridView.this.This(var1);
            if (DraggableAddGridView.this.other) {
                if (var2 >= DraggableAddGridView.this.getChildCount() - 1) {
                    return;
                }
            } else if (var2 >= DraggableAddGridView.this.getChildCount() - 2) {
                return;
            }

            DraggableAddGridView.forr var4 = (DraggableAddGridView.forr) var1;
            DraggableAddGridView.this.The();
            var4.setSelected(true);
            DraggableAddGridView.this.call.This(var2 - DraggableAddGridView.this.ii);
        }

    }

    protected boolean This() {
        if (!DraggableAddGridView.this.is) {
            return false;
        } else {
            int var1 = DraggableAddGridView.this.mine();
            if (var1 >= DraggableAddGridView.this.ii) {
                return false;
            } else if (var1 != -1) {
                DraggableAddGridView.this.of = var1;
                View var2 = DraggableAddGridView.this.thing(true);
                if (DraggableAddGridView.this.word != null) {
                    DraggableAddGridView.this.word.This(DraggableAddGridView.this.of, var2);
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
                DraggableAddGridView.this.smell = false;
                DraggableAddGridView.this.rose = false;
                DraggableAddGridView.this.is = true;
                DraggableAddGridView.this.darkness = (int) var1.getX();
                DraggableAddGridView.this.I = (int) var1.getY();
                DraggableAddGridView.this.yet = DraggableAddGridView.this.darkness;
                DraggableAddGridView.this.there = DraggableAddGridView.this.I;
                DraggableAddGridView.this.method = true;
                DraggableAddGridView.this.in = false;
                DraggableAddGridView.this.of = -1;
                DraggableAddGridView.this.I(true);
                if (DraggableAddGridView.this.getChildCount() > 1) {
                    DraggableAddGridView.this.postDelayed(DraggableAddGridView.this.as, (long) ViewConfiguration.getLongPressTimeout());
                }
                break;
            case 1:
            case 3:
                if (-1 != DraggableAddGridView.this.of) {
                    DraggableAddGridView.this.thing(false);
                }

                if (DraggableAddGridView.this.smell) {
                    if (null != DraggableAddGridView.this.word) {
                        DraggableAddGridView.this.word.This();
                    }
                } else {
                    if (!DraggableAddGridView.this.in) {
                        DraggableAddGridView.this.thing(DraggableAddGridView.this.From());
                    }

                    DraggableAddGridView.this.darkness(false);
                    DraggableAddGridView.this.removeCallbacks(DraggableAddGridView.this.as);
                }

                DraggableAddGridView.this.rose = false;
                DraggableAddGridView.this.smell = false;
                DraggableAddGridView.this.any = false;
                DraggableAddGridView.this.of = -1;
                DraggableAddGridView.this.invalidate();
                break;
            case 2:
                if (Math.abs(var1.getX() - (float) DraggableAddGridView.this.darkness) > 20.0F || Math.abs(var1.getY() - (float) DraggableAddGridView.this.I) > 15.0F) {
                    DraggableAddGridView.this.smell = false;
                    DraggableAddGridView.this.any = false;
                    DraggableAddGridView.this.in = true;
                    DraggableAddGridView.this.rose = false;
                    DraggableAddGridView.this.removeCallbacks(DraggableAddGridView.this.as);
                }

                if (!DraggableAddGridView.this.smell) {
                    DraggableAddGridView.this.darkness((int) var1.getX(), (int) var1.getY());
                }
        }

        return true;
    }

    public void darkness(int var1, int var2) {
        int var3;
        if (DraggableAddGridView.this.Hamlet == 1) {
            var3 = DraggableAddGridView.this.I - var2;
        } else {
            var3 = DraggableAddGridView.this.darkness - var1;
        }

        if (DraggableAddGridView.this.of != -1) {
            int var6 = var1 - DraggableAddGridView.this.sweet;
            byte var7 = 0;
            DraggableAddGridView.this.getChildAt(DraggableAddGridView.this.of).layout(var6, var7, var6 + DraggableAddGridView.this.Though, var7 + DraggableAddGridView.this.Though);
            int var8 = DraggableAddGridView.this.of(var1, var2);
            if (var8 >= DraggableAddGridView.this.ii) {
                var8 = DraggableAddGridView.this.ii - 1;
            }

            if (DraggableAddGridView.this.acknowledge != var8 && var8 != -1) {
                DraggableAddGridView.this.I(var8);
                DraggableAddGridView.this.acknowledge = var8;
            }

            DraggableAddGridView.this.thing.removeCallbacks(DraggableAddGridView.this.V);
            DraggableAddGridView.this.thing.post(DraggableAddGridView.this.V);
        } else {
            DraggableAddGridView.this.madness += var3;
            DraggableAddGridView.this.I();
            if (Math.abs(var3) > 2) {
                DraggableAddGridView.this.is = false;
            }

            DraggableAddGridView.this.onLayout(true, DraggableAddGridView.this.getLeft(), DraggableAddGridView.this.getTop(), DraggableAddGridView.this.getRight(), DraggableAddGridView.this.getBottom());
        }

        DraggableAddGridView.this.darkness = var1;
        DraggableAddGridView.this.I = var2;
        DraggableAddGridView.this.This = (float) var3;
        if (DraggableAddGridView.this.This != 0.0F) {
            DraggableAddGridView.this.I(false);
        }

    }

    private void darkness(boolean var1) {
        DraggableAddGridView.this.rose = false;
        if (DraggableAddGridView.this.of != -1) {
            View var2 = DraggableAddGridView.this.getChildAt(DraggableAddGridView.this.of);
            if (DraggableAddGridView.this.acknowledge != -1) {
                DraggableAddGridView.this.thing();
            } else {
                Point var3 = DraggableAddGridView.this.darkness(DraggableAddGridView.this.of);
                var2.layout(var3.x, var3.y, var3.x + DraggableAddGridView.this.Though, var3.y + DraggableAddGridView.this.Though);
            }

            var2.clearAnimation();
            if (var2 instanceof ImageView) {
                ((ImageView) var2).setAlpha(255);
            }

            if (DraggableAddGridView.this.The != null) {
                DraggableAddGridView.this.The.This(DraggableAddGridView.this.of);
            }

            if (var1) {
                DraggableAddGridView.this.thing(var2);
                var1 = false;
            }
        }

        DraggableAddGridView.this.method = false;
        DraggableAddGridView.this.is = false;
        DraggableAddGridView.this.acknowledge = -1;
        DraggableAddGridView.this.of = -1;
        DraggableAddGridView.this.thing.removeCallbacks(DraggableAddGridView.this.V);
        DraggableAddGridView.this.thing.post(DraggableAddGridView.this.V);
        DraggableAddGridView.this.I(false);
    }

    private void I(boolean var1) {
        View var2 = DraggableAddGridView.this.From();
        if (null != var2) {
            var2.setPressed(var1);
        }

    }

    protected View thing(boolean var1) {
        View var2 = DraggableAddGridView.this.getChildAt(DraggableAddGridView.this.of);
        Point var3 = DraggableAddGridView.this.darkness(DraggableAddGridView.this.of);
        DraggableAddGridView.this.sweet = DraggableAddGridView.this.darkness - var3.x - 5;
        DraggableAddGridView.this.Romeo = DraggableAddGridView.this.I - var3.y - 5;
        int var4 = DraggableAddGridView.this.darkness - DraggableAddGridView.this.sweet;
        int var5 = DraggableAddGridView.this.I - DraggableAddGridView.this.Romeo;
        var2.layout(var4, var5, var4 + DraggableAddGridView.this.Though, var5 + DraggableAddGridView.this.Though);
        AlphaAnimation var6 = null;
        if (var1) {
            var6 = new AlphaAnimation(1.0F, 0.0F);
        } else {
            var6 = new AlphaAnimation(1.0F, 1.0F);
        }

        var6.setDuration((long) mine);
        var6.setFillEnabled(true);
        var6.setFillAfter(true);
        var2.clearAnimation();
        var2.startAnimation(var6);
        var2.setPressed(false);
        return var2;
    }

    protected void I(int var1) {
        for (int var2 = 0; var2 < DraggableAddGridView.this.ii; ++var2) {
            View var3 = DraggableAddGridView.this.getChildAt(var2);
            if (var2 != DraggableAddGridView.this.of) {
                int var4 = var2;
                if (DraggableAddGridView.this.of < var1 && var2 >= DraggableAddGridView.this.of + 1 && var2 <= var1) {
                    var4 = var2 - 1;
                } else if (var1 < DraggableAddGridView.this.of && var2 >= var1 && var2 < DraggableAddGridView.this.of) {
                    var4 = var2 + 1;
                }

                int var5 = var2;
                if ((Integer) DraggableAddGridView.this.From.get(var2) != -1) {
                    var5 = (Integer) DraggableAddGridView.this.From.get(var2);
                }

                if (var5 != var4) {
                    Point var6 = DraggableAddGridView.this.darkness(var5);
                    Point var7 = DraggableAddGridView.this.darkness(var4);
                    Point var8 = new Point(var6.x - var3.getLeft(), var6.y - var3.getTop() - DraggableAddGridView.this.thiss);
                    Point var9 = new Point(var7.x - var3.getLeft(), var7.y - var3.getTop() - DraggableAddGridView.this.thiss);
                    AlphaAnimation var10 = new AlphaAnimation(1.0F, 1.0F);
                    var10.setDuration((long) mine);
                    AnimationSet var11 = new AnimationSet(true);
                    var11.setFillEnabled(true);
                    var11.setFillAfter(true);
                    TranslateAnimation var12 = new TranslateAnimation(0, (float) var8.x, 0, (float) var9.x, 0, (float) var8.y, 0, (float) var9.y);
                    var12.setDuration((long) mine);
                    var11.addAnimation(var10);
                    var11.addAnimation(var12);
                    var3.clearAnimation();
                    var3.startAnimation(var11);
                    DraggableAddGridView.this.From.set(var2, var4);
                }
            }
        }

    }

    protected void thing() {
        if (DraggableAddGridView.this.The != null) {
            DraggableAddGridView.this.The.This(DraggableAddGridView.this.of, DraggableAddGridView.this.acknowledge);
        }

        ArrayList var1 = new ArrayList();

        int var2;
        for (var2 = 0; var2 < DraggableAddGridView.this.ii; ++var2) {
            DraggableAddGridView.this.getChildAt(var2).clearAnimation();
            var1.add(DraggableAddGridView.this.getChildAt(var2));
        }

        DraggableAddGridView.this.removeAllViews();
        if (DraggableAddGridView.this.of != DraggableAddGridView.this.acknowledge) {
        }

        while (DraggableAddGridView.this.of != DraggableAddGridView.this.acknowledge) {
            if (DraggableAddGridView.this.acknowledge == var1.size()) {
                var1.add(var1.remove(DraggableAddGridView.this.of));
                DraggableAddGridView.this.of = DraggableAddGridView.this.acknowledge;
            } else if (DraggableAddGridView.this.of < DraggableAddGridView.this.acknowledge) {
                Collections.swap(var1, DraggableAddGridView.this.of, DraggableAddGridView.this.of + 1);
                Collections.swap(DraggableAddGridView.this.would, DraggableAddGridView.this.of, DraggableAddGridView.this.of + 1);
                ++DraggableAddGridView.this.of;
            } else if (DraggableAddGridView.this.of > DraggableAddGridView.this.acknowledge) {
                Collections.swap(var1, DraggableAddGridView.this.of, DraggableAddGridView.this.of - 1);
                Collections.swap(DraggableAddGridView.this.would, DraggableAddGridView.this.of, DraggableAddGridView.this.of - 1);
                --DraggableAddGridView.this.of;
            }
        }

        DraggableAddGridView.this.call.This(DraggableAddGridView.this.would, DraggableAddGridView.this.of);

        for (var2 = 0; var2 < var1.size(); ++var2) {
            DraggableAddGridView.this.From.set(var2, -1);
            DraggableAddGridView.this.addView((View) var1.get(var2));
            DraggableAddGridView.this.The.getView(var2, (View) var1.get(var2), DraggableAddGridView.this);
        }

        DraggableAddGridView.this.onLayout(true, DraggableAddGridView.this.getLeft(), DraggableAddGridView.this.getTop(), DraggableAddGridView.this.getRight(), DraggableAddGridView.this.getBottom());
        DraggableAddGridView.this.darkness();
    }

    public void of() {
        DraggableAddGridView.this.madness = DraggableAddGridView.this.Though * DraggableAddGridView.this.of - DraggableAddGridView.this.yet;
        if (DraggableAddGridView.this.madness < 0) {
            DraggableAddGridView.this.madness = 0;
        }

        if (DraggableAddGridView.this.madness > Math.max(DraggableAddGridView.this.acknowledge(), 0)) {
            DraggableAddGridView.this.madness = Math.max(DraggableAddGridView.this.acknowledge(), 0);
        }

        DraggableAddGridView.this.I();
    }

    public void darkness() {
        DraggableAddGridView.this.madness = (DraggableAddGridView.this.Though + DraggableAddGridView.this.we) * DraggableAddGridView.this.of - DraggableAddGridView.this.yet;
        if (DraggableAddGridView.this.madness < 0) {
            DraggableAddGridView.this.madness = 0;
        }

        if (DraggableAddGridView.this.madness > Math.max(DraggableAddGridView.this.acknowledge(), 0)) {
            DraggableAddGridView.this.madness = Math.max(DraggableAddGridView.this.acknowledge(), 0);
        }

        DraggableAddGridView.this.I();
    }

    protected boolean I() {
        byte var1 = 3;
        int var2 = DraggableAddGridView.this.Hamlet == 1 ? DraggableAddGridView.this.getHeight() / 2 : DraggableAddGridView.this.getWidth() / 2;
        int var3 = DraggableAddGridView.this.acknowledge();
        var3 = Math.max(var3, 0);
        int var4 = DraggableAddGridView.this.madness;
        if (DraggableAddGridView.this.madness < -var2) {
            DraggableAddGridView.this.madness = -var2;
            DraggableAddGridView.this.This = 0.0F;
        } else if (DraggableAddGridView.this.madness > var3 + var2) {
            DraggableAddGridView.this.madness = var3 + var2;
            DraggableAddGridView.this.This = 0.0F;
        } else if (DraggableAddGridView.this.madness < 0) {
            if (DraggableAddGridView.this.madness >= -var1) {
                DraggableAddGridView.this.madness = 0;
            } else if (!DraggableAddGridView.this.method) {
                DraggableAddGridView.this.madness -= DraggableAddGridView.this.madness / var1;
            }
        } else if (DraggableAddGridView.this.madness > var3) {
            if (DraggableAddGridView.this.madness <= var3 + var1) {
                DraggableAddGridView.this.madness = var3;
            } else if (!DraggableAddGridView.this.method) {
                DraggableAddGridView.this.madness += (var3 - DraggableAddGridView.this.madness) / var1;
            }
        }

        return var4 != DraggableAddGridView.this.madness;
    }

    protected int acknowledge() {
        int var1;
        int var2;
        if (DraggableAddGridView.this.Hamlet == 1) {
            var2 = (int) Math.ceil((double) DraggableAddGridView.this.getChildCount() / (double) DraggableAddGridView.this.i);
            var1 = var2 * DraggableAddGridView.this.Though - DraggableAddGridView.this.getHeight() + 2 * DraggableAddGridView.this.thiss;
        } else {
            var2 = DraggableAddGridView.this.ii;
            if (DraggableAddGridView.this.rose) {
                var1 = var2 * DraggableAddGridView.this.a - DraggableAddGridView.this.getWidth();
            } else if (DraggableAddGridView.this.other) {
                var1 = var2 * (DraggableAddGridView.this.a + DraggableAddGridView.this.we) - DraggableAddGridView.this.getWidth() + DraggableAddGridView.this.a - DraggableAddGridView.this.we + DraggableAddGridView.this.thiss;
            } else {
                var1 = var2 * (DraggableAddGridView.this.a + DraggableAddGridView.this.we) - DraggableAddGridView.this.getWidth() + 2 * DraggableAddGridView.this.a - DraggableAddGridView.this.we;
            }
        }

        return var1;
    }

    public int mine() {
        return DraggableAddGridView.this.thing(DraggableAddGridView.this.darkness, DraggableAddGridView.this.I);
    }

    public View From() {
        int var1 = DraggableAddGridView.this.mine();
        return DraggableAddGridView.this.getChildAt(var1);
    }

    public void This(com.rd.veuisdk.ui.DraggableGridView.forr var1) {
        if (DraggableAddGridView.this.The != null && DraggableAddGridView.this.II != null) {
            DraggableAddGridView.this.The.unregisterDataSetObserver(DraggableAddGridView.this.II);
            DraggableAddGridView.this.II = null;
        }

        DraggableAddGridView.this.removeAllViewsInLayout();
        DraggableAddGridView.this.invalidate();
        DraggableAddGridView.this.What = 0;
        DraggableAddGridView.this.The = var1;
        if (DraggableAddGridView.this.The != null) {
            DraggableAddGridView.this.What = DraggableAddGridView.this.ii;
            DraggableAddGridView.this.ii = DraggableAddGridView.this.The.thing();
            DraggableAddGridView.this.II = new DraggableAddGridView.doo();
            DraggableAddGridView.this.The.registerDataSetObserver(DraggableAddGridView.this.II);
        }

        DraggableAddGridView.this.requestLayout();
    }

    private boolean mine(int var1) {
        if (var1 == 0) {
            return false;
        } else if (var1 >= DraggableAddGridView.this.would.size()) {
            return false;
        } else {
            Scene var2 = (Scene) DraggableAddGridView.this.would.get(var1 - 1);
            Scene var3 = (Scene) DraggableAddGridView.this.would.get(var1);
            return var2.getDuration() >= 0.5F && var3.getDuration() >= 0.5F;
        }
    }

    public void This(OnItemClickListener var1) {
        DraggableAddGridView.this.t = var1;
    }

    public void acknowledge(int var1) {
        DraggableAddGridView.this.The();
        DraggableAddGridView.forr var2 = (DraggableAddGridView.forr) DraggableAddGridView.this.getChildAt(var1 + DraggableAddGridView.this.ii);
        if (var2 != null) {
            var2.setSelected(true);
        }

    }

    public void The() {
        for (int var1 = 0; var1 < DraggableAddGridView.this.ii; ++var1) {
            DraggableAddGridView.forr var2 = (DraggableAddGridView.forr) DraggableAddGridView.this.getChildAt(DraggableAddGridView.this.ii + var1);
            if (var2 != null) {
                var2.setSelected(false);
            }
        }

    }

    public void Tempest() {
        DraggableAddGridView.this.acknowledge = -1;
        DraggableAddGridView.this.of = -1;
    }

    public void V() {
        DraggableAddGridView.this.darkness(true);
    }

    public void This(DraggableAddGridView.iff var1) {
        DraggableAddGridView.this.call = var1;
    }

    public void This(ArrayList<Scene> var1) {
        DraggableAddGridView.this.would = var1;
    }

    public void of(boolean var1) {
        DraggableAddGridView.this.other = var1;
    }

    private class intt extends ViewGroup {
        private View thing;

        public intt(Context var2, View var3) {
            super(var2);
            this.thing = var3;
            this.addView(this.thing);
        }

        public View This() {
            return this.thing;
        }

        protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
            this.thing.layout(DraggableAddGridView.this.That, DraggableAddGridView.this.which, DraggableAddGridView.this.a + DraggableAddGridView.this.That, DraggableAddGridView.this.name + DraggableAddGridView.this.which);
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

    public class forr extends ViewGroup implements OnClickListener {
        private View thing;
        private boolean of;
        private int darkness;

        @SuppressLint("WrongConstant")
        public forr(Context var2, View var3, int var4) {
            super(var2);
            this.darkness = var4;
            this.thing = var3;
            if (var4 == 1) {
                this.thing.findViewById(id.ivExtraItem).setVisibility(0);
                this.thing.findViewById(id.ivAddItem).setVisibility(8);
                this.thing.findViewById(id.ivTransition).setVisibility(8);
                this.thing.findViewById(id.tvTransitionTitle).setVisibility(8);
                this.thing.setOnClickListener(this);
            } else if (var4 == 2) {
                ImageView var5 = (ImageView) this.thing.findViewById(id.ivExtraItem);
                this.thing.findViewById(id.ivAddItem).setVisibility(8);
                this.thing.findViewById(id.ivTransition).setVisibility(8);
                this.thing.findViewById(id.tvTransitionTitle).setVisibility(8);
                this.thing.findViewById(id.tvItemSort).setVisibility(0);
                var5.setBackgroundResource(drawable.edit_sort_button);
                var5.setVisibility(0);
                this.thing.setOnClickListener(this);
            }

            this.addView(this.thing);
        }

        public View This() {
            return this.thing;
        }

        public void setSelected(boolean var1) {
            if (this.darkness != 1 && this.darkness != 2) {
                this.of = var1;
                ImageView var2 = (ImageView) this.thing.findViewById(id.ivAddItem);
                if (this.of) {
                    var2.setBackgroundResource(drawable.item_edit_add_press);
                } else {
                    var2.setBackgroundResource(drawable.item_edit_add_normal);
                }

                this.invalidate();
            }
        }

        public void This(String var1) {
            TextView var2 = (TextView) this.thing.findViewById(id.tvTransitionTitle);
            var2.setText(var1);
            this.invalidate();
        }

        @SuppressLint("WrongConstant")
        public void setEnabled(boolean var1) {
            super.setEnabled(var1);
            if (null != this.thing) {
                View var2 = this.thing.findViewById(id.addItemTvParent);
                if (null != var2) {
                    var2.setVisibility(var1 ? 0 : 8);
                }

                ImageView var3 = (ImageView) this.thing.findViewById(id.ivAddItem);
                if (null != var3) {
                    var3.setEnabled(var1);
                }
            }

        }

        protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
            if (this.darkness == 1) {
                this.thing.layout(DraggableAddGridView.this.That, DraggableAddGridView.this.which, DraggableAddGridView.this.a, DraggableAddGridView.this.name + DraggableAddGridView.this.which);
            } else if (this.darkness == 2) {
                byte var6 = 0;
                this.thing.layout(DraggableAddGridView.this.That + var6, DraggableAddGridView.this.which + var6, DraggableAddGridView.this.a - var6, DraggableAddGridView.this.name + DraggableAddGridView.this.which - var6);
            } else {
                this.thing.layout(-DraggableAddGridView.this.thiss, DraggableAddGridView.this.which, DraggableAddGridView.this.a, DraggableAddGridView.this.name + DraggableAddGridView.this.which);
            }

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

        public void onClick(View var1) {
            DraggableAddGridView.this.call.thing(this.darkness);
        }
    }

    class doo extends DataSetObserver {
        doo() {
        }

        public void onChanged() {
            DraggableAddGridView.this.What = 0;
            DraggableAddGridView.this.ii = DraggableAddGridView.this.The.thing();
            DraggableAddGridView.this.requestLayout();
        }

        public void onInvalidated() {
            DraggableAddGridView.this.What = 0;
            DraggableAddGridView.this.requestLayout();
        }
    }

    public interface iff {
        void This(int var1);

        void thing(int var1);

        void This(ArrayList<Scene> var1, int var2);
    }
}
